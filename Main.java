package Employee;
import java.util.*;

public class Main {
	public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Employee[] e = new Employee[50];
        int count=0;
        int ch;
        do{
        	System.out.println("NAME: MUTHU SARAVANAN M\nREG.NO.: 711525BAD107");
        System.out.println("\n---EMPLOYEE PAYROLL SYSTEM---");
        System.out.println("1. Add");
        System.out.println("2. Remove");
        System.out.println("3. Display");
        System.out.println("4. Search by ID");
        System.out.println("5. Update Salary by Department");
        System.out.println("6. Sort by Salary");
        System.out.println("7. Total Payroll");
        System.out.println("8. Exit");
        System.out.print("Enter choice: ");
        ch= s.nextInt();
            if(ch==1){
            	System.out.print("Enter number of employees: ");
            	int n=s.nextInt();
            	for(int i=0;i<n;i++){
            		s.nextLine();
            		System.out.print("Enter Name: ");
            		String name = s.nextLine();
            		System.out.print("Enter ID: ");
            		int id=s.nextInt();
            		s.nextLine();
            		System.out.print("Enter Dept: ");
            		String dept = s.nextLine();
            		System.out.print("Enter Salary: ");
            		double salary = s.nextDouble();
            		e[count++] = new Employee(name,id,dept,salary);
                }
                System.out.println("Added Successfully........");
            }
            else if(ch==2){
            	System.out.print("Enter ID to Remove: ");
            	int rid=s.nextInt();
            	int index=-1;
            	for(int i=0;i<count;i++){
            		if(e[i].id==rid){
            			index = i;
            			break;
            			}
                }
            	if(index!=-1){
            		for(int i=index;i<count-1;i++){
            			e[i]=e[i+1];
            		}
            		count--;
            		System.out.println("Employee Removed..........");
                } 
            	else{
                    System.out.println("Employee Not Found..........");
                }
            }
            else if(ch==3){
            		for(int i=0; i<count; i++) {
                    System.out.println("Employee: " + (i+1));
                    System.out.println("Name: " + e[i].name);
                    System.out.println("ID: " + e[i].id);
                    System.out.println("Dept: " + e[i].dept);
                    System.out.println("Salary: " + e[i].salary);
                    System.out.println();
                }
            }
            else if(ch == 4){
                System.out.print("Enter ID to Search: ");
                int sid=s.nextInt();
                boolean found=false;
                for(int i=0;i<count;i++) {
                		if(e[i].id==sid){
                			System.out.println("Employee Found:");
                			System.out.println("Name: " + e[i].name);
                			System.out.println("Dept: " + e[i].dept);
                			System.out.println("Salary: " + e[i].salary);
                        found=true;
                        break;
                    }
                }
                if(found!=false) {
                    System.out.println("Employee Not Found.......");
                }
            }
            else if(ch==5){
                System.out.print("Enter Department: ");
                String d = s.next();
                System.out.print("Enter Hike %: ");
                double per=s.nextDouble();
                for(int i=0;i<count;i++){
                    if(e[i].dept.equalsIgnoreCase(d)) {
                        e[i].salary=e[i].salary+(e[i].salary*per/100);
                    }
                }
                System.out.println("Salary Updated..........");
            }
            else if(ch==6){
            		for(int i=0;i<count;i++){
                    for(int j=i+1;j<count;j++) {
                        if(e[i].salary>e[j].salary) {
                            Employee temp = e[i];
                            e[i]=e[j];
                            e[j]=temp;
                        }
                    }
                }
                System.out.println("Sorted by Salary...........");
            }
            else if(ch==7){
                double total=0;
                for(int i=0;i<count;i++){
                    total+=e[i].salary;
                }
                System.out.println("Total Monthly Payroll: "+total);
            }
            else{
            	System.out.println("Invalid Input.........");
            }
        }while(ch!=8);
    }
}