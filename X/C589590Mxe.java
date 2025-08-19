package X;

/* renamed from: X.0Mxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589590Mxe {
    public static final C589590Mxe LIZ = new C589590Mxe();

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r12) {
        /*
            r5 = 0
            com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService r0 = com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService.INSTANCE     // Catch: java.lang.Throwable -> L9a
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L99
            android.content.res.AssetManager r2 = r0.getAssets()     // Catch: java.lang.Throwable -> L9a
            if (r2 == 0) goto L99
            com.bytedance.geckox.GeckoGlobalManager r0 = com.bytedance.geckox.GeckoGlobalManager.inst()     // Catch: java.lang.Throwable -> L9a
            com.bytedance.geckox.GeckoGlobalConfig r0 = r0.getGlobalConfig()     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L42
            com.bytedance.geckox.GeckoGlobalConfig$ENVType r1 = r0.getEnv()     // Catch: java.lang.Throwable -> L9a
        L1d:
            com.bytedance.geckox.GeckoGlobalConfig$ENVType r0 = com.bytedance.geckox.GeckoGlobalConfig.ENVType.PROD     // Catch: java.lang.Throwable -> L9a
            if (r1 != r0) goto L3f
            java.lang.String r8 = "CDN_VERSION_PROD_"
        L23:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = "offline/"
            r1.append(r0)     // Catch: java.lang.Throwable -> L9a
            r1.append(r12)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L9a
            java.lang.String[] r7 = r2.list(r0)     // Catch: java.lang.Throwable -> L9a
            r2 = 1
            r10 = 0
            if (r7 == 0) goto L68
            int r0 = r7.length     // Catch: java.lang.Throwable -> L9a
            if (r0 != 0) goto L46
            goto L44
        L3f:
            java.lang.String r8 = "CDN_VERSION_TEST_"
            goto L23
        L42:
            r1 = r5
            goto L1d
        L44:
            r0 = 1
            goto L47
        L46:
            r0 = 0
        L47:
            r0 = r0 ^ 1
            if (r0 != 0) goto L4c
            r7 = r5
        L4c:
            if (r7 == 0) goto L68
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L9a
            r6.<init>()     // Catch: java.lang.Throwable -> L9a
            int r4 = r7.length     // Catch: java.lang.Throwable -> L9a
            r3 = 0
        L55:
            if (r3 >= r4) goto L69
            r1 = r7[r3]     // Catch: java.lang.Throwable -> L9a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L9a
            boolean r0 = kotlin.text.StringsKt.startsWith(r1, r8, r2)     // Catch: java.lang.Throwable -> L9a
            if (r0 == 0) goto L65
            r6.add(r1)     // Catch: java.lang.Throwable -> L9a
        L65:
            int r3 = r3 + 1
            goto L55
        L68:
            r6 = r5
        L69:
            if (r6 == 0) goto L73
            boolean r0 = r6.isEmpty()     // Catch: java.lang.Throwable -> L9a
            if (r0 != 0) goto L73
            r0 = 0
            goto L74
        L73:
            r0 = 1
        L74:
            if (r0 != 0) goto L99
            int r0 = r6.size()     // Catch: java.lang.Throwable -> L9a
            if (r0 != r2) goto L99
            java.lang.Object r7 = r6.get(r10)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L9a
            java.lang.String r9 = ""
            r11 = 4
            r12 = 0
            java.lang.String r1 = kotlin.text.StringsKt.replace$default(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L9a
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L9a
            if (r0 > 0) goto L96
            r2 = 0
        L96:
            if (r2 == 0) goto L99
            return r1
        L99:
            return r5
        L9a:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.hy.t.ech12"
            java.lang.String r2 = "gres23cdnve"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lb4
            r5 = r1
        Lb4:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C589590Mxe.LIZIZ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0147 A[Catch: all -> 0x0195, TryCatch #1 {all -> 0x0195, blocks: (B:70:0x0105, B:77:0x0112, B:80:0x0117, B:82:0x011f, B:89:0x012c, B:101:0x0171, B:93:0x0136, B:95:0x013c, B:100:0x0147), top: B:118:0x0105 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b A[Catch: all -> 0x0193, TryCatch #0 {all -> 0x0193, blocks: (B:3:0x0018, B:6:0x0021, B:11:0x002e, B:16:0x0039, B:21:0x0044, B:24:0x0055, B:26:0x005d, B:42:0x0082, B:48:0x008e, B:50:0x0098, B:57:0x00a6, B:60:0x00c1, B:33:0x006b, B:35:0x0073), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082 A[Catch: all -> 0x0193, TryCatch #0 {all -> 0x0193, blocks: (B:3:0x0018, B:6:0x0021, B:11:0x002e, B:16:0x0039, B:21:0x0044, B:24:0x0055, B:26:0x005d, B:42:0x0082, B:48:0x008e, B:50:0x0098, B:57:0x00a6, B:60:0x00c1, B:33:0x006b, B:35:0x0073), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6 A[Catch: all -> 0x0193, TryCatch #0 {all -> 0x0193, blocks: (B:3:0x0018, B:6:0x0021, B:11:0x002e, B:16:0x0039, B:21:0x0044, B:24:0x0055, B:26:0x005d, B:42:0x0082, B:48:0x008e, B:50:0x0098, B:57:0x00a6, B:60:0x00c1, B:33:0x006b, B:35:0x0073), top: B:116:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0117 A[Catch: all -> 0x0195, TryCatch #1 {all -> 0x0195, blocks: (B:70:0x0105, B:77:0x0112, B:80:0x0117, B:82:0x011f, B:89:0x012c, B:101:0x0171, B:93:0x0136, B:95:0x013c, B:100:0x0147), top: B:118:0x0105 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0136 A[Catch: all -> 0x0195, TryCatch #1 {all -> 0x0195, blocks: (B:70:0x0105, B:77:0x0112, B:80:0x0117, B:82:0x011f, B:89:0x012c, B:101:0x0171, B:93:0x0136, B:95:0x013c, B:100:0x0147), top: B:118:0x0105 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0144  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.net.Uri$Builder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C589590Mxe.LIZ(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
