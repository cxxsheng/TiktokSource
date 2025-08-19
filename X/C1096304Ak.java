package X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.GlobalProxyLancet;

/* renamed from: X.04Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1096304Ak {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZ(Bitmap bitmap, RectF rectF, int i, int i2) {
        float f;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f2 = 1.0f;
        if (fWidth > 0.0f) {
            f = (i * 1.0f) / fWidth;
        } else {
            f = 1.0f;
        }
        if (fHeight > 0.0f) {
            f2 = (i2 * 1.0f) / fHeight;
        }
        if (f > f2) {
            f = f2;
        }
        float fWidth2 = rectF.left + rectF.width();
        float fHeight2 = rectF.top + rectF.height();
        if (fWidth2 > bitmap.getWidth()) {
            rectF.right = bitmap.getWidth();
        }
        if (fHeight2 > bitmap.getHeight()) {
            rectF.bottom = bitmap.getHeight();
        }
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height(), matrix, false);
    }
}
