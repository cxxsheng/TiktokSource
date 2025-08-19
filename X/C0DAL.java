package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.sameproduct.model.SameProductPageParams;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DAL, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAL {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(SameProductPageParams sameProductPageParams, C0DE8 c0de8, String str) throws JSONException {
        boolean z;
        PromotionProductStruct promotionInfo;
        Integer numValueOf;
        PromotionProductExtraStruct extraInfo;
        String entranceInfo;
        JSONObject jSONObjectOrNull;
        Iterator<String> itKeys;
        String strLIZ;
        String str2;
        List listSplit$default;
        C0DBP c0dbpLIZLLL;
        Promotion promotionLJFF;
        JSONObject jSONObject = new JSONObject();
        if (c0de8 != null) {
            z = c0de8.LJIJJLI;
        } else {
            z = false;
        }
        String authorId = null;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null) {
            promotionInfo = promotionLJFF.getPromotionInfo();
        } else {
            promotionInfo = null;
        }
        jSONObject.put("inflow_landing_page_type", "product_inflow_similar_tab");
        if (c0de8 != null) {
            numValueOf = Integer.valueOf(c0de8.LJIL);
        } else {
            numValueOf = null;
        }
        jSONObject.put("display_rank", numValueOf);
        if (z) {
            jSONObject.put("module_label", "guess_you_like_product");
            if (c0de8 != null && (c0dbpLIZLLL = c0de8.LIZLLL()) != null) {
                strLIZ = c0dbpLIZLLL.LIZ();
            } else {
                strLIZ = null;
            }
            jSONObject.put("recommend_info", strLIZ);
            if (c0de8 != null) {
                str2 = c0de8.LJIJJ;
            } else {
                str2 = null;
            }
            jSONObject.put("request_id", str2);
            jSONObject.put("ecom_group_type", "product_card");
            ArrayList arrayList = new ArrayList();
            if (StringUtilsKt.isNonNullOrEmpty(str) && str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            if (sameProductPageParams != null && sameProductPageParams.isFromFlowGuessULike()) {
                jSONObject.put("from_product_module_label", "guess_you_like_product");
            }
            arrayList.add("1061");
            jSONObject.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        } else {
            if (sameProductPageParams != null && sameProductPageParams.isFromFlowGuessULike()) {
                jSONObject.put("request_id", sameProductPageParams.getMainProductRequestId());
                jSONObject.put("recommend_info", sameProductPageParams.getMainProductRecommendInfo());
            }
            jSONObject.put("ecom_group_type", UGCMonitor.TYPE_VIDEO);
        }
        jSONObject.put("page_name", "product_flow_page");
        if (sameProductPageParams != null) {
            authorId = sameProductPageParams.getAuthorId();
        }
        jSONObject.put("author_id", authorId);
        if (promotionInfo != null && (extraInfo = promotionInfo.getExtraInfo()) != null && (entranceInfo = extraInfo.getEntranceInfo()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null && (itKeys = jSONObjectOrNull.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectOrNull.get(next));
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
