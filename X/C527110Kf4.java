package X;

import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0Kf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527110Kf4 {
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
        extraInfo.setHashTokenValue(1405568464);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 1);
    }

    public static int LIZIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        Object[] objArr = {"Orientation", 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(482210895);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 1);
    }

    public static int LIZJ(String str) throws IOException {
        ExifInterface exifInterface;
        int iLIZIZ = 1;
        if (!C1900090zR6.LJIILL(str)) {
            InputStream inputStream = null;
            try {
                try {
                    try {
                        inputStream = BdFileSystem.getInputStream(C1740710vI2.LIZJ(), Uri.parse(str));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ut.ima38", "getImageOrientationByUri", "java/lang/Exception", ProfileManager.VERSION);
                        if (inputStream != null) {
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.ut.ima38", "getImageOrientationByUri", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                if (inputStream == null || Build.VERSION.SDK_INT < 24) {
                    exifInterface = new ExifInterface(C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), str));
                } else {
                    exifInterface = new ExifInterface(inputStream);
                }
                iLIZIZ = LIZIZ(exifInterface);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        return iLIZIZ;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.ut.ima38", "getImageOrientationByUri", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
                return iLIZIZ;
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        throw th;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.ut.ima38", "getImageOrientationByUri", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        throw th;
                    }
                }
                throw th;
            }
        }
        try {
            return LIZ(new ExifInterface(str));
        } catch (IOException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.ut.ima38", "getImageOrientation", "java/io/IOException", ProfileManager.VERSION);
            return 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0043 A[EXC_TOP_SPLITTER, PHI: r2
      0x0043: PHI (r2v4 java.io.InputStream) = (r2v3 java.io.InputStream), (r2v5 java.io.InputStream) binds: [B:17:0x0041, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] LIZLLL(java.lang.String r14) {
        /*
            boolean r1 = X.C1900090zR6.LJIILL(r14)
            r9 = 8
            r8 = 6
            r0 = 2
            r13 = 0
            r3 = 1
            if (r1 != 0) goto L78
            java.lang.String r11 = "java/io/IOException"
            java.lang.String r10 = "1"
            java.lang.String r7 = "getImageWidthAndHeightFromFileByUri"
            java.lang.String r6 = "c.s.a.u.ut.ima38"
            int[] r5 = new int[r0]
            android.graphics.BitmapFactory$Options r4 = new android.graphics.BitmapFactory$Options
            r4.<init>()
            r4.inJustDecodeBounds = r3
            r12 = 0
            android.content.Context r1 = X.C1740710vI2.LIZJ()     // Catch: java.lang.Throwable -> L35 java.io.FileNotFoundException -> L37
            android.net.Uri r0 = android.net.Uri.parse(r14)     // Catch: java.lang.Throwable -> L35 java.io.FileNotFoundException -> L37
            java.io.InputStream r2 = bytedance.io.BdFileSystem.getInputStream(r1, r0)     // Catch: java.lang.Throwable -> L35 java.io.FileNotFoundException -> L37
            if (r2 == 0) goto L32
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r2, r12, r4)     // Catch: java.io.FileNotFoundException -> L30 java.lang.Throwable -> L68
            goto L32
        L30:
            r1 = move-exception
            goto L39
        L32:
            if (r2 == 0) goto L4e
            goto L43
        L35:
            r1 = move-exception
            goto L6a
        L37:
            r1 = move-exception
            r2 = r12
        L39:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r10)     // Catch: java.lang.Throwable -> L68
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L68
            if (r2 == 0) goto L4e
        L43:
            r2.close()     // Catch: java.io.IOException -> L47
            goto L4e
        L47:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r11, r10)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L4e:
            int r0 = LIZJ(r14)
            if (r0 == r8) goto L5f
            if (r0 == r9) goto L5f
            int r0 = r4.outWidth
            r5[r13] = r0
            int r0 = r4.outHeight
            r5[r3] = r0
            return r5
        L5f:
            int r0 = r4.outHeight
            r5[r13] = r0
            int r0 = r4.outWidth
            r5[r3] = r0
            return r5
        L68:
            r1 = move-exception
            r12 = r2
        L6a:
            if (r12 == 0) goto L77
            r12.close()     // Catch: java.io.IOException -> L70
            throw r1
        L70:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r11, r10)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L77:
            throw r1
        L78:
            int[] r2 = new int[r0]
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options
            r1.<init>()
            r1.inJustDecodeBounds = r3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r14, r1)
            int r0 = LIZJ(r14)
            if (r0 == r8) goto L95
            if (r0 == r9) goto L95
        L8c:
            int r0 = r1.outWidth
            r2[r13] = r0
            int r0 = r1.outHeight
            r2[r3] = r0
            return r2
        L95:
            int r0 = r1.outHeight
            r2[r13] = r0
            int r0 = r1.outWidth
            r2[r3] = r0
            goto L8c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C527110Kf4.LIZLLL(java.lang.String):int[]");
    }
}
