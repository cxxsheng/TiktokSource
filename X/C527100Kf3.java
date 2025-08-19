package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: X.0Kf3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527100Kf3 {
    public static int LIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 0);
        }
        Object[] objArr = {"Orientation", 0};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 0);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-177008074);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 0);
    }

    public static String LIZJ(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        StringBuilder sb = StringBuilderCache.get();
        Context applicationContext = context.getApplicationContext();
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated() && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null)) != null) {
            if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
            }
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
        }
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
        sb.append("/");
        File file = new File(StringBuilderCache.release(sb), UGCMonitor.TYPE_PHOTO);
        if (!file.exists()) {
            file.mkdirs();
        }
        return String.format(Locale.getDefault(), "%s/IMG_%s.png", file.getAbsolutePath(), new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()));
    }

    public static Bitmap LJ(Bitmap bitmap) {
        boolean z;
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            boolean z2 = true;
            if ((bitmap.getWidth() & 1) == 1) {
                width = bitmap.getWidth() - 1;
                z = true;
            } else {
                z = false;
            }
            if ((bitmap.getHeight() & 1) == 1) {
                height = bitmap.getHeight() - 1;
            } else {
                z2 = z;
            }
            if (!z2) {
                return bitmap;
            }
            if (width <= 0 || height <= 0) {
                return null;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height);
            bitmap.recycle();
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (OutOfMemoryError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.ut.BitmapConfig", "makeDimensionEven", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            return null;
        }
    }

    public static Bitmap LIZLLL(String str, int i, int i2) {
        ExifInterface exifInterface;
        int iMax;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 0;
        if (i > 0 && i2 > 0) {
            int iMax2 = 1;
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inJustDecodeBounds = true;
            if (!str.startsWith(MiPushMessage.KEY_CONTENT)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options2);
                int i4 = options2.outHeight;
                int i5 = options2.outWidth;
                if (i2 <= i) {
                    i2 = i;
                    i = i2;
                }
                if (i4 > i5) {
                    i4 = i5;
                    i5 = i4;
                }
                if (i4 <= i && i5 <= i2) {
                    iMax = 0;
                } else {
                    iMax = (int) Math.max(i4 / i, i5 / i2);
                }
                iMax2 = Math.max(1, iMax);
            } else {
                Uri.parse(str);
            }
            options.inSampleSize = iMax2;
        }
        Bitmap bitmapLJ = null;
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                try {
                    exifInterface = new ExifInterface(str);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.ut.BitmapConfig", "lobit", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    exifInterface = null;
                }
                if (exifInterface != null) {
                    int iLIZ = LIZ(exifInterface);
                    if (iLIZ != 3) {
                        if (iLIZ != 6) {
                            if (iLIZ == 8) {
                                i3 = 270;
                            }
                        } else {
                            i3 = 90;
                        }
                    } else {
                        i3 = 180;
                    }
                }
                if (i3 != 0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(i3);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrix, true);
                    if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled()) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                    }
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                }
                bitmapLJ = LJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                return bitmapLJ;
            }
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.xb.ut.BitmapConfig", "lobit", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
        }
        return bitmapLJ;
    }

    public static String LIZIZ(int i, int i2, String str, String str2) {
        try {
            Bitmap bitmapLJ = LJ(LIZLLL(str, i, i2));
            if (bitmapLJ != null) {
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                try {
                    boolean zCompress = bitmapLJ.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    if (!zCompress) {
                        return null;
                    }
                    return str2;
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.xb.ut.BitmapConfig", "com3", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.ie.a.rif.xb.ut.BitmapConfig", "com3", "java/lang/Throwable", ProfileManager.VERSION);
                                th.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        fileOutputStream.close();
                        throw th4;
                    }
                }
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.ie.a.rif.xb.ut.BitmapConfig", "com3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
        }
        return null;
    }
}
