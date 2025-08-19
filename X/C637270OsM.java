package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;

/* renamed from: X.0OsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637270OsM {
    public static String LIZ(int i) {
        if (i <= 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        String strSubstring = String.format(Locale.CHINA, "%.2f", Float.valueOf(i / 100.0f));
        if (strSubstring.endsWith("0")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        sb.append(strSubstring);
        sb.append("X");
        return StringBuilderCache.release(sb);
    }
}
