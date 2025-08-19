package X;

/* renamed from: X.0pgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525110pgI {
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.retrofit2.Retrofit LIZ(java.lang.String r8, boolean r9) {
        /*
            java.lang.String r0 = "baseUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.retrofit2.Retrofit$Builder r6 = new com.bytedance.retrofit2.Retrofit$Builder
            r6.<init>()
            r6.setEndpoint(r8)
            com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory r0 = com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory.create()
            r6.addConverterFactory(r0)
            com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory r0 = com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory.create()
            r6.addCallAdapterFactory(r0)
            com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor r0 = new com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor
            r0.<init>()
            r6.httpExecutor(r0)
            com.bytedance.ttnet.retrofit.SsInterceptor r0 = new com.bytedance.ttnet.retrofit.SsInterceptor
            r0.<init>()
            r6.addInterceptor(r0)
            if (r9 == 0) goto L7f
            X.0pgO r0 = new X.0pgO
            r0.<init>()
        L32:
            r6.client(r0)
            r2 = 8400100(0x802ce4, float:1.1771047E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L7a
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L7a
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Lcom/bytedance/retrofit2/Retrofit;"
            r9.<init>(r1, r0)
            r0 = 1462230211(0x5727dcc3, float:1.84566606E14)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 8400100(0x802ce4, float:1.1771047E-38)
            java.lang.String r4 = "com/bytedance/retrofit2/Retrofit$Builder"
            java.lang.String r5 = "build"
            java.lang.String r8 = "com.bytedance.retrofit2.Retrofit"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r1.getReturnValue()
            com.bytedance.retrofit2.Retrofit r0 = (com.bytedance.retrofit2.Retrofit) r0
        L74:
            java.lang.String r1 = "Builder()\n              …\n                .build()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        L7a:
            com.bytedance.retrofit2.Retrofit r0 = r6.build()
            goto L74
        L7f:
            X.0pgN r0 = new X.0pgN
            r0.<init>()
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1525110pgI.LIZ(java.lang.String, boolean):com.bytedance.retrofit2.Retrofit");
    }
}
