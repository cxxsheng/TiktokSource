package X;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;

/* renamed from: X.0FDD, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FDD {
    public static final C0FDD LIZ = new C0FDD();

    public final float[] LIZ(ColorMatrixColorFilter colorMatrixColorFilter) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrixColorFilter.getColorMatrix(colorMatrix);
        return colorMatrix.getArray();
    }
}
