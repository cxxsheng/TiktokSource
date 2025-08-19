package X;

/* renamed from: X.0DAP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAP {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(androidx.fragment.app.FragmentActivity r34, com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel r35, android.view.View r36, X.C0DE8 r37, X.C339070DAw r38) {
        /*
            java.lang.String r0 = "activity"
            r1 = r34
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "viewModel"
            r2 = r35
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "view"
            r3 = r36
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.getId()
            r3 = 800(0x320, double:3.953E-321)
            boolean r0 = X.C322300CdV.LIZ(r0, r3)
            if (r0 != 0) goto Ld8
            r3 = r37
            if (r3 == 0) goto Ld8
            com.bytedance.android.ec.model.inflowfeed.Promotion r0 = r3.LJFF()
            if (r0 == 0) goto Ld8
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = r0.getPromotionInfo()
            if (r0 == 0) goto Ld8
            com.bytedance.android.ec.sdk.ECSdk r5 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.IEShoppingService> r4 = com.bytedance.android.shopping.api.IEShoppingService.class
            java.lang.Object r4 = r5.getService(r4)
            com.bytedance.android.shopping.api.IEShoppingService r4 = (com.bytedance.android.shopping.api.IEShoppingService) r4
            if (r4 == 0) goto Ld8
            com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service r28 = r4.getAnchorV3Service()
            if (r28 == 0) goto Ld8
            com.bytedance.android.shopping.sameproduct.model.SameProductPageParams r4 = r2.b
            com.bytedance.android.ec.model.order.ECOrderTrackerData r9 = new com.bytedance.android.ec.model.order.ECOrderTrackerData
            r16 = 0
            if (r4 == 0) goto Le5
            java.lang.String r10 = r4.getEntranceInfo()
            java.lang.String r11 = r4.getEnterFrom()
            if (r11 != 0) goto L57
        L55:
            java.lang.String r11 = ""
        L57:
            if (r4 == 0) goto Ldc
            java.lang.Integer r12 = r4.getFollowStatus()
            java.lang.String r13 = r4.getAuthorId()
            java.lang.String r14 = r4.getSecAuthorId()
            java.lang.String r15 = r4.getVideoId()
            java.lang.String r16 = r4.getEcomEntranceForm()
        L6d:
            r17 = 0
            if (r4 == 0) goto Ld9
            boolean r5 = r4.isFromFlowGuessULike()
            r4 = 1
            if (r5 != r4) goto Ld9
            r24 = 1
        L7a:
            r18 = r17
            r19 = r17
            r20 = r17
            r21 = r17
            r22 = r17
            r23 = r17
            r25 = r17
            r26 = r17
            r27 = r17
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            com.bytedance.android.ec.model.order.ProductPurchaseInfo r31 = new com.bytedance.android.ec.model.order.ProductPurchaseInfo
            java.lang.String r16 = "product_flow_page"
            kotlin.jvm.internal.ALambdaS281S0300000_7 r7 = new kotlin.jvm.internal.ALambdaS281S0300000_7
            r4 = 65
            r7.<init>(r0, r1, r2, r4)
            kotlin.jvm.internal.ALambdaS281S0300000_7 r6 = new kotlin.jvm.internal.ALambdaS281S0300000_7
            r4 = 66
            r6.<init>(r0, r1, r2, r4)
            com.bytedance.android.ec.model.sku.SkuRestoreState r5 = r2.j
            kotlin.jvm.internal.ALambdaS891S0100000_7 r4 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r8 = 454(0x1c6, float:6.36E-43)
            r4.<init>(r2, r8)
            com.bytedance.android.shopping.sameproduct.model.SameProductPageParams r8 = r2.b
            java.lang.String r2 = r2.k
            java.lang.String r22 = X.C0DAL.LIZ(r8, r3, r2)
            r14 = 1
            r13 = r31
            r15 = r0
            r17 = r17
            r18 = r7
            r19 = r6
            r20 = r5
            r21 = r4
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r37 = 184(0xb8, float:2.58E-43)
            r35 = r38
            r30 = r9
            r32 = r17
            r33 = r17
            r34 = r17
            r36 = r17
            r38 = r17
            r29 = r1
            com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service.DefaultImpls.jumpToPlaceOrder$default(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
        Ld8:
            return
        Ld9:
            r24 = 0
            goto L7a
        Ldc:
            r12 = r16
            r13 = r16
            r14 = r16
            r15 = r16
            goto L6d
        Le5:
            r10 = r16
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DAP.LIZ(androidx.fragment.app.FragmentActivity, com.bytedance.android.shopping.sameproduct.viewmodel.SameProductViewModel, android.view.View, X.0DE8, X.0DAw):void");
    }
}
