package X;

import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;

/* renamed from: X.0KuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536530KuG {
    public static File LIZJ() {
        try {
            return new BdFile("y+6X0OzqfIqkZDbYHfFiN/8XI5fyqrwX5cyGZWpH2Ctl7L3w6lo=", "profileHeaderCrop.png");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.hea6", "gproheacrofi", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "Head Utils", "BdFileSystem can not get file!");
            CrashlyticsWrapper.log(6, "Head Utils", e.getMessage());
            return new File(FileHelper.LJIIIZ("profileHeader"), "profileHeaderCrop.png");
        }
    }

    public static BdFile LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.nanoTime());
        sb.append("_");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append(".png");
        return new BdFile(str, StringBuilderCache.release(sb));
    }

    public static void LIZ(String str) {
        BdFile bdFile = new BdFile(str);
        if (bdFile.isDirectory() && bdFile.exists() && bdFile.canWrite() && bdFile.listFiles() != null) {
            for (BdFile bdFile2 : bdFile.listFiles()) {
                try {
                    if (System.currentTimeMillis() - bdFile2.lastModified() >= 86400000) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(bdFile2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.hea6", "cleca", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(int r9, int r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "1"
            java.lang.String r3 = "isavtoo3sma1"
            java.lang.String r2 = "c.s.a.u.aw.pr.uti.hea6"
            r8 = 0
            if (r9 <= 0) goto L57
            if (r10 <= 0) goto L57
            r7 = 0
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L37 java.lang.Throwable -> L4b
            r6.<init>(r11)     // Catch: java.io.FileNotFoundException -> L37 java.lang.Throwable -> L4b
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L31 java.io.FileNotFoundException -> L34
            r1.<init>()     // Catch: java.lang.Throwable -> L31 java.io.FileNotFoundException -> L34
            r0 = 1
            r1.inJustDecodeBounds = r0     // Catch: java.lang.Throwable -> L31 java.io.FileNotFoundException -> L34
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r6, r7, r1)     // Catch: java.lang.Throwable -> L31 java.io.FileNotFoundException -> L34
            int r0 = r1.outWidth     // Catch: java.lang.Throwable -> L31 java.io.FileNotFoundException -> L34
            if (r9 > r0) goto L26
            int r0 = r1.outHeight     // Catch: java.lang.Throwable -> L31 java.io.FileNotFoundException -> L34
            if (r10 <= r0) goto L27
        L26:
            r8 = 1
        L27:
            r6.close()     // Catch: java.io.IOException -> L2b
            goto L30
        L2b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            return r8
        L30:
            return r8
        L31:
            r1 = move-exception
            r7 = r6
            goto L4e
        L34:
            r1 = move-exception
            r7 = r6
            goto L38
        L37:
            r1 = move-exception
        L38:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L4b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L4b
            if (r7 == 0) goto L4a
            r7.close()     // Catch: java.io.IOException -> L46
            return r8
        L46:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        L4a:
            return r8
        L4b:
            r1 = move-exception
            if (r7 == 0) goto L56
        L4e:
            r7.close()     // Catch: java.io.IOException -> L52
            throw r1
        L52:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        L56:
            throw r1
        L57:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C536530KuG.LIZLLL(int, int, java.lang.String):boolean");
    }
}
