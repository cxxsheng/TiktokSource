package X;

/* renamed from: X.0F8H, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8H {
    public static final long LIZ(float f, float f2) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = C0F8G.LIZIZ;
        return jFloatToRawIntBits;
    }
}
