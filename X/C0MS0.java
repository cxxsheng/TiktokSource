package X;

import java.util.List;

/* renamed from: X.0MS0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MS0 {
    public static String LIZIZ(String str) {
        char c;
        int length = str.length();
        char[] charArray = str.toCharArray();
        int i = 0;
        while (i < length && ((c = charArray[i]) <= ' ' || c == 160 || c == 12288)) {
            i++;
        }
        while (i < length) {
            char c2 = charArray[length - 1];
            if (c2 > ' ' && c2 != 160 && c2 != 12288) {
                break;
            }
            length--;
        }
        if (i > 0 || length < str.length()) {
            return str.substring(i, length);
        }
        return str;
    }

    public static String LIZ(String str, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append((String) list.get(i));
            if (i != list.size() - 1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }
}
