package X;

import com.bytedance.router.interceptor.IBizRouteInterceptorProvider;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0j3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270480j3b {
    public static final Map<String, IBizRouteInterceptorProvider> LIZ = new HashMap();
    public static volatile boolean LIZIZ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0015 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.app.experiment.SmartRouterInterceptorOptExp.LIZIZ
            java.lang.Object r4 = r0.getValue()
            java.lang.String[] r4 = (java.lang.String[]) r4
            int r3 = r4.length
            r2 = 0
        La:
            if (r2 >= r3) goto La6
            r1 = r4[r2]
            int r0 = r1.hashCode()
            switch(r0) {
                case -1665624867: goto L18;
                case -1001735703: goto L23;
                case -906336856: goto L2e;
                case -880945529: goto L39;
                case -493561241: goto L44;
                case -94598986: goto L4f;
                case 377391209: goto L5a;
                case 469921128: goto L65;
                case 1255583330: goto L70;
                case 1435311181: goto L7b;
                case 1525627733: goto L86;
                case 2099257419: goto L91;
                default: goto L15;
            }
        L15:
            int r2 = r2 + 1
            goto La
        L18:
            java.lang.String r0 = "microapp"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0j3d r5 = new com.bytedance.router.interceptor.IBizRouteInterceptorProvider() { // from class: X.0j3d
                static {
                    /*
                        X.0j3d r0 = new X.0j3d
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0j3d) X.0j3d.LIZ X.0j3d
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270500j3d.<clinit>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.lang.String name() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "MiniAppInterceptorProvider"
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270500j3d.name():java.lang.String");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270500j3d.<init>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.util.List<com.bytedance.router.interceptor.IInterceptor> getBizInterceptorList() {
                    /*
                        r1 = this;
                        r0 = 0
                        com.ss.android.ugc.aweme.services.IMainService r0 = com.ss.android.ugc.aweme.services.MainServiceImpl.createIMainServicebyMonsterPlugin(r0)
                        com.bytedance.router.interceptor.IInterceptor r0 = r0.getMiniAppInterceptor()
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270500j3d.getBizInterceptorList():java.util.List");
                }
            }
            goto L9b
        L23:
            java.lang.String r0 = "lynxview_popup"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0j3e r5 = new com.bytedance.router.interceptor.IBizRouteInterceptorProvider() { // from class: X.0j3e
                static {
                    /*
                        X.0j3e r0 = new X.0j3e
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0j3e) X.0j3e.LIZ X.0j3e
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270510j3e.<clinit>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.lang.String name() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "RouterOpenServiceInterceptorProvider"
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270510j3e.name():java.lang.String");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270510j3e.<init>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.util.List<com.bytedance.router.interceptor.IInterceptor> getBizInterceptorList() {
                    /*
                        r1 = this;
                        r0 = 0
                        com.ss.android.ugc.aweme.services.IMainService r0 = com.ss.android.ugc.aweme.services.MainServiceImpl.createIMainServicebyMonsterPlugin(r0)
                        com.bytedance.router.interceptor.IInterceptor r0 = r0.getRouterOpenServiceInterceptor()
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270510j3e.getBizInterceptorList():java.util.List");
                }
            }
            goto L9b
        L2e:
            java.lang.String r0 = "search"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0gxU r5 = new com.bytedance.router.interceptor.IBizRouteInterceptorProvider() { // from class: X.0gxU
                static {
                    /*
                        X.0gxU r0 = new X.0gxU
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0gxU) X.0gxU.LIZ X.0gxU
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1189810gxU.<clinit>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.lang.String name() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "SearchInterceptor"
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1189810gxU.name():java.lang.String");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1189810gxU.<init>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.util.List<com.bytedance.router.interceptor.IInterceptor> getBizInterceptorList() {
                    /*
                        r3 = this;
                        r0 = 1
                        com.bytedance.router.interceptor.IInterceptor[] r2 = new com.bytedance.router.interceptor.IInterceptor[r0]
                        com.ss.android.ugc.aweme.search.interceptor.SearchInterceptor r1 = new com.ss.android.ugc.aweme.search.interceptor.SearchInterceptor
                        r1.<init>()
                        r0 = 0
                        r2[r0] = r1
                        java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r2)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1189810gxU.getBizInterceptorList():java.util.List");
                }
            }
            goto L9b
        L39:
            java.lang.String r0 = "polaris/proxy"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0j3e r5 = X.C1270510j3e.LIZ
            goto L9b
        L44:
            java.lang.String r0 = "playlet"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0j3c r5 = new com.bytedance.router.interceptor.IBizRouteInterceptorProvider() { // from class: X.0j3c
                static {
                    /*
                        X.0j3c r0 = new X.0j3c
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0j3c) X.0j3c.LIZ X.0j3c
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270490j3c.<clinit>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.lang.String name() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "PlayletVideoInterceptorProvider"
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270490j3c.name():java.lang.String");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270490j3c.<init>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.util.List<com.bytedance.router.interceptor.IInterceptor> getBizInterceptorList() {
                    /*
                        r2 = this;
                        com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider r0 = com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider.INSTANCE
                        r0.getClass()
                        java.lang.Class<com.ss.android.ugc.aweme.playlet.service.IPlayletVideoInterceptorService> r1 = com.ss.android.ugc.aweme.playlet.service.IPlayletVideoInterceptorService.class
                        r0 = 0
                        java.lang.Object r1 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r1, r0)
                        if (r1 != 0) goto L12
                        com.ss.android.ugc.aweme.router.PlayletVideoInterceptor r1 = com.ss.android.ugc.aweme.router.PlayletVideoInterceptor.LIZ()
                    L12:
                        java.lang.String r0 = "getService(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270490j3c.getBizInterceptorList():java.util.List");
                }
            }
            goto L9b
        L4f:
            java.lang.String r0 = "microgame"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0j3d r5 = X.C1270500j3d.LIZ
            goto L9b
        L5a:
            java.lang.String r0 = "ec_search"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0gxT r5 = new com.bytedance.router.interceptor.IBizRouteInterceptorProvider() { // from class: X.0gxT
                static {
                    /*
                        X.0gxT r0 = new X.0gxT
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0gxT) X.0gxT.LIZ X.0gxT
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1189800gxT.<clinit>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.lang.String name() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "ECSearchInterceptorProvider"
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1189800gxT.name():java.lang.String");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1189800gxT.<init>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.util.List<com.bytedance.router.interceptor.IInterceptor> getBizInterceptorList() {
                    /*
                        r1 = this;
                        com.ss.android.ugc.aweme.search.common.ICommonSearchService$Companion r0 = com.ss.android.ugc.aweme.search.common.ICommonSearchService.LIZ
                        com.ss.android.ugc.aweme.search.common.ICommonSearchService r0 = com.ss.android.ugc.aweme.search.common.ICommonSearchService.Companion.LIZ(r0)
                        com.ss.android.ugc.aweme.search.common.impl.ECSearchInterceptor r0 = r0.LJ()
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1189800gxT.getBizInterceptorList():java.util.List");
                }
            }
            goto L9b
        L65:
            java.lang.String r0 = "webcast_lynxview"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0j3e r5 = X.C1270510j3e.LIZ
            goto L9b
        L70:
            java.lang.String r0 = "nativemall/wholepage"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0hmD r5 = new com.bytedance.router.interceptor.IBizRouteInterceptorProvider() { // from class: X.0hmD
                static {
                    /*
                        X.0hmD r0 = new X.0hmD
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0hmD) X.0hmD.LIZ X.0hmD
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1221260hmD.<clinit>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.lang.String name() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "NativeMallInterceptorProvider"
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1221260hmD.name():java.lang.String");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1221260hmD.<init>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.util.List<com.bytedance.router.interceptor.IInterceptor> getBizInterceptorList() {
                    /*
                        r1 = this;
                        r0 = 0
                        com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService.createICommerceServicebyMonsterPlugin(r0)
                        com.bytedance.router.interceptor.IInterceptor r0 = r0.nativeMallInterceptor()
                        if (r0 == 0) goto L11
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        if (r0 != 0) goto L15
                    L11:
                        java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
                    L15:
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1221260hmD.getBizInterceptorList():java.util.List");
                }
            }
            goto L9b
        L7b:
            java.lang.String r0 = "webcast_webview"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0j3e r5 = X.C1270510j3e.LIZ
            goto L9b
        L86:
            java.lang.String r0 = "studio/create"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0j3a r5 = new com.bytedance.router.interceptor.IBizRouteInterceptorProvider() { // from class: X.0j3a
                static {
                    /*
                        X.0j3a r0 = new X.0j3a
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0j3a) X.0j3a.LIZ X.0j3a
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270470j3a.<clinit>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.lang.String name() {
                    /*
                        r1 = this;
                        java.lang.String r0 = "RecordPermissionInterceptorProvider"
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270470j3a.name():java.lang.String");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270470j3a.<init>():void");
                }

                @Override // com.bytedance.router.interceptor.IBizRouteInterceptorProvider
                public final java.util.List<com.bytedance.router.interceptor.IInterceptor> getBizInterceptorList() {
                    /*
                        r2 = this;
                        com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService r0 = com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl.LJJJJZI()
                        X.0l1t r1 = r0.LJJJJIZL()
                        java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.router.interceptor.IInterceptor"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1270470j3a.getBizInterceptorList():java.util.List");
                }
            }
            goto L9b
        L91:
            java.lang.String r0 = "life_search"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L15
            X.0gxU r5 = X.C1189810gxU.LIZ
        L9b:
            if (r5 == 0) goto L15
            java.util.Map<java.lang.String, com.bytedance.router.interceptor.IBizRouteInterceptorProvider> r0 = X.C1270480j3b.LIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r1, r5)
            goto L15
        La6:
            r0 = 1
            X.C1270480j3b.LIZIZ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1270480j3b.LIZ():void");
    }
}
