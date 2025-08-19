package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.shopping.anchorv3.ECAnchorV3Helper;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334650CxQ {
    public static final C334650CxQ LIZ = new C334650CxQ();

    public static JSONObject LIZ(CommonMeta commonMeta, LinkedTreeMap linkedTreeMap) {
        String sourcePage;
        String adExtraData;
        String logExtra;
        ECAdLogExtra adLogExtra;
        String string;
        Long cid;
        ECAdLogExtra adLogExtra2;
        String strOptString;
        String promotionId;
        String logData;
        JSONObject jSONObjectLJIJI;
        ECAdLogExtra adLogExtra3;
        Set<Map.Entry> setEntrySet;
        String string2;
        JSONObject jSONObject = new JSONObject();
        String string3 = null;
        if (linkedTreeMap != null && (setEntrySet = linkedTreeMap.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                ECAnchorV3Helper eCAnchorV3Helper = ECAnchorV3Helper.LIZ;
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                String str = (String) key;
                Object value = entry.getValue();
                if (value != null) {
                    string2 = value.toString();
                } else {
                    string2 = null;
                }
                eCAnchorV3Helper.getClass();
                ECAnchorV3Helper.LIZ(str, string2, jSONObject);
            }
        }
        ECAnchorV3Helper eCAnchorV3Helper2 = ECAnchorV3Helper.LIZ;
        C2399551Ipq c2399551Ipq = C2399551Ipq.LIZIZ;
        if (commonMeta != null) {
            sourcePage = commonMeta.getSourcePage();
        } else {
            sourcePage = null;
        }
        String searchId = c2399551Ipq.getSearchId(sourcePage);
        eCAnchorV3Helper2.getClass();
        ECAnchorV3Helper.LIZ("search_id", searchId, jSONObject);
        if (commonMeta != null && (adLogExtra3 = commonMeta.getAdLogExtra()) != null) {
            adExtraData = adLogExtra3.getAdExtraData();
        } else {
            adExtraData = null;
        }
        ECAnchorV3Helper.LIZ("ad_extra_data", adExtraData, jSONObject);
        String strOptString2 = jSONObject.optString("log_extra");
        if (strOptString2 == null || strOptString2.length() == 0) {
            if (commonMeta == null || (adLogExtra = commonMeta.getAdLogExtra()) == null || (logExtra = adLogExtra.getLogExtra()) == null) {
                ECAdInfo latestRecommendFeedAdInfo$default = IEShoppingHostService.DefaultImpls.getLatestRecommendFeedAdInfo$default(c2399551Ipq, null, 1, null);
                if (latestRecommendFeedAdInfo$default != null) {
                    logExtra = latestRecommendFeedAdInfo$default.getLogExtra();
                } else {
                    logExtra = null;
                }
            }
            ECAnchorV3Helper.LIZ("log_extra", logExtra, jSONObject);
        }
        String strOptString3 = jSONObject.optString("creative_id");
        if (strOptString3 == null || strOptString3.length() == 0) {
            if (commonMeta == null || (adLogExtra2 = commonMeta.getAdLogExtra()) == null || (string = adLogExtra2.getCreativeId()) == null) {
                ECAdInfo latestRecommendFeedAdInfo$default2 = IEShoppingHostService.DefaultImpls.getLatestRecommendFeedAdInfo$default(c2399551Ipq, null, 1, null);
                if (latestRecommendFeedAdInfo$default2 != null && (cid = latestRecommendFeedAdInfo$default2.getCid()) != null) {
                    string = cid.toString();
                } else {
                    string = null;
                }
            }
            ECAnchorV3Helper.LIZ("creative_id", string, jSONObject);
        }
        if (commonMeta == null || (logData = commonMeta.getLogData()) == null || (jSONObjectLJIJI = C337620D5h.LJIJI(logData)) == null || (strOptString = jSONObjectLJIJI.optString("avl_discount")) == null) {
            strOptString = "0";
        }
        ECAnchorV3Helper.LIZ("avl_discount", strOptString, jSONObject);
        if (commonMeta != null) {
            promotionId = commonMeta.getPromotionId();
        } else {
            promotionId = null;
        }
        ECAnchorV3Helper.LIZ("promotion_id", promotionId, jSONObject);
        if (commonMeta != null) {
            string3 = Long.valueOf(commonMeta.getPromotionSource()).toString();
        }
        ECAnchorV3Helper.LIZ("promotion_source", string3, jSONObject);
        return jSONObject;
    }

    @JvmStatic
    public static final void LIZIZ(Context context, String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (!C322300CdV.LIZ(1001, 800L) && PluginHelper.getActivity(context) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0 && !TextUtils.isEmpty(str)) {
            ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
            Intrinsics.checkNotNull(str);
            if (eCLiveHybridUtil.isLiveHybridSchema(str)) {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                builderBuildUpon.appendQueryParameter("mega_object", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                builderBuildUpon.appendQueryParameter("click_lynx_time_stamp", String.valueOf(System.currentTimeMillis()));
                if (context != null) {
                    String string = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ECLiveHybridUtil.LIZLLL(context, string, null, false, false);
                }
            }
        }
    }
}
