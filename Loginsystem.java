import java.util.Scanner;
class SimpleLoginsystem{
    public static void main(String[]args){
        String correctUsername="admin";
        String correctPassword="1234";
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter username:");
        String username=sc.nextLine();
        System.out.println("Enter password:");
        String password=sc.nextLine();
        if(username.equals(correctUsername)&&password.equals(correctPassword)){
            System.out.println("Login Successful");
        }else{
            System.out.println("Invalid Username or Password");
        }
        sc.close();
    }
}
