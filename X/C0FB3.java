package X;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.compose.ui.graphics.colorspace.Rgb;

/* renamed from: X.0FB3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FB3 {
    public static C382540EsT LIZ(int i, int i2, int i3, int i4) {
        Rgb rgb;
        Bitmap bitmapCreateBitmap;
        boolean z = false;
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        if ((i4 & 8) != 0) {
            z = true;
        }
        if ((i4 & 16) != 0) {
            rgb = C1I2V.LIZJ;
        } else {
            rgb = null;
        }
        Bitmap.Config configLIZIZ = C0FB2.LIZIZ(i3);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = C0FB4.LIZIZ(i, i2, i3, z, rgb);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i, i2, configLIZIZ);
            bitmapCreateBitmap.setHasAlpha(z);
        }
        return new C382540EsT(bitmapCreateBitmap);
    }
}
