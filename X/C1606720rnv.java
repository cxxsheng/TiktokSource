package X;

/* renamed from: X.0rnv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606720rnv {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [char[]] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [char[]] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.InputStreamReader, java.io.Reader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1603950rjS LIZ(java.lang.String r10) throws java.lang.Throwable {
        /*
            java.lang.String r1 = java.io.File.separator
            boolean r0 = r10.endsWith(r1)
            if (r0 != 0) goto L11
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r10 = O.O.C(r10, r1)
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r0 = "config.json"
            java.lang.String r1 = O.O.C(r10, r0)
            java.lang.String r8 = "java/io/IOException"
            java.lang.String r7 = "lojstr2ffi"
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r0 = r0.exists()
            r9 = 0
            java.lang.String r5 = "c.b.a.li.ut.ass8"
            java.lang.String r4 = "1"
            java.lang.String r3 = "ttlive_msg"
            if (r0 == 0) goto La3
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.io.IOException -> L59 java.lang.Throwable -> La1
            r6.<init>(r1)     // Catch: java.io.IOException -> L59 java.lang.Throwable -> La1
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            java.lang.String r0 = "UTF-8"
            r2.<init>(r6, r0)     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            int r0 = r6.available()     // Catch: java.io.IOException -> L50 java.lang.Throwable -> L89
            char[] r1 = new char[r0]     // Catch: java.io.IOException -> L50 java.lang.Throwable -> L89
            r2.read(r1)     // Catch: java.io.IOException -> L4e java.lang.Throwable -> L89
            r2.close()     // Catch: java.io.IOException -> L4e java.lang.Throwable -> L89
            r6.close()     // Catch: java.io.IOException -> L4e java.lang.Throwable -> L89
            goto L6f
        L4e:
            r0 = move-exception
            goto L5d
        L50:
            r0 = move-exception
            r1 = r9
            goto L5d
        L53:
            r1 = move-exception
            goto L91
        L55:
            r0 = move-exception
            r2 = r9
            r1 = r9
            goto L5d
        L59:
            r0 = move-exception
            r2 = r9
            r6 = r9
            r1 = r9
        L5d:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r7, r8, r4)     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L89
            com.bytedance.android.live.core.log.ALogger.e(r3, r0)     // Catch: java.lang.Throwable -> L89
            if (r2 == 0) goto L6c
            r2.close()     // Catch: java.io.IOException -> L76
        L6c:
            if (r6 == 0) goto L81
            goto L72
        L6f:
            r2.close()     // Catch: java.io.IOException -> L76
        L72:
            r6.close()     // Catch: java.io.IOException -> L76
            goto L81
        L76:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r7, r8, r4)
            java.lang.String r0 = r0.getMessage()
            com.bytedance.android.live.core.log.ALogger.e(r3, r0)
        L81:
            if (r1 == 0) goto La3
            java.lang.String r2 = new java.lang.String
            r2.<init>(r1)
            goto La4
        L89:
            r1 = move-exception
            if (r2 == 0) goto L8f
            r2.close()     // Catch: java.io.IOException -> L95
        L8f:
            if (r6 == 0) goto La2
        L91:
            r6.close()     // Catch: java.io.IOException -> L95
            throw r1
        L95:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r7, r8, r4)
            java.lang.String r0 = r0.getMessage()
            com.bytedance.android.live.core.log.ALogger.e(r3, r0)
            throw r1
        La1:
            r1 = move-exception
        La2:
            throw r1
        La3:
            r2 = r9
        La4:
            com.google.gson.Gson r1 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> Lb3
            java.lang.Class<X.0rjS> r0 = X.C1603950rjS.class
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> Lb3
            X.0rjS r0 = (X.C1603950rjS) r0     // Catch: java.lang.Exception -> Lb3
            r0.LIZ = r10     // Catch: java.lang.Exception -> Lb3
            return r0
        Lb3:
            r2 = move-exception
            java.lang.String r1 = "paweb1con"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r4)
            java.lang.String r0 = r2.getMessage()
            com.bytedance.android.live.core.log.ALogger.e(r3, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1606720rnv.LIZ(java.lang.String):X.0rjS");
    }
}
