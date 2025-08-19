package X;

/* renamed from: X.0Xzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871210Xzo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, int i3, int i4, float f, float f2, int[] iArr) {
        if (i > i2) {
            int i5 = (int) (i3 - (f * 2));
            iArr[0] = i5;
            iArr[1] = (int) (i5 * f2);
        } else {
            int i6 = (int) (i3 * 0.72f);
            iArr[0] = i6;
            iArr[1] = (int) (i6 * f2);
        }
        float f3 = i4 * 0.72f;
        if (iArr[1] > f3) {
            int i7 = (int) f3;
            iArr[1] = i7;
            iArr[0] = (int) (i7 / f2);
        }
    }
}
