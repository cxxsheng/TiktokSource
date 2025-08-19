package X;

/* renamed from: X.0Abd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270180Abd {
    public static boolean LIZ(int i, int i2) {
        return (i & i2) == i2;
    }

    public static int LIZIZ(int i, int i2) {
        if (LIZ(i, i2)) {
            return i ^ i2;
        }
        return i;
    }
}
