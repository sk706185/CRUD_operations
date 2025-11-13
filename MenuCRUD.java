import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private int age;
    private String dept;

    public Employee(int id, String name, int age, String dept) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.dept = dept;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDept() { return dept; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setDept(String dept) { this.dept = dept; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Age: %d | Dept: %s", id, name, age, dept);
    }
}

public class MenuCRUD {
    private static final List<Employee> list = new ArrayList<>();
    private static int nextId = 1;
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Create\n2. Read (List)\n3. Update\n4. Delete\n5. View by ID\n6. Exit");
            System.out.print("Choose option: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": create(); break;
                case "2": readAll(); break;
                case "3": update(); break;
                case "4": delete(); break;
                case "5": viewById(); break;
                case "6":
                    sc.close();
                    System.out.println("Exiting.");
                    return;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void create() {
        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();
        int age = readInt("Enter age: ");
        System.out.print("Enter department: ");
        String dept = sc.nextLine().trim();
        Employee e = new Employee(nextId++, name, age, dept);
        list.add(e);
        System.out.println("Created: " + e);
    }

    private static void readAll() {
        if (list.isEmpty()) {
            System.out.println("No records.");
            return;
        }
        list.forEach(System.out::println);
    }

    private static void update() {
        int id = readInt("Enter ID to update: ");
        Optional<Employee> opt = findById(id);
        if (opt.isEmpty()) {
            System.out.println("Not found.");
            return;
        }
        Employee e = opt.get();
        System.out.print("New name (blank to keep '" + e.getName() + "'): ");
        String name = sc.nextLine();
        if (!name.isBlank()) e.setName(name.trim());
        String ageInput;
        System.out.print("New age (blank to keep '" + e.getAge() + "'): ");
        ageInput = sc.nextLine();
        if (!ageInput.isBlank()) {
            try { e.setAge(Integer.parseInt(ageInput.trim())); } catch (NumberFormatException ex) { System.out.println("Invalid age input; skipped."); }
        }
        System.out.print("New dept (blank to keep '" + e.getDept() + "'): ");
        String dept = sc.nextLine();
        if (!dept.isBlank()) e.setDept(dept.trim());
        System.out.println("Updated: " + e);
    }

    private static void delete() {
        int id = readInt("Enter ID to delete: ");
        Optional<Employee> opt = findById(id);
        if (opt.isEmpty()) {
            System.out.println("Not found.");
            return;
        }
        list.remove(opt.get());
        System.out.println("Deleted ID " + id);
    }

    private static void viewById() {
        int id = readInt("Enter ID to view: ");
        Optional<Employee> opt = findById(id);
        if (opt.isEmpty()) {
            System.out.println("Not found.");
            return;
        }
        System.out.println(opt.get());
    }

    private static Optional<Employee> findById(int id) {
        return list.stream().filter(e -> e.getId() == id).findFirst();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }
}
