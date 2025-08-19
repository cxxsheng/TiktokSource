package X;

/* renamed from: X.0EUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369530EUa {
    public static final boolean LIZIZ(float[] fArr) {
        float f;
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            do {
                if (i == i2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                if (fArr[(i * 4) + i2] != f) {
                    return false;
                }
                i2++;
            } while (i2 < 4);
        }
        return true;
    }

    public static final float LIZ(float[] fArr, int i, float[] fArr2, int i2) {
        int i3 = i * 4;
        return (fArr[i3] * fArr2[0 + i2]) + (fArr[i3 + 1] * fArr2[4 + i2]) + (fArr[i3 + 2] * fArr2[8 + i2]) + (fArr[i3 + 3] * fArr2[12 + i2]);
    }
}
