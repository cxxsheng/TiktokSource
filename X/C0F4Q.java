package X;

/* renamed from: X.0F4Q, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F4Q {
    public static final long LIZ = C0F4R.LIZ(Float.NaN, Float.NaN);
    public static final /* synthetic */ int LIZIZ = 0;

    public static final float LIZ(long j) {
        if (j != LIZ) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        "ScaleFactor is unspecified".toString();
        throw new IllegalStateException("ScaleFactor is unspecified");
    }

    public static final float LIZIZ(long j) {
        if (j != LIZ) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        "ScaleFactor is unspecified".toString();
        throw new IllegalStateException("ScaleFactor is unspecified");
    }
}
