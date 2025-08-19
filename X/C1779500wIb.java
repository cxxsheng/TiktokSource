package X;

import java.lang.reflect.Array;

/* renamed from: X.0wIb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779500wIb {
    public static final float[][] LIZ = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2787, 8);

    static {
        int i;
        int i2 = 0;
        do {
            int i3 = C841403Aj.LIZIZ[i2];
            int i4 = i3 & 1;
            int i5 = 0;
            do {
                float f = 0.0f;
                while (true) {
                    i = i3 & 1;
                    if (i != i4) {
                        break;
                    }
                    f += 1.0f;
                    i3 >>= 1;
                }
                LIZ[i2][(8 - i5) - 1] = f / 17.0f;
                i5++;
                i4 = i;
            } while (i5 < 8);
            i2++;
        } while (i2 < 2787);
    }
}
