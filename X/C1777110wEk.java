package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.FrescoHelper;

/* renamed from: X.0wEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777110wEk implements C1HEG {
    public static Bitmap LIZIZ(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = width;
        if (f <= 2000.0f) {
            return bitmap;
        }
        float f2 = height;
        if (f2 <= 2000.0f) {
            return bitmap;
        }
        float fMax = Math.max(f / 2000.0f, f2 / 2000.0f);
        Matrix matrix = new Matrix();
        float f3 = 1.0f / fMax;
        matrix.setScale(f3, f3);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public final Drawable LIZ(String str) {
        String imageFilePath = FrescoHelper.getImageFilePath(str);
        if (!StringUtils.isEmpty(imageFilePath)) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageFilePath, options);
                float f = options.outWidth;
                if (f > 2000.0f) {
                    float f2 = options.outHeight;
                    if (f2 > 2000.0f) {
                        float fMin = Math.min(f / 2000.0f, f2 / 2000.0f);
                        float f3 = 1.0f;
                        while (true) {
                            float f4 = 2.0f * f3;
                            if (f4 <= fMin) {
                                f3 = f4;
                            } else {
                                options.inSampleSize = (int) f3;
                                options.inJustDecodeBounds = false;
                                return new BitmapDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageFilePath, options));
                            }
                        }
                    }
                }
                return BitmapDrawable.createFromPath(imageFilePath);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.loa.fre11", "loimsy", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } catch (OutOfMemoryError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.gal.loa.fre11", "loimsy", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
        return null;
    }
}
