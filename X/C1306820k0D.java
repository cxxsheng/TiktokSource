package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0k0D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306820k0D {
    public static final C1306820k0D LIZ = new C1306820k0D();

    public final String LIZJ(int i) {
        int i2;
        if (i <= 0) {
            i2 = 0;
        } else {
            i2 = i / 1000;
        }
        return LIZ(this, i2);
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

    public static String LIZ(C1306820k0D c1306820k0D, int i) {
        c1306820k0D.getClass();
        if (i < 3600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZIZ(i / 60));
            sb.append(':');
            sb.append(LIZIZ(i % 60));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZIZ(i / 3600));
        sb2.append(':');
        sb2.append(LIZ(c1306820k0D, i % 3600));
        return StringBuilderCache.release(sb2);
    }
}
