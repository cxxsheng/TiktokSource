package X;

import android.net.Uri;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0dze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075830dze {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ() {
        String jSONString;
        String jSONString2;
        Map<String, String> mallMarketingRequestQueryWithParams = C1027220cjF.LIZIZ().getMallMarketingRequestQueryWithParams("product_detail_callback_half");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mall_query_map:");
        if (mallMarketingRequestQueryWithParams != null) {
            jSONString = FormatExtensionKtKt.toJSONString(mallMarketingRequestQueryWithParams);
        } else {
            jSONString = null;
        }
        sb.append(jSONString);
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease == null) {
            strRelease = "";
        }
        log.d("EcBeforeReturnSchemaHelper", strRelease);
        if (mallMarketingRequestQueryWithParams == null || (jSONString2 = FormatExtensionKtKt.toJSONString(mallMarketingRequestQueryWithParams)) == null) {
            return "";
        }
        return jSONString2;
    }

    public static Map LIZIZ(Uri uri) {
        JSONObject jSONObject;
        JSONObject jSONObjectLJ;
        String strOptString;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("activity_info");
        if (queryParameter == null || (jSONObjectLJ = C1027390cjW.LJ(queryParameter)) == null || (strOptString = jSONObjectLJ.optString("ecom_share_track_params")) == null || (jSONObject = C1027390cjW.LJ(strOptString)) == null) {
            jSONObject = new JSONObject();
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_id", String.valueOf(jSONObject.optString("share_id", ""))), TuplesKt.to("share_content", String.valueOf(jSONObject.optString("share_content", ""))), TuplesKt.to("share_object", String.valueOf(jSONObject.optString("share_object", ""))));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.ss.android.ugc.aweme.share.command.Schema r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) throws org.json.JSONException {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "command"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "dialogType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r4 = "share_object"
            java.lang.String r5 = "share_content"
            r7 = 0
            if (r8 == 0) goto La5
            com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
            X.15nA r0 = r0.getShareService()
            org.json.JSONObject r2 = r0.LJJI(r8, r9, r10)
            if (r2 == 0) goto L9f
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = r2.optString(r0)
            java.lang.String r0 = X.C550160Lb9.LIZ(r1)
            if (r0 == 0) goto L35
            java.lang.String r0 = "share_previous_page"
            r2.put(r0, r1)
        L35:
            java.lang.String r0 = "link"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
            if (r0 == 0) goto L3f
            java.lang.String r9 = "copy"
        L3f:
            r2.put(r4, r9)
            java.lang.String r0 = "product_detail"
            r2.put(r5, r0)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            if (r0 == 0) goto L9f
            org.json.JSONObject r6 = X.C1027390cjW.LJ(r0)
            if (r6 == 0) goto L9f
        L53:
            r0 = 4
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "share_id"
            java.lang.String r3 = ""
            if (r6 == 0) goto L9d
            java.lang.String r0 = r6.optString(r1, r3)
        L60:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 0
            r2[r0] = r1
            if (r6 == 0) goto L9b
            java.lang.String r0 = r6.optString(r5, r3)
        L71:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r5, r0)
            r0 = 1
            r2[r0] = r1
            if (r6 == 0) goto L82
            java.lang.String r7 = r6.optString(r4, r3)
        L82:
            java.lang.String r0 = java.lang.String.valueOf(r7)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r4, r0)
            r0 = 2
            r2[r0] = r1
            java.lang.String r0 = "dialog_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r11)
            r0 = 3
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            return r0
        L9b:
            r0 = r7
            goto L71
        L9d:
            r0 = r7
            goto L60
        L9f:
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            goto L53
        La5:
            r6 = r7
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1075830dze.LIZ(com.ss.android.ugc.aweme.share.command.Schema, java.lang.String, java.lang.String, java.lang.String):java.util.Map");
    }
}
