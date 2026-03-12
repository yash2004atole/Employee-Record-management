import java.util.*;
class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Salary: " + salary);
    }
}

public class EmployeeRecordManagement {

    List<Employee> employeeList = new ArrayList<>();
    Set<Integer> employeeIds = new HashSet<>();
    Map<Integer, Employee> employeeMap = new HashMap<>();

    void addEmployee(int id, String name, double salary) {

        if (employeeIds.contains(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        Employee emp = new Employee(id, name, salary);

        employeeList.add(emp);
        employeeIds.add(id);
        employeeMap.put(id, emp);

        System.out.println("Employee added successfully.");
    }

    void updateEmployee(int id, String newName, double newSalary) {

        Employee emp = employeeMap.get(id);

        if (emp == null) {
            System.out.println("Employee not found!");
            return;
        }

        emp.name = newName;
        emp.salary = newSalary;

        System.out.println("Employee updated successfully.");
    }

    void deleteEmployee(int id) {

        Employee emp = employeeMap.remove(id);

        if (emp == null) {
            System.out.println("Employee not found!");
            return;
        }

        employeeList.remove(emp);
        employeeIds.remove(id);

        System.out.println("Employee deleted successfully.");
    }

    void displayEmployees() {

        if (employeeList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee e : employeeList) {
            e.display();
        }
    }

    public static void main(String[] args) {

        EmployeeRecordManagement erm = new EmployeeRecordManagement();

        erm.addEmployee(101, "Rahul", 50000);
        erm.addEmployee(102, "Sneha", 60000);
        erm.addEmployee(103, "Amit", 55000);

        System.out.println("\nEmployee List:");
        erm.displayEmployees();

        System.out.println("\nUpdating Employee 102:");
        erm.updateEmployee(102, "Sneha Sharma", 65000);

        System.out.println("\nDeleting Employee 101:");
        erm.deleteEmployee(101);

        System.out.println("\nFinal Employee List:");
        erm.displayEmployees();
    }
}