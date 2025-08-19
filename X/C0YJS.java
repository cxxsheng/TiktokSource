package X;

/* renamed from: X.0YJS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YJS {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZ(org.json.JSONObject r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13) {
        /*
            r0 = r13 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r13 & 2
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r0 = r13 & 4
            if (r0 == 0) goto L10
            r5 = r1
        L10:
            r0 = r13 & 8
            if (r0 == 0) goto L15
            r6 = r1
        L15:
            r0 = r13 & 16
            if (r0 == 0) goto L1a
            r7 = r1
        L1a:
            r0 = r13 & 32
            if (r0 == 0) goto L1f
            r8 = r1
        L1f:
            r0 = r13 & 64
            if (r0 == 0) goto L24
            r9 = r1
        L24:
            r0 = r13 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L29
            r10 = r1
        L29:
            r0 = r13 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L2e
            r11 = r1
        L2e:
            r0 = r13 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L33
            r12 = r1
        L33:
            if (r3 != 0) goto L3a
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
        L3a:
            java.lang.String r0 = "search_id"
            r3.putOpt(r0, r4)
            java.lang.String r0 = "pipeline_version"
            r3.putOpt(r0, r5)
            X.1IUN r0 = X.C1IUN.LIZJ
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.LLIIIILZ()
            if (r0 == 0) goto Lb2
            java.lang.String r2 = r0.getEcommercePassThroughParams()
            if (r2 == 0) goto L58
            int r0 = r2.length()
            if (r0 != 0) goto L7c
        L58:
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r0 = r0.LJLIL()
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r2 = r0.LJLIL()
        L73:
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.bean.ECSearchParam"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            java.lang.String r2 = r2.getPassThroughParams()
        L7c:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r2)
            if (r0 == 0) goto L87
            java.lang.String r0 = "search_passthrough_params"
            r3.putOpt(r0, r2)
        L87:
            java.lang.String r0 = "list_item_id"
            r3.putOpt(r0, r7)
            java.lang.String r0 = "search_result_id"
            r3.putOpt(r0, r6)
            java.lang.String r0 = "previous_page"
            r3.putOpt(r0, r8)
            java.lang.String r0 = "search_jump"
            r3.putOpt(r0, r9)
            java.lang.String r0 = "search_enter_from_merge"
            r3.putOpt(r0, r10)
            java.lang.String r0 = "log_extra"
            r3.putOpt(r0, r1)
            java.lang.String r0 = "value"
            r3.putOpt(r0, r11)
            java.lang.String r0 = "is_ad"
            r3.putOpt(r0, r12)
            return r3
        Lb0:
            r2 = r1
            goto L73
        Lb2:
            r2 = r1
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YJS.LIZ(org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):org.json.JSONObject");
    }
}
