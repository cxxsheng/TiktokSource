package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileOutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0iye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267410iye {
    public static volatile int LIZ = -1;

    public static void LIZIZ() throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream("/data/su_test");
            } finally {
                th = th;
                if (fileOutputStream == null) {
                }
                fileOutputStream.close();
                throw th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            byte[] bytes = "test_ok".getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            fileOutputStream.close();
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.pre1.ris.cjj", "wrfi", "java/lang/Exception", ProfileManager.VERSION);
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th) {
            th = th;
            fileOutputStream.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ() throws java.lang.Throwable {
        /*
            java.io.File r1 = new java.io.File
            java.lang.String r0 = "/data/su_test"
            r1.<init>(r0)
            r6 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L37 java.lang.Exception -> L39
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r0]     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
            r2.<init>()     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
        L16:
            int r1 = r5.read(r3)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
            if (r1 <= 0) goto L21
            r0 = 0
            r2.write(r3, r0, r1)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
            goto L16
        L21:
            byte[] r2 = r2.toByteArray()     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
            java.lang.String r0 = "toByteArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
            r1.<init>(r2, r0)     // Catch: java.lang.Exception -> L35 java.lang.Throwable -> L4d
            r5.close()
            return r1
        L35:
            r4 = move-exception
            goto L3b
        L37:
            r0 = move-exception
            goto L4f
        L39:
            r4 = move-exception
            r5 = r6
        L3b:
            java.lang.String r3 = "c.s.a.u.aw.cjp.pre1.ris.cjj"
            java.lang.String r2 = "reafi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4d
            if (r5 == 0) goto L4c
            r5.close()
            return r6
        L4c:
            return r6
        L4d:
            r0 = move-exception
            r6 = r5
        L4f:
            if (r6 == 0) goto L54
            r6.close()
        L54:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1267410iye.LIZ():java.lang.String");
    }
}
