package X;

/* renamed from: X.0DS6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DS6 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b A[PHI: r0
      0x008b: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:51:0x00bb, B:38:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "ec_video_performance_opt"
            if (r0 == 0) goto L73
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L41
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L41
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r2 = r4.intValue()
            int r1 = X.C359080Dvj.LJII()
            r0 = 3
            if (r2 == r0) goto L3f
            r0 = 4
            if (r2 == r0) goto L3f
            r0 = 6
            if (r2 == r0) goto L3f
            if (r1 < r3) goto L40
        L3f:
            r5 = 1
        L40:
            return r5
        L41:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L5f
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L59
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L5a
        L59:
            r0 = r4
        L5a:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L5f:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L71
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L71:
            r0 = r4
            goto L26
        L73:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L8d
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L8d
        L8b:
            r4 = r0
            goto L2a
        L8d:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto Lab
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto La5
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto La6
        La5:
            r0 = r4
        La6:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        Lab:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L8b
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DS6.LIZ():boolean");
    }
}
