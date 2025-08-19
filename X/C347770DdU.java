package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuOrderParams;
import com.bytedance.android.ec.model.sku.SkuOrderParamsKt;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyOrderExParams;
import com.bytedance.android.shopping.sku.outer.business.ultimate.UltimateBuyOrderSchemaParser;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347770DdU {
    public static Map LIZ(SkuParams skuParams, boolean z) throws JSONException {
        String labelNameLive;
        String marketChannel;
        JSONObject jSONObject;
        Map mutableMap;
        Object obj;
        String newSourceId;
        String activityId;
        String transitionTrackerData;
        JSONObject jSONObject2;
        Map<String, String> map;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        String h5Url = skuParams.getH5Url();
        if (h5Url == null) {
            h5Url = "";
        }
        if (skuParams.isLiveSkuCheck()) {
            C347820DdZ c347820DdZ = new C347820DdZ(skuParams);
            Map<String, String> eventParams = c347820DdZ.LIZ.getEventParams();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("biometric_params", ProfileManager.VERSION);
            TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
            jSONObject3.put("is_jailbreak", companion.getInstance().getJailBreak());
            jSONObject3.put("cj_sdk", companion.getInstance().getSDKVersion());
            jSONObject3.put("bio_type", companion.getInstance().getBioType());
            jSONObject3.put("installed_union_pay_app", C347850Ddc.LJ());
            if (z) {
                jSONObject3.put("finance_risk", C347850Ddc.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("buy_now_page_type", "ultimateBuyNow"))));
            } else {
                jSONObject3.put("finance_risk", companion.getInstance().getFinanceRisk());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, String> mutableMap2 = MapsKt__MapsKt.toMutableMap(c347820DdZ.LIZ.getLiveEventParams());
            String str = eventParams.get("screen_type");
            if (str == null) {
                str = "";
            }
            mutableMap2.put("screen_type", str);
            String str2 = eventParams.get("is_groupbuying");
            if (str2 == null) {
                str2 = "";
            }
            mutableMap2.put("is_groupbuying", str2);
            String str3 = eventParams.get("is_explain_apply");
            if (str3 == null) {
                str3 = "0";
            }
            mutableMap2.put("is_explain_apply", str3);
            String str4 = eventParams.get("base_verified_category");
            if (str4 == null) {
                str4 = "";
            }
            mutableMap2.put("base_verified_category", str4);
            String str5 = eventParams.get("upfront_presell");
            if (str5 == null) {
                str5 = "";
            }
            mutableMap2.put("upfront_presell", str5);
            String str6 = eventParams.get("is_crossborder_goods");
            if (str6 == null) {
                str6 = "";
            }
            mutableMap2.put("is_crossborder_goods", str6);
            String str7 = eventParams.get("label_name");
            if (str7 == null) {
                str7 = "";
            }
            mutableMap2.put("label_name", str7);
            String str8 = eventParams.get("label_name_live");
            if (str8 == null) {
                str8 = "";
            }
            mutableMap2.put("label_name_live", str8);
            String str9 = eventParams.get("tab_name");
            if (str9 == null) {
                str9 = "";
            }
            mutableMap2.put("tab_name", str9);
            String str10 = eventParams.get("with_sku");
            if (str10 == null) {
                str10 = "";
            }
            mutableMap2.put("with_sku", str10);
            String str11 = eventParams.get("is_explaining");
            if (str11 == null) {
                str11 = "";
            }
            mutableMap2.put("is_explaining", str11);
            mutableMap2.put("page_init_timestamp", String.valueOf(System.currentTimeMillis()));
            mutableMap2.put("enter_from", "live");
            String str12 = eventParams.get("new_source_type");
            if (str12 == null) {
                str12 = "";
            }
            mutableMap2.put("new_source_type", str12);
            if (c347820DdZ.LIZ.isFromPlayback()) {
                mutableMap2.put("product_detail_reply", ProfileManager.VERSION);
            }
            String str13 = eventParams.get("card_status");
            if (str13 == null) {
                str13 = "";
            }
            mutableMap2.put("card_status", str13);
            c347820DdZ.LIZ(mutableMap2);
            String skuLogExtra = c347820DdZ.LIZ.getSkuLogExtra();
            if (skuLogExtra != null) {
                if (!(skuLogExtra.length() > 0)) {
                    skuLogExtra = null;
                }
                if (skuLogExtra != null) {
                    JSONObject jSONObject4 = new JSONObject(skuLogExtra);
                    mutableMap2.put("fxh_white_list_flag", jSONObject4.optString("fxh_white_list_flag"));
                    mutableMap2.put("user_open_fxh_flag", jSONObject4.optString("user_open_fxh_flag"));
                    mutableMap2.put("bind_card_flag", jSONObject4.optString("bind_card_flag"));
                    mutableMap2.put("shop_open_fxh_flag", jSONObject4.optString("shop_open_fxh_flag"));
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mutableMap2));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String str14 = eventParams.get("is_groupbuying");
            if (str14 == null) {
                str14 = "";
            }
            linkedHashMap2.put("is_groupbuying", str14);
            String str15 = c347820DdZ.LIZ.getEventParams().get("is_explain_apply");
            if (str15 == null) {
                str15 = "0";
            }
            linkedHashMap2.put("is_explain_apply", str15);
            String str16 = eventParams.get("label_name");
            if (str16 == null) {
                str16 = "";
            }
            linkedHashMap2.put("label_name", str16);
            String str17 = eventParams.get("label_name_live");
            if (str17 == null) {
                str17 = "";
            }
            linkedHashMap2.put("label_name_live", str17);
            linkedHashMap2.put("enter_from", "live");
            String str18 = eventParams.get("ecom_group_type");
            if (str18 == null) {
                str18 = "";
            }
            linkedHashMap2.put("ecom_group_type", str18);
            String str19 = eventParams.get("upfront_presell");
            if (str19 == null) {
                str19 = "";
            }
            linkedHashMap2.put("upfront_presell", str19);
            String str20 = eventParams.get("base_verified_category");
            if (str20 == null) {
                str20 = "";
            }
            linkedHashMap2.put("base_verified_category", str20);
            String str21 = eventParams.get("tab_name");
            if (str21 == null) {
                str21 = "";
            }
            linkedHashMap2.put("tab_name", str21);
            String str22 = eventParams.get("page_name");
            if (str22 == null) {
                str22 = "";
            }
            linkedHashMap2.put("page_name", str22);
            String str23 = eventParams.get("is_explaining");
            if (str23 == null) {
                str23 = "";
            }
            linkedHashMap2.put("is_explaining", str23);
            String str24 = eventParams.get("card_status");
            if (str24 == null) {
                str24 = "";
            }
            linkedHashMap2.put("card_status", str24);
            String str25 = eventParams.get("source_3d");
            if (str25 == null) {
                str25 = "";
            }
            linkedHashMap2.put("source_3d", str25);
            String commodityType = c347820DdZ.LIZ.getCommodityType();
            if (commodityType == null) {
                commodityType = "";
            }
            linkedHashMap2.put("commodity_type", commodityType);
            c347820DdZ.LIZ(linkedHashMap2);
            EcomBcmTracker.appendEventParams(null, linkedHashMap2);
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                linkedHashMap2.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
            IEntranceInfo iEntranceInfoInitEntranceInfo = iEntranceInfoService != null ? iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("sku", "ultimateBuy"), null) : null;
            if (iEntranceInfoInitEntranceInfo != null) {
                iEntranceInfoInitEntranceInfo.putAll(linkedHashMap2);
            }
            if (iEntranceInfoInitEntranceInfo == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = iEntranceInfoInitEntranceInfo.getEntranceInfoString()) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap2));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            }
            linkedHashMap.put("log_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
            linkedHashMap.put("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            linkedHashMap.put("cj_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            String spellGroupId = c347820DdZ.LIZ.getSpellGroupId();
            if (spellGroupId != null) {
                linkedHashMap3.put("spell_group_id", spellGroupId);
            }
            linkedHashMap3.put("iesec_auto_coupon_opt_ab", ProfileManager.VERSION);
            linkedHashMap3.put("page_init_timestamp", Long.valueOf(System.currentTimeMillis()));
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cj_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2), TuplesKt.to("mega_object", C337620D5h.LJIJJ(linkedHashMap)), TuplesKt.to("query_items", C337620D5h.LJIJJ(linkedHashMap3)));
        }
        if (C337620D5h.LIZJ(h5Url) && skuParams.isFromVideoFeed()) {
            C347880Ddf c347880Ddf = new C347880Ddf(skuParams, h5Url);
            Uri uri = Uri.parse(ECMegaUrlDataUtils.INSTANCE.LIZIZ(new C347720DdP(new C347790DdW(c347880Ddf.LIZ, null, null, true)).LIZ(c347880Ddf.LIZIZ), "", false, false));
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            UltimateBuyOrderExParams ultimateBuyOrderExParamsLIZ = UltimateBuyOrderSchemaParser.LIZ(uri);
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cj_info", ultimateBuyOrderExParamsLIZ.getCjInfo()), TuplesKt.to("mega_object", ultimateBuyOrderExParamsLIZ.getMegaObjectJsonString()), TuplesKt.to("query_items", C337620D5h.LJIJJ(ultimateBuyOrderExParamsLIZ.getQueryParams())));
        }
        C347890Ddg c347890Ddg = new C347890Ddg(skuParams);
        IEntranceInfoService iEntranceInfoService2 = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
        IEntranceInfo iEntranceInfoInitEntranceInfo2 = iEntranceInfoService2 != null ? iEntranceInfoService2.initEntranceInfo(new EntranceInfoScene("sku", "orderUrl"), c347890Ddg.LIZ.getEntranceInfo()) : null;
        if (iEntranceInfoInitEntranceInfo2 != null) {
            iEntranceInfoInitEntranceInfo2.putAll(TuplesKt.to("auto_coupon", 1), TuplesKt.to("with_sku", ProfileManager.VERSION));
        }
        if (iEntranceInfoInitEntranceInfo2 != null) {
            iEntranceInfoInitEntranceInfo2.delete("apt_path_id");
        }
        if (iEntranceInfoInitEntranceInfo2 != null) {
            Pair<String, ? extends Object>[] pairArr = new Pair[15];
            ECAdLogExtra adLogExtra = c347890Ddg.LIZ.getAdLogExtra();
            pairArr[0] = TuplesKt.to("cid", adLogExtra != null ? adLogExtra.getCreativeId() : null);
            SkuExtraData skuExtraData = c347890Ddg.LIZ.getSkuExtraData();
            pairArr[1] = TuplesKt.to("brand_verified", skuExtraData != null ? skuExtraData.getBrandVerified() : null);
            SkuExtraData skuExtraData2 = c347890Ddg.LIZ.getSkuExtraData();
            pairArr[2] = TuplesKt.to("label_name", skuExtraData2 != null ? skuExtraData2.getLabelName() : null);
            SkuExtraData skuExtraData3 = c347890Ddg.LIZ.getSkuExtraData();
            pairArr[3] = TuplesKt.to("label_name_live", skuExtraData3 != null ? skuExtraData3.getLabelNameLive() : null);
            SkuExtraData skuExtraData4 = c347890Ddg.LIZ.getSkuExtraData();
            pairArr[4] = TuplesKt.to("is_replay", skuExtraData4 != null ? skuExtraData4.getHasReplay() : null);
            pairArr[5] = TuplesKt.to("label_name_live", c347890Ddg.LIZ.getEventParams().get("label_name_live"));
            SkuExtraData skuExtraData5 = c347890Ddg.LIZ.getSkuExtraData();
            pairArr[6] = TuplesKt.to("base_verified_category", skuExtraData5 != null ? skuExtraData5.getProductTypeVerified() : null);
            pairArr[7] = TuplesKt.to("card_status", c347890Ddg.LIZ.getEventParams().get("card_status"));
            SkuExtraData skuExtraData6 = c347890Ddg.LIZ.getSkuExtraData();
            pairArr[8] = TuplesKt.to("is_with_video", skuExtraData6 != null ? skuExtraData6.getWithVideo() : null);
            pairArr[9] = TuplesKt.to("is_package_sale", c347890Ddg.LIZ.getEventParams().get("is_package_sale"));
            pairArr[10] = TuplesKt.to("new_source_type", c347890Ddg.LIZ.getEventParams().get("new_source_type"));
            pairArr[11] = TuplesKt.to("source_3d", c347890Ddg.LIZ.getEventParams().get("source_3d"));
            pairArr[12] = TuplesKt.to("commodity_id", c347890Ddg.LIZ.getPromotionId());
            pairArr[13] = TuplesKt.to("commodity_type", c347890Ddg.LIZ.getCommodityType());
            pairArr[14] = TuplesKt.to("product_id", c347890Ddg.LIZ.getProductId());
            iEntranceInfoInitEntranceInfo2.putWithValueFilter(pairArr, AFLambdaS359S0000000_7.get$arr$(290));
        }
        JSONObject jSONObjectOrNull = ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull(c347890Ddg.LIZ.getTransmissibleJson());
        if (jSONObjectOrNull != null && (map = StringExtensionsKt.toMap(jSONObjectOrNull)) != null && iEntranceInfoInitEntranceInfo2 != null) {
            iEntranceInfoInitEntranceInfo2.putAll(map);
        }
        ECAdInfo latestRecommendFeedAdInfo = c347890Ddg.LIZ.getLatestRecommendFeedAdInfo();
        if (latestRecommendFeedAdInfo != null && iEntranceInfoInitEntranceInfo2 != null) {
            iEntranceInfoInitEntranceInfo2.putAll(TuplesKt.to("creative_id", latestRecommendFeedAdInfo.getCid()), TuplesKt.to("log_extra", latestRecommendFeedAdInfo.getLogExtra()));
        }
        JSONObject jSONObject5 = StringExtensionsKt.toJSONObject(iEntranceInfoInitEntranceInfo2 != null ? iEntranceInfoInitEntranceInfo2.getEntranceInfoString() : null);
        if (jSONObject5 == null) {
            jSONObject5 = new JSONObject();
        }
        JSONObject jSONObjectAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo((PageFinder) null, jSONObject5);
        if (jSONObjectAppendEntranceInfo == null) {
            jSONObjectAppendEntranceInfo = jSONObject5;
        }
        JSONObject jSONObject6 = new JSONObject();
        String anchorBuyNowLogData = c347890Ddg.LIZ.getAnchorBuyNowLogData();
        if (anchorBuyNowLogData != null && (jSONObject2 = ECHybridGsonUtilKt.toJSONObject(anchorBuyNowLogData)) != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject6.put(next, jSONObject2.optString(next));
            }
        }
        Map<String, String> eventParams2 = c347890Ddg.LIZ.getEventParams();
        String entranceInfo = c347890Ddg.LIZ.getEntranceInfo();
        JSONObject jSONObjectOrNull2 = entranceInfo != null ? ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull(entranceInfo) : null;
        jSONObject6.putOpt("auto_coupon", 1);
        String ecomEntranceForm = c347890Ddg.LIZ.getEcomEntranceForm();
        if (ecomEntranceForm == null) {
            ecomEntranceForm = eventParams2.get("ecom_entrance_form");
        }
        jSONObject6.putOpt("ecom_entrance_form", ecomEntranceForm);
        jSONObject6.putOpt("cash_rebate", eventParams2.get("cash_rebate"));
        jSONObject6.putOpt("new_user_activity", eventParams2.get("new_user_activity"));
        jSONObject6.putOpt("new_user_activity_id", eventParams2.get("new_user_activity_id"));
        jSONObject6.putOpt("campaign_type", eventParams2.get("campaign_type"));
        jSONObject6.putOpt("campaign_sub_type", eventParams2.get("campaign_sub_type"));
        jSONObject6.putOpt("avl_discount", eventParams2.get("avl_discount"));
        jSONObject6.putOpt("coupon_id", eventParams2.get("coupon_id"));
        String str26 = eventParams2.get("is_explain_apply");
        if (str26 == null) {
            str26 = "0";
        }
        jSONObject6.putOpt("is_explain_apply", str26);
        jSONObject6.putOpt("with_sku", ProfileManager.VERSION);
        jSONObject6.putOpt("is_groupbuying", c347890Ddg.LIZ.isGroupingBuy() ? ProfileManager.VERSION : "0");
        jSONObject6.putOpt("author_id", c347890Ddg.LIZ.getAuthorId());
        SkuExtraData skuExtraData7 = c347890Ddg.LIZ.getSkuExtraData();
        jSONObject6.putOpt("base_verified_category", skuExtraData7 != null ? skuExtraData7.getProductTypeVerified() : null);
        SkuExtraData skuExtraData8 = c347890Ddg.LIZ.getSkuExtraData();
        jSONObject6.putOpt("brand_verified", skuExtraData8 != null ? skuExtraData8.getBrandVerified() : null);
        SkuExtraData skuExtraData9 = c347890Ddg.LIZ.getSkuExtraData();
        jSONObject6.putOpt("goods_type", skuExtraData9 != null ? skuExtraData9.getGoodsType() : null);
        SkuExtraData skuExtraData10 = c347890Ddg.LIZ.getSkuExtraData();
        jSONObject6.putOpt("label_name", skuExtraData10 != null ? skuExtraData10.getLabelName() : null);
        SkuExtraData skuExtraData11 = c347890Ddg.LIZ.getSkuExtraData();
        if (skuExtraData11 == null || (labelNameLive = skuExtraData11.getLabelNameLive()) == null) {
            labelNameLive = eventParams2.get("label_name_live");
        }
        jSONObject6.putOpt("label_name_live", labelNameLive);
        SkuExtraData skuExtraData12 = c347890Ddg.LIZ.getSkuExtraData();
        jSONObject6.putOpt("is_authentic_insure", skuExtraData12 != null ? skuExtraData12.isAuthenticInsure() : null);
        SkuExtraData skuExtraData13 = c347890Ddg.LIZ.getSkuExtraData();
        jSONObject6.putOpt("source_page", skuExtraData13 != null ? skuExtraData13.getSourcePage() : null);
        jSONObject6.putOpt("card_status", eventParams2.get("card_status"));
        jSONObject6.putOpt("is_package_sale", eventParams2.get("is_package_sale"));
        jSONObject6.putOpt("item_id", eventParams2.get("item_id"));
        jSONObject6.putOpt("carrier_source", jSONObjectOrNull2 != null ? jSONObjectOrNull2.optString("carrier_source") : null);
        jSONObject6.putOpt("source_method", jSONObjectOrNull2 != null ? jSONObjectOrNull2.optString("source_method") : null);
        jSONObject6.putOpt("similar_type", jSONObjectOrNull2 != null ? jSONObjectOrNull2.optString("similar_type") : null);
        jSONObject6.putOpt("ecom_tag_type", jSONObjectOrNull2 != null ? jSONObjectOrNull2.optString("ecom_tag_type") : null);
        jSONObject6.putOpt("module_label", jSONObjectOrNull2 != null ? jSONObjectOrNull2.optString("module_label") : null);
        String strOptString = jSONObject6.optString("is_crossborder_goods");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        if (StringsKt__StringsKt.isBlank(strOptString)) {
            SkuExtraData skuExtraData14 = c347890Ddg.LIZ.getSkuExtraData();
            jSONObject6.putOpt("is_crossborder_goods", skuExtraData14 != null && skuExtraData14.isCrossborderProduct() ? ProfileManager.VERSION : "0");
        }
        String transmissibleJson = c347890Ddg.LIZ.getTransmissibleJson();
        if (transmissibleJson != null) {
            if (!(transmissibleJson.length() > 0)) {
                transmissibleJson = null;
            }
            if (transmissibleJson != null) {
                try {
                    JSONObject jSONObject7 = new JSONObject(transmissibleJson);
                    Iterator<String> itKeys2 = jSONObject7.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        jSONObject6.put(next2, jSONObject7.optString(next2));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.ou.bu.ult.ahe", "putra11j", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        SkuExtraData skuExtraData15 = c347890Ddg.LIZ.getSkuExtraData();
        if (skuExtraData15 != null && (transitionTrackerData = skuExtraData15.getTransitionTrackerData()) != null) {
            if (!(transitionTrackerData.length() > 0)) {
                transitionTrackerData = null;
            }
            if (transitionTrackerData != null) {
                try {
                    JSONObject jSONObject8 = new JSONObject(transitionTrackerData);
                    Iterator<String> itKeys3 = jSONObject8.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                    while (itKeys3.hasNext()) {
                        String next3 = itKeys3.next();
                        jSONObject6.put(next3, jSONObject8.optString(next3));
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.sh.sk.ou.bu.ult.ahe", "putra11j", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e2);
                }
            }
        }
        jSONObject6.remove("coupon_type");
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        JSONObject jSONObject9 = new JSONObject();
        jSONObject9.put("biometric_params", ProfileManager.VERSION);
        TTCJPayUtils.Companion companion2 = TTCJPayUtils.Companion;
        jSONObject9.put("is_jailbreak", companion2.getInstance().getJailBreak());
        jSONObject9.put("cj_sdk", companion2.getInstance().getSDKVersion());
        jSONObject9.put("bio_type", companion2.getInstance().getBioType());
        jSONObject9.put("installed_union_pay_app", C347850Ddc.LJ());
        if (z) {
            jSONObject9.put("finance_risk", C347850Ddc.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("buy_now_page_type", "ultimateBuyNow"))));
        } else {
            jSONObject9.put("finance_risk", companion2.getInstance().getFinanceRisk());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject9);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, "toString(...)");
        SkuExtraData skuExtraData16 = c347890Ddg.LIZ.getSkuExtraData();
        if (skuExtraData16 == null || (marketChannel = skuExtraData16.getMarketChannel()) == null) {
            marketChannel = "";
        }
        linkedHashMap5.put("marketing_channel", marketChannel);
        String spellGroupId2 = c347890Ddg.LIZ.getSpellGroupId();
        if (spellGroupId2 != null) {
            linkedHashMap5.put("spell_group_id", spellGroupId2);
        }
        ECBoltParam boltParam = c347890Ddg.LIZ.getBoltParam();
        if (boltParam != null && (activityId = boltParam.getActivityId()) != null) {
            if (!(!TextUtils.isEmpty(activityId))) {
                activityId = null;
            }
            if (activityId != null) {
                linkedHashMap5.put("activity_id", activityId);
            }
        }
        ECBoltParam boltParam2 = c347890Ddg.LIZ.getBoltParam();
        if (boltParam2 != null && (newSourceId = boltParam2.getNewSourceId()) != null) {
            if (!(!TextUtils.isEmpty(newSourceId))) {
                newSourceId = null;
            }
            if (newSourceId != null) {
                linkedHashMap5.put("new_source_id", newSourceId);
            }
        }
        linkedHashMap5.put("page_init_timestamp", String.valueOf(System.currentTimeMillis()));
        linkedHashMap5.put("iesec_auto_coupon_opt_ab", ProfileManager.VERSION);
        ECAdLogExtra adLogExtra2 = c347890Ddg.LIZ.getAdLogExtra();
        if (adLogExtra2 != null && StringUtilsKt.isNonNullOrEmpty(adLogExtra2.getCreativeId())) {
            String adExtraData = adLogExtra2.getAdExtraData();
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("cid", adLogExtra2.getCreativeId());
            jSONObject10.put("log_extra", adLogExtra2.getLogExtra());
            jSONObject10.put("ad_extra_data", adExtraData);
            linkedHashMap5.put("has_adinfojson", ProfileManager.VERSION);
            linkedHashMap5.put("adinfojson", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject10));
        }
        SkuOrderParams orderParams = c347890Ddg.LIZ.getOrderParams();
        if (orderParams != null) {
            JSONObject jSONObjectOrNull3 = ECMegaUrlDataUtils.INSTANCE.toJSONObjectOrNull(orderParams.getMegaObject());
            if (jSONObjectOrNull3 == null || (obj = jSONObjectOrNull3.get("entrance_info")) == null || (jSONObject = ECHybridGsonUtilKt.toJSONObject(obj)) == null) {
                jSONObject = new JSONObject();
            }
            SkuOrderParamsKt.mergeJSONObject(jSONObjectAppendEntranceInfo, jSONObject);
            Map<String, Object> mapLJIL = C337620D5h.LJIL(orderParams.getQueryItems());
            if (mapLJIL != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapLJIL)) != null) {
                linkedHashMap5.putAll(mutableMap);
            }
        }
        linkedHashMap4.put("log_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6));
        linkedHashMap4.put("cj_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4);
        linkedHashMap4.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAppendEntranceInfo));
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cj_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4), TuplesKt.to("mega_object", C337620D5h.LJIJJ(linkedHashMap4)), TuplesKt.to("query_items", C337620D5h.LJIJJ(linkedHashMap5)));
    }
}
