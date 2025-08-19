package X;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15jK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20642715jK {
    public static final Bitmap LIZ(Bitmap bitmap, C20642615jJ c20642615jJ, float f) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        if (c20642615jJ == null || c20642615jJ.LIZ == null) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr, 0, width, 0, 0, width, height);
        for (int i3 = 0; i3 < height; i3++) {
            for (int i4 = 0; i4 < width; i4++) {
                int i5 = (i3 * width) + i4;
                int i6 = iArr[i5];
                int iRed = Color.red(i6) / c20642615jJ.LJFF;
                int iGreen = Color.green(i6) / c20642615jJ.LJFF;
                int iBlue = Color.blue(i6) / c20642615jJ.LJFF;
                int i7 = c20642615jJ.LJ;
                int i8 = c20642615jJ.LIZLLL;
                if (i7 == 1) {
                    i = iBlue;
                } else {
                    i = iBlue % i7;
                }
                int i9 = (i * i8) + iRed;
                if (i7 == 1) {
                    i2 = 0;
                } else {
                    i2 = iBlue / i7;
                }
                int i10 = (((i2 * i8) + iGreen) * c20642615jJ.LIZIZ) + i9;
                int[] iArr2 = c20642615jJ.LIZ;
                int i11 = ViewCompat.MEASURED_STATE_MASK;
                if (iArr2 != null) {
                    int i12 = iArr2[i10];
                    i11 = (i12 & 255) | (((i12 >> 16) & 255) << 16) | ViewCompat.MEASURED_STATE_MASK | (((i12 >> 8) & 255) << 8);
                }
                iArr[i5] = Color.argb((int) (Color.alpha(i11) * f), Color.red(i11), Color.green(i11), Color.blue(i11));
            }
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, bitmap.getConfig());
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
