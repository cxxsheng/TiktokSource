package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wES, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776930wES implements InterfaceC2358401HDn {
    public static int LIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        Object[] objArr = {"Orientation", 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-1288295523);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 1);
    }

    public final boolean LIZIZ(String str) {
        if (C646030PFm.LIZ(InterfaceC1776940wET.class) == null) {
            return false;
        }
        return ((InterfaceC1776940wET) C646030PFm.LIZ(InterfaceC1776940wET.class)).isDownloaded(Uri.parse(str));
    }

    public static int LIZLLL(String str) {
        int i;
        int iLIZ;
        try {
            iLIZ = LIZ(new ExifInterface(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.loa.fre11", "reaimdeg1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (iLIZ != 3) {
            if (iLIZ != 6) {
                if (iLIZ == 8) {
                    i = 270;
                } else {
                    i = 0;
                }
            } else {
                i = 90;
            }
        } else {
            i = 180;
        }
        C1EWE.LIZIZ(3, "FrescoImageLoader", "image degree: " + i);
        return i;
    }

    public static Bitmap LJ(Bitmap bitmap) {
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

    public final Drawable LIZJ(String str) {
        String imageFilePath;
        if (C646030PFm.LIZ(InterfaceC1776940wET.class) != null) {
            imageFilePath = ((InterfaceC1776940wET) C646030PFm.LIZ(InterfaceC1776940wET.class)).getImageFilePath(str);
        } else {
            imageFilePath = "";
        }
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
                                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageFilePath, options);
                                final int iLIZLLL = LIZLLL(imageFilePath);
                                return new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, iLIZLLL) { // from class: X.0WnD
                                    public final int LIZ;

                                    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
                                    public final void draw(Canvas canvas) {
                                        canvas.rotate(this.LIZ);
                                        super.draw(canvas);
                                        canvas.restore();
                                    }

                                    {
                                        this.LIZ = iLIZLLL;
                                    }
                                };
                            }
                        }
                    }
                }
                return BitmapDrawable.createFromPath(imageFilePath);
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.loa.fre11", "loimsy", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
