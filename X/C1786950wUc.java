package X;

import android.graphics.Matrix;

/* renamed from: X.0wUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1786950wUc {
    public static float[] LIZ(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return new float[]{fArr[0], fArr[3], 0.0f, fArr[6], fArr[1], fArr[4], 0.0f, fArr[7], 0.0f, 0.0f, 1.0f, 0.0f, fArr[2], fArr[5], 0.0f, fArr[8]};
    }
}
