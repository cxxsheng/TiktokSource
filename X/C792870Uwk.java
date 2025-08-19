package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Uwk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792870Uwk {
    public static final C792870Uwk LIZ = new C792870Uwk();

    public static int LIZJ(int i) {
        if (i <= 0) {
            return 0;
        }
        return i / 1000;
    }

    public static String LIZIZ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public final CharSequence LIZLLL(float f, int i) {
        boolean z;
        int i2 = (int) ((f * i) / 100);
        if (i >= 3600) {
            z = true;
        } else {
            z = false;
        }
        return LIZ(i2, z);
    }

    public final String LIZ(int i, boolean z) {
        if (i < 3600) {
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("00:");
                sb.append(LIZIZ(i / 60));
                sb.append(':');
                sb.append(LIZIZ(i % 60));
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZIZ(i / 60));
            sb2.append(':');
            sb2.append(LIZIZ(i % 60));
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LIZIZ(i / 3600));
        sb3.append(':');
        sb3.append(LIZ(i % 3600, false));
        return StringBuilderCache.release(sb3);
    }
}
