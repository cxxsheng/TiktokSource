package X;

import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;

/* renamed from: X.0Gki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428690Gki {
    public static Bitmap LIZ(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth() * bitmap.getHeight();
        int[] iArr = new int[width];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        float height = bitmap.getHeight() * 0.15f;
        float f = 100.0f;
        float f2 = 100.0f / height;
        int width2 = bitmap.getWidth() * ((int) height);
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i = 0; i < width2; i++) {
            if (i % bitmap.getWidth() == 0) {
                f3 += f2;
                f4 = (255 * f3) / 100;
            }
            int i2 = iArr[i];
            if (i2 != 0) {
                iArr[i] = (16777215 & i2) | (((int) f4) << 24);
            }
        }
        for (int width3 = bitmap.getWidth() * ((int) (bitmap.getHeight() * 0.85f)); width3 < width; width3++) {
            if (width3 % bitmap.getWidth() == 0) {
                f -= f2;
                f4 = (255 * f) / 100;
            }
            int i3 = iArr[width3];
            if (i3 != 0) {
                iArr[width3] = (i3 & ViewCompat.MEASURED_SIZE_MASK) | (((int) f4) << 24);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
    }
}
