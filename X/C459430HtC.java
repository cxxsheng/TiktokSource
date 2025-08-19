package X;

/* renamed from: X.0HtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459430HtC {
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ() throws java.lang.InterruptedException, java.io.IOException {
        /*
            java.lang.String r5 = "c.b.kite_device.wo.loa.ut.DSLN0Helper"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r9 = ""
            java.lang.String r3 = "1"
            r7 = 0
            r6 = 1
            java.lang.ProcessBuilder r2 = new java.lang.ProcessBuilder     // Catch: java.lang.Exception -> L52
            java.lang.String[] r1 = new java.lang.String[r6]     // Catch: java.lang.Exception -> L52
            java.lang.String r0 = "40-42-31-42-37-3f-38-2b-3c-42"
            java.lang.String r0 = X.C02Y1.LIZ(r0)     // Catch: java.lang.Exception -> L52
            r1[r7] = r0     // Catch: java.lang.Exception -> L52
            r2.<init>(r1)     // Catch: java.lang.Exception -> L52
            java.lang.Process r8 = r2.start()     // Catch: java.lang.Exception -> L52
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Exception -> L52
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> L52
            java.io.InputStream r0 = r8.getInputStream()     // Catch: java.lang.Exception -> L52
            r1.<init>(r0)     // Catch: java.lang.Exception -> L52
            r2.<init>(r1)     // Catch: java.lang.Exception -> L52
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L52
            r1.<init>()     // Catch: java.lang.Exception -> L52
        L30:
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L3f
            r1.append(r0)     // Catch: java.lang.Exception -> L52
            java.lang.String r0 = "\n"
            r1.append(r0)     // Catch: java.lang.Exception -> L52
            goto L30
        L3f:
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L52
            java.lang.String r1 = r0.trim()     // Catch: java.lang.Exception -> L52
            r8.waitFor()     // Catch: java.lang.Exception -> L52
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L72
            r1 = 0
            goto L72
        L52:
            r2 = move-exception
            java.lang.String r0 = "getDSLN0VMD"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r4, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getDSLN0VMD# Failed to get status error: "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "[loader] "
            X.C0HQY.LIZIZ(r0, r1)
            r1 = r9
        L72:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L79
            return r1
        L79:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> Lca
            java.lang.String r0 = "78-2c-26-2c-78-3f-2c-78-2c-42-39-36-37-32-25-78-42-37-3f-38-2b-3c-42"
            java.lang.String r0 = X.C02Y1.LIZ(r0)     // Catch: java.lang.Exception -> Lca
            r2.<init>(r0)     // Catch: java.lang.Exception -> Lca
            boolean r0 = r2.exists()     // Catch: java.lang.Exception -> Lca
            if (r0 == 0) goto Lc9
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Exception -> Lca
            java.io.FileReader r0 = new java.io.FileReader     // Catch: java.lang.Exception -> Lca
            r0.<init>(r2)     // Catch: java.lang.Exception -> Lca
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lca
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Exception -> Lca
            java.lang.String r2 = r0.trim()     // Catch: java.lang.Exception -> Lca
            r1.close()     // Catch: java.lang.Exception -> Lca
            int r1 = r2.hashCode()     // Catch: java.lang.Exception -> Lca
            r0 = 48
            if (r1 == r0) goto Lb2
            r0 = 49
            if (r1 != r0) goto Lbb
            boolean r0 = r2.equals(r3)     // Catch: java.lang.Exception -> Lca
            if (r0 == 0) goto Lbb
            goto Lbe
        Lb2:
            java.lang.String r0 = "0"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Exception -> Lca
            if (r0 == 0) goto Lbb
            goto Lbd
        Lbb:
            r7 = -1
            goto Lbe
        Lbd:
            r7 = 1
        Lbe:
            if (r7 == 0) goto Lc6
            if (r7 == r6) goto Lc3
            return r9
        Lc3:
            java.lang.String r0 = "Permissive"
            return r0
        Lc6:
            java.lang.String r0 = "Enforcing"
            return r0
        Lc9:
            return r9
        Lca:
            r1 = move-exception
            java.lang.String r0 = "getDSLN0Result"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r4, r3)
            java.lang.String r0 = r1.getMessage()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459430HtC.LIZ():java.lang.String");
    }
}
