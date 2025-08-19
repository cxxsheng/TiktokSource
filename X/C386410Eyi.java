package X;

/* renamed from: X.0Eyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386410Eyi {
    public static final long LIZIZ(long j) {
        return C0EX3.LIZ(C387000Ezf.LIZLLL(j) / 2.0f, C387000Ezf.LIZIZ(j) / 2.0f);
    }

    public static final long LIZ(float f, float f2) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = C387000Ezf.LIZLLL;
        return jFloatToRawIntBits;
    }
}
