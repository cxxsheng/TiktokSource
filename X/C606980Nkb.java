package X;

import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;

/* renamed from: X.0Nkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606980Nkb {
    public static final WindowLayoutType LIZ;

    /* JADX WARN: Removed duplicated region for block: B:36:0x0086 A[PHI: r0
      0x0086: PHI (r0v17 java.lang.Object) = (r0v10 java.lang.Object), (r0v19 java.lang.Object) binds: [B:48:0x00b6, B:35:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        /*
            X.0Nkb r0 = new X.0Nkb
            r0 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "ecom_window_goods_column"
            if (r0 == 0) goto L6e
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L3c
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L3c
        L28:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2c:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L39
            com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType r0 = com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType.SINGLECOLUMN
        L36:
            X.C606980Nkb.LIZ = r0
            return
        L39:
            com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType r0 = com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType.DOUBLECOLUMN
            goto L36
        L3c:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L5a
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L54
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L55
        L54:
            r0 = r4
        L55:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L28
        L5a:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L28
        L6c:
            r0 = r4
            goto L28
        L6e:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L88
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L88
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L88
        L86:
            r4 = r0
            goto L2c
        L88:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto La6
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto La0
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto La1
        La0:
            r0 = r4
        La1:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2c
        La6:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L86
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C606980Nkb.<clinit>():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007e A[PHI: r0
      0x007e: PHI (r0v15 java.lang.Object) = (r0v8 java.lang.Object), (r0v17 java.lang.Object) binds: [B:46:0x00ae, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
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
            java.lang.String r2 = "ecom_window_goods_layout_switch_record"
            if (r0 == 0) goto L66
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L34
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L34
        L26:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2a:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto L33
            r5 = 1
        L33:
            return r5
        L34:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L52
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L4d
        L4c:
            r0 = r4
        L4d:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L26
        L52:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L26
        L64:
            r0 = r4
            goto L26
        L66:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L80
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L80
        L7e:
            r4 = r0
            goto L2a
        L80:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9e
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L98
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L99
        L98:
            r0 = r4
        L99:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2a
        L9e:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L7e
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C606980Nkb.LIZ():boolean");
    }
}
