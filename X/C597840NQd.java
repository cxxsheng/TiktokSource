package X;

/* renamed from: X.0NQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597840NQd {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C597820NQb LIZ(androidx.fragment.app.Fragment r7, android.view.ViewGroup r8, com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r9, com.bytedance.android.ec.store.product.holder.LayoutTypes r10) {
        /*
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r6 = new com.ss.android.ugc.aweme.kiwi.ui.QUIManager
            r6.<init>()
            android.widget.FrameLayout r5 = new android.widget.FrameLayout
            android.content.Context r0 = r8.getContext()
            r5.<init>(r0)
            com.bytedance.android.ec.store.product.holder.LayoutTypes r0 = com.bytedance.android.ec.store.product.holder.LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE
            r2 = 100
            r1 = 5
            if (r10 != r0) goto L5e
            com.bytedance.android.shopping.store.settings.ECShopABSettings r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LIZ
            r0.getClass()
            int r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LJIIL()
            if (r0 == r1) goto L43
            int r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LJIIL()
            if (r0 == r2) goto L43
            X.0NQj r1 = r9.sl1()
            com.bytedance.android.shopping.store.slicecard.SliceItemType r0 = com.bytedance.android.shopping.store.slicecard.SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r4 = r1.LIZIZ(r0)
        L30:
            if (r4 == 0) goto L95
        L32:
            android.view.View r3 = r4.getView()
            if (r3 == 0) goto L95
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r1 = -1
            r0 = -2
            r2.<init>(r1, r0)
            r5.addView(r3, r2)
            goto L95
        L43:
            com.bytedance.android.shopping.store.lifecycle.StorePreloadLifecycle r0 = r9.M4
            if (r0 == 0) goto L53
            java.util.concurrent.ConcurrentLinkedQueue<com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo> r0 = r0.LIZ
            if (r0 == 0) goto L53
            java.lang.Object r4 = r0.poll()
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r4 = (com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo) r4
            if (r4 != 0) goto L32
        L53:
            X.0NQj r1 = r9.sl1()
            com.bytedance.android.shopping.store.slicecard.SliceItemType r0 = com.bytedance.android.shopping.store.slicecard.SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r4 = r1.LIZIZ(r0)
            goto L30
        L5e:
            com.bytedance.android.shopping.store.settings.ECShopABSettings r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LIZ
            r0.getClass()
            int r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LJIIL()
            if (r0 == r1) goto L7a
            int r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LJIIL()
            if (r0 == r2) goto L7a
            X.0NQj r1 = r9.sl1()
            com.bytedance.android.shopping.store.slicecard.SliceItemType r0 = com.bytedance.android.shopping.store.slicecard.SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r4 = r1.LIZ(r0)
            goto L30
        L7a:
            com.bytedance.android.shopping.store.lifecycle.StorePreloadLifecycle r0 = r9.M4
            if (r0 == 0) goto L8a
            java.util.concurrent.ConcurrentLinkedQueue<com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo> r0 = r0.LIZIZ
            if (r0 == 0) goto L8a
            java.lang.Object r4 = r0.poll()
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r4 = (com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo) r4
            if (r4 != 0) goto L32
        L8a:
            X.0NQj r1 = r9.sl1()
            com.bytedance.android.shopping.store.slicecard.SliceItemType r0 = com.bytedance.android.shopping.store.slicecard.SliceItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CARDPACK
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r4 = r1.LIZ(r0)
            goto L30
        L95:
            com.bytedance.android.shopping.store.hybridproduct.module.ShopSlcProductCardModuleV2 r2 = new com.bytedance.android.shopping.store.hybridproduct.module.ShopSlcProductCardModuleV2     // Catch: java.lang.Exception -> La7
            r2.<init>(r5, r9, r4, r10)     // Catch: java.lang.Exception -> La7
            android.content.Context r1 = r8.getContext()     // Catch: java.lang.Exception -> La7
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> La7
            X.C0NO8.LIZ(r6, r2, r1, r7)     // Catch: java.lang.Exception -> La7
            goto Lb6
        La7:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.sto.hyb4.hol.ECShopSlcProductCardHolderV2$Companion"
            java.lang.String r2 = "c"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lb6:
            X.0NQb r0 = new X.0NQb
            r0.<init>(r6, r5, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C597840NQd.LIZ(androidx.fragment.app.Fragment, android.view.ViewGroup, com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel, com.bytedance.android.ec.store.product.holder.LayoutTypes):X.0NQb");
    }
}
