package com.bytedance.android.ec.core.opt.ab;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;

/* loaded from: classes.dex */
public final class ShoppingAbilitiesAB {
    public static final ShoppingAbilitiesAB INSTANCE = new ShoppingAbilitiesAB();

    public static final int getOPEN_PRODUCT_DETAIL() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("shopping_abilities_open_product_detail", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("shopping_abilities_open_product_detail", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("shopping_abilities_open_product_detail", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final int getOPEN_SKU() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("shopping_abilities_open_sku", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("shopping_abilities_open_sku", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("shopping_abilities_open_sku", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[PHI: r0
      0x007c: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ac, B:31:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getADD_CART_DIRECTLY() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "shopping_abilities_add_cart_directly"
            if (r0 == 0) goto L64
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L32
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L32
        L27:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2b:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L32:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L50
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4b
        L4a:
            r0 = r3
        L4b:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L27
        L50:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L27
        L62:
            r0 = r3
            goto L27
        L64:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7e
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7e
        L7c:
            r3 = r0
            goto L2b
        L7e:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9c
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L97
        L96:
            r0 = r3
        L97:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2b
        L9c:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7c
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB.getADD_CART_DIRECTLY():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[PHI: r0
      0x007c: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ac, B:31:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getENTER_CART() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "shopping_abilities_enter_cart"
            if (r0 == 0) goto L64
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L32
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L32
        L27:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2b:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L32:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L50
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4b
        L4a:
            r0 = r3
        L4b:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L27
        L50:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L27
        L62:
            r0 = r3
            goto L27
        L64:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7e
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7e
        L7c:
            r3 = r0
            goto L2b
        L7e:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9c
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L97
        L96:
            r0 = r3
        L97:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2b
        L9c:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7c
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB.getENTER_CART():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[PHI: r0
      0x007c: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ac, B:31:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getOPEN_IM() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "shopping_abilities_open_im"
            if (r0 == 0) goto L64
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L32
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L32
        L27:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2b:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L32:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L50
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4b
        L4a:
            r0 = r3
        L4b:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L27
        L50:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L27
        L62:
            r0 = r3
            goto L27
        L64:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7e
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7e
        L7c:
            r3 = r0
            goto L2b
        L7e:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9c
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L97
        L96:
            r0 = r3
        L97:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2b
        L9c:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7c
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB.getOPEN_IM():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[PHI: r0
      0x007c: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ac, B:31:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getPDP_COLLECT() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "shopping_abilities_pdp_collect"
            if (r0 == 0) goto L64
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L32
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L32
        L27:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2b:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L32:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L50
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4b
        L4a:
            r0 = r3
        L4b:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L27
        L50:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L27
        L62:
            r0 = r3
            goto L27
        L64:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7e
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7e
        L7c:
            r3 = r0
            goto L2b
        L7e:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9c
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L97
        L96:
            r0 = r3
        L97:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2b
        L9c:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7c
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB.getPDP_COLLECT():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[PHI: r0
      0x007c: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:44:0x00ac, B:31:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getPDP_SHARE() {
        /*
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r4 = 1
            java.lang.String r2 = "shopping_abilities_pdp_share"
            if (r0 == 0) goto L64
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L32
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L32
        L27:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L2b:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            return r0
        L32:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L50
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L4b
        L4a:
            r0 = r3
        L4b:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L27
        L50:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L27
        L62:
            r0 = r3
            goto L27
        L64:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L7e
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L7e
        L7c:
            r3 = r0
            goto L2b
        L7e:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L9c
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L97
        L96:
            r0 = r3
        L97:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2b
        L9c:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L7c
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB.getPDP_SHARE():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[PHI: r0
      0x0085: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:48:0x00b5, B:35:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean enablePdpPreload() {
        /*
            r6 = this;
            int r0 = getOPEN_PRODUCT_DETAIL()
            r5 = 0
            r4 = 1
            if (r0 != r4) goto L3a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            java.lang.String r2 = "shopping_abilities_preload_product_detail"
            if (r0 == 0) goto L6d
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L3b
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L3b
        L2d:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
        L31:
            java.lang.Number r3 = (java.lang.Number) r3
            int r0 = r3.intValue()
            if (r0 != r4) goto L3a
            r5 = 1
        L3a:
            return r5
        L3b:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L59
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L53
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L54
        L53:
            r0 = r3
        L54:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L2d
        L59:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L2d
        L6b:
            r0 = r3
            goto L2d
        L6d:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L87
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L87
        L85:
            r3 = r0
            goto L31
        L87:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto La5
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto La0
        L9f:
            r0 = r3
        La0:
            java.lang.Object r3 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r3)
            goto L31
        La5:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.getValue(r2, r3, r4)
            if (r0 != 0) goto L85
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB.enablePdpPreload():boolean");
    }
}
