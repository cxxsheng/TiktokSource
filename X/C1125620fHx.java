package X;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.view.View;

/* renamed from: X.0fHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125620fHx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, boolean z) {
        float f;
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        colorMatrix.setSaturation(f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        if (view != null) {
            view.setLayerType(2, paint);
        }
    }
}
