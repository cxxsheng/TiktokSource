package X;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OEA {
    public static Bitmap LIZ(Bitmap bmp, int i, int i2, Bitmap.Config config, float f) {
        boolean z;
        Intrinsics.checkNotNullParameter(bmp, "bmp");
        Intrinsics.checkNotNullParameter(config, "config");
        int width = bmp.getWidth();
        int height = bmp.getHeight();
        int i3 = height * width;
        int[] iArr = new int[i3];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bmp, iArr, 0, width, 0, 0, width, height);
        char c = 1;
        int i4 = (width / i) + 1;
        int i5 = (height / i2) + 1;
        for (int i6 = 0; i6 < height; i6 += i5) {
            int i7 = 0;
            while (i7 < width) {
                int iHSVToColor = iArr[(i6 * width) + i7];
                if (f == 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    try {
                        float[] fArr = new float[3];
                        Color.colorToHSV(iHSVToColor, fArr);
                        float f2 = fArr[2] * f;
                        float[] fArr2 = new float[3];
                        fArr2[0] = fArr[0];
                        fArr2[c] = fArr[c];
                        fArr2[2] = f2;
                        iHSVToColor = Color.HSVToColor(fArr2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.sto2.cha31.ims37", "gmosbit4", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                    }
                }
                for (int i8 = 0; i8 < i5; i8++) {
                    for (int i9 = 0; i9 < i4; i9++) {
                        int i10 = i6 + i8;
                        int i11 = (i10 * width) + i7 + i9;
                        if (i11 < i3 && i11 / width == i10) {
                            iArr[i11] = iHSVToColor;
                        }
                    }
                }
                i7 += i4;
                c = 1;
            }
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, width, height, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
