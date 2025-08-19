package X;

import com.bytedance.android.shopping.orderlist.search.starter.OrderSearchResultParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Dzq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361630Dzq {
    public static final Map<String, Object> LIZIZ(OrderSearchResultParams orderSearchResultParams) {
        String chineseKeyword;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String searchSource = null;
        if (orderSearchResultParams != null) {
            chineseKeyword = orderSearchResultParams.getChineseKeyword();
        } else {
            chineseKeyword = null;
        }
        linkedHashMap.put("keyword", chineseKeyword);
        if (orderSearchResultParams != null) {
            searchSource = orderSearchResultParams.getSearchSource();
        }
        linkedHashMap.put("search_source", searchSource);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return MapsKt__MapsKt.toMutableMap(linkedHashMap2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map LIZ(java.util.Map r3, boolean r4, org.json.JSONObject r5, java.lang.String r6, java.lang.String r7, java.util.Map r8) {
        /*
            java.lang.String r0 = "orderSearchParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "schemaParamsMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r2.putAll(r8)
            java.lang.String r1 = "page_type"
            java.lang.String r0 = "YATA_Android"
            r2.put(r1, r0)
            r0 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "query_type"
            r2.put(r0, r1)
            java.lang.String r0 = "order_search_params"
            r2.put(r0, r3)
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            r3 = 0
            if (r0 == 0) goto L85
            int r0 = com.bytedance.android.ec.core.legacy.StatusBarUtils.getStatusBarHeight(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = X.C357840Dtj.LIZLLL(r0)
            boolean r0 = r1 instanceof java.lang.Number
            if (r0 == 0) goto L85
            java.lang.Number r1 = (java.lang.Number) r1
            if (r1 == 0) goto L85
            int r0 = r1.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L85
            int r0 = r0.intValue()
        L53:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "status_bar_height"
            r2.put(r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            java.lang.String r0 = "hide_guess_you_like"
            r2.put(r0, r1)
            if (r5 == 0) goto L6b
            java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)
        L6b:
            java.lang.String r0 = "cart_track"
            r2.put(r0, r3)
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "safe_area_bottom_height"
            r2.put(r0, r1)
            java.lang.String r0 = "yata_session_id"
            r2.put(r0, r6)
            java.lang.String r0 = "bcm_chain"
            r2.put(r0, r7)
            return r2
        L85:
            r0 = 60
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C361630Dzq.LIZ(java.util.Map, boolean, org.json.JSONObject, java.lang.String, java.lang.String, java.util.Map):java.util.Map");
    }
}
