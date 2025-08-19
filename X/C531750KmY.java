package X;

/* renamed from: X.0KmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531750KmY {
    public static final C531750KmY LIZ = new C531750KmY();

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c6 A[Catch: IOException -> 0x01d4, TryCatch #1 {IOException -> 0x01d4, blocks: (B:110:0x01c1, B:112:0x01c6, B:114:0x01cb, B:116:0x01d0), top: B:123:0x01c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01cb A[Catch: IOException -> 0x01d4, TryCatch #1 {IOException -> 0x01d4, blocks: (B:110:0x01c1, B:112:0x01c6, B:114:0x01cb, B:116:0x01d0), top: B:123:0x01c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d0 A[Catch: IOException -> 0x01d4, TRY_LEAVE, TryCatch #1 {IOException -> 0x01d4, blocks: (B:110:0x01c1, B:112:0x01c6, B:114:0x01cb, B:116:0x01d0), top: B:123:0x01c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a1 A[Catch: IOException -> 0x01af, TryCatch #4 {IOException -> 0x01af, blocks: (B:90:0x019c, B:92:0x01a1, B:94:0x01a6, B:96:0x01ab), top: B:127:0x019c }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a6 A[Catch: IOException -> 0x01af, TryCatch #4 {IOException -> 0x01af, blocks: (B:90:0x019c, B:92:0x01a1, B:94:0x01a6, B:96:0x01ab), top: B:127:0x019c }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ab A[Catch: IOException -> 0x01af, TRY_LEAVE, TryCatch #4 {IOException -> 0x01af, blocks: (B:90:0x019c, B:92:0x01a1, B:94:0x01a6, B:96:0x01ab), top: B:127:0x019c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C531750KmY.LIZJ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Long LIZIZ(android.content.Context r6, android.net.Uri r7) {
        /*
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = r7.getScheme()
            if (r0 == 0) goto L30
            int r0 = r0.length()
            if (r0 == 0) goto L30
            r0 = 0
        L12:
            r5 = 0
            if (r0 != 0) goto L73
            java.lang.String r1 = "file"
            java.lang.String r0 = r7.getScheme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L73
            java.lang.String r1 = "content"
            java.lang.String r0 = r7.getScheme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L72
            if (r6 == 0) goto L44
            goto L32
        L30:
            r0 = 1
            goto L12
        L32:
            android.content.ContentResolver r1 = r6.getContentResolver()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            if (r1 == 0) goto L44
            java.lang.String r0 = "r"
            android.content.res.AssetFileDescriptor r6 = r1.openAssetFileDescriptor(r7, r0)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            goto L45
        L3f:
            r0 = move-exception
            goto L67
        L41:
            r4 = move-exception
            r6 = r5
            goto L51
        L44:
            r6 = r5
        L45:
            if (r6 == 0) goto L6d
            long r0 = r6.getLength()     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L65
            java.lang.Long r5 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L50 java.lang.Throwable -> L65
            goto L6d
        L50:
            r4 = move-exception
        L51:
            java.lang.String r3 = "c.s.a.u.aw.fe.ut.app2"
            java.lang.String r2 = "gfisi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L62
            if (r6 == 0) goto L61
            r6.close()
        L61:
            return r5
        L62:
            r0 = move-exception
            r5 = r6
            goto L67
        L65:
            r0 = move-exception
            r5 = r6
        L67:
            if (r5 == 0) goto L6c
            r5.close()
        L6c:
            throw r0
        L6d:
            if (r6 == 0) goto L72
            r6.close()
        L72:
            return r5
        L73:
            java.lang.String r1 = r7.getPath()
            if (r1 == 0) goto L86
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            long r0 = r0.length()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L86:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C531750KmY.LIZIZ(android.content.Context, android.net.Uri):java.lang.Long");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0144 A[Catch: IOException -> 0x0148, TRY_LEAVE, TryCatch #7 {IOException -> 0x0148, blocks: (B:94:0x0135, B:96:0x013a, B:98:0x013f, B:100:0x0144), top: B:111:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0114 A[Catch: IOException -> 0x0127, TRY_ENTER, TryCatch #6 {IOException -> 0x0127, blocks: (B:76:0x0114, B:78:0x0119, B:80:0x011e, B:82:0x0123, B:54:0x00e8, B:55:0x00eb, B:57:0x00f0, B:59:0x00f5), top: B:110:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0119 A[Catch: IOException -> 0x0127, TryCatch #6 {IOException -> 0x0127, blocks: (B:76:0x0114, B:78:0x0119, B:80:0x011e, B:82:0x0123, B:54:0x00e8, B:55:0x00eb, B:57:0x00f0, B:59:0x00f5), top: B:110:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011e A[Catch: IOException -> 0x0127, TryCatch #6 {IOException -> 0x0127, blocks: (B:76:0x0114, B:78:0x0119, B:80:0x011e, B:82:0x0123, B:54:0x00e8, B:55:0x00eb, B:57:0x00f0, B:59:0x00f5), top: B:110:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0123 A[Catch: IOException -> 0x0127, TRY_LEAVE, TryCatch #6 {IOException -> 0x0127, blocks: (B:76:0x0114, B:78:0x0119, B:80:0x011e, B:82:0x0123, B:54:0x00e8, B:55:0x00eb, B:57:0x00f0, B:59:0x00f5), top: B:110:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013a A[Catch: IOException -> 0x0148, TryCatch #7 {IOException -> 0x0148, blocks: (B:94:0x0135, B:96:0x013a, B:98:0x013f, B:100:0x0144), top: B:111:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013f A[Catch: IOException -> 0x0148, TryCatch #7 {IOException -> 0x0148, blocks: (B:94:0x0135, B:96:0x013a, B:98:0x013f, B:100:0x0144), top: B:111:0x0135 }] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v8, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.nio.channels.FileChannel, java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C531750KmY.LIZ(android.content.Context, java.lang.String):java.lang.String");
    }
}
