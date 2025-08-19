package X;

/* renamed from: X.0F4R, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F4R {
    public static final long LIZ(float f, float f2) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = C0F4Q.LIZIZ;
        return jFloatToRawIntBits;
    }
}
