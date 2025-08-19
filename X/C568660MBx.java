package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0MBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568660MBx {
    public static int LJ(int i) {
        if (i <= 0) {
            return 0;
        }
        return i / 1000;
    }

    public static String LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL(i / 60));
        sb.append(':');
        sb.append(LIZLLL(i % 60));
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(int i) {
        if (i >= 3600) {
            return LIZJ(i);
        }
        return LIZ(Math.max(i, 1));
    }

    public static String LIZLLL(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static String LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL(i / 3600));
        sb.append(':');
        sb.append(LIZLLL((i / 60) % 60));
        sb.append(':');
        sb.append(LIZLLL(i % 60));
        return StringBuilderCache.release(sb);
    }
}
