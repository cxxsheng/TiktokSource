package X;

/* renamed from: X.0DhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350080DhD {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.bytedance.android.shopping.api.ultimate.UltimateBuyParams r6, android.net.Uri r7, boolean r8, com.bytedance.android.ec.model.order.IBuyNowQuery r9) {
        /*
            r5 = 0
            if (r9 == 0) goto Lc4
            java.lang.String r0 = "is_single_sku"
            java.lang.String r0 = r9.getQueryParam(r0)
        L9:
            r4 = 0
            boolean r3 = X.C337620D5h.LJIIJJI(r0, r4)
            if (r9 == 0) goto Lc1
            java.lang.String r0 = "ultimate_buy_ab"
            java.lang.String r0 = r9.getQueryParam(r0)
        L16:
            int r0 = X.C337620D5h.LJIILJJIL(r0, r4)
            r2 = 1
            if (r0 <= 0) goto Lbe
            r1 = 1
        L1e:
            if (r9 == 0) goto L26
            java.lang.String r0 = "ultimate_buy_version"
            java.lang.String r5 = r9.getQueryParam(r0)
        L26:
            int r0 = X.C337620D5h.LJIILJJIL(r5, r4)
            if (r0 <= 0) goto L4e
            boolean r0 = r9 instanceof com.bytedance.android.ec.model.order.IOrderSchema
            if (r0 == 0) goto L4e
            if (r3 == 0) goto L49
            if (r1 == 0) goto L4e
            java.lang.String r0 = "单sku\n极致提单\nschema升级"
        L36:
            if (r8 == 0) goto L48
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = "\n命中过缓存"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L48:
            return r0
        L49:
            if (r1 == 0) goto L4e
            java.lang.String r0 = "多sku\n极致提单\nschema升级"
            goto L36
        L4e:
            if (r6 != 0) goto L53
            java.lang.String r0 = "组件化NA\n提单"
            goto L36
        L53:
            int r0 = r6.isSingleSku()
            if (r0 != r2) goto L70
            if (r7 == 0) goto L70
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "单sku\n极致提单\nschema重构\ntype:"
            r1.append(r0)
            int r0 = r6.getUltimateBuyType()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L36
        L70:
            int r0 = r6.isSingleSku()
            if (r0 == r2) goto L8d
            if (r7 == 0) goto L8d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "多sku\n极致提单\nschema重构\ntype:"
            r1.append(r0)
            int r0 = r6.getUltimateBuyType()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L36
        L8d:
            int r0 = r6.isSingleSku()
            if (r0 != r2) goto La8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "单sku\n极致提单\n非schema重构\ntype:"
            r1.append(r0)
            int r0 = r6.getUltimateBuyType()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L36
        La8:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "多sku\n极致提单\n非schema重构\ntype:"
            r1.append(r0)
            int r0 = r6.getUltimateBuyType()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L36
        Lbe:
            r1 = 0
            goto L1e
        Lc1:
            r0 = r5
            goto L16
        Lc4:
            r0 = r5
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C350080DhD.LIZ(com.bytedance.android.shopping.api.ultimate.UltimateBuyParams, android.net.Uri, boolean, com.bytedance.android.ec.model.order.IBuyNowQuery):java.lang.String");
    }
}
