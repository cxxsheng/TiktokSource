package X;

import org.json.JSONObject;

/* renamed from: X.1GlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345861GlR extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("open_product_detail");

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        this.LIZ.logE(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069 A[PHI: r5
      0x0069: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:20:0x0066, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC624930OWi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r14, org.json.JSONObject r15, java.lang.Object r16, X.InterfaceC623520OQx r17, X.InterfaceC2346711Gmo r18) {
        /*
            r13 = this;
            org.json.JSONObject r15 = (org.json.JSONObject) r15
            r3 = r14
            if (r3 == 0) goto L6b
            if (r15 == 0) goto L6b
            java.lang.String r0 = "room_id"
            java.lang.String r0 = r15.optString(r0)
            java.lang.String r4 = com.bytedance.android.ec.core.utils.StringUtilsKt.takeIfNotEmpty(r0)
            com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils r2 = com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils.INSTANCE
            java.lang.String r0 = "extra"
            java.lang.String r0 = r15.optString(r0)
            org.json.JSONObject r1 = r2.toJSONObjectOrNull(r0)
            r7 = 0
            if (r1 == 0) goto L65
            java.lang.String r0 = "promotion_id"
            java.lang.String r0 = r1.optString(r0)
            if (r0 == 0) goto L65
            java.lang.String r5 = com.bytedance.android.ec.core.utils.StringUtilsKt.takeIfNotEmpty(r0)
        L2c:
            java.lang.String r0 = "request_additions"
            java.lang.String r0 = r1.optString(r0)
            if (r0 == 0) goto L69
            java.lang.String r10 = com.bytedance.android.ec.core.utils.StringUtilsKt.takeIfNotEmpty(r0)
        L38:
            java.lang.String r0 = "btm"
            java.lang.String r1 = r15.optString(r0)
            java.lang.String r0 = "btm_page_id"
            java.lang.String r0 = r15.optString(r0)
            com.bytedance.android.btm.api.model.PageFinder r0 = com.bytedance.android.btm.api.model.PageFinder.via(r0)
            com.bytedance.android.btm.api.model.BtmModel r11 = com.bytedance.android.ec.core.utils.BtmUtilsKt.LIZLLL(r0, r1)
            java.lang.String r0 = "passthrough_params"
            java.lang.String r0 = r15.optString(r0)
            if (r0 == 0) goto L63
            org.json.JSONObject r9 = r2.toJSONObjectOrNull(r0)
        L58:
            X.0OVw r12 = new X.0OVw
            r12.<init>()
            r6 = r5
            r8 = r7
            com.bytedance.android.livesdk.livecommerce.iron.navigate.IronNavigator.LJFF(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        L63:
            r9 = r7
            goto L58
        L65:
            r5 = r7
            if (r1 == 0) goto L69
            goto L2c
        L69:
            r10 = r7
            goto L38
        L6b:
            java.lang.String r1 = "context or params is null"
            r2 = r18
            if (r2 == 0) goto L75
            r0 = 0
            r2.onFail(r0, r1)
        L75:
            r13.logE(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2345861GlR.LIZ(android.content.Context, java.lang.Object, java.lang.Object, X.0OQx, X.1Gmo):void");
    }
}
