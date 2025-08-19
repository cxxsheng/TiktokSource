package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0wPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784050wPw {
    public static String LIZ = "Bench-";
    public static byte LIZIZ = 3;

    public static void LIZ(String str) {
        if ((LIZIZ & 8) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    public static void LIZIZ(String str) {
        if ((LIZIZ & 1) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    public static void LIZJ(String str) {
        if ((LIZIZ & 4) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    public static void LJ(String str) {
        if ((LIZIZ & 2) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ);
            sb.append(str);
            StringBuilderCache.release(sb);
        }
    }

    public static void LIZLLL(String str, byte b) {
        if (str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            LIZ = StringBuilderCache.release(sb);
        }
        LIZIZ = b;
    }
}
