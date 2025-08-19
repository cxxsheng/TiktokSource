package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3StoreService;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DTV, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DTV {
    public final void LIZIZ(Context context, String schema, String followStatus, JSONObject jSONObject, Map map, String str, Integer num, boolean z) throws JSONException {
        JSONObject jSONObjectLIZJ;
        IECAnchorV3Service anchorV3Service;
        JSONObject entranceInfo = jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
        String strOptString = null;
        if (activityFindActivity != null) {
            jSONObjectLIZJ = C608470Nn0.LIZJ(activityFindActivity);
        } else {
            jSONObjectLIZJ = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObjectLIZJ != null) {
            strOptString = jSONObjectLIZJ.optString("search_params");
        }
        jSONObject2.put("search_params", String.valueOf(strOptString));
        jSONObject2.put("which_account", entranceInfo.optString("which_account"));
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (anchorV3Service = iEShoppingService.getAnchorV3Service()) != null) {
            PdpCustomizableParams.Companion companion = PdpCustomizableParams.Companion;
            if (z) {
                entranceInfo = new JSONObject();
            } else {
                C608470Nn0.LIZIZ(ECUIExtensionsKt.findActivity(context), entranceInfo);
                entranceInfo.put("ecom_group_type", "product_card");
            }
            anchorV3Service.startPDP(context, schema, companion.buildFromStore(false, followStatus, entranceInfo, jSONObject2, str, num));
        }
        C0DTW.LJ("landing_page_product_click", "product", "shop_window_ad", map, jSONObjectLIZJ);
    }

    public final void LIZ(Context context, String currentPromotionId, String enterFrom, String str, String kolId, String secKolId, String str2, Integer num, String str3, String str4, String str5, String str6, JSONObject jSONObject, String str7, boolean z, String str8, String str9, long j, Boolean bool, Map map, String str10, String str11, String str12, Integer num2, String str13, String str14, String str15) throws JSONException {
        JSONObject jSONObjectLIZJ;
        IECAnchorV3StoreService anchorV3StoreService;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String str16;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentPromotionId, "currentPromotionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(kolId, "kolId");
        Intrinsics.checkNotNullParameter(secKolId, "secKolId");
        if (map != null) {
            if (str2 == null) {
                str16 = "";
            } else {
                str16 = str2;
            }
            map.put("product_id", str16);
        }
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
        Integer intOrNull = null;
        if (activityFindActivity != null) {
            jSONObjectLIZJ = C608470Nn0.LIZJ(activityFindActivity);
        } else {
            jSONObjectLIZJ = null;
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECServiceManager.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (anchorV3StoreService = iEShoppingService.getAnchorV3StoreService()) != null) {
            JSONObject jSONObject2 = StringExtensionsKt.toJSONObject(str5);
            C608470Nn0.LIZIZ(ECUIExtensionsKt.findActivity(context), jSONObject2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[3];
            if (jSONObjectLIZJ != null) {
                strOptString = jSONObjectLIZJ.optString("is_from_ad");
            } else {
                strOptString = null;
            }
            jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("is_from_ad", C337620D5h.LJIIIZ(strOptString));
            if (jSONObjectLIZJ != null) {
                strOptString2 = jSONObjectLIZJ.optString("creation_id");
            } else {
                strOptString2 = null;
            }
            jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("creative_id", C337620D5h.LJIIIZ(strOptString2));
            if (jSONObjectLIZJ != null) {
                strOptString3 = jSONObjectLIZJ.optString("log_extra");
            } else {
                strOptString3 = null;
            }
            jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("log_extra", C337620D5h.LJIIIZ(strOptString3));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            if (str11 != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str11);
            }
            anchorV3StoreService.startFromStore(context, currentPromotionId, enterFrom, "click_store_product", str, kolId, secKolId, str2, num, str3, str4, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, str6, jSONObject, str7, z, str8, str9, j, bool, str10, intOrNull, str12, num2, str13, str14, str15);
        }
        C0DTW.LJ("landing_page_product_click", "product", "shop_window_ad", map, jSONObjectLIZJ);
    }
}
