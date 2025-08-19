package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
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

/* renamed from: X.0DAK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DAK {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(C0DE8 anchorInflowFeedItem) throws JSONException {
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        boolean z = anchorInflowFeedItem.LJIJJLI;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            jSONObject.put("ecom_group_type", "product_card");
            jSONObject.put("module_label", "guess_you_like_product");
        } else {
            jSONObject.put("ecom_group_type", UGCMonitor.TYPE_VIDEO);
        }
        jSONObject.put("inflow_product_card_mode", anchorInflowFeedItem.LJJIIJZLJL);
        jSONObject.put("carrier_type", "product_flow_page");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static String LJ(String str) {
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (jSONObjectOrNull == null) {
            return null;
        }
        JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(jSONObjectOrNull.optString("entrance_info"));
        if (jSONObjectOrNull2 != null) {
            jSONObjectOrNull2.put("ecom_group_type", "product_card");
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull2);
        }
        jSONObjectOrNull.put("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOrNull);
    }

    public static boolean LJFF(String str) {
        JSONObject jSONObjectOrNull;
        if (str != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str)) != null && Intrinsics.areEqual(jSONObjectOrNull.optString("module_label"), "guess_you_like_product") && jSONObjectOrNull.optBoolean("is_product_flow_page")) {
            return true;
        }
        return false;
    }

    public static String LIZJ(C0DE8 c0de8, String schema) {
        String enterFrom;
        String strOptString;
        ProductFeedViewModel productFeedViewModel;
        AnchorV3Param anchorV3ParamAl1;
        String entranceInfo;
        JSONObject jSONObjectOrNull;
        ProductFeedViewModel productFeedViewModel2;
        AnchorV3Param anchorV3ParamAl12;
        ECLogExtraData logExtraData;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        builderBuildUpon.appendQueryParameter("entrance_location", "product_flow_page_store_card");
        if (c0de8 == null || (productFeedViewModel2 = c0de8.LJIJ) == null || (anchorV3ParamAl12 = productFeedViewModel2.al1()) == null || (logExtraData = anchorV3ParamAl12.getLogExtraData()) == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
            enterFrom = "";
        }
        builderBuildUpon.appendQueryParameter("store_source_page", enterFrom);
        if (c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (entranceInfo = anchorV3ParamAl1.getEntranceInfo()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            strOptString = jSONObjectOrNull.optString("source_method", "");
        } else {
            strOptString = null;
        }
        builderBuildUpon.appendQueryParameter("store_source_method", strOptString);
        builderBuildUpon.appendQueryParameter("store_group_type", UGCMonitor.TYPE_VIDEO);
        builderBuildUpon.appendQueryParameter("store_type", "shop");
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZLLL(PromotionProductStruct promotionProductStruct, AnchorV3Param anchorV3Param, boolean z) throws JSONException {
        String entranceInfo;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "promotionProductStruct");
        Object objPut = null;
        if (anchorV3Param != null && (entranceInfo = anchorV3Param.getEntranceInfo()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            if (z) {
                jSONObjectOrNull.put("ecom_group_type", "product_card");
                jSONObjectOrNull.put("module_label", "guess_you_like_product");
            } else {
                jSONObjectOrNull.put("ecom_group_type", UGCMonitor.TYPE_VIDEO);
            }
            PromotionProductBaseStruct baseInfo = promotionProductStruct.getBaseInfo();
            if (baseInfo != null) {
                objPut = baseInfo.getPromotionId();
            }
            objPut = jSONObjectOrNull.put("promotion_id", objPut);
        }
        return String.valueOf(objPut);
    }

    public static String LIZIZ(C0DE8 c0de8, String str, AnchorV3Param anchorV3Param) throws JSONException {
        boolean z;
        PromotionProductStruct promotionInfo;
        AnchorV3Param anchorV3ParamAl1;
        String authorId;
        String str2;
        AnchorV3Param anchorV3ParamAl12;
        PromotionProductExtraStruct extraInfo;
        String entranceInfo;
        JSONObject jSONObjectOrNull;
        Iterator<String> itKeys;
        ECLogExtraData logExtraData;
        ProductFeedViewModel productFeedViewModel;
        ProductFeedViewModel productFeedViewModel2;
        String strLIZ;
        String str3;
        Integer numValueOf;
        String strLIZJ;
        List listSplit$default;
        C0DBP c0dbpLIZLLL;
        Promotion promotionLJFF;
        JSONObject jSONObject = new JSONObject();
        if (c0de8 != null) {
            z = c0de8.LJIJJLI;
        } else {
            z = false;
        }
        String inflowRecommendType = null;
        if (c0de8 != null && (promotionLJFF = c0de8.LJFF()) != null) {
            promotionInfo = promotionLJFF.getPromotionInfo();
        } else {
            promotionInfo = null;
        }
        if (z) {
            jSONObject.put("module_label", "guess_you_like_product");
            if (c0de8 != null && (c0dbpLIZLLL = c0de8.LIZLLL()) != null) {
                strLIZ = c0dbpLIZLLL.LIZ();
            } else {
                strLIZ = null;
            }
            jSONObject.put("recommend_info", strLIZ);
            if (c0de8 != null) {
                str3 = c0de8.LJIJJ;
            } else {
                str3 = null;
            }
            jSONObject.put("request_id", str3);
            if (c0de8 != null) {
                numValueOf = Integer.valueOf(c0de8.LJIL);
            } else {
                numValueOf = null;
            }
            jSONObject.put("display_rank", numValueOf);
            if (c0de8 != null) {
                strLIZJ = c0de8.LIZJ();
            } else {
                strLIZJ = null;
            }
            jSONObject.put("ecom_type", strLIZJ);
            jSONObject.put("is_product_flow_page", true);
            jSONObject.put("ecom_group_type", "product_card");
            ArrayList arrayList = new ArrayList();
            if (StringUtilsKt.isNonNullOrEmpty(str) && str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            if (!arrayList.contains("1064")) {
                arrayList.add("1061");
            }
            jSONObject.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        } else {
            jSONObject.put("ecom_group_type", UGCMonitor.TYPE_VIDEO);
        }
        if ((c0de8 == null || (productFeedViewModel2 = c0de8.LJIJ) == null || (anchorV3ParamAl1 = productFeedViewModel2.al1()) == null) && (anchorV3ParamAl1 = anchorV3Param) == null) {
            authorId = null;
        } else {
            authorId = anchorV3ParamAl1.getAuthorId();
        }
        jSONObject.put("author_id", authorId);
        if (c0de8 != null) {
            str2 = c0de8.LJJIIJZLJL;
        } else {
            str2 = null;
        }
        jSONObject.put("inflow_product_card_mode", str2);
        if (((c0de8 != null && (productFeedViewModel = c0de8.LJIJ) != null && (anchorV3ParamAl12 = productFeedViewModel.al1()) != null) || (anchorV3ParamAl12 = anchorV3Param) != null) && (logExtraData = anchorV3ParamAl12.getLogExtraData()) != null) {
            inflowRecommendType = logExtraData.getInflowRecommendType();
        }
        jSONObject.put("inflow_recommend_type", inflowRecommendType);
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
