package X;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0FB4, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FB4 {
    @JvmStatic
    public static final C0FBE LIZ(Bitmap bitmap) {
        C0FBE c0fbeLIZIZ;
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace == null || (c0fbeLIZIZ = C1I2U.LIZIZ(colorSpace)) == null) {
            float[] fArr = C1I2V.LIZ;
            return C1I2V.LIZJ;
        }
        return c0fbeLIZIZ;
    }

    @JvmStatic
    public static final Bitmap LIZIZ(int i, int i2, int i3, boolean z, C0FBE c0fbe) {
        return Bitmap.createBitmap((DisplayMetrics) null, i, i2, C0FB2.LIZIZ(i3), z, C1I2U.LIZ(c0fbe));
    }
}
