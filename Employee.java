package day02;
import java.util.*;
class Employee {
 	 String name, des;
		    int age;

		    public static void main(String[] args) {
		        Scanner s = new Scanner(System.in);
		        Employee e = new Employee();
		        int ch;

		        do {
		            System.out.println("\n1. Create");
		            System.out.println("2. Display");
		            System.out.println("3. Designation");
		            System.out.println("4. Exit");
		            System.out.print("Enter choice: ");
		            ch = s.nextInt();
		            s.nextLine();

		            switch(ch) {
		                case 1:
		                    System.out.print("Enter name: ");
		                    e.name = s.nextLine();

		                    System.out.print("Enter age: ");
		                    e.age = s.nextInt();
		                    s.nextLine();

		                    System.out.print("Enter designation (Programmer/Manager/Tester): ");
		                    e.des = s.nextLine();

		                    System.out.print("Yes or No: ");
		                    s.next();
		                    break;

		                case 2:
		                    System.out.println("Name: " + e.name);
		                    System.out.println("Age: " + e.age);
		                    System.out.println("Designation: " + e.des);
		                    break;

		                case 3:
		                    System.out.println("Designation: " + e.des);
		                    break;

		                case 4:
		                    System.out.println("Exit");
		                    break;
		            }
		        } while(ch != 4);
		    
		
	}

}
