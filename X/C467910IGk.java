package X;

import java.util.Properties;

/* renamed from: X.0IGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467910IGk {
    public static Properties LIZ;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[Catch: Exception -> 0x004a, TRY_LEAVE, TryCatch #0 {Exception -> 0x004a, blocks: (B:13:0x003b, B:15:0x0043), top: B:20:0x003b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ() {
        /*
            java.lang.String r7 = "release_build"
            android.content.Context r1 = com.bytedance.apm.ApmContext.getContext()
            java.util.Properties r0 = X.C467910IGk.LIZ
            java.lang.String r5 = "c.b.apm.uti.SlardarProperties"
            java.lang.String r4 = "1"
            r6 = 0
            if (r0 != 0) goto L3b
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            X.C467910IGk.LIZ = r0
            android.content.Context r0 = r1.getApplicationContext()     // Catch: java.lang.Throwable -> L2e
            android.content.res.AssetManager r1 = r0.getAssets()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r0 = "slardar.properties"
            java.io.InputStream r3 = r1.open(r0)     // Catch: java.lang.Throwable -> L2e
            java.util.Properties r0 = X.C467910IGk.LIZ     // Catch: java.lang.Throwable -> L2c
            r0.load(r3)     // Catch: java.lang.Throwable -> L2c
            goto L38
        L2c:
            r2 = move-exception
            goto L30
        L2e:
            r2 = move-exception
            r3 = r6
        L30:
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "trlopro10fapk"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
        L38:
            com.bytedance.apm6.util.IOUtils.closeQuietly(r3)
        L3b:
            java.util.Properties r0 = X.C467910IGk.LIZ     // Catch: java.lang.Exception -> L4a
            boolean r0 = r0.containsKey(r7)     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L53
            java.util.Properties r0 = X.C467910IGk.LIZ     // Catch: java.lang.Exception -> L4a
            java.lang.Object r6 = r0.get(r7)     // Catch: java.lang.Exception -> L4a
            goto L53
        L4a:
            r2 = move-exception
            java.lang.String r1 = "reak"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r4)
        L53:
            java.lang.String r0 = java.lang.String.valueOf(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C467910IGk.LIZ():java.lang.String");
    }
}
