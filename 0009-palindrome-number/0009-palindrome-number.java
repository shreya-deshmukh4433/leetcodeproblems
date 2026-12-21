class Solution {
    public boolean isPalindrome(int x) {

        int original=x;
        int rev=0;
        int digit;
        while(x>0)
        {
            digit=x%10;
            rev=rev*10+digit;
            x=x/10;
        }
        if(rev==original)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void main(String[] args)
    {
        Solution s1=new Solution();
        System.out.println(s1.isPalindrome(121)); 
    }
}