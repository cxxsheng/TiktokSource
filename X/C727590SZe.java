package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.io.FilesKt__UtilsKt;

/* renamed from: X.0SZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727590SZe {
    public static void LIZJ(Bitmap bitmap, String str) {
        C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, bitmap, new File(str));
    }

    public static String LIZ(int i, String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            str = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(System.currentTimeMillis());
        sb2.append(str2);
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("text_sticker_");
        sb3.append(i);
        sb3.append(".png");
        String strRelease2 = StringBuilderCache.release(sb3);
        File file = new File(strRelease2);
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    FilesKt__UtilsKt.deleteRecursively(file);
                } else {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    C1G59.LIZJ(C1776250wDM.LIZIZ, "delete result: " + zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.uti.dum1", "ctestifi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        FileUtils.LJII(strRelease2, true);
        return strRelease2;
    }

    public static Bitmap LIZIZ(TextStickerViewV2 textStickerViewV2, int i, int i2, int i3, int i4) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.setDensity(CukaieManifest.LIZ().getResources().getDisplayMetrics().densityDpi);
            if (textStickerViewV2.getDrawingCacheBackgroundColor() != 0) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.eraseColor(textStickerViewV2.getDrawingCacheBackgroundColor());
            }
            textStickerViewV2.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2));
            int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getWidth();
            int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getHeight();
            if (width != i || height != i2) {
                if (i3 > 0 && i4 > 0 && (width > i3 || height > i4)) {
                    Matrix matrix = new Matrix();
                    matrix.setTranslate((width - i3) * 0.5f, (height - i4) * 0.5f);
                    matrix.postScale(i / i3, i2 / i4);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, 0, 0, i3, i4, matrix, true);
                } else {
                    Matrix matrix2 = new Matrix();
                    matrix2.postScale(i / width, i2 / height);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, 0, 0, width, height, matrix2, true);
                }
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
            }
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2) {
                C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima.uti.dum1", "gtebit3", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            C1G59.LJIIIZ(C418520GMl.LIZIZ, e);
            return null;
        }
    }
}
