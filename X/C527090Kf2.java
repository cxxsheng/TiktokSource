package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.exifinterface.media.ExifInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Kf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527090Kf2 {
    public static final C527090Kf2 LIZ = new C527090Kf2();

    public static byte[] LJFF(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "output.toByteArray()");
                return byteArray;
            }
        }
    }

    public static Bitmap LIZLLL(Bitmap bitmap) {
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
            CatcherTrace.reportThrowable(e, "c.b.a.sif.ut.BitmapConfigUtils", "makeDimensionEven", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            SifLogger.e("makeDimensionEven", message, null);
            return null;
        }
    }

    public static String LIZIZ(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated() && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(applicationContext, null)) != null) {
            if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
            }
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
        }
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
        sb.append('/');
        File file = new File(StringBuilderCache.release(sb), UGCMonitor.TYPE_PHOTO);
        if (!file.exists()) {
            file.mkdirs();
        }
        String str = String.format(Locale.getDefault(), "%s/IMG_%s.png", Arrays.copyOf(new Object[]{file.getAbsolutePath(), new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] LJ(java.lang.String r10) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "inputStream close error: "
            java.lang.String r9 = "1"
            java.lang.String r8 = "java/io/IOException"
            java.lang.String r6 = "readFileByPath"
            java.lang.String r5 = "c.b.a.sif.ut.BitmapConfigUtils"
            r2 = 0
            if (r10 != 0) goto Le
            return r2
        Le:
            r0 = 0
            byte[] r4 = new byte[r0]
            java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L22 java.lang.Throwable -> L64
            r0.<init>(r10)     // Catch: java.io.IOException -> L22 java.lang.Throwable -> L64
            java.io.FileInputStream r10 = new java.io.FileInputStream     // Catch: java.io.IOException -> L22 java.lang.Throwable -> L64
            r10.<init>(r0)     // Catch: java.io.IOException -> L22 java.lang.Throwable -> L64
            byte[] r4 = LJFF(r10)     // Catch: java.io.IOException -> L20 java.lang.Throwable -> L62
            goto L42
        L20:
            r3 = move-exception
            goto L24
        L22:
            r3 = move-exception
            r10 = r2
        L24:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r5, r6, r8, r9)     // Catch: java.lang.Throwable -> L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = "readFileByPath error: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = r3.getMessage()     // Catch: java.lang.Throwable -> L62
            r1.append(r0)     // Catch: java.lang.Throwable -> L62
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L62
            java.lang.String r0 = "Sif-"
            com.bytedance.android.sif.utils.SifLogger.e(r0, r1, r2)     // Catch: java.lang.Throwable -> L62
            if (r10 == 0) goto L61
        L42:
            r10.close()     // Catch: java.io.IOException -> L46
            return r4
        L46:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r8, r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "Sif-"
            com.bytedance.android.sif.utils.SifLogger.e(r0, r1, r2)
        L61:
            return r4
        L62:
            r3 = move-exception
            goto L66
        L64:
            r3 = move-exception
            r10 = r2
        L66:
            if (r10 == 0) goto L87
            r10.close()     // Catch: java.io.IOException -> L6c
            throw r3
        L6c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r8, r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "Sif-"
            com.bytedance.android.sif.utils.SifLogger.e(r0, r1, r2)
        L87:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C527090Kf2.LJ(java.lang.String):byte[]");
    }

    public final String LIZ(int i, int i2, String str, String str2) {
        try {
            Bitmap bitmapLIZLLL = LIZLLL(LIZJ(this, str, i, i2));
            if (bitmapLIZLLL != null) {
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                try {
                    boolean zCompress = bitmapLIZLLL.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    if (!zCompress) {
                        SifLogger.e("BitmapLoader", "compress bitmap fail", null);
                        return null;
                    }
                    return str2;
                } finally {
                    th = th;
                }
            } else {
                SifLogger.e("BitmapLoader", "bitmap = null", null);
                return null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sif.ut.BitmapConfigUtils", "com3", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            SifLogger.e("BitmapLoader", message, null);
            return null;
        }
    }

    public static Bitmap LIZJ(C527090Kf2 c527090Kf2, String str, int i, int i2) {
        ExifInterface exifInterface;
        Boolean boolValueOf;
        int iCoerceAtLeast;
        int i3 = i2;
        c527090Kf2.getClass();
        String str2 = "";
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i4 = 0;
        if (i > 0 && i2 > 0) {
            int iCoerceAtLeast2 = 1;
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inJustDecodeBounds = true;
            if (str != null) {
                boolValueOf = Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(str, MiPushMessage.KEY_CONTENT, false, 2, null));
            } else {
                boolValueOf = null;
            }
            if (!C0KXG.LIZ(boolValueOf)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options2);
                int i5 = options2.outHeight;
                int i6 = options2.outWidth;
                if (i2 <= i) {
                    i3 = i;
                    i = i2;
                }
                if (i5 > i6) {
                    i5 = i6;
                    i6 = i5;
                }
                if (i5 <= i && i6 <= i3) {
                    iCoerceAtLeast = 0;
                } else {
                    iCoerceAtLeast = (int) RangesKt___RangesKt.coerceAtLeast(i5 / i, i6 / i3);
                }
                iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(1, iCoerceAtLeast);
            }
            options.inSampleSize = iCoerceAtLeast2;
        }
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BitmapFactory.decodeFile failed, imgPath");
                sb.append(str);
                SifLogger.e("loadBitmap", StringBuilderCache.release(sb), null);
                return null;
            }
            try {
                if (str == null) {
                    str = "";
                }
                exifInterface = new ExifInterface(str);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.ut.BitmapConfigUtils", "lobit", "java/io/IOException", ProfileManager.VERSION);
                exifInterface = null;
            }
            if (exifInterface != null) {
                int attributeInt = exifInterface.getAttributeInt("Orientation", 0);
                if (attributeInt == 3) {
                    i4 = 180;
                } else if (attributeInt != 6) {
                    if (attributeInt == 8) {
                        i4 = 270;
                    }
                } else {
                    i4 = 90;
                }
            }
            if (i4 != 0) {
                Matrix matrix = new Matrix();
                matrix.postRotate(i4);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrix, true);
                if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled()) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            return LIZLLL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sif.ut.BitmapConfigUtils", "lobit", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            String message = e2.getMessage();
            if (message != null) {
                str2 = message;
            }
            SifLogger.e("loadBitmap", str2, null);
            return null;
        }
    }
}
