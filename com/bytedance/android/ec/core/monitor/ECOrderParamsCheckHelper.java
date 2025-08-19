package com.bytedance.android.ec.core.monitor;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECOrderParamsCheckHelper {
    public static final ECOrderParamsCheckHelper INSTANCE = new ECOrderParamsCheckHelper();

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[PHI: r7
      0x0066: PHI (r7v0 java.lang.String) = (r7v4 java.lang.String), (r7v5 java.lang.String) binds: [B:26:0x0064, B:24:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c A[PHI: r7
      0x006c: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:28:0x006a, B:26:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkParams(java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r0 = "orderUrl"
            r10 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "fe_lynx_commerce_buynow"
            r9 = 0
            r2 = 2
            r4 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r10, r0, r9, r2, r4)
            if (r0 != 0) goto L22
            java.lang.String r0 = "ecommerce_buynow_aweme"
            boolean r0 = kotlin.text.StringsKt.contains$default(r10, r0, r9, r2, r4)
            if (r0 != 0) goto L22
            java.lang.String r0 = "ecommerce_buynow_huoshan"
            boolean r0 = kotlin.text.StringsKt.contains$default(r10, r0, r9, r2, r4)
            if (r0 != 0) goto L22
            return
        L22:
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r10)
            if (r0 == 0) goto Ldc
            android.net.Uri r3 = android.net.Uri.parse(r10)
            java.lang.String r0 = "is_cart_order"
            java.lang.String r1 = r3.getQueryParameter(r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3b
            return
        L3b:
            java.lang.String r0 = "rifle_mega_object"
            java.lang.String r1 = r3.getQueryParameter(r0)
            if (r1 == 0) goto L49
            com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils r0 = com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils.INSTANCE
            org.json.JSONObject r4 = r0.toJSONObjectOrNull(r1)
        L49:
            java.lang.String r8 = "entrance_info"
            if (r4 == 0) goto L53
            java.lang.String r0 = r4.optString(r8)
            if (r0 != 0) goto L58
        L53:
            r3.getQueryParameter(r8)
            if (r4 == 0) goto L5e
        L58:
            java.lang.String r7 = r4.optString(r8)
            if (r7 != 0) goto L66
        L5e:
            java.lang.String r0 = "cid"
            java.lang.String r7 = r3.getQueryParameter(r0)
            if (r4 == 0) goto L6c
        L66:
            java.lang.String r6 = r4.optString(r8)
            if (r6 != 0) goto L72
        L6c:
            java.lang.String r0 = "log_extra"
            java.lang.String r6 = r3.getQueryParameter(r0)
        L72:
            com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper r3 = com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper.INSTANCE
            r0 = 6
            com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam[] r4 = new com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper.CheckParam[r0]
            com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam r1 = new com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam
            java.lang.String r0 = "id"
            java.lang.String r5 = "presence"
            r1.<init>(r0, r5)
            r4[r9] = r1
            com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam r1 = new com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam
            java.lang.String r0 = "is_json_string"
            r1.<init>(r8, r0)
            r0 = 1
            r4[r0] = r1
            com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam r1 = new com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam
            java.lang.String r0 = "combo_id"
            r1.<init>(r0, r5)
            r4[r2] = r1
            com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam r2 = new com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam
            java.lang.String r1 = "combo_num"
            java.lang.String r0 = "valid_number"
            r2.<init>(r1, r0)
            r0 = 3
            r4[r0] = r2
            com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam r1 = new com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam
            java.lang.String r0 = "origin_type"
            r1.<init>(r0, r5)
            r0 = 4
            r4[r0] = r1
            com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam r1 = new com.bytedance.android.ec.core.monitor.ECSchemaCheckHelper$CheckParam
            java.lang.String r0 = "origin_id"
            r1.<init>(r0, r5)
            r0 = 5
            r4[r0] = r1
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r4)
            java.lang.String r1 = ""
            java.lang.String r0 = "order_page"
            r3.checkSchemaParams(r10, r1, r0, r2)
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r7)
            if (r0 == 0) goto Ldc
            if (r6 == 0) goto Lce
            int r0 = r6.length()
            if (r0 != 0) goto Ldc
        Lce:
            com.bytedance.android.ec.core.monitor.ECBusinessMonitor r7 = com.bytedance.android.ec.core.monitor.ECBusinessMonitor.INSTANCE
            r8 = 0
            java.lang.String r9 = "order_page"
            java.lang.String r11 = "dependency_cid_log_extra"
            java.lang.String r12 = "extra"
            java.lang.String r13 = "cid非空时log_extra字段为空"
            r7.monitorSchemaError(r8, r9, r10, r11, r12, r13)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.monitor.ECOrderParamsCheckHelper.checkParams(java.lang.String):void");
    }

    private final String mergeParams(String str, String str2) throws JSONException {
        ECMegaUrlDataUtils eCMegaUrlDataUtils = ECMegaUrlDataUtils.INSTANCE;
        JSONObject jSONObjectOrNull = eCMegaUrlDataUtils.toJSONObjectOrNull(str2);
        if (jSONObjectOrNull != null) {
            JSONObject jSONObjectOrNull2 = eCMegaUrlDataUtils.toJSONObjectOrNull(str);
            if (jSONObjectOrNull2 != null) {
                Iterator<String> itKeys = jSONObjectOrNull.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObjectOrNull2.has(next)) {
                        jSONObjectOrNull2.put(next, jSONObjectOrNull.get(next));
                    }
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077 A[PHI: r9
      0x0077: PHI (r9v0 java.lang.String) = (r9v4 java.lang.String), (r9v5 java.lang.String) binds: [B:26:0x0075, B:24:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[PHI: r9
      0x007d: PHI (r9v3 java.lang.String) = (r9v0 java.lang.String), (r9v4 java.lang.String) binds: [B:28:0x007b, B:26:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkParamsFromDetail(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.monitor.ECOrderParamsCheckHelper.checkParamsFromDetail(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
