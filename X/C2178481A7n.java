package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.1A7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178481A7n {
    public static int LIZ(String str, int i) throws NumberFormatException {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return UserPublishActiveness.INVALID_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static int LIZJ(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static int LIZIZ(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }
}
