package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

/* renamed from: X.0HKA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKA {
    public static Object LIZ(File file) {
        FileInputStream fileInputStream;
        try {
            if (!file.exists()) {
                new StringBuilder();
                File file2 = new File(O.C(file.getAbsolutePath(), ".bk"));
                if (!file2.exists()) {
                    return null;
                }
                file2.renameTo(file);
            }
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        Object object = new ObjectInputStream(fileInputStream).readObject();
                        C1265480ivX.LIZ(fileInputStream);
                        return object;
                    } catch (Throwable th) {
                        th = th;
                        C1265480ivX.LIZ(fileInputStream);
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.cr.uti.SerializeFactory", "lo", "java/lang/Exception", ProfileManager.VERSION);
                    FileUtils.deleteFile(file);
                    C1263980it7.LIZLLL(e);
                    C1265480ivX.LIZ(fileInputStream);
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.cr.uti.SerializeFactory", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            C1263980it7.LIZLLL(th3);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.io.File r8, java.lang.Object r9) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "sto1"
            java.lang.String r4 = "c.b.cr.uti.SerializeFactory"
            java.io.File r7 = new java.io.File     // Catch: java.lang.Throwable -> L7e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L7e
            r0.<init>()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r1 = r8.getAbsolutePath()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = ".bk"
            java.lang.String r0 = O.O.C(r1, r0)     // Catch: java.lang.Throwable -> L7e
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L7e
            boolean r0 = r8.isDirectory()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L25
            com.bytedance.crash.util.FileUtils.deleteFile(r8)     // Catch: java.lang.Throwable -> L7e
            goto L37
        L25:
            boolean r0 = r8.exists()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L37
            boolean r0 = r7.exists()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L34
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r7)     // Catch: java.lang.Throwable -> L7e
        L34:
            r8.renameTo(r7)     // Catch: java.lang.Throwable -> L7e
        L37:
            r3 = 0
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> L78
            r2.<init>(r8)     // Catch: java.lang.Exception -> L4f java.lang.Throwable -> L78
            java.io.ObjectOutputStream r0 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            r0.writeObject(r9)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4c
            X.C1265480ivX.LIZ(r2)     // Catch: java.lang.Throwable -> L7e
            r1 = 1
            goto L5f
        L4a:
            r0 = move-exception
            goto L7a
        L4c:
            r1 = move-exception
            r3 = r2
            goto L50
        L4f:
            r1 = move-exception
        L50:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> L78
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L78
            X.C1263980it7.LIZLLL(r1)     // Catch: java.lang.Throwable -> L78
            X.C1265480ivX.LIZ(r3)     // Catch: java.lang.Throwable -> L7e
            r1 = 0
        L5f:
            boolean r0 = r7.exists()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L87
            if (r1 == 0) goto L6b
            com.bytedance.crash.util.FileUtils.deleteFile(r7)     // Catch: java.lang.Throwable -> L7e
            return
        L6b:
            boolean r0 = r8.exists()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L74
            com.bytedance.crash.util.FileUtils.deleteFile(r8)     // Catch: java.lang.Throwable -> L7e
        L74:
            r7.renameTo(r8)     // Catch: java.lang.Throwable -> L7e
            return
        L78:
            r0 = move-exception
            r2 = r3
        L7a:
            X.C1265480ivX.LIZ(r2)     // Catch: java.lang.Throwable -> L7e
            throw r0     // Catch: java.lang.Throwable -> L7e
        L7e:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            X.C1263980it7.LIZLLL(r1)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HKA.LIZIZ(java.io.File, java.lang.Object):void");
    }
}
