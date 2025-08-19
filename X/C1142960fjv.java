package X;

/* renamed from: X.0fjv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142960fjv {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r8, java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PolarisSchemaUtils_"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7 = 0
            if (r8 == 0) goto L115
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto L115
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleLuckySchema() called; enterFrom = "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = ", schema = "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1160410gC4.LIZJ(r3, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            r4 = 1
            if (r0 != 0) goto L114
            android.net.Uri r2 = android.net.Uri.parse(r9)     // Catch: java.lang.Throwable -> Lff
            if (r2 == 0) goto L114
            java.lang.String r1 = "sslocal"
            java.lang.String r0 = r2.getScheme()     // Catch: java.lang.Throwable -> Lff
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lff
            if (r0 != 0) goto L59
            java.lang.String r1 = "snssdk2329"
            java.lang.String r0 = r2.getScheme()     // Catch: java.lang.Throwable -> Lff
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lff
            if (r0 == 0) goto L114
        L59:
            java.lang.String r0 = "handleLuckySchema() 进行替换"
            X.C1160410gC4.LIZJ(r3, r0)
            com.ss.android.ugc.aweme.IProxySchemaService r0 = com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl.LIZ()
            if (r0 == 0) goto L9d
            java.lang.String r9 = r0.replaceSchema(r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleLuckySchema() 替换后的url: "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1160410gC4.LIZJ(r3, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            if (r0 != 0) goto L9d
            android.net.Uri r0 = android.net.Uri.parse(r9)
            if (r0 == 0) goto L9d
            java.lang.String r1 = "lynxview"
            java.lang.String r0 = r0.getHost()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L9d
            java.lang.String r0 = "handleLuckySchema() 为端上的router/proxy，替换成了真实的schema后发现是lynxview的(aweme://lynxview/?)，直接使用openLynxSchema()"
            X.C1160410gC4.LIZJ(r3, r0)
            r0 = 0
            X.C1144210flw.LIZ(r8, r9, r0, r0)
            return r4
        L9d:
            com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider r0 = com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl.LJIILJJIL()
            boolean r6 = r0.isInitialized()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleLuckySchema() is cat, LuckyCatSDK.openSchema isInited = "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1160410gC4.LIZJ(r3, r0)
            com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService r5 = X.C1157360g79.LIZ()
            java.lang.String[] r2 = new java.lang.String[r4]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "snssdk"
            r1.append(r0)
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            int r0 = r0.getAppId()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r7] = r0
            boolean r0 = r5.isLuckySchema(r9, r2)
            if (r0 == 0) goto L114
            if (r6 == 0) goto L114
            java.lang.String r0 = "handleLuckySchema() is cat, LuckyCatSDK.openSchema"
            X.C1160410gC4.LIZJ(r3, r0)
            com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService r0 = X.C1157360g79.LIZ()
            boolean r2 = r0.openSchema(r8, r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleLuckySchema() is cat, LuckyCatSDK.openSchema res = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1160410gC4.LIZJ(r3, r0)
            return r4
        Lff:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.lu.pol10"
            java.lang.String r0 = "issel2sc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "PolarisSchemaUtils"
            java.lang.String r0 = r4.getLocalizedMessage()
            X.C1160410gC4.LIZIZ(r1, r0)
        L114:
            return r7
        L115:
            java.lang.String r0 = "handleLuckySchema() is null return;"
            X.C1160410gC4.LIZJ(r3, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1142960fjv.LIZ(android.content.Context, java.lang.String, java.lang.String):boolean");
    }
}
