package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0SZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727580SZd {
    public static Bitmap LIZ(int i, int i2, View view) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getMeasuredWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.setDensity(view.getContext().getResources().getDisplayMetrics().densityDpi);
            if (view.getDrawingCacheBackgroundColor() != 0) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.eraseColor(view.getDrawingCacheBackgroundColor());
            }
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
            canvas.translate(-view.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view));
            view.draw(canvas);
            int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getWidth();
            int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getHeight();
            if (width != i || height != i2) {
                Matrix matrix = new Matrix();
                matrix.postScale(i / width, i2 / height);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, 0, 0, width, height, matrix, true);
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
            }
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2) {
                C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sto2.sto4", "gtebit3", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            C1G59.LJIIIZ(C1776250wDM.LIZIZ, e);
            return null;
        }
    }
}
