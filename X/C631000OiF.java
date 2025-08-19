package X;

/* renamed from: X.0OiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631000OiF {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i, int i2) {
        if (i != 0 && i2 != 0) {
            int i3 = i % i2;
            if (i3 == 0) {
                return i2;
            }
            return LIZ(i2, i3);
        }
        return 1;
    }
}
