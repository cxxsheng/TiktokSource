package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;

/* renamed from: X.1GUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337371GUq {
    public double LIZ = -1.0d;
    public double LIZIZ = -1.0d;
    public double LIZJ = -1.0d;
    public double LIZLLL = -1.0d;
    public double LJ = -1.0d;
    public double LJFF = -1.0d;
    public double LJI = -1.0d;
    public double LJII = -1.0d;
    public double LJIIIIZZ = -1.0d;
    public double LJIIIZ = -1.0d;

    public static double LIZ(Bitmap bitmap, int i, int i2, int i3) {
        double d = 0.0d;
        long j = 0;
        while (i < i3) {
            for (int i4 = 0; i4 < i2; i4++) {
                int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, i4, i);
                j++;
                d += (int) ((((iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel >> 16) & 255) * 0.299d) + (((iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel >> 8) & 255) * 0.587d) + ((iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel & 255) * 0.114d));
            }
            i++;
        }
        return d / j;
    }
}
