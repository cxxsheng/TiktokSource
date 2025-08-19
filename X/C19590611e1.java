package X;

/* renamed from: X.11e1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19590611e1 {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(float f, float f2) {
        if (f > 2.0f) {
            if (f > 0.0f && f < 100.0f) {
                double dSqrt = f;
                int i = 0;
                do {
                    dSqrt = Math.sqrt(dSqrt) * 10;
                    i++;
                } while (i < 3);
                return Math.max(f2, (float) dSqrt);
            }
            return (float) (Math.sqrt(f) * 10);
        }
        return f2;
    }
}
