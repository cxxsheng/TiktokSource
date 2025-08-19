package X;

/* renamed from: X.0Dzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361660Dzt {
    /* JADX WARN: Removed duplicated region for block: B:30:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map LIZ(com.bytedance.android.shopping.orderlist.list.starter.OrderListParams r7, org.json.JSONObject r8, java.lang.String r9, java.lang.String r10, java.lang.Boolean r11, int r12) {
        /*
            java.lang.String r5 = "a1.b6871.c0.d0"
            java.lang.String r4 = "btm"
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            if (r7 == 0) goto L14
            java.util.Map r0 = r7.getSchemaParamsMap()
            if (r0 == 0) goto L14
            r2.putAll(r0)
        L14:
            java.lang.String r1 = "page_type"
            java.lang.String r0 = "YATA_Android"
            r2.put(r1, r0)
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "query_type"
            r2.put(r0, r1)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            java.lang.String r0 = "tab"
            r3.put(r0, r1)
            if (r7 == 0) goto L40
            java.lang.String r1 = r7.isNewEntryFromMall()
            if (r1 == 0) goto L40
            java.lang.String r0 = "is_new_entry_from_mall"
            r3.put(r0, r1)
        L40:
            java.lang.String r0 = "is_first_enter"
            r3.put(r0, r11)
            java.lang.String r0 = "order_list_params"
            r2.put(r0, r3)
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r6 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            android.content.Context r0 = r6.getApplicationContext()
            r3 = 0
            if (r0 == 0) goto Lda
            int r0 = com.bytedance.android.ec.core.legacy.StatusBarUtils.getStatusBarHeight(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics r0 = com.bytedance.android.shopping.orderlist.common.controller.OrderCommonPageConfig.LIZ()
            float r0 = com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt.slcPxToDpFloat(r1, r0)
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            boolean r0 = r1 instanceof java.lang.Number
            if (r0 == 0) goto Lda
            if (r1 == 0) goto Lda
            int r0 = r1.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto Lda
            int r0 = r0.intValue()
        L7b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "status_bar_height"
            r2.put(r0, r1)
            if (r7 == 0) goto Ld8
            boolean r0 = r7.isHideGul()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L8e:
            boolean r0 = X.C337620D5h.LJIIIIZZ(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "hide_guess_you_like"
            r2.put(r0, r1)
            if (r8 == 0) goto Ld6
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r8)
        La1:
            java.lang.String r0 = "cart_track"
            r2.put(r0, r1)
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "safe_area_bottom_height"
            r2.put(r0, r1)
            java.lang.String r0 = "bcm_chain"
            r2.put(r0, r10)
            java.lang.String r0 = "yata_session_id"
            r2.put(r0, r9)
            r2.put(r4, r5)
            java.lang.Float r1 = r6.getCurrentFontScale()
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = X.C337620D5h.LIZLLL(r0, r1)
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "system_font_scale"
            r2.put(r0, r1)
            java.lang.String r0 = "from_source"
            r2.put(r0, r3)
            return r2
        Ld6:
            r1 = r3
            goto La1
        Ld8:
            r0 = r3
            goto L8e
        Lda:
            r0 = 60
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C361660Dzt.LIZ(com.bytedance.android.shopping.orderlist.list.starter.OrderListParams, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.Boolean, int):java.util.Map");
    }
}
