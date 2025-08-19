package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.abilities.IShoppingAbilities;
import com.bytedance.android.ec.common.api.abilities.SKUCallback;
import com.bytedance.android.ec.common.api.abilities.SKUOptional;
import com.bytedance.android.ec.common.api.abilities.SKURequired;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.core.opt.ab.ShoppingAbilitiesAB;
import com.bytedance.android.ec.model.BuyNowPreloadParams;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivityKt;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStructKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.TimeSkuStruct;
import com.bytedance.android.ec.model.sku.AddCartToastType;
import com.bytedance.android.ec.model.sku.CpsParams;
import com.bytedance.android.ec.model.sku.DefaultSelect;
import com.bytedance.android.ec.model.sku.SkuActionType;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuSceneType;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.sku.SkuDataCollection;
import com.bytedance.android.shopping.anchorv3.sku.SkuParam;
import com.bytedance.android.shopping.anchorv3.utils.purchaseV2.ECVideoPurchaseAdapter;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.heytap.mcssdk.constant.MessageConstant;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS23S0500000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D9T, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9T {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(Map map, SkuDataCollection skuDataCollection, SkuParam skuParam, ECOrderTrackerData eCOrderTrackerData, ProductDetailPageParams productDetailPageParams, String str, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        String searchId;
        Object obj;
        String labelName;
        Object obj2;
        String adExtraData;
        String creativeId;
        Object obj3;
        Object obj4;
        String threeDLogData;
        String str7 = str4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String itemId = skuParam.getItemId();
        if (itemId != null) {
            linkedHashMap.put("group_id", itemId);
        }
        String eComEntranceFrom = skuParam.getEComEntranceFrom();
        if (eComEntranceFrom != null) {
            linkedHashMap.put("ecom_entrance_form", eComEntranceFrom);
        }
        String sourcePage = skuParam.getSourcePage();
        if (sourcePage != null) {
            linkedHashMap.put("source_page", sourcePage);
        }
        String enterMethod = skuParam.getEnterMethod();
        if (enterMethod != null) {
            linkedHashMap.put("enter_method", enterMethod);
        }
        linkedHashMap.put("page_type", skuParam.getPageType());
        linkedHashMap.put("ecom_message_show_pv", skuParam.getMarqueePV());
        C335400Cyd c335400Cyd = C335400Cyd.LIZ;
        String sourcePage2 = skuParam.getSourcePage();
        c335400Cyd.getClass();
        String str8 = null;
        if (TextUtils.equals(sourcePage2, "search_result_card")) {
            searchId = C2399551Ipq.LIZIZ.getSearchId("ecommerce");
        } else {
            searchId = null;
        }
        String str9 = "";
        if (searchId == null) {
            searchId = "";
        }
        linkedHashMap.put("search_id", searchId);
        boolean zIsGroupingBuy = skuParam.isGroupingBuy();
        String str10 = ProfileManager.VERSION;
        String str11 = "0";
        if (!zIsGroupingBuy) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_groupbuying", obj);
        String shopId = skuParam.getShopId();
        if (shopId == null) {
            shopId = "";
        }
        linkedHashMap.put("shop_id", shopId);
        SkuExtraData skuExtraData = skuParam.getSkuExtraData();
        if (skuExtraData == null || (labelName = skuExtraData.getLabelName()) == null) {
            labelName = "";
        }
        linkedHashMap.put("label_name", labelName);
        PromotionDepositPresaleActivity depositPresaleActivity = skuDataCollection.getDepositPresaleActivity();
        if (depositPresaleActivity == null || !PromotionDepositPresaleActivityKt.isInDepositPresale(depositPresaleActivity)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("upfront_presell", obj2);
        ECAdLogExtra adLogExtra = skuParam.getAdLogExtra();
        if (adLogExtra == null || (adExtraData = adLogExtra.getAdExtraData()) == null) {
            adExtraData = "";
        }
        linkedHashMap.put("ad_extra_data", adExtraData);
        linkedHashMap.put("cash_rebate", skuParam.getCashRebate());
        linkedHashMap.put("cash_rebate_id", str);
        ECAdLogExtra adLogExtra2 = skuParam.getAdLogExtra();
        if (adLogExtra2 == null || (creativeId = adLogExtra2.getCreativeId()) == null) {
            creativeId = "";
        }
        linkedHashMap.put("cid", creativeId);
        linkedHashMap.put("shop_id", str2);
        String baseVerifiedCategory = eCOrderTrackerData.getBaseVerifiedCategory();
        if (baseVerifiedCategory == null) {
            baseVerifiedCategory = "";
        }
        linkedHashMap.put("base_verified_category", baseVerifiedCategory);
        linkedHashMap.put("with_sku", str3);
        linkedHashMap.put("auto_coupon", String.valueOf(skuDataCollection.getApplyCoupon()));
        String whichAccount = skuParam.getWhichAccount();
        if (whichAccount == null) {
            whichAccount = "";
        }
        linkedHashMap.put("which_account", whichAccount);
        if (!skuParam.isGroupingBuy()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_groupbuying", obj3);
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("extra_campaign_type", str7);
        if (!skuDataCollection.getAddShopCart()) {
            str10 = "0";
        }
        linkedHashMap.put("is_shopping_cart", str10);
        String sourcePage3 = skuParam.getSourcePage();
        if (sourcePage3 == null) {
            sourcePage3 = "";
        }
        linkedHashMap.put("previous_page", sourcePage3);
        String itemId2 = skuParam.getItemId();
        if (itemId2 == null) {
            itemId2 = "";
        }
        linkedHashMap.put("item_id", itemId2);
        String itemId3 = skuParam.getItemId();
        if (itemId3 == null) {
            itemId3 = "";
        }
        linkedHashMap.put("from_group_id", itemId3);
        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(skuParam.getEntranceInfo());
        if (jSONObjectLJIJI != null) {
            Iterator<String> itKeys = jSONObjectLJIJI.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                String strOptString = jSONObjectLJIJI.optString(next);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                linkedHashMap.put(next, strOptString);
            }
        }
        String strOptString2 = C337620D5h.LJIIZILJ(skuParam.getEntranceInfo()).optString("is_explain_apply", "0");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        linkedHashMap.put("is_explain_apply", strOptString2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        if (map != null) {
            obj4 = map.get("entrance_info");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str8 = (String) obj4;
        }
        JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(str8);
        if (jSONObjectLJIJI2 == null) {
            jSONObjectLJIJI2 = new JSONObject();
        }
        JSONObject jSONObjectLJIJI3 = C337620D5h.LJIJI(skuParam.getEntranceInfo());
        if (jSONObjectLJIJI3 != null) {
            Iterator<String> itKeys2 = jSONObjectLJIJI3.keys();
            if (itKeys2 != null) {
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObjectLJIJI2.put(next2, jSONObjectLJIJI3.optString(next2));
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            linkedHashMap.put("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        String videoId = eCOrderTrackerData.getVideoId();
        if (videoId != null) {
            str9 = videoId;
        }
        linkedHashMap.put("item_id", str9);
        if (str5 != null) {
            str11 = str5;
        }
        linkedHashMap.put("avl_discount", str11);
        linkedHashMap.put("coupon_id", str6);
        if (productDetailPageParams != null && (threeDLogData = productDetailPageParams.getThreeDLogData()) != null) {
            linkedHashMap.put("source_3d", threeDLogData);
        }
        String productId = skuParam.getProductId();
        if (productId != null) {
            linkedHashMap.put("product_id", productId);
        }
        return linkedHashMap;
    }

    public static SkuParams LIZ(ECOrderTrackerData trackerData, ProductDetailPageParams productDetailPageParams, SkuDataCollection dataCollection, SkuParam skuMobParam, Map map, SkuRestoreState skuRestoreState, BuyNowPreloadParams buyNowPreloadParams, String rebateId, String shopId, String withSku, String str, String str2, String couponId, Integer num, String str3, Integer num2) throws JSONException {
        String str4;
        String string;
        float f;
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        Intrinsics.checkNotNullParameter(skuMobParam, "skuMobParam");
        Intrinsics.checkNotNullParameter(rebateId, "rebateId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(withSku, "withSku");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        String logData = dataCollection.getLogData();
        boolean addShopCart = dataCollection.getAddShopCart();
        String h5Url = dataCollection.getH5Url();
        int applyCoupon = dataCollection.getApplyCoupon();
        Map mapLIZIZ = LIZIZ(map, dataCollection, skuMobParam, trackerData, productDetailPageParams, rebateId, shopId, withSku, str, str2, couponId);
        String transmissibleJson = productDetailPageParams.getTransmissibleJson();
        String promotionId = skuMobParam.getPromotionId();
        String str5 = "";
        if (promotionId == null) {
            promotionId = "";
        }
        int actionType = SkuActionType.INSTANCE.getActionType(0L, dataCollection.getAddShopCart(), dataCollection.getActionType());
        int iTag2SceneType$default = SkuSceneType.tag2SceneType$default(SkuSceneType.INSTANCE, 0L, dataCollection.getActionType(), false, num, false, 20, null);
        int addToastType = skuMobParam.getAddToastType();
        Integer actionType2 = dataCollection.getActionType();
        if (actionType2 != null && actionType2.intValue() == 4) {
            str4 = "basic_area";
        } else if (dataCollection.getAddShopCart()) {
            str4 = "detail_add_cart";
        } else {
            str4 = "detail_buy";
        }
        boolean zIsGroupingBuy = dataCollection.isGroupingBuy();
        String authorId = skuMobParam.getAuthorId();
        if (authorId == null) {
            authorId = "";
        }
        String secAuthorId = skuMobParam.getSecAuthorId();
        if (secAuthorId == null) {
            secAuthorId = "";
        }
        String roomId = skuMobParam.getRoomId();
        String productId = skuMobParam.getProductId();
        long resumeTime = skuMobParam.getResumeTime();
        String itemId = skuMobParam.getItemId();
        String sourcePage = skuMobParam.getSourcePage();
        String enterMethod = skuMobParam.getEnterMethod();
        String entranceInfo = skuMobParam.getEntranceInfo();
        String enterFrom = skuMobParam.getEnterFrom();
        ECAdLogExtra adLogExtra = skuMobParam.getAdLogExtra();
        ECBoltParam boltParam = skuMobParam.getBoltParam();
        String v3EventAdditions = skuMobParam.getV3EventAdditions();
        String originType = skuMobParam.getOriginType();
        String originId = skuMobParam.getOriginId();
        String shopId2 = skuMobParam.getShopId();
        String eComEntranceFrom = skuMobParam.getEComEntranceFrom();
        String trackExtra = skuMobParam.getTrackExtra();
        String strValueOf = String.valueOf(skuMobParam.getPromotionSource());
        Long spellGroupId = skuMobParam.getSpellGroupId();
        if (spellGroupId != null) {
            string = spellGroupId.toString();
        } else {
            string = null;
        }
        SkuExtraData skuExtraData = skuMobParam.getSkuExtraData();
        ECAdInfo latestRecommendFeedAdInfo = C2399551Ipq.LIZIZ.getLatestRecommendFeedAdInfo(skuMobParam.getAuthorId());
        String receiveAddressId = skuMobParam.getReceiveAddressId();
        String promotionLogId = productDetailPageParams.getPromotionLogId();
        if (promotionLogId != null) {
            str5 = promotionLogId;
        }
        DefaultSelect defaultSelect = skuMobParam.getDefaultSelect();
        String selectCarId = skuMobParam.getSelectCarId();
        String attachParentId = skuMobParam.getAttachParentId();
        boolean shouldScrollToDouInstallment = skuMobParam.getShouldScrollToDouInstallment();
        String channelId = skuMobParam.getChannelId();
        Integer channelType = skuMobParam.getChannelType();
        CpsParams cpsParams = new CpsParams(skuMobParam.getCpsTrack());
        String cpsTrack = skuMobParam.getCpsTrack();
        Integer heightPercent = skuMobParam.getHeightPercent();
        Integer termCount = skuMobParam.getTermCount();
        String bizCampaignType = productDetailPageParams.getBizCampaignType();
        String nGroupBuyToken = productDetailPageParams.getNGroupBuyToken();
        if (Intrinsics.areEqual(skuMobParam.getPageType(), "half_screen")) {
            f = 0.0f;
        } else {
            f = 0.5f;
        }
        Integer forceYataSku = skuMobParam.getForceYataSku();
        return new SkuParams(defaultSelect, skuExtraData, skuRestoreState, Boolean.FALSE, buyNowPreloadParams, -1, null, null, str5, false, true, attachParentId, 0, false, productId, promotionId, strValueOf, true, shopId2, null, authorId, secAuthorId, "", itemId, roomId, zIsGroupingBuy, actionType, iTag2SceneType$default, selectCarId, h5Url, applyCoupon, null, null, nGroupBuyToken, skuMobParam.getBizIdentifier(), channelId, channelType, enterFrom, eComEntranceFrom, null, bizCampaignType, num2, receiveAddressId, null, null, null, shouldScrollToDouInstallment, termCount, null, null, forceYataSku, null, heightPercent, null, f, null, adLogExtra, boltParam, cpsParams, cpsTrack, trackExtra, entranceInfo, null, mapLIZIZ, null, str4, null, resumeTime, "OpenSkuPanelHelper-showSkuPanelMeta", null, null, sourcePage, enterMethod, null, addShopCart, logData, string, latestRecommendFeedAdInfo, v3EventAdditions, transmissibleJson, null, MapsKt__MapsKt.emptyMap(), addToastType, 0, false, null, originType, originId, false, null, null, str3, null, null, null, null, null);
    }

    public static void LIZJ(Context context, FragmentManager fragmentManager, ECOrderTrackerData trackerData, ProductDetailPageParams productDetailPageParams, PromotionProductStruct promotionProductStruct, SkuDataCollection dataCollection, SkuParam skuMobParam, Map map, BtmModel btmModel, SkuRestoreState skuRestoreState, Function1 function1, Function1 function12, BuyNowPreloadParams buyNowPreloadParams, Function1 function13, Integer num, IChainMonitor iChainMonitor, int i) {
        String id;
        String shopId;
        String strOptString;
        PromotionProductCouponsStruct coupons;
        String strOptString2;
        long jLongValue;
        Integer num2;
        String str;
        String string;
        String promotionLogId;
        String pageType;
        float f;
        int iIntValue;
        int iIntValue2;
        PromotionProductExtraStruct extraInfo;
        TimeSkuStruct timeSku;
        PromotionProductExtraStruct extraInfo2;
        TimeSkuStruct timeSku2;
        Integer timeSkuNum;
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductExtraStruct extraInfo3;
        String logExtra;
        JSONObject jSONObjectLJIJI;
        PromotionProductExtraStruct extraInfo4;
        PromotionProductPrivilegesStruct privilegeInfo2;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels;
        PromotionDiscountLabel promotionDiscountLabel;
        BuyNowPreloadParams buyNowPreloadParams2 = buyNowPreloadParams;
        Function1 function14 = function13;
        Function1 function15 = function12;
        Function1 function16 = function1;
        SkuRestoreState skuRestoreState2 = skuRestoreState;
        BtmModel btmModel2 = btmModel;
        if ((i & 256) != 0) {
            btmModel2 = null;
        }
        if ((i & 512) != 0) {
            skuRestoreState2 = null;
        }
        if ((i & 1024) != 0) {
            function16 = null;
        }
        if ((i & 2048) != 0) {
            function15 = null;
        }
        if ((i & 4096) != 0) {
            buyNowPreloadParams2 = null;
        }
        if ((i & 8192) != 0) {
            function14 = null;
        }
        if ((i & 16384) != 0) {
            num = 0;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        Intrinsics.checkNotNullParameter(skuMobParam, "skuMobParam");
        if (skuMobParam.getPromotionId() != null) {
            String enterFrom = skuMobParam.getEnterFrom();
            boolean addShopCart = dataCollection.getAddShopCart();
            String logData = dataCollection.getLogData();
            String h5Url = dataCollection.getH5Url();
            int applyCoupon = dataCollection.getApplyCoupon();
            if (promotionProductStruct != null && (privilegeInfo2 = promotionProductStruct.getPrivilegeInfo()) != null && (coupons2 = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons2.getDiscountLabels()) != null && (promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels)) != null) {
                id = promotionDiscountLabel.getId();
            } else {
                id = null;
            }
            String str2 = "";
            if (id == null) {
                id = "";
            }
            if (promotionProductStruct == null || (extraInfo4 = promotionProductStruct.getExtraInfo()) == null || (shopId = extraInfo4.getShopId()) == null) {
                shopId = "";
            }
            String strLJIILL = C0D9W.LJIILL(promotionProductStruct);
            String strLJIIJJI = C0D9W.LJIIJJI(promotionProductStruct);
            if (promotionProductStruct == null || (extraInfo3 = promotionProductStruct.getExtraInfo()) == null || (logExtra = extraInfo3.getLogExtra()) == null || (jSONObjectLJIJI = C337620D5h.LJIJI(logExtra)) == null || (strOptString = jSONObjectLJIJI.optString("avl_discount")) == null) {
                strOptString = "0";
            }
            if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null) {
                coupons = privilegeInfo.getCoupons();
            } else {
                coupons = null;
            }
            Map mapLIZIZ = LIZIZ(map, dataCollection, skuMobParam, trackerData, productDetailPageParams, id, shopId, strLJIILL, strLJIIJJI, strOptString, PromotionProductCouponsStructKt.getCouponsId(coupons));
            JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(skuMobParam.getV3EventAdditions());
            if (jSONObjectLJIJI2 == null || (strOptString2 = jSONObjectLJIJI2.optString("transmissible_json")) == null) {
                strOptString2 = "";
            }
            String promotionId = skuMobParam.getPromotionId();
            SkuActionType skuActionType = SkuActionType.INSTANCE;
            Long tag = skuMobParam.getTag();
            long jLongValue2 = 0;
            if (tag != null) {
                jLongValue = tag.longValue();
            } else {
                jLongValue = 0;
            }
            int actionType = skuActionType.getActionType(jLongValue, dataCollection.getAddShopCart(), dataCollection.getActionType());
            SkuSceneType skuSceneType = SkuSceneType.INSTANCE;
            Long tag2 = skuMobParam.getTag();
            if (tag2 != null) {
                jLongValue2 = tag2.longValue();
            }
            boolean z = false;
            if (!dataCollection.getAddShopCart()) {
                num2 = 301;
            } else {
                num2 = null;
            }
            int iTag2SceneType$default = SkuSceneType.tag2SceneType$default(skuSceneType, jLongValue2, null, false, num2, false, 22, null);
            int iTag2ToastType = AddCartToastType.INSTANCE.tag2ToastType(C337620D5h.LJII(skuMobParam.getTag()));
            if (dataCollection.getAddShopCart()) {
                str = "detail_add_cart";
            } else {
                str = "detail_buy";
            }
            boolean zIsGroupingBuy = dataCollection.isGroupingBuy();
            String authorId = skuMobParam.getAuthorId();
            if (authorId == null) {
                authorId = "";
            }
            String secAuthorId = skuMobParam.getSecAuthorId();
            if (secAuthorId == null) {
                secAuthorId = "";
            }
            String roomId = skuMobParam.getRoomId();
            String productId = skuMobParam.getProductId();
            long resumeTime = skuMobParam.getResumeTime();
            String itemId = skuMobParam.getItemId();
            String sourcePage = skuMobParam.getSourcePage();
            String enterMethod = skuMobParam.getEnterMethod();
            String entranceInfo = skuMobParam.getEntranceInfo();
            ECAdLogExtra adLogExtra = skuMobParam.getAdLogExtra();
            ECBoltParam boltParam = skuMobParam.getBoltParam();
            String v3EventAdditions = skuMobParam.getV3EventAdditions();
            String originType = skuMobParam.getOriginType();
            String originId = skuMobParam.getOriginId();
            String shopId2 = skuMobParam.getShopId();
            String eComEntranceFrom = skuMobParam.getEComEntranceFrom();
            String trackExtra = skuMobParam.getTrackExtra();
            String strValueOf = String.valueOf(skuMobParam.getPromotionSource());
            Long spellGroupId = skuMobParam.getSpellGroupId();
            if (spellGroupId != null) {
                string = spellGroupId.toString();
            } else {
                string = null;
            }
            SkuExtraData skuExtraData = skuMobParam.getSkuExtraData();
            ECAdInfo latestRecommendFeedAdInfo = C2399551Ipq.LIZIZ.getLatestRecommendFeedAdInfo(skuMobParam.getAuthorId());
            String receiveAddressId = skuMobParam.getReceiveAddressId();
            if (productDetailPageParams == null || (promotionLogId = productDetailPageParams.getPromotionLogId()) == null) {
                promotionLogId = "";
            }
            if (promotionProductStruct != null && (extraInfo = promotionProductStruct.getExtraInfo()) != null && (timeSku = extraInfo.getTimeSku()) != null && Intrinsics.areEqual(timeSku.getOnlyTimeSku(), Boolean.TRUE) && (extraInfo2 = promotionProductStruct.getExtraInfo()) != null && (timeSku2 = extraInfo2.getTimeSku()) != null && (timeSkuNum = timeSku2.getTimeSkuNum()) != null && timeSkuNum.intValue() > 1) {
                z = true;
            }
            String channelId = skuMobParam.getChannelId();
            Integer channelType = skuMobParam.getChannelType();
            String authorOpenId = skuMobParam.getAuthorOpenId();
            if (authorOpenId != null) {
                str2 = authorOpenId;
            }
            DefaultSelect defaultSelect = skuMobParam.getDefaultSelect();
            if (productDetailPageParams != null) {
                pageType = productDetailPageParams.getPageType();
            } else {
                pageType = null;
            }
            if (Intrinsics.areEqual(pageType, "half_screen") && (productDetailPageParams == null || !Intrinsics.areEqual(productDetailPageParams.isFindSimilarCarry(), Boolean.TRUE))) {
                f = 0.0f;
            } else {
                f = 0.5f;
            }
            SkuParams skuParams = new SkuParams(defaultSelect, skuExtraData, skuRestoreState2, Boolean.FALSE, buyNowPreloadParams2, -1, null, null, promotionLogId, z, false, "", 0, false, productId, promotionId, strValueOf, true, shopId2, null, authorId, secAuthorId, str2, itemId, roomId, zIsGroupingBuy, actionType, iTag2SceneType$default, null, h5Url, applyCoupon, null, null, null, null, channelId, channelType, enterFrom, eComEntranceFrom, null, null, 0, receiveAddressId, null, null, null, false, 0, null, null, 0, null, 0, null, f, null, adLogExtra, boltParam, null, null, trackExtra, entranceInfo, null, mapLIZIZ, null, str, null, resumeTime, "OpenSkuPanelHelper-showSkuPanel", null, null, sourcePage, enterMethod, null, addShopCart, logData, string, latestRecommendFeedAdInfo, v3EventAdditions, strOptString2, null, MapsKt__MapsKt.emptyMap(), iTag2ToastType, 0, false, null, originType, originId, false, null, null, null, null, null, null, null, null);
            if (C339210DBk.LIZ()) {
                if (iChainMonitor != null) {
                    iChainMonitor.addPoint(ChainPoint.CREATE_SCHEMA_END, Long.valueOf(System.currentTimeMillis()));
                }
                IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                if (iECCommonService != null) {
                    ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(skuMobParam, 10);
                    ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(function16, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 81);
                    ALambdaS891S0100000_7 aLambdaS891S0100000_72 = new ALambdaS891S0100000_7(function15, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 82);
                    ALambdaS891S0100000_7 aLambdaS891S0100000_73 = new ALambdaS891S0100000_7(function14, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 83);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    IECCommonService.DefaultImpls.showSkuPanel$default(iECCommonService, fragmentManager, skuParams, null, btmModel2, null, aLambdaS944S0100000_7, null, aLambdaS891S0100000_7, aLambdaS891S0100000_72, aLambdaS891S0100000_73, null, iIntValue2, null, null, MessageConstant.CommandId.COMMAND_BASE, null);
                    return;
                }
                return;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            ECVideoPurchaseAdapter.LIZLLL(iIntValue, promotionProductStruct, context, skuParams, skuMobParam, function16, function15, function14, fragmentManager, btmModel2, skuMobParam.isGroupingBuy(), iChainMonitor);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZLLL(FragmentManager fragmentManager, ECOrderTrackerData trackerData, ProductDetailPageParams productDetailPageParams, SkuDataCollection dataCollection, SkuParam skuMobParam, Map map, SkuRestoreState skuRestoreState, Function0 function0, Function0 function02, Function1 function1, Function1 function12, Function0 function03, String rebateId, String shopId, String withSku, String str, String str2, String couponId, BtmModel btmModel, Function3 function3, int i, Integer num, String str3, Integer num2, int i2) {
        String[] selectSkuKeys;
        String selectedSkuId;
        long productCount;
        String skuId;
        Integer type;
        String transitionTrackerData;
        String str4;
        String marketChannel;
        String string;
        String activityId;
        String newSourceId;
        String creativeId;
        String logExtra;
        String adExtraData;
        String groupId;
        Integer num3 = num;
        Integer num4 = num2;
        Function3 function32 = function3;
        int i3 = i;
        String str5 = str3;
        Function0 function04 = function03;
        Function1 function13 = function12;
        Function0 function05 = function02;
        Function1 function14 = function1;
        BtmModel btmModel2 = btmModel;
        Function0 function06 = function0;
        SkuRestoreState skuRestoreState2 = skuRestoreState;
        if ((i2 & 64) != 0) {
            skuRestoreState2 = null;
        }
        if ((i2 & 128) != 0) {
            function06 = null;
        }
        if ((i2 & 256) != 0) {
            function05 = null;
        }
        if ((i2 & 512) != 0) {
            function14 = null;
        }
        if ((i2 & 1024) != 0) {
            function13 = null;
        }
        if ((i2 & 2048) != 0) {
            function04 = null;
        }
        if ((524288 & i2) != 0) {
            btmModel2 = null;
        }
        if ((1048576 & i2) != 0) {
            function32 = null;
        }
        if ((2097152 & i2) != 0) {
            i3 = 0;
        }
        if ((4194304 & i2) != 0) {
            num3 = null;
        }
        if ((8388608 & i2) != 0) {
            str5 = null;
        }
        if ((i2 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0) {
            num4 = 0;
        }
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(trackerData, "trackerData");
        Intrinsics.checkNotNullParameter(dataCollection, "dataCollection");
        Intrinsics.checkNotNullParameter(skuMobParam, "skuMobParam");
        Intrinsics.checkNotNullParameter(rebateId, "rebateId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(withSku, "withSku");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        if (skuMobParam.getPromotionId() != null) {
            if (ShoppingAbilitiesAB.getOPEN_SKU() == 1) {
                IShoppingAbilities iShoppingAbilities = (IShoppingAbilities) ECSdk.INSTANCE.getService(IShoppingAbilities.class);
                if (iShoppingAbilities != null) {
                    SKURequired sKURequired = new SKURequired(skuMobParam.getPromotionId(), SkuActionType.INSTANCE.getActionType(0L, dataCollection.getAddShopCart(), dataCollection.getActionType()));
                    SKUOptional.Companion companion = SKUOptional.Companion;
                    boolean addShopCart = dataCollection.getAddShopCart();
                    if (skuRestoreState2 != null) {
                        selectSkuKeys = skuRestoreState2.getSelectSkuKeys();
                        selectedSkuId = skuRestoreState2.getSelectedSkuId();
                        productCount = skuRestoreState2.getProductCount();
                    } else {
                        selectSkuKeys = null;
                        selectedSkuId = null;
                        productCount = 1;
                    }
                    DefaultSelect defaultSelect = skuMobParam.getDefaultSelect();
                    if (defaultSelect != null) {
                        skuId = defaultSelect.getSkuId();
                    } else {
                        skuId = null;
                    }
                    DefaultSelect defaultSelect2 = skuMobParam.getDefaultSelect();
                    if (defaultSelect2 != null) {
                        type = defaultSelect2.getType();
                    } else {
                        type = null;
                    }
                    String selectCarId = skuMobParam.getSelectCarId();
                    boolean shouldScrollToDouInstallment = skuMobParam.getShouldScrollToDouInstallment();
                    JSONObject jSONObject = new JSONObject(LIZIZ(map, dataCollection, skuMobParam, trackerData, productDetailPageParams, rebateId, shopId, withSku, str, str2, couponId));
                    JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(dataCollection.getLogData());
                    JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(skuMobParam.getEntranceInfo());
                    JSONObject jSONObjectLJIJI3 = C337620D5h.LJIJI(skuMobParam.getV3EventAdditions());
                    SkuExtraData skuExtraData = skuMobParam.getSkuExtraData();
                    if (skuExtraData != null) {
                        transitionTrackerData = skuExtraData.getTransitionTrackerData();
                    } else {
                        transitionTrackerData = null;
                    }
                    JSONObject jSONObjectLJIJI4 = C337620D5h.LJIJI(transitionTrackerData);
                    JSONObject jSONObjectLJIJI5 = C337620D5h.LJIJI(productDetailPageParams.getTransmissibleJson());
                    int iTag2SceneType$default = SkuSceneType.tag2SceneType$default(SkuSceneType.INSTANCE, 0L, dataCollection.getActionType(), false, null, false, 28, null);
                    int addToastType = skuMobParam.getAddToastType();
                    Integer actionType = dataCollection.getActionType();
                    if (actionType != null && actionType.intValue() == 4) {
                        str4 = "basic_area";
                    } else if (dataCollection.getAddShopCart()) {
                        str4 = "detail_add_cart";
                    } else {
                        str4 = "detail_buy";
                    }
                    String productId = skuMobParam.getProductId();
                    String authorId = skuMobParam.getAuthorId();
                    String str6 = "";
                    if (authorId == null) {
                        authorId = "";
                    }
                    String secAuthorId = skuMobParam.getSecAuthorId();
                    if (secAuthorId != null) {
                        str6 = secAuthorId;
                    }
                    SkuExtraData skuExtraData2 = skuMobParam.getSkuExtraData();
                    if (skuExtraData2 != null) {
                        marketChannel = skuExtraData2.getMarketChannel();
                    } else {
                        marketChannel = null;
                    }
                    String strValueOf = String.valueOf(skuMobParam.getPromotionSource());
                    String roomId = skuMobParam.getRoomId();
                    String shopId2 = skuMobParam.getShopId();
                    String itemId = skuMobParam.getItemId();
                    String enterFrom = skuMobParam.getEnterFrom();
                    boolean zIsGroupingBuy = dataCollection.isGroupingBuy();
                    Long spellGroupId = skuMobParam.getSpellGroupId();
                    if (spellGroupId != null) {
                        string = spellGroupId.toString();
                    } else {
                        string = null;
                    }
                    String h5Url = dataCollection.getH5Url();
                    String receiveAddressId = skuMobParam.getReceiveAddressId();
                    JSONObject jSONObjectLJIJI6 = C337620D5h.LJIJI(skuMobParam.getTrackExtra());
                    int applyCoupon = dataCollection.getApplyCoupon();
                    ECBoltParam boltParam = skuMobParam.getBoltParam();
                    if (boltParam != null) {
                        activityId = boltParam.getActivityId();
                    } else {
                        activityId = null;
                    }
                    ECBoltParam boltParam2 = skuMobParam.getBoltParam();
                    if (boltParam2 != null) {
                        newSourceId = boltParam2.getNewSourceId();
                    } else {
                        newSourceId = null;
                    }
                    ECAdLogExtra adLogExtra = skuMobParam.getAdLogExtra();
                    if (adLogExtra != null) {
                        creativeId = adLogExtra.getCreativeId();
                    } else {
                        creativeId = null;
                    }
                    ECAdLogExtra adLogExtra2 = skuMobParam.getAdLogExtra();
                    if (adLogExtra2 != null) {
                        logExtra = adLogExtra2.getLogExtra();
                    } else {
                        logExtra = null;
                    }
                    ECAdLogExtra adLogExtra3 = skuMobParam.getAdLogExtra();
                    if (adLogExtra3 != null) {
                        adExtraData = adLogExtra3.getAdExtraData();
                    } else {
                        adExtraData = null;
                    }
                    ECAdLogExtra adLogExtra4 = skuMobParam.getAdLogExtra();
                    if (adLogExtra4 != null) {
                        groupId = adLogExtra4.getGroupId();
                    } else {
                        groupId = null;
                    }
                    String skuPrerenderId = skuMobParam.getAttachParentId();
                    String channelId = skuMobParam.getChannelId();
                    Integer channelType = skuMobParam.getChannelType();
                    String cpsTrack = skuMobParam.getCpsTrack();
                    Integer forceYataSku = skuMobParam.getForceYataSku();
                    String bizIdentifier = skuMobParam.getBizIdentifier();
                    companion.getClass();
                    Intrinsics.checkNotNullParameter(skuPrerenderId, "skuPrerenderId");
                    SKUOptional sKUOptional = new SKUOptional(addShopCart, selectSkuKeys, selectedSkuId, productCount, skuId, type, shouldScrollToDouInstallment, selectCarId, jSONObject, jSONObjectLJIJI, jSONObjectLJIJI2, jSONObjectLJIJI3, jSONObjectLJIJI4, jSONObjectLJIJI5, iTag2SceneType$default, str4, addToastType, enterFrom, productId, authorId, str6, marketChannel, strValueOf, roomId, shopId2, itemId, zIsGroupingBuy, string, h5Url, receiveAddressId, jSONObjectLJIJI6, applyCoupon, null, activityId, newSourceId, creativeId, logExtra, adExtraData, groupId, skuPrerenderId, channelId, channelType, cpsTrack, forceYataSku, bizIdentifier);
                    SKUCallback sKUCallback = new SKUCallback();
                    sKUCallback.setAdLogCallBack(new ALambdaS944S0100000_7(skuMobParam, 12));
                    sKUCallback.setShowAndDismissListener(new ALambdaS891S0100000_7(function14, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 86));
                    sKUCallback.setRefreshDetailInfoCallback(new ALambdaS891S0100000_7(function13, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 87));
                    sKUCallback.setCartListener(function32);
                    iShoppingAbilities.openSKU(fragmentManager, sKURequired, sKUOptional, sKUCallback);
                    return;
                }
                return;
            }
            IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
            if (iECCommonService == null) {
                return;
            }
            IECCommonService.DefaultImpls.showSkuPanel$default(iECCommonService, fragmentManager, LIZ(trackerData, productDetailPageParams, dataCollection, skuMobParam, map, skuRestoreState2, null, rebateId, shopId, withSku, str, str2, couponId, num3, str5, num4), null, btmModel2, null, new ALambdaS944S0100000_7(skuMobParam, 11), null, new ALambdaS23S0500000_7(function14, (Function1<? super SkuRestoreState, Unit>) function05, (Function0<Unit>) dataCollection, (SkuDataCollection) function06, (Function0<Unit>) function04, (Function0<Unit>) 0), new ALambdaS891S0100000_7(function13, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 84), new ALambdaS891S0100000_7(function32, (Function3<? super String, ? super String, ? super Long, Unit>) 85), null, i3, null, null, MessageConstant.CommandId.COMMAND_BASE, null);
        }
    }
}
