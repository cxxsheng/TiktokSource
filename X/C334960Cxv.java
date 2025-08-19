package X;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.utils.ECUrlBuilderV3;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.bottom.EnterShopMeta;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.google.gson.internal.LinkedTreeMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0Cxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334960Cxv {
    public final EnterShopMeta LIZ;
    public final AnchorV4VM LIZIZ;

    public C334960Cxv(EnterShopMeta enterShopMeta, AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(enterShopMeta, "enterShopMeta");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = enterShopMeta;
        this.LIZIZ = anchorV4VM;
    }

    public final void LIZ(View btmView, String btm, String entranceLocation, String shopType, String actionName, boolean z) {
        IECUserTrackerMarketingService marketingService;
        String str;
        JSONObject jSONObjectLJIJI;
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        String entranceInfoString;
        boolean z2;
        ECAdLogExtra adLogExtra;
        String promotionId;
        Long lValueOf;
        Long productMinPrice;
        String productId;
        long type;
        long jLongValue;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Integer numValueOf;
        Boolean boolValueOf;
        String entranceInfo;
        Intrinsics.checkNotNullParameter(btmView, "btmView");
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(entranceLocation, "entranceLocation");
        Intrinsics.checkNotNullParameter(shopType, "shopType");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZIZ("ec_product_detail", "enter_shop").LIZLLL();
        String shopSchema = this.LIZ.getShopSchema();
        String str2 = "";
        if (shopSchema != null && StringUtilKt.isNotNullOrEmpty(shopSchema)) {
            EnterShopMeta enterShopMeta = this.LIZ;
            boolean z3 = this.LIZIZ.pl1().LJFF;
            if (enterShopMeta != null) {
                ECUrlBuilderV3 eCUrlBuilderV3 = new ECUrlBuilderV3(shopSchema);
                Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    eCUrlBuilderV3.addWeakParam("pre_product_id", enterShopMeta.getProductId());
                    eCUrlBuilderV3.addWeakParam("pre_room_id", enterShopMeta.getLiveRoomId());
                    eCUrlBuilderV3.addWeakParam("pre_group_id", enterShopMeta.getItemId());
                    LinkedTreeMap<String, Object> enterShopLog = enterShopMeta.getEnterShopLog();
                    if (enterShopLog != null) {
                        for (Map.Entry<String, Object> entry : enterShopLog.entrySet()) {
                            String key = entry.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                            eCUrlBuilderV3.addWeakParam(key, String.valueOf(entry.getValue()));
                        }
                    }
                    eCUrlBuilderV3.addWeakParam("entrance_location", entranceLocation);
                    if (z3) {
                        str = "full_screen";
                    } else {
                        str = "half_screen";
                    }
                    eCUrlBuilderV3.addWeakParam("page_type", str);
                    eCUrlBuilderV3.addWeakParam("enter_from", entranceLocation);
                    eCUrlBuilderV3.addWeakParam("source_product_id", enterShopMeta.getProductId());
                    CommonMeta commonMetaBl1 = this.LIZIZ.bl1();
                    if (commonMetaBl1 != null && (entranceInfo = commonMetaBl1.getEntranceInfo()) != null) {
                        jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo);
                    } else {
                        jSONObjectLJIJI = null;
                    }
                    IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
                    if (iEntranceInfoService != null) {
                        iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("productDetail", "enterShop"), eCUrlBuilderV3.getParam("entrance_info"));
                    } else {
                        iEntranceInfoInitEntranceInfo = null;
                    }
                    if (iEntranceInfoInitEntranceInfo != null) {
                        Pair<String, ? extends Object>[] pairArr = new Pair[4];
                        if (jSONObjectLJIJI != null) {
                            strOptString = jSONObjectLJIJI.optString("creative_id");
                        } else {
                            strOptString = null;
                        }
                        pairArr[0] = TuplesKt.to("creative_id", strOptString);
                        if (jSONObjectLJIJI != null) {
                            strOptString2 = jSONObjectLJIJI.optString("log_extra");
                        } else {
                            strOptString2 = null;
                        }
                        pairArr[1] = TuplesKt.to("log_extra", strOptString2);
                        if (jSONObjectLJIJI != null) {
                            strOptString3 = jSONObjectLJIJI.optString("cid");
                        } else {
                            strOptString3 = null;
                        }
                        pairArr[2] = TuplesKt.to("cid", strOptString3);
                        if (jSONObjectLJIJI != null) {
                            numValueOf = Integer.valueOf(jSONObjectLJIJI.optInt("ad_type", 0));
                        } else {
                            numValueOf = null;
                        }
                        pairArr[3] = TuplesKt.to("ad_type", numValueOf);
                        iEntranceInfoInitEntranceInfo.putIf(pairArr, new ALambdaS944S0100000_7(this, 22));
                        Pair<String, ? extends Object>[] pairArr2 = new Pair[1];
                        if (jSONObjectLJIJI != null) {
                            boolValueOf = Boolean.valueOf(jSONObjectLJIJI.optBoolean("forbid_popup"));
                        } else {
                            boolValueOf = null;
                        }
                        pairArr2[0] = TuplesKt.to("forbid_popup", boolValueOf);
                        iEntranceInfoInitEntranceInfo.putIf(pairArr2, new ALambdaS944S0100000_7(this, 23));
                        entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
                    } else {
                        entranceInfoString = null;
                    }
                    eCUrlBuilderV3.addToughParam("entrance_info", entranceInfoString);
                    if (Intrinsics.areEqual(eCUrlBuilderV3.getParam("pre_group_id"), "0")) {
                        eCUrlBuilderV3.addToughParam("pre_group_id", null);
                    }
                    String strBuild = eCUrlBuilderV3.build();
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, Boolean.FALSE);
                    btmItemBuilder.withView(btmView);
                    String strCreateBtmId = BtmSDK.INSTANCE.createBtmId(btmItemBuilder.build());
                    ECRouterService.INSTANCE.openAllSchema(C0D0O.LIZJ(strBuild, btmView, btm, new Pair[0]), currentActivity);
                    ECProcessMonitor.LIZ.getClass();
                    ECProcessMonitor.LIZIZ("ec_product_detail", "enter_shop").LJI();
                    C334620CxN c334620CxN = C334620CxN.LIZ;
                    CommonMeta commonMetaBl12 = this.LIZIZ.bl1();
                    if (commonMetaBl12 != null && commonMetaBl12.isLuban()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    CommonMeta commonMetaBl13 = this.LIZIZ.bl1();
                    if (commonMetaBl13 != null) {
                        adLogExtra = commonMetaBl13.getAdLogExtra();
                    } else {
                        adLogExtra = null;
                    }
                    CommonMeta commonMetaBl14 = this.LIZIZ.bl1();
                    if (commonMetaBl14 != null) {
                        promotionId = commonMetaBl14.getPromotionId();
                    } else {
                        promotionId = null;
                    }
                    CommonMeta commonMetaBl15 = this.LIZIZ.bl1();
                    if (commonMetaBl15 != null) {
                        lValueOf = Long.valueOf(commonMetaBl15.getPromotionSource());
                    } else {
                        lValueOf = null;
                    }
                    CommonMeta commonMetaBl16 = this.LIZIZ.bl1();
                    if (commonMetaBl16 != null) {
                        productMinPrice = commonMetaBl16.getProductMinPrice();
                    } else {
                        productMinPrice = null;
                    }
                    long jKl1 = this.LIZIZ.kl1();
                    c334620CxN.getClass();
                    if (!z2 && adLogExtra != null) {
                        C334460Cx7 c334460Cx7 = C334460Cx7.LIZ;
                        if (promotionId == null) {
                            promotionId = "";
                        }
                        if (lValueOf != null) {
                            type = lValueOf.longValue();
                        } else {
                            type = SourceType.UNKNOWN.getType();
                        }
                        Long lValueOf2 = Long.valueOf(jKl1);
                        c334460Cx7.getClass();
                        HashMap map = new HashMap();
                        map.put("commodity_id", promotionId);
                        map.put("commodity_type", String.valueOf((int) type));
                        if (productMinPrice != null) {
                            map.put("commodity_price", Long.valueOf(productMinPrice.longValue()));
                        }
                        if (lValueOf2 != null) {
                            map.put("commodity_duration", Long.valueOf(lValueOf2.longValue()));
                        }
                        if (!TextUtils.isEmpty("large_stabilization")) {
                            map.put("page_source", "large_stabilization");
                        }
                        C0DCU c0dcu = C0DCU.LIZ;
                        String creativeId = adLogExtra.getCreativeId();
                        creativeId.toString();
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(adLogExtra.getGroupId());
                        if (longOrNull != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        String logExtra = adLogExtra.getLogExtra();
                        String adExtraData = adLogExtra.getAdExtraData();
                        c0dcu.getClass();
                        C0DCU.LJ(jLongValue, "click_shop_page", creativeId, C0DCU.LIZIZ(null, logExtra, C0DCU.LIZ(adExtraData, map), null));
                    }
                    Pair[] pairArr3 = new Pair[5];
                    pairArr3[0] = TuplesKt.to("entrance_location", entranceLocation);
                    pairArr3[1] = TuplesKt.to("store_type", shopType);
                    pairArr3[2] = TuplesKt.to("btm_id", strCreateBtmId);
                    pairArr3[3] = TuplesKt.to("btm", strCreateBtmId);
                    CommonMeta commonMetaBl17 = this.LIZIZ.bl1();
                    if (commonMetaBl17 != null && (productId = commonMetaBl17.getProductId()) != null) {
                        str2 = productId;
                    }
                    pairArr3[4] = TuplesKt.to("pre_product_id", str2);
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr3);
                    LinkedTreeMap<String, Object> enterShopLog2 = enterShopMeta.getEnterShopLog();
                    if (enterShopLog2 != null) {
                        for (Map.Entry<String, Object> entry2 : enterShopLog2.entrySet()) {
                            if (!mapMutableMapOf.containsKey(entry2.getKey())) {
                                mapMutableMapOf.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                    }
                    if (Intrinsics.areEqual(entranceLocation, "product_detail_card")) {
                        mapMutableMapOf.put("is_exist_follow", Integer.valueOf(z ? 1 : 0));
                    }
                    C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                    AnchorV4VM anchorV4VM = this.LIZIZ;
                    c326810Ckm.getClass();
                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                    if (anchorV4TrackerImplLIZIZ != null) {
                        anchorV4TrackerImplLIZIZ.LIZLLL = mapMutableMapOf;
                        AnchorV4TrackerImpl.LJ(anchorV4TrackerImplLIZIZ, "pdp_module_click");
                        anchorV4TrackerImplLIZIZ.LIZ(actionName, true, "", false, null);
                    }
                    IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
                    if (iVisitUnit != null) {
                        iVisitUnit.hookToSchema(VisitActions.PDP_OUT_SHOP.getKey(), new ALambdaS105S1000000_7(strBuild, 57));
                    }
                }
            }
        } else {
            ECProcessMonitor.LIZIZ("ec_product_detail", "enter_shop").LJIIIIZZ(-2, "");
        }
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) ECSdk.INSTANCE.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null && (marketingService = iECUserTrackerService.getMarketingService()) != null) {
            marketingService.postAction("product_detail_click_enter_shop", PostActionType.DO, "product_detail");
        }
    }
}
