package X;

/* renamed from: X.0EzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386930EzY {
    public static final long LIZ;
    public static final long LIZIZ = C386580Eyz.LIZIZ(Float.NaN, Float.NaN);
    public static final /* synthetic */ int LIZJ = 0;

    static {
        float f = 0;
        LIZ = C386580Eyz.LIZIZ(f, f);
    }

    public static final float LIZ(long j) {
        if (j != LIZIZ) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        "DpSize is unspecified".toString();
        throw new IllegalStateException("DpSize is unspecified");
    }

    public static final float LIZIZ(long j) {
        if (j != LIZIZ) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        "DpSize is unspecified".toString();
        throw new IllegalStateException("DpSize is unspecified");
    }
}
