public class palindrome{
public static void main(string[] args){
    if(args.length==0){
        system.out.println("please provide a word to check!");
        return;
    }
    string word=args[0];//take word from argument
    if (ispalindrome(word)){
        system.out.println(word+"is a palindrome!");
    }else{
     system.out.println(word+"is NOT a palindrome!");
    }
}
public static boolean os palindrome(string str){
    string reversed=new stringBuilder(str).reverse().tostring();
    return str.equalsIgnoreCase(reversed);
 }
}