package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipOutputStream;

/* renamed from: X.0HQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445010HQi {
    public static volatile ArrayList<String> LIZ;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean();

    public static void LIZ(Context context) {
        File[] fileArrListFiles;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, "dumpCrashFileDir");
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists() && (fileArrListFiles = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static void LIZIZ(File file, ZipOutputStream zipOutputStream) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                }
                throw th;
            }
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i >= 0) {
                        zipOutputStream.write(bArr, 0, i);
                    } else {
                        fileInputStream.close();
                        return;
                    }
                }
            } catch (IOException e2) {
                e = e2;
                fileInputStream2 = fileInputStream;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.cra", "wrfitz", "java/io/IOException", ProfileManager.VERSION);
                if (fileInputStream2 != null) {
                    fileInputStream2.close();
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    fileInputStream.close();
                    throw th;
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.le.ta.cra", "wrfitz", "java/io/IOException", ProfileManager.VERSION);
                    throw th;
                }
            }
        } catch (IOException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.le.ta.cra", "wrfitz", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File LIZJ(java.io.File r9, java.io.File r10) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "z"
            java.lang.String r4 = "c.s.a.u.aw.le.ta.cra"
            java.io.File r3 = new java.io.File
            java.lang.String r0 = "dump.zip"
            r3.<init>(r10, r0)
            r8 = 0
            java.util.zip.ZipOutputStream r2 = new java.util.zip.ZipOutputStream     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L3b
            java.util.zip.ZipEntry r1 = new java.util.zip.ZipEntry     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L41
            java.lang.String r0 = r9.getName()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L41
            r1.<init>(r0)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L41
            r2.putNextEntry(r1)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L41
            LIZIZ(r9, r2)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L41
            r2.closeEntry()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L41
            r2.close()     // Catch: java.io.IOException -> L31
            goto L35
        L31:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L35:
            r0 = 0
            goto L59
        L37:
            r0 = move-exception
            goto L3d
        L39:
            r1 = move-exception
            goto L43
        L3b:
            r0 = move-exception
            r2 = r8
        L3d:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L41
            goto L4e
        L41:
            r1 = move-exception
            r8 = r2
        L43:
            if (r8 == 0) goto L4d
            r8.close()     // Catch: java.io.IOException -> L49
            throw r1
        L49:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L4d:
            throw r1
        L4e:
            if (r2 == 0) goto L58
            r2.close()     // Catch: java.io.IOException -> L54
            goto L58
        L54:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L58:
            r0 = 1
        L59:
            if (r0 == 0) goto L65
            boolean r0 = r3.exists()
            if (r0 == 0) goto L64
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r3)
        L64:
            return r8
        L65:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445010HQi.LIZJ(java.io.File, java.io.File):java.io.File");
    }
}
