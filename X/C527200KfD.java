package X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0KfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527200KfD {
    public static boolean LIZIZ(Bitmap bitmap, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        if (bitmap.isRecycled()) {
            return false;
        }
        FileUtils.LJII(str, true);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                }
                C540660L2f.LJI(bitmap);
                throw th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            try {
                fileOutputStream.close();
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.edi1.uti.sti3", "sabit", "java/io/IOException", ProfileManager.VERSION);
            }
            C540660L2f.LJI(bitmap);
            return true;
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.uti.sti3", "sabit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.edi1.uti.sti3", "sabit", "java/io/IOException", ProfileManager.VERSION);
                }
            }
            C540660L2f.LJI(bitmap);
            return false;
        } catch (Throwable th2) {
            th = th2;
            try {
                fileOutputStream.close();
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.edi1.uti.sti3", "sabit", "java/io/IOException", ProfileManager.VERSION);
            }
            C540660L2f.LJI(bitmap);
            throw th;
        }
    }

    public static Bitmap LIZ(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == i && height == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }
}
