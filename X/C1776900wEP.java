package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wEP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776900wEP {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Bitmap bitmap) {
        Bitmap newBitmap = bitmap.copy(bitmap.getConfig(), bitmap.isMutable());
        Intrinsics.checkExpressionValueIsNotNull(newBitmap, "newBitmap");
        int height = newBitmap.getHeight();
        int i = 0;
        for (int i2 = 0; i2 < height; i2++) {
            int width = newBitmap.getWidth();
            for (int i3 = 0; i3 < width; i3++) {
                int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(newBitmap, i3, i2);
                int i4 = (iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel >> 16) & 255;
                int i5 = (iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel >> 8) & 255;
                int i6 = iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel & 255;
                if ((i4 >= 5 || i5 >= 5 || i6 >= 5) && (i = i + 1) > 10) {
                    return false;
                }
            }
        }
        return true;
    }
}
