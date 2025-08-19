package X;

import android.text.TextUtils;

/* renamed from: X.0Uj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784380Uj3 {
    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        long jLongValue = Long.valueOf(str).longValue();
        StringBuilder sb = new StringBuilder();
        do {
            long j = jLongValue % 23;
            jLongValue /= 23;
            if (j > 9) {
                sb.insert(0, (char) ((j + 97) - 10));
            } else {
                sb.insert(0, j);
            }
        } while (jLongValue != 0);
        return sb.toString();
    }
}
