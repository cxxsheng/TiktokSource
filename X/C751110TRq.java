package X;

/* renamed from: X.0TRq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751110TRq {
    public static final float LIZ(int i) {
        return (i / 100) * 2.0f;
    }

    public static final float LIZIZ(float f, boolean z) {
        if (!z) {
            return (f + 1) / 2;
        }
        float f2 = 1;
        return f2 - ((f + f2) / 2);
    }

    public static final float LIZJ(float f, boolean z) {
        float f2;
        float f3;
        if (z) {
            f3 = 1;
            f2 = (f3 - f) * 2;
        } else {
            f2 = f * 2;
            f3 = 1;
        }
        return f2 - f3;
    }
}
