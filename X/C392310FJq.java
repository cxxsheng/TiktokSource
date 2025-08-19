package X;

/* renamed from: X.0FJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392310FJq {
    public static final long LIZ(float f, boolean z) {
        long j;
        long jFloatToIntBits = Float.floatToIntBits(f);
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        return (j & 4294967295L) | (jFloatToIntBits << 32);
    }
}
