package X;

/* renamed from: X.059w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13497059w {
    public static final float LIZIZ(int i) {
        return (i == 0 || i != 270) ? 0.0f : 90.0f;
    }

    public static final Integer LIZ(int i, int i2, int i3, int i4, boolean z) {
        if (i2 == 1) {
            return 1;
        }
        int i5 = 2;
        if (i != 0) {
            if (i == 270) {
                if (i3 == 0) {
                    return null;
                }
                return 2;
            }
            throw new IllegalArgumentException("Cur orientation don't support");
        }
        if (i4 != 2 && (!z || i2 != 2)) {
            i5 = 0;
        }
        return Integer.valueOf(i5);
    }
}
