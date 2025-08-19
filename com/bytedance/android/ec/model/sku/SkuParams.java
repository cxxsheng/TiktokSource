package com.bytedance.android.ec.model.sku;

import com.bytedance.android.ec.model.BuyNowPreloadParams;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuParams implements Serializable {
    public final int actionType;
    public final ECAdLogExtra adLogExtra;
    public String addCartEntranceInfo;
    public final Integer addCartOptLive;
    public final boolean addShopCart;
    public int addToastType;
    public String addressDetail;
    public final String anchorBuyNowLogData;
    public final int applyCoupon;
    public final String authorId;
    public final String authorOpenId;
    public final List<PromotionBenefitLabel> benefitLabels;
    public final String bizCampaignType;
    public final String bizIdentifier;
    public final ECBoltParam boltParam;
    public final BuyNowPreloadParams buyNowPreloadParams;
    public final String channelId;
    public final Integer channelType;
    public final String combinationId;
    public final String commodityType;
    public transient JSONObject couponLogData;
    public final CpsParams cpsParams;
    public final String cpsTrack;
    public Boolean createNewActivity;
    public DefaultSelect defaultSelect;
    public final String detailUrl;
    public String diffTag;
    public final String ecomEntranceForm;
    public final String ecomGroupType;
    public boolean enableAddCartFailToastForSchema;
    public final String enterFrom;
    public final String enterFromMerge;
    public final String enterMethod;
    public String entranceInfo;
    public Map<String, String> eventParams;
    public String eventSessionId;
    public String extraParams;
    public Integer forceYataSku;
    public final String h5Url;
    public transient Integer heightPercent;
    public final boolean isGroupingBuy;
    public final boolean isMulti;
    public final boolean isSchemaOpen;
    public final String itemId;
    public final ECAdInfo latestRecommendFeedAdInfo;
    public final Map<String, String> liveEventParams;
    public String liveShopMode;
    public String logData;
    public final float maskAlpha;
    public final String maskBackgroundColor;
    public final String method;
    public String monitorId;
    public final String nGroupBuyToken;
    public final Boolean openWithSass;
    public final SkuOrderParams orderParams;
    public final String originId;
    public final String originType;
    public final Integer panelWidth;
    public SkuPoiInfo poiInfo;
    public final Boolean popOnWindow;
    public final boolean preCheckSpecItem;
    public final String processMonitorRdTag;
    public final String productId;
    public final String productSourcePage;
    public final String promotionId;
    public final String promotionLogId;
    public final String receiveAddressId;
    public long resumeTime;
    public final String roomId;
    public final Integer roomItemType;
    public int roomType;
    public final int sceneType;
    public final boolean scrollToDouInstallment;
    public final String searchParams;
    public final String secAuthorId;
    public String selectCarId;
    public final String shopId;
    public final boolean showNotice;
    public SkuExtraData skuExtraData;
    public final String skuLogExtra;
    public String skuLogId;
    public final String skuPrerenderId;
    public final String skuSessionId;
    public final SkuRestoreState skuState;
    public final String sourcePage;
    public Integer specMode;
    public Long specModeTime;
    public final String spellGroupId;
    public final int standardAddCartToastType;
    public final Integer termCount;
    public final Integer touTiaoAppId;
    public String trackExtra;
    public String transmissibleJson;
    public String uniqueId;
    public final boolean usePrerenderSku;
    public final String v3EventAdditions;
    public String warehouseListID;

    @Deprecated(message = "Android蒙层对自定义颜色适配有问题，采用dim方案，用&mask_alpha=0.5")
    public static /* synthetic */ void getMaskBackgroundColor$annotations() {
    }

    public final int getActionType() {
        return this.actionType;
    }

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final String getAddCartEntranceInfo() {
        return this.addCartEntranceInfo;
    }

    public final Integer getAddCartOptLive() {
        return this.addCartOptLive;
    }

    public final boolean getAddShopCart() {
        return this.addShopCart;
    }

    public final int getAddToastType() {
        return this.addToastType;
    }

    public final String getAddressDetail() {
        return this.addressDetail;
    }

    public final String getAnchorBuyNowLogData() {
        return this.anchorBuyNowLogData;
    }

    public final int getApplyCoupon() {
        return this.applyCoupon;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorOpenId() {
        return this.authorOpenId;
    }

    public final List<PromotionBenefitLabel> getBenefitLabels() {
        return this.benefitLabels;
    }

    public final String getBizCampaignType() {
        return this.bizCampaignType;
    }

    public final String getBizIdentifier() {
        return this.bizIdentifier;
    }

    public final ECBoltParam getBoltParam() {
        return this.boltParam;
    }

    public final BuyNowPreloadParams getBuyNowPreloadParams() {
        return this.buyNowPreloadParams;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getCombinationId() {
        return this.combinationId;
    }

    public final String getCommodityType() {
        return this.commodityType;
    }

    public final JSONObject getCouponLogData() {
        return this.couponLogData;
    }

    public final CpsParams getCpsParams() {
        return this.cpsParams;
    }

    public final String getCpsTrack() {
        return this.cpsTrack;
    }

    public final Boolean getCreateNewActivity() {
        return this.createNewActivity;
    }

    public final DefaultSelect getDefaultSelect() {
        return this.defaultSelect;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final String getDiffTag() {
        return this.diffTag;
    }

    public final String getEcomEntranceForm() {
        return this.ecomEntranceForm;
    }

    public final String getEcomGroupType() {
        return this.ecomGroupType;
    }

    public final boolean getEnableAddCartFailToastForSchema() {
        return this.enableAddCartFailToastForSchema;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final Map<String, String> getEventParams() {
        return this.eventParams;
    }

    public final String getEventSessionId() {
        return this.eventSessionId;
    }

    public final String getExtraParams() {
        return this.extraParams;
    }

    public final Integer getForceYataSku() {
        return this.forceYataSku;
    }

    public final String getH5Url() {
        return this.h5Url;
    }

    public final Integer getHeightPercent() {
        return this.heightPercent;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final ECAdInfo getLatestRecommendFeedAdInfo() {
        return this.latestRecommendFeedAdInfo;
    }

    public final Map<String, String> getLiveEventParams() {
        return this.liveEventParams;
    }

    public final String getLiveShopMode() {
        return this.liveShopMode;
    }

    public final String getLogData() {
        return this.logData;
    }

    public final float getMaskAlpha() {
        return this.maskAlpha;
    }

    public final String getMaskBackgroundColor() {
        return this.maskBackgroundColor;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getMonitorId() {
        return this.monitorId;
    }

    public final String getNGroupBuyToken() {
        return this.nGroupBuyToken;
    }

    public final Boolean getOpenWithSass() {
        return this.openWithSass;
    }

    public final SkuOrderParams getOrderParams() {
        return this.orderParams;
    }

    public final String getOriginId() {
        return this.originId;
    }

    public final String getOriginType() {
        return this.originType;
    }

    public final Integer getPanelWidth() {
        return this.panelWidth;
    }

    public final SkuPoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final Boolean getPopOnWindow() {
        return this.popOnWindow;
    }

    public final boolean getPreCheckSpecItem() {
        return this.preCheckSpecItem;
    }

    public final String getProcessMonitorRdTag() {
        return this.processMonitorRdTag;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductSourcePage() {
        return this.productSourcePage;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getPromotionLogId() {
        return this.promotionLogId;
    }

    public final String getReceiveAddressId() {
        return this.receiveAddressId;
    }

    public final long getResumeTime() {
        return this.resumeTime;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final Integer getRoomItemType() {
        return this.roomItemType;
    }

    public final int getRoomType() {
        return this.roomType;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final boolean getScrollToDouInstallment() {
        return this.scrollToDouInstallment;
    }

    public final String getSearchParams() {
        return this.searchParams;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSelectCarId() {
        return this.selectCarId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final boolean getShowNotice() {
        return this.showNotice;
    }

    public final SkuExtraData getSkuExtraData() {
        return this.skuExtraData;
    }

    public final String getSkuLogExtra() {
        return this.skuLogExtra;
    }

    public final String getSkuLogId() {
        return this.skuLogId;
    }

    public final String getSkuPrerenderId() {
        return this.skuPrerenderId;
    }

    public final String getSkuSessionId() {
        return this.skuSessionId;
    }

    public final SkuRestoreState getSkuState() {
        return this.skuState;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final Integer getSpecMode() {
        return this.specMode;
    }

    public final Long getSpecModeTime() {
        return this.specModeTime;
    }

    public final String getSpellGroupId() {
        return this.spellGroupId;
    }

    public final int getStandardAddCartToastType() {
        return this.standardAddCartToastType;
    }

    public final Integer getTermCount() {
        return this.termCount;
    }

    public final Integer getTouTiaoAppId() {
        return this.touTiaoAppId;
    }

    public final String getTrackExtra() {
        return this.trackExtra;
    }

    public final String getTransmissibleJson() {
        return this.transmissibleJson;
    }

    public final String getUniqueId() {
        return this.uniqueId;
    }

    public final boolean getUsePrerenderSku() {
        return this.usePrerenderSku;
    }

    public final String getV3EventAdditions() {
        return this.v3EventAdditions;
    }

    public final String getWarehouseListID() {
        return this.warehouseListID;
    }

    public final boolean isGroupingBuy() {
        return this.isGroupingBuy;
    }

    public final boolean isMulti() {
        return this.isMulti;
    }

    public final boolean isSchemaOpen() {
        return this.isSchemaOpen;
    }

    public SkuParams(DefaultSelect defaultSelect, SkuExtraData skuExtraData, SkuRestoreState skuRestoreState, Boolean bool, BuyNowPreloadParams buyNowPreloadParams, int i, String str, Integer num, String str2, boolean z, boolean z2, String skuPrerenderId, Integer num2, boolean z3, String str3, String promotionId, String str4, boolean z4, String str5, String str6, String authorId, String secAuthorId, String authorOpenId, String str7, String str8, boolean z5, int i2, int i3, String str9, String str10, int i4, String str11, List<PromotionBenefitLabel> list, String str12, String str13, String str14, Integer num3, String str15, String str16, String str17, String str18, Integer num4, String str19, SkuPoiInfo skuPoiInfo, Boolean bool2, String str20, boolean z6, Integer num5, Integer num6, Long l, Integer num7, Integer num8, Integer num9, String str21, float f, Boolean bool3, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, CpsParams cpsParams, String str22, String str23, String str24, JSONObject jSONObject, Map<String, String> eventParams, String str25, String method, String str26, long j, String processMonitorRdTag, String str27, String str28, String str29, String str30, String str31, boolean z7, String str32, String str33, ECAdInfo eCAdInfo, String str34, String str35, String str36, Map<String, String> liveEventParams, int i5, int i6, boolean z8, String str37, String originType, String originId, boolean z9, String str38, String str39, String str40, SkuOrderParams skuOrderParams, String str41, String str42, String str43, String str44) {
        Intrinsics.checkNotNullParameter(skuPrerenderId, "skuPrerenderId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(authorOpenId, "authorOpenId");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(processMonitorRdTag, "processMonitorRdTag");
        Intrinsics.checkNotNullParameter(liveEventParams, "liveEventParams");
        Intrinsics.checkNotNullParameter(originType, "originType");
        Intrinsics.checkNotNullParameter(originId, "originId");
        this.defaultSelect = defaultSelect;
        this.skuExtraData = skuExtraData;
        this.skuState = skuRestoreState;
        this.createNewActivity = bool;
        this.buyNowPreloadParams = buyNowPreloadParams;
        this.roomType = i;
        this.skuLogId = str;
        this.roomItemType = num;
        this.promotionLogId = str2;
        this.preCheckSpecItem = z;
        this.usePrerenderSku = z2;
        this.skuPrerenderId = skuPrerenderId;
        this.addCartOptLive = num2;
        this.showNotice = z3;
        this.productId = str3;
        this.promotionId = promotionId;
        this.commodityType = str4;
        this.isMulti = z4;
        this.shopId = str5;
        this.combinationId = str6;
        this.authorId = authorId;
        this.secAuthorId = secAuthorId;
        this.authorOpenId = authorOpenId;
        this.itemId = str7;
        this.roomId = str8;
        this.isGroupingBuy = z5;
        this.actionType = i2;
        this.sceneType = i3;
        this.selectCarId = str9;
        this.h5Url = str10;
        this.applyCoupon = i4;
        this.detailUrl = str11;
        this.benefitLabels = list;
        this.nGroupBuyToken = str12;
        this.bizIdentifier = str13;
        this.channelId = str14;
        this.channelType = num3;
        this.enterFrom = str15;
        this.ecomEntranceForm = str16;
        this.productSourcePage = str17;
        this.bizCampaignType = str18;
        this.touTiaoAppId = num4;
        this.receiveAddressId = str19;
        this.poiInfo = skuPoiInfo;
        this.popOnWindow = bool2;
        this.skuSessionId = str20;
        this.scrollToDouInstallment = z6;
        this.termCount = num5;
        this.specMode = num6;
        this.specModeTime = l;
        this.forceYataSku = num7;
        this.panelWidth = num8;
        this.heightPercent = num9;
        this.maskBackgroundColor = str21;
        this.maskAlpha = f;
        this.openWithSass = bool3;
        this.adLogExtra = eCAdLogExtra;
        this.boltParam = eCBoltParam;
        this.cpsParams = cpsParams;
        this.cpsTrack = str22;
        this.trackExtra = str23;
        this.entranceInfo = str24;
        this.couponLogData = jSONObject;
        this.eventParams = eventParams;
        this.logData = str25;
        this.method = method;
        this.monitorId = str26;
        this.resumeTime = j;
        this.processMonitorRdTag = processMonitorRdTag;
        this.ecomGroupType = str27;
        this.enterFromMerge = str28;
        this.sourcePage = str29;
        this.enterMethod = str30;
        this.searchParams = str31;
        this.addShopCart = z7;
        this.anchorBuyNowLogData = str32;
        this.spellGroupId = str33;
        this.latestRecommendFeedAdInfo = eCAdInfo;
        this.v3EventAdditions = str34;
        this.transmissibleJson = str35;
        this.skuLogExtra = str36;
        this.liveEventParams = liveEventParams;
        this.addToastType = i5;
        this.standardAddCartToastType = i6;
        this.enableAddCartFailToastForSchema = z8;
        this.addCartEntranceInfo = str37;
        this.originType = originType;
        this.originId = originId;
        this.isSchemaOpen = z9;
        this.addressDetail = str38;
        this.extraParams = str39;
        this.eventSessionId = str40;
        this.orderParams = skuOrderParams;
        this.diffTag = str41;
        this.uniqueId = str42;
        this.warehouseListID = str43;
        this.liveShopMode = str44;
    }

    public final boolean isFrom3D() {
        if (this.sceneType == 601) {
            return true;
        }
        return false;
    }

    public final boolean isFromAnchorV3() {
        int i = this.sceneType;
        if (i != 101 && i != 102) {
            return false;
        }
        return true;
    }

    public final boolean isFromCartOrInsurance() {
        if (!isFromShopCart() && !isFromInsuranceApply()) {
            return false;
        }
        return true;
    }

    public final boolean isFromHomePageOneCent() {
        if (this.sceneType == 1101) {
            return true;
        }
        return false;
    }

    public final boolean isFromInsuranceApply() {
        if (this.sceneType == 1001) {
            return true;
        }
        return false;
    }

    public final boolean isFromLiveRoom() {
        if (this.sceneType == 201) {
            return true;
        }
        return false;
    }

    public final boolean isFromMallFeed() {
        if (this.sceneType == 302) {
            return true;
        }
        return false;
    }

    public final boolean isFromMatchAnchor() {
        if (this.sceneType == 701) {
            return true;
        }
        return false;
    }

    public final boolean isFromMatchLive() {
        if (this.sceneType == 702) {
            return true;
        }
        return false;
    }

    public final boolean isFromMatchNoPic() {
        if (this.sceneType == 703) {
            return true;
        }
        return false;
    }

    public final boolean isFromMixPage() {
        if (this.sceneType == 1301) {
            return true;
        }
        return false;
    }

    public final boolean isFromPlayback() {
        if (this.sceneType == 202) {
            return true;
        }
        return false;
    }

    public final boolean isFromShopCart() {
        if (this.sceneType == 901) {
            return true;
        }
        return false;
    }

    public final boolean isFromSuperMarket() {
        if (this.sceneType == 1201) {
            return true;
        }
        return false;
    }

    public final boolean isFromVideoFeed() {
        if (this.sceneType == 301) {
            return true;
        }
        return false;
    }

    public final boolean isLiveSkuCheck() {
        if (!isFromPlayback() && !isFromLiveRoom()) {
            return false;
        }
        return true;
    }

    public final boolean isFromMatchPurchase() {
        if (!isFromMatchLive() && !isFromMatchAnchor() && !isFromMatchNoPic()) {
            return false;
        }
        return true;
    }

    public final boolean isFromProductDetail() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101, 102}).contains(Integer.valueOf(this.sceneType));
    }

    public final JSONObject asJsonDescription() throws JSONException {
        JSONObject jSONObjectAsJSONDescription;
        JSONObject jSONObjectAsJSONDescription2;
        JSONObject jSONObjectAsJSONDescription3;
        JSONObject jSONObject = new JSONObject();
        DefaultSelect defaultSelect = this.defaultSelect;
        JSONObject jSONObjectAsJSONDescription4 = null;
        if (defaultSelect != null) {
            jSONObjectAsJSONDescription = defaultSelect.asJSONDescription();
        } else {
            jSONObjectAsJSONDescription = null;
        }
        jSONObject.put("default_select", jSONObjectAsJSONDescription);
        SkuExtraData skuExtraData = this.skuExtraData;
        if (skuExtraData != null) {
            jSONObjectAsJSONDescription2 = skuExtraData.asJSONDescription();
        } else {
            jSONObjectAsJSONDescription2 = null;
        }
        jSONObject.put("sku_extra_data", jSONObjectAsJSONDescription2);
        jSONObject.put("sku_state", this.skuState);
        jSONObject.put("create_new_activity", this.createNewActivity);
        BuyNowPreloadParams buyNowPreloadParams = this.buyNowPreloadParams;
        if (buyNowPreloadParams != null) {
            jSONObjectAsJSONDescription3 = buyNowPreloadParams.asJSONDescription();
        } else {
            jSONObjectAsJSONDescription3 = null;
        }
        jSONObject.put("buy_now_preload_params", jSONObjectAsJSONDescription3);
        jSONObject.put("room_type", this.roomType);
        jSONObject.put("sku_log_id", this.skuLogId);
        jSONObject.put("room_item_type", this.roomItemType);
        jSONObject.put("promotion_log_id", this.promotionLogId);
        jSONObject.put("pre_check_spec_item", this.preCheckSpecItem);
        jSONObject.put("use_prerender_sku", this.usePrerenderSku);
        jSONObject.put("sku_prerender_id", this.skuPrerenderId);
        jSONObject.put("add_cart_opt_live", this.addCartOptLive);
        jSONObject.put("show_notice", this.showNotice);
        jSONObject.put("product_id", this.productId);
        jSONObject.put("promotion_id", this.promotionId);
        jSONObject.put("commodity_type", this.commodityType);
        jSONObject.put("is_multi", this.isMulti);
        jSONObject.put("shop_id", this.shopId);
        jSONObject.put("combination_id", this.combinationId);
        jSONObject.put("author_id", this.authorId);
        jSONObject.put("sec_author_id", this.secAuthorId);
        jSONObject.put("author_open_id", this.authorOpenId);
        jSONObject.put("item_id", this.itemId);
        jSONObject.put("room_id", this.roomId);
        jSONObject.put("is_grouping_buy", this.isGroupingBuy);
        jSONObject.put("action_type", this.actionType);
        jSONObject.put("scene_type", this.sceneType);
        jSONObject.put("select_car_id", this.selectCarId);
        jSONObject.put("h5_url", this.h5Url);
        jSONObject.put("apply_coupon", this.applyCoupon);
        jSONObject.put("detail_url", this.detailUrl);
        jSONObject.put("benefit_labels", this.benefitLabels);
        jSONObject.put("channel_id", this.channelId);
        jSONObject.put("channel_type", this.channelType);
        jSONObject.put("enter_from", this.enterFrom);
        jSONObject.put("ecom_entrance_form", this.ecomEntranceForm);
        jSONObject.put("product_source_page", this.productSourcePage);
        jSONObject.put("receive_address_id", this.receiveAddressId);
        jSONObject.put("pop_on_window", this.popOnWindow);
        jSONObject.put("sku_session_id", this.skuSessionId);
        jSONObject.put("scroll_to_dou_installment", this.scrollToDouInstallment);
        jSONObject.put("term_count", this.termCount);
        jSONObject.put("spec_mode", this.specMode);
        jSONObject.put("spec_mode_time", this.specModeTime);
        jSONObject.put("panel_width", this.panelWidth);
        jSONObject.put("height_percent", this.heightPercent);
        jSONObject.put("mask_background_color", this.maskBackgroundColor);
        jSONObject.put("mask_alpha", Float.valueOf(this.maskAlpha));
        jSONObject.put("open_with_saas", this.openWithSass);
        jSONObject.put("ad_log_extra", GsonProtectorUtils.toJson(new Gson(), this.adLogExtra));
        jSONObject.put("bolt_param", GsonProtectorUtils.toJson(new Gson(), this.boltParam));
        jSONObject.put("cps_params", GsonProtectorUtils.toJson(new Gson(), this.cpsParams));
        jSONObject.put("cps_track", this.cpsTrack);
        jSONObject.put("track_extra", this.trackExtra);
        jSONObject.put("entrance_info", this.entranceInfo);
        jSONObject.put("eventParams", new JSONObject(this.eventParams));
        jSONObject.put("log_data", this.logData);
        jSONObject.put("monitor_id", this.monitorId);
        jSONObject.put("resume_time", this.resumeTime);
        jSONObject.put("method", this.method);
        jSONObject.put("ecom_group_type", this.ecomGroupType);
        jSONObject.put("enter_from_merge", this.enterFromMerge);
        jSONObject.put("source_page", this.sourcePage);
        jSONObject.put("enter_method", this.enterMethod);
        jSONObject.put("search_params", this.searchParams);
        jSONObject.put("add_shop_cart", this.addShopCart);
        jSONObject.put("anchor_buy_now_log_data", this.anchorBuyNowLogData);
        jSONObject.put("spell_group_id", this.spellGroupId);
        ECAdInfo eCAdInfo = this.latestRecommendFeedAdInfo;
        if (eCAdInfo != null) {
            jSONObjectAsJSONDescription4 = eCAdInfo.asJSONDescription();
        }
        jSONObject.put("latest_recommend_feed_ad_info", jSONObjectAsJSONDescription4);
        jSONObject.put("v3_event_additions", this.v3EventAdditions);
        jSONObject.put("transmissible_json", this.transmissibleJson);
        jSONObject.put("sku_log_extra", this.skuLogExtra);
        jSONObject.put("live_event_params", new JSONObject(this.liveEventParams));
        jSONObject.put("add_toast_type", this.addToastType);
        jSONObject.put("add_cart_entrance_info", this.addCartEntranceInfo);
        jSONObject.put("origin_type", this.originType);
        jSONObject.put("origin_id", this.originId);
        jSONObject.put("is_schema_open", this.isSchemaOpen);
        jSONObject.put("extra_params", this.extraParams);
        jSONObject.put("event_session_id", this.eventSessionId);
        return jSONObject;
    }

    public final void setAddCartEntranceInfo(String str) {
        this.addCartEntranceInfo = str;
    }

    public final void setAddToastType(int i) {
        this.addToastType = i;
    }

    public final void setAddressDetail(String str) {
        this.addressDetail = str;
    }

    public final void setCouponLogData(JSONObject jSONObject) {
        this.couponLogData = jSONObject;
    }

    public final void setCreateNewActivity(Boolean bool) {
        this.createNewActivity = bool;
    }

    public final void setDefaultSelect(DefaultSelect defaultSelect) {
        this.defaultSelect = defaultSelect;
    }

    public final void setDiffTag(String str) {
        this.diffTag = str;
    }

    public final void setEnableAddCartFailToastForSchema(boolean z) {
        this.enableAddCartFailToastForSchema = z;
    }

    public final void setEntranceInfo(String str) {
        this.entranceInfo = str;
    }

    public final void setEventSessionId(String str) {
        this.eventSessionId = str;
    }

    public final void setExtraParams(String str) {
        this.extraParams = str;
    }

    public final void setForceYataSku(Integer num) {
        this.forceYataSku = num;
    }

    public final void setHeightPercent(Integer num) {
        this.heightPercent = num;
    }

    public final void setLiveShopMode(String str) {
        this.liveShopMode = str;
    }

    public final void setLogData(String str) {
        this.logData = str;
    }

    public final void setMonitorId(String str) {
        this.monitorId = str;
    }

    public final void setPoiInfo(SkuPoiInfo skuPoiInfo) {
        this.poiInfo = skuPoiInfo;
    }

    public final void setResumeTime(long j) {
        this.resumeTime = j;
    }

    public final void setRoomType(int i) {
        this.roomType = i;
    }

    public final void setSelectCarId(String str) {
        this.selectCarId = str;
    }

    public final void setSkuExtraData(SkuExtraData skuExtraData) {
        this.skuExtraData = skuExtraData;
    }

    public final void setSkuLogId(String str) {
        this.skuLogId = str;
    }

    public final void setSpecMode(Integer num) {
        this.specMode = num;
    }

    public final void setSpecModeTime(Long l) {
        this.specModeTime = l;
    }

    public final void setTrackExtra(String str) {
        this.trackExtra = str;
    }

    public final void setTransmissibleJson(String str) {
        this.transmissibleJson = str;
    }

    public final void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public final void setWarehouseListID(String str) {
        this.warehouseListID = str;
    }

    public final void setEventParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventParams = map;
    }
}
