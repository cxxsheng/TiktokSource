package X;

/* renamed from: X.0kMM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320550kMM {
    public static String LIZ(String str) {
        if (str == null) {
            return "";
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            char c = charArray[i];
            if (c == 12288) {
                charArray[i] = ' ';
            } else if (c > 65280 && c < 65375) {
                charArray[i] = (char) (c - 65248);
            }
        }
        return new String(charArray);
    }
}
