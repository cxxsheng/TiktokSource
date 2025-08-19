package X;

/* renamed from: X.0im6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259630im6 {
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.io.InputStream r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "utf-8"
            java.io.StringWriter r10 = new java.io.StringWriter
            r10.<init>()
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r4 = "FileUtils"
            java.lang.String r6 = "1"
            java.lang.String r5 = "inpstr9str"
            java.lang.String r3 = "c.b.ug.sd.luc.api.uti.FileUtils"
            r9 = 0
            java.io.InputStreamReader r8 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r8.<init>(r11, r0)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            r0 = 8192(0x2000, float:1.14794E-41)
            char[] r2 = new char[r0]     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L5f
        L1b:
            int r1 = r8.read(r2)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L5f
            r0 = -1
            if (r0 == r1) goto L27
            r0 = 0
            r10.write(r2, r0, r1)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L5f
            goto L1b
        L27:
            r8.close()     // Catch: java.io.IOException -> L2b
            goto L36
        L2b:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r7, r6)
            java.lang.String r0 = r1.getMessage()
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog.LIZ(r4, r0, r1)
        L36:
            java.lang.String r0 = r10.toString()
            return r0
        L3b:
            r1 = move-exception
            goto L41
        L3d:
            r2 = move-exception
            goto L61
        L3f:
            r1 = move-exception
            r8 = r9
        L41:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r0, r6)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = r1.getMessage()     // Catch: java.lang.Throwable -> L5f
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog.LIZ(r4, r0, r1)     // Catch: java.lang.Throwable -> L5f
            if (r8 == 0) goto L5e
            r8.close()     // Catch: java.io.IOException -> L53
            return r9
        L53:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r7, r6)
            java.lang.String r0 = r1.getMessage()
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog.LIZ(r4, r0, r1)
        L5e:
            return r9
        L5f:
            r2 = move-exception
            r9 = r8
        L61:
            if (r9 == 0) goto L72
            r9.close()     // Catch: java.io.IOException -> L67
            throw r2
        L67:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r7, r6)
            java.lang.String r0 = r1.getMessage()
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog.LIZ(r4, r0, r1)
        L72:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1259630im6.LIZ(java.io.InputStream):java.lang.String");
    }
}
