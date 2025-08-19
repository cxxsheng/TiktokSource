package X;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LBL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LBL {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Bitmap bitmap) {
        char c;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.getWidth() >= 8 && bitmap.getHeight() >= 8) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, 8, 8, false);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            StringBuilder sb = new StringBuilder(64);
            int iRed = 0;
            for (int i = 0; i < 8; i++) {
                for (int i2 = 0; i2 < 8; i2++) {
                    try {
                        int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, i2, i);
                        iRed += (((Color.red(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) * 299) + (Color.green(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) * 587)) + (Color.blue(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) * 114)) / 1000;
                    } catch (Throwable th) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                        throw th;
                    }
                }
            }
            int i3 = iRed / 64;
            for (int i4 = 0; i4 < 8; i4++) {
                for (int i5 = 0; i5 < 8; i5++) {
                    int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, i5, i4);
                    if ((((Color.red(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel2) * 299) + (Color.green(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel2) * 587)) + (Color.blue(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel2) * 114)) / 1000 >= i3) {
                        c = '1';
                    } else {
                        c = '0';
                    }
                    sb.append(c);
                }
            }
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
            return sb.toString();
        }
        return null;
    }

    public static boolean LIZIZ(int i, String hash1, String hash2) {
        Intrinsics.checkNotNullParameter(hash1, "hash1");
        Intrinsics.checkNotNullParameter(hash2, "hash2");
        if (hash1.length() != hash2.length()) {
            return true;
        }
        int length = hash1.length();
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (hash1.charAt(i3) != hash2.charAt(i3) && (i2 = i2 + 1) > i) {
                return true;
            }
        }
        return false;
    }
}
