package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wlk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797570wlk {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";

    public static String LIZ(int i, String str) {
        if (str.length() <= 1) {
            return "*";
        }
        String string = "";
        int i2 = 0;
        if (i == 1) {
            String strSubstring = str.substring(0, 1);
            String strSubstring2 = str.substring(str.length() - 1);
            int length = str.length() - 2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstring);
            if (length > 0) {
                StringBuffer stringBuffer = new StringBuffer();
                do {
                    stringBuffer.append("*");
                    i2++;
                } while (i2 < length);
                string = stringBuffer.toString();
            }
            sb.append(string);
            sb.append(strSubstring2);
            return StringBuilderCache.release(sb);
        }
        if (i != 0) {
            return "*";
        }
        String strSubstring3 = str.substring(0, 1);
        int length2 = str.length() - 1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strSubstring3);
        if (length2 > 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            do {
                stringBuffer2.append("*");
                i2++;
            } while (i2 < length2);
            string = stringBuffer2.toString();
        }
        sb2.append(string);
        return StringBuilderCache.release(sb2);
    }
}
