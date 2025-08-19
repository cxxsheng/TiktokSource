package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wGI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778070wGI {
    public static final C1778090wGK LIZ = new C1778090wGK();

    public static C1778080wGJ LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1778080wGJ c1778080wGJ = new C1778080wGJ();
        Context context = view.getContext();
        if (context != null && context.getResources() != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0) {
                if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    c1778080wGJ.LJ = 2;
                    c1778080wGJ.LJFF = "current thread is not main thread.";
                    c1778080wGJ.LIZ = 3;
                    return c1778080wGJ;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    C1778050wGG c1778050wGGLIZ = C1778040wGF.LIZ(view);
                    c1778080wGJ.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                    LIZ(c1778050wGGLIZ.LIZ, c1778080wGJ);
                    c1778080wGJ.LIZIZ = (System.currentTimeMillis() - jCurrentTimeMillis) - c1778080wGJ.LIZJ;
                    c1778080wGJ.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis;
                    return c1778080wGJ;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.bla.web73", "pixdet1", "java/lang/Throwable", ProfileManager.VERSION);
                    c1778080wGJ.LJ = 4;
                    c1778080wGJ.LJFF = th.getMessage();
                    c1778080wGJ.LIZ = 3;
                    c1778080wGJ.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis;
                    return c1778080wGJ;
                }
            }
            c1778080wGJ.LJ = 4;
            c1778080wGJ.LJFF = "width and height must be > 0";
            c1778080wGJ.LIZ = 3;
            return c1778080wGJ;
        }
        c1778080wGJ.LJ = 4;
        c1778080wGJ.LJFF = "context or context.getResources is null";
        c1778080wGJ.LIZ = 3;
        return c1778080wGJ;
    }

    public static void LIZ(Bitmap bitmap, C1778080wGJ c1778080wGJ) {
        if (bitmap != null) {
            bitmap.getConfig();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, 0, 0);
                C1778090wGK c1778090wGK = LIZ;
                c1778090wGK.LIZ = iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel;
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                int i = 1;
                if (width2 > 0 && height2 > 0) {
                    int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel2 = c1778090wGK.LIZ;
                    if (iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel2 == 0) {
                        iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, 0, 0);
                    }
                    int[] iArr = new int[width2];
                    Arrays.fill(iArr, iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel2);
                    int[] iArr2 = new int[width2];
                    int i2 = 0;
                    do {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixels(bitmap, iArr2, 0, width2, 0, i2, width2, 1);
                        if (Arrays.equals(iArr, iArr2)) {
                            i2++;
                        } else {
                            i = 2;
                            break;
                        }
                    } while (i2 < height2);
                } else {
                    i = 2;
                    break;
                }
                c1778080wGJ.LIZ = i;
                return;
            }
            return;
        }
        c1778080wGJ.LJ = 3;
        c1778080wGJ.LJFF = "bitmap is null.";
        c1778080wGJ.LIZ = 3;
    }
}
