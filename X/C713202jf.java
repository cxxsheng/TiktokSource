package X;

/* renamed from: X.02jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C713202jf {
    public static String LIZ;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ() {
        /*
            java.lang.String r1 = X.C713202jf.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L9
            return r1
        L9:
            r6 = 0
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4d
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4d
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L4d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = "/proc/"
            r1.append(r0)     // Catch: java.lang.Throwable -> L4d
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L4d
            r1.append(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = "/cmdline"
            r1.append(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L4d
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = "iso-8859-1"
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L4d
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L4d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4b
            r0 = 32
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L4b
        L3b:
            int r0 = r5.read()     // Catch: java.lang.Throwable -> L4b
            if (r0 <= 0) goto L46
            char r0 = (char) r0     // Catch: java.lang.Throwable -> L4b
            r1.append(r0)     // Catch: java.lang.Throwable -> L4b
            goto L3b
        L46:
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Throwable -> L4b
            goto L5a
        L4b:
            r4 = move-exception
            goto L4f
        L4d:
            r4 = move-exception
            r5 = r6
        L4f:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.apm.uti.pro28"
            java.lang.String r0 = "gcur1prnafpro16"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5a:
            X.C0HPT.LIZ(r5)
            X.C713202jf.LIZ = r6
            if (r6 != 0) goto L63
            java.lang.String r6 = ""
        L63:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C713202jf.LIZ():java.lang.String");
    }
}
