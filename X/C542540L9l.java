package X;

/* renamed from: X.0L9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542540L9l {
    public static boolean LIZ(int i, int i2) {
        if (Math.abs(((i * 1.0f) / i2) - 0.5625f) <= 0.002d) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(int i, int i2) {
        if (i2 * 9 < i * 16 && Math.abs((i2 / i) - 1.7777777910232544d) >= 0.1d) {
            return false;
        }
        return true;
    }
}
