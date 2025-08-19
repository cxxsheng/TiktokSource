package X;

import kotlin.Deprecated;

/* renamed from: X.0Sjv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733960Sjv {
    public static final float LIZ(float f, int i) {
        return ((f + 1) / 2) * i;
    }

    public static final float LIZIZ(float f, int i) {
        return ((1 - f) / 2) * i;
    }

    public static final float LJFF(float f) {
        return 1 - (f * 2.0f);
    }

    public static final float LJII(float f, int i, int i2) {
        return 1 - (((f - ((i - i2) / 2.0f)) * 2.0f) / i2);
    }

    public static final float LJIIIIZZ(float f) {
        return (f + 1) * 0.5f;
    }

    public static final float LJIIIZ(float f) {
        return (1 - f) * 0.5f;
    }

    @Deprecated(message = "已废弃")
    public static final float LIZJ(float f, int i, boolean z) {
        float f2;
        if (z) {
            f2 = (f + 1) / 2;
        } else {
            f2 = (f + 1) / 2;
            C736350Snm.LIZ.getClass();
            i = C736350Snm.LJ(null);
        }
        return f2 * i;
    }

    @Deprecated(message = "已废弃")
    public static final float LIZLLL(float f, int i, boolean z) {
        if (z) {
            return ((1 - f) / 2) * i;
        }
        float f2 = (1 - f) / 2;
        C736350Snm.LIZ.getClass();
        return f2 * C736350Snm.LIZJ(null);
    }

    public static final float LJ(float f, int i, boolean z) {
        float f2 = f * 2.0f;
        if (!z) {
            C736350Snm.LIZ.getClass();
            i = C736350Snm.LJ(null);
        }
        return (f2 / i) - 1;
    }

    public static final float LJI(float f, int i, boolean z) {
        if (z) {
            return 1 - ((f * 2.0f) / i);
        }
        C736350Snm.LIZ.getClass();
        return 1 - ((f * 2.0f) / C736350Snm.LIZJ(null));
    }
}
