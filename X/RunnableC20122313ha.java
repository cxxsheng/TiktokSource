package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20122313ha implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r16 = this;
            java.lang.String r9 = " "
            java.lang.String r10 = "r"
            java.lang.String r8 = "1"
            java.lang.String r7 = "gprcpusa"
            java.lang.String r6 = "c.s.a.u.aw.simreporter.ut.cpu3"
            X.13hb r5 = new X.13hb
            r5.<init>()
            r15 = 0
            int r0 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L89 java.io.FileNotFoundException -> L94
            java.lang.String r12 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L89 java.io.FileNotFoundException -> L94
            java.io.RandomAccessFile r4 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L89 java.io.FileNotFoundException -> L94
            java.lang.String r0 = "/proc/stat"
            r4.<init>(r0, r10)     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L89 java.io.FileNotFoundException -> L94
            java.lang.String r0 = r4.readLine()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            java.lang.String[] r14 = r0.split(r9)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            int r13 = r14.length     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            r2 = 0
            r11 = 2
        L2b:
            if (r11 >= r13) goto L37
            r0 = r14[r11]     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            double r0 = java.lang.Double.parseDouble(r0)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            double r2 = r2 + r0
            int r11 = r11 + 1
            goto L2b
        L37:
            java.io.RandomAccessFile r11 = new java.io.RandomAccessFile     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            r0.<init>()     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            java.lang.String r1 = "/proc/"
            java.lang.String r0 = "/stat"
            java.lang.String r0 = O.O.C(r1, r12, r0)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            r11.<init>(r0, r10)     // Catch: java.io.IOException -> L82 java.io.FileNotFoundException -> L84 java.lang.Throwable -> L9f
            java.lang.String r0 = r11.readLine()     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            java.lang.String[] r10 = r0.split(r9)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            r0 = 13
            r0 = r10[r0]     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            double r0 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            r9 = 14
            r9 = r10[r9]     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            double r14 = java.lang.Double.parseDouble(r9)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            r9 = 15
            r9 = r10[r9]     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            double r12 = java.lang.Double.parseDouble(r9)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            r9 = 16
            r9 = r10[r9]     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            double r9 = java.lang.Double.parseDouble(r9)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            double r0 = r0 + r14
            double r0 = r0 + r12
            double r0 = r0 + r9
            r5.LIZ = r0     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            r5.LIZIZ = r2     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7c java.io.FileNotFoundException -> L7f
            goto La6
        L79:
            r1 = move-exception
            r15 = r11
            goto La0
        L7c:
            r1 = move-exception
            r15 = r11
            goto L8b
        L7f:
            r1 = move-exception
            r15 = r11
            goto L96
        L82:
            r1 = move-exception
            goto L8b
        L84:
            r1 = move-exception
            goto L96
        L86:
            r1 = move-exception
            r4 = r15
            goto La0
        L89:
            r1 = move-exception
            r4 = r15
        L8b:
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r8)     // Catch: java.lang.Throwable -> Lbb
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> Lbb
            goto La5
        L94:
            r1 = move-exception
            r4 = r15
        L96:
            java.lang.String r0 = "java/io/FileNotFoundException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r8)     // Catch: java.lang.Throwable -> Lbb
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> Lbb
            goto La5
        L9f:
            r1 = move-exception
        La0:
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r8)
        La5:
            r11 = r15
        La6:
            X.C20122113hY.LIZ(r4)
            X.C20122113hY.LIZ(r11)
            X.0252 r1 = X.C20059413Tx.LJ
            if (r1 == 0) goto Lba
            X.13hZ r0 = new X.13hZ
            r2 = r16
            r0.<init>()
            r1.post(r0)
        Lba:
            return
        Lbb:
            r0 = move-exception
            X.C20122113hY.LIZ(r4)
            X.C20122113hY.LIZ(r15)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20122313ha.run():void");
    }

    public RunnableC20122313ha(boolean z) {
        this.a = z;
    }
}
