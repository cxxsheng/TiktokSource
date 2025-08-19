package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* renamed from: X.0L2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540660L2f {
    public static void LJI(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public static int[] LIZLLL(String str) {
        if (!FileUtils.LIZJ(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        FileAdapterUtils.LIZLLL(str, options);
        return new int[]{options.outWidth, options.outHeight};
    }

    public static void LJFF(OutputStream outputStream) {
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.ut.bit5", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static Bitmap LIZ(String str, int[] iArr) {
        return LIZIZ(str, iArr, Bitmap.Config.RGB_565);
    }

    public static Bitmap LJ(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap != null && !bitmap.isRecycled()) {
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                Paint paint = new Paint(2);
                Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                new Canvas(bitmapCopy).drawBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), paint);
                return bitmapCopy;
            }
            return bitmap;
        }
        return bitmap2;
    }

    public static Bitmap LIZIZ(String str, int[] iArr, Bitmap.Config config) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i2 = 1;
        options.inJustDecodeBounds = true;
        options.inPreferredConfig = config;
        FileAdapterUtils.LIZLLL(str, options);
        options.inJustDecodeBounds = false;
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (i3 >= i4 && i3 > i5) {
            i = i3 / i5;
        } else if (i3 < i4 && i4 > i6) {
            i = i4 / i6;
        } else {
            i = 1;
            i2 = i;
            options.inSampleSize = i2;
            return FileAdapterUtils.LIZLLL(str, options);
        }
        if (i > 0) {
            i2 = i;
        }
        options.inSampleSize = i2;
        return FileAdapterUtils.LIZLLL(str, options);
    }

    public static boolean LJII(int i, Bitmap.CompressFormat compressFormat, Bitmap bitmap, File file) {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                if (bitmap.isRecycled()) {
                    return false;
                }
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    bitmap.compress(compressFormat, i, bufferedOutputStream2);
                    bufferedOutputStream2.flush();
                    LJFF(bufferedOutputStream2);
                    return true;
                } catch (Exception e) {
                    e = e;
                    bufferedOutputStream = bufferedOutputStream2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.bit5", "saimbit", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    LJFF(bufferedOutputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream = bufferedOutputStream2;
                    LJFF(bufferedOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static Bitmap LIZJ(Bitmap bitmap, float f, float f2, float f3, float f4) {
        int width = (int) (bitmap.getWidth() * f);
        int height = (int) (bitmap.getHeight() * f2);
        int width2 = (int) (bitmap.getWidth() * f3);
        int height2 = (int) (bitmap.getHeight() * f4);
        int i = width2 - width;
        int i2 = height2 - height;
        if (width >= 0 && width <= bitmap.getWidth() && height >= 0 && height <= bitmap.getHeight() && width2 >= 0 && width2 <= bitmap.getWidth() && height2 >= 0 && height2 <= bitmap.getHeight() && i > 0 && i2 > 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, width, height, i, i2);
        }
        return bitmap;
    }
}
