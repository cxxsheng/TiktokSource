package com.bytedance.android.ec.model.response.anchorv3;

import X.C338710D9m;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.ImageComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class PromotionProductExtraStruct implements Serializable {
    public static final C338710D9m Companion = new Object() { // from class: X.0D9m
    };

    @SerializedName("addition_modules_data")
    public final Object additionModulesData;

    @SerializedName("modules_info")
    public final PromotionAdditionModulesInfoDTO additionModulesInfo;

    @SerializedName("alliance_key")
    public final String allianceKey;

    @SerializedName("already_buy")
    public Boolean alreadyBuy;

    @SerializedName("apply_coupon")
    public final Integer applyCoupon;

    @SerializedName("big_sale_info")
    public PromotionBigSaleStruct bigSaleInfo;

    @SerializedName("buy_button")
    public PromotionProductButtonStruct buyButton;

    @SerializedName("cart_num")
    public int cartNum;

    @SerializedName("cart_url")
    public final String cartUrl;

    @SerializedName("category_info")
    public final CategoryInfo categoryInfo;

    @SerializedName("combination")
    public final ImageComponent combination;

    @SerializedName("crossborder_info")
    public final PromotionCrossBorderStruct crossborderInfo;

    @SerializedName("detail_url")
    public final String detailUrl;

    @SerializedName("entrance_info")
    public final String entranceInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    @SerializedName("favorited")
    public Boolean favorited;

    @SerializedName("im_url")
    public final String imUrl;

    @SerializedName("image_extend")
    public final List<ImageExtend> imageExtend;

    @SerializedName("img_search_params")
    public final Map<String, String> imageSearchParams;

    @SerializedName("img_search_schema")
    public final String imgSearchSchema;

    @SerializedName("verify_info")
    public final String innerFlowVerifyInfo;

    @SerializedName("is_virtual_product")
    public Boolean isVirtualProduct;

    @SerializedName("lamps")
    public final List<PromotionLampStruct> lamps;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("marketing_channel")
    public final String marketingChannel;

    @SerializedName("mobiles")
    public final List<String> mobiles;

    @SerializedName("need_check")
    public Boolean needCheck;

    @SerializedName("origin_id")
    public final String originId;

    @SerializedName("origin_type")
    public final String originType;

    @SerializedName("pay_type")
    public Integer payType;

    @SerializedName("product_video")
    public PromotionVideoInfo productVideo;

    @SerializedName("replay_info")
    public final PromotionReplayInfo replayInfo;

    @SerializedName("reputation_percentage")
    public final double reputationPercentage;

    @SerializedName("reputation_score")
    public final double reputationScore;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    @SerializedName("screenshot_search_schema")
    public final String screenshotSearchSchema;

    @SerializedName("share_template")
    public final String shareTemplate;

    @SerializedName("shop_entry")
    public final PromotionBottomButtonStruct shopEntry;

    @SerializedName("shop_id")
    public final String shopId;

    @SerializedName("shopping_guide_attr")
    public final List<PromotionShoppingGuideItemStruct> shoppingGuideAttr;

    @SerializedName("shopping_guide_schema")
    public final String shoppingGuideSchema;

    @SerializedName("similar_type")
    public final String similarProductType;

    @SerializedName("time_sku")
    public final TimeSkuStruct timeSku;

    @SerializedName("title_search_schema")
    public final String titleSearchSchema;

    @SerializedName("topic_info")
    public final ProductTopicInfo topicInfo;

    @SerializedName("track_extra")
    public final String trackExtra;

    @SerializedName("visitor_count")
    public final long visitorCount;

    public final PromotionProductExtraStruct copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, PromotionProductButtonStruct promotionProductButtonStruct, long j, Integer num, List<PromotionLampStruct> list, List<String> list2, double d, double d2, String str8, Integer num2, String str9, PromotionBottomButtonStruct promotionBottomButtonStruct, String str10, Object obj, PromotionAdditionModulesInfoDTO promotionAdditionModulesInfoDTO, PromotionCrossBorderStruct promotionCrossBorderStruct, String str11, PromotionReplayInfo promotionReplayInfo, PromotionVideoInfo promotionVideoInfo, int i, PromotionBigSaleStruct promotionBigSaleStruct, String str12, String str13, List<ImageExtend> list3, List<PromotionShoppingGuideItemStruct> list4, String str14, ImageComponent imageComponent, TimeSkuStruct timeSkuStruct, String str15, ProductTopicInfo productTopicInfo, String str16, CategoryInfo categoryInfo, Map<String, String> map, String str17, String str18, Map<String, String> map2, String str19) {
        return new PromotionProductExtraStruct(str, str2, str3, str4, str5, str6, str7, bool, bool2, bool3, bool4, promotionProductButtonStruct, j, num, list, list2, d, d2, str8, num2, str9, promotionBottomButtonStruct, str10, obj, promotionAdditionModulesInfoDTO, promotionCrossBorderStruct, str11, promotionReplayInfo, promotionVideoInfo, i, promotionBigSaleStruct, str12, str13, list3, list4, str14, imageComponent, timeSkuStruct, str15, productTopicInfo, str16, categoryInfo, map, str17, str18, map2, str19);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductExtraStruct)) {
            return false;
        }
        PromotionProductExtraStruct promotionProductExtraStruct = (PromotionProductExtraStruct) obj;
        return Intrinsics.areEqual(this.originType, promotionProductExtraStruct.originType) && Intrinsics.areEqual(this.originId, promotionProductExtraStruct.originId) && Intrinsics.areEqual(this.allianceKey, promotionProductExtraStruct.allianceKey) && Intrinsics.areEqual(this.imUrl, promotionProductExtraStruct.imUrl) && Intrinsics.areEqual(this.cartUrl, promotionProductExtraStruct.cartUrl) && Intrinsics.areEqual(this.detailUrl, promotionProductExtraStruct.detailUrl) && Intrinsics.areEqual(this.shareTemplate, promotionProductExtraStruct.shareTemplate) && Intrinsics.areEqual(this.isVirtualProduct, promotionProductExtraStruct.isVirtualProduct) && Intrinsics.areEqual(this.alreadyBuy, promotionProductExtraStruct.alreadyBuy) && Intrinsics.areEqual(this.needCheck, promotionProductExtraStruct.needCheck) && Intrinsics.areEqual(this.favorited, promotionProductExtraStruct.favorited) && Intrinsics.areEqual(this.buyButton, promotionProductExtraStruct.buyButton) && this.visitorCount == promotionProductExtraStruct.visitorCount && Intrinsics.areEqual(this.payType, promotionProductExtraStruct.payType) && Intrinsics.areEqual(this.lamps, promotionProductExtraStruct.lamps) && Intrinsics.areEqual(this.mobiles, promotionProductExtraStruct.mobiles) && Double.compare(this.reputationScore, promotionProductExtraStruct.reputationScore) == 0 && Double.compare(this.reputationPercentage, promotionProductExtraStruct.reputationPercentage) == 0 && Intrinsics.areEqual(this.shopId, promotionProductExtraStruct.shopId) && Intrinsics.areEqual(this.applyCoupon, promotionProductExtraStruct.applyCoupon) && Intrinsics.areEqual(this.trackExtra, promotionProductExtraStruct.trackExtra) && Intrinsics.areEqual(this.shopEntry, promotionProductExtraStruct.shopEntry) && Intrinsics.areEqual(this.logExtra, promotionProductExtraStruct.logExtra) && Intrinsics.areEqual(this.additionModulesData, promotionProductExtraStruct.additionModulesData) && Intrinsics.areEqual(this.additionModulesInfo, promotionProductExtraStruct.additionModulesInfo) && Intrinsics.areEqual(this.crossborderInfo, promotionProductExtraStruct.crossborderInfo) && Intrinsics.areEqual(this.entranceInfo, promotionProductExtraStruct.entranceInfo) && Intrinsics.areEqual(this.replayInfo, promotionProductExtraStruct.replayInfo) && Intrinsics.areEqual(this.productVideo, promotionProductExtraStruct.productVideo) && this.cartNum == promotionProductExtraStruct.cartNum && Intrinsics.areEqual(this.bigSaleInfo, promotionProductExtraStruct.bigSaleInfo) && Intrinsics.areEqual(this.scene, promotionProductExtraStruct.scene) && Intrinsics.areEqual(this.innerFlowVerifyInfo, promotionProductExtraStruct.innerFlowVerifyInfo) && Intrinsics.areEqual(this.imageExtend, promotionProductExtraStruct.imageExtend) && Intrinsics.areEqual(this.shoppingGuideAttr, promotionProductExtraStruct.shoppingGuideAttr) && Intrinsics.areEqual(this.shoppingGuideSchema, promotionProductExtraStruct.shoppingGuideSchema) && Intrinsics.areEqual(this.combination, promotionProductExtraStruct.combination) && Intrinsics.areEqual(this.timeSku, promotionProductExtraStruct.timeSku) && Intrinsics.areEqual(this.similarProductType, promotionProductExtraStruct.similarProductType) && Intrinsics.areEqual(this.topicInfo, promotionProductExtraStruct.topicInfo) && Intrinsics.areEqual(this.marketingChannel, promotionProductExtraStruct.marketingChannel) && Intrinsics.areEqual(this.categoryInfo, promotionProductExtraStruct.categoryInfo) && Intrinsics.areEqual(this.extra, promotionProductExtraStruct.extra) && Intrinsics.areEqual(this.titleSearchSchema, promotionProductExtraStruct.titleSearchSchema) && Intrinsics.areEqual(this.imgSearchSchema, promotionProductExtraStruct.imgSearchSchema) && Intrinsics.areEqual(this.imageSearchParams, promotionProductExtraStruct.imageSearchParams) && Intrinsics.areEqual(this.screenshotSearchSchema, promotionProductExtraStruct.screenshotSearchSchema);
    }

    public int hashCode() {
        String str = this.originType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.originId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.allianceKey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.cartUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.detailUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.shareTemplate;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.isVirtualProduct;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.alreadyBuy;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.needCheck;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.favorited;
        int iHashCode11 = (iHashCode10 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        PromotionProductButtonStruct promotionProductButtonStruct = this.buyButton;
        int iHashCode12 = promotionProductButtonStruct == null ? 0 : promotionProductButtonStruct.hashCode();
        long j = this.visitorCount;
        int i = (((iHashCode11 + iHashCode12) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.payType;
        int iHashCode13 = (i + (num == null ? 0 : num.hashCode())) * 31;
        List<PromotionLampStruct> list = this.lamps;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.mobiles;
        int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.reputationScore);
        int i2 = (iHashCode15 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.reputationPercentage);
        int i3 = (i2 + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31;
        String str8 = this.shopId;
        int iHashCode16 = (i3 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num2 = this.applyCoupon;
        int iHashCode17 = (iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str9 = this.trackExtra;
        int iHashCode18 = (iHashCode17 + (str9 == null ? 0 : str9.hashCode())) * 31;
        PromotionBottomButtonStruct promotionBottomButtonStruct = this.shopEntry;
        int iHashCode19 = (iHashCode18 + (promotionBottomButtonStruct == null ? 0 : promotionBottomButtonStruct.hashCode())) * 31;
        String str10 = this.logExtra;
        int iHashCode20 = (iHashCode19 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Object obj = this.additionModulesData;
        int iHashCode21 = (iHashCode20 + (obj == null ? 0 : obj.hashCode())) * 31;
        PromotionAdditionModulesInfoDTO promotionAdditionModulesInfoDTO = this.additionModulesInfo;
        int iHashCode22 = (iHashCode21 + (promotionAdditionModulesInfoDTO == null ? 0 : promotionAdditionModulesInfoDTO.hashCode())) * 31;
        PromotionCrossBorderStruct promotionCrossBorderStruct = this.crossborderInfo;
        int iHashCode23 = (iHashCode22 + (promotionCrossBorderStruct == null ? 0 : promotionCrossBorderStruct.hashCode())) * 31;
        String str11 = this.entranceInfo;
        int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
        PromotionReplayInfo promotionReplayInfo = this.replayInfo;
        int iHashCode25 = (iHashCode24 + (promotionReplayInfo == null ? 0 : promotionReplayInfo.hashCode())) * 31;
        PromotionVideoInfo promotionVideoInfo = this.productVideo;
        int iHashCode26 = (((iHashCode25 + (promotionVideoInfo == null ? 0 : promotionVideoInfo.hashCode())) * 31) + this.cartNum) * 31;
        PromotionBigSaleStruct promotionBigSaleStruct = this.bigSaleInfo;
        int iHashCode27 = (iHashCode26 + (promotionBigSaleStruct == null ? 0 : promotionBigSaleStruct.hashCode())) * 31;
        String str12 = this.scene;
        int iHashCode28 = (iHashCode27 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.innerFlowVerifyInfo;
        int iHashCode29 = (iHashCode28 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List<ImageExtend> list3 = this.imageExtend;
        int iHashCode30 = (iHashCode29 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<PromotionShoppingGuideItemStruct> list4 = this.shoppingGuideAttr;
        int iHashCode31 = (iHashCode30 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str14 = this.shoppingGuideSchema;
        int iHashCode32 = (iHashCode31 + (str14 == null ? 0 : str14.hashCode())) * 31;
        ImageComponent imageComponent = this.combination;
        int iHashCode33 = (iHashCode32 + (imageComponent == null ? 0 : imageComponent.hashCode())) * 31;
        TimeSkuStruct timeSkuStruct = this.timeSku;
        int iHashCode34 = (iHashCode33 + (timeSkuStruct == null ? 0 : timeSkuStruct.hashCode())) * 31;
        String str15 = this.similarProductType;
        int iHashCode35 = (iHashCode34 + (str15 == null ? 0 : str15.hashCode())) * 31;
        ProductTopicInfo productTopicInfo = this.topicInfo;
        int iHashCode36 = (iHashCode35 + (productTopicInfo == null ? 0 : productTopicInfo.hashCode())) * 31;
        String str16 = this.marketingChannel;
        int iHashCode37 = (iHashCode36 + (str16 == null ? 0 : str16.hashCode())) * 31;
        CategoryInfo categoryInfo = this.categoryInfo;
        int iHashCode38 = (iHashCode37 + (categoryInfo == null ? 0 : categoryInfo.hashCode())) * 31;
        Map<String, String> map = this.extra;
        int iHashCode39 = (iHashCode38 + (map == null ? 0 : map.hashCode())) * 31;
        String str17 = this.titleSearchSchema;
        int iHashCode40 = (iHashCode39 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.imgSearchSchema;
        int iHashCode41 = (iHashCode40 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Map<String, String> map2 = this.imageSearchParams;
        int iHashCode42 = (iHashCode41 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str19 = this.screenshotSearchSchema;
        return iHashCode42 + (str19 != null ? str19.hashCode() : 0);
    }

    public String toString() {
        return "PromotionProductExtraStruct(originType=" + this.originType + ", originId=" + this.originId + ", allianceKey=" + this.allianceKey + ", imUrl=" + this.imUrl + ", cartUrl=" + this.cartUrl + ", detailUrl=" + this.detailUrl + ", shareTemplate=" + this.shareTemplate + ", isVirtualProduct=" + this.isVirtualProduct + ", alreadyBuy=" + this.alreadyBuy + ", needCheck=" + this.needCheck + ", favorited=" + this.favorited + ", buyButton=" + this.buyButton + ", visitorCount=" + this.visitorCount + ", payType=" + this.payType + ", lamps=" + this.lamps + ", mobiles=" + this.mobiles + ", reputationScore=" + this.reputationScore + ", reputationPercentage=" + this.reputationPercentage + ", shopId=" + this.shopId + ", applyCoupon=" + this.applyCoupon + ", trackExtra=" + this.trackExtra + ", shopEntry=" + this.shopEntry + ", logExtra=" + this.logExtra + ", additionModulesData=" + this.additionModulesData + ", additionModulesInfo=" + this.additionModulesInfo + ", crossborderInfo=" + this.crossborderInfo + ", entranceInfo=" + this.entranceInfo + ", replayInfo=" + this.replayInfo + ", productVideo=" + this.productVideo + ", cartNum=" + this.cartNum + ", bigSaleInfo=" + this.bigSaleInfo + ", scene=" + this.scene + ", innerFlowVerifyInfo=" + this.innerFlowVerifyInfo + ", imageExtend=" + this.imageExtend + ", shoppingGuideAttr=" + this.shoppingGuideAttr + ", shoppingGuideSchema=" + this.shoppingGuideSchema + ", combination=" + this.combination + ", timeSku=" + this.timeSku + ", similarProductType=" + this.similarProductType + ", topicInfo=" + this.topicInfo + ", marketingChannel=" + this.marketingChannel + ", categoryInfo=" + this.categoryInfo + ", extra=" + this.extra + ", titleSearchSchema=" + this.titleSearchSchema + ", imgSearchSchema=" + this.imgSearchSchema + ", imageSearchParams=" + this.imageSearchParams + ", screenshotSearchSchema=" + this.screenshotSearchSchema + ')';
    }

    public final Object getAdditionModulesData() {
        return this.additionModulesData;
    }

    public final PromotionAdditionModulesInfoDTO getAdditionModulesInfo() {
        return this.additionModulesInfo;
    }

    public final String getAllianceKey() {
        return this.allianceKey;
    }

    public final Boolean getAlreadyBuy() {
        return this.alreadyBuy;
    }

    public final Integer getApplyCoupon() {
        return this.applyCoupon;
    }

    public final PromotionBigSaleStruct getBigSaleInfo() {
        return this.bigSaleInfo;
    }

    public final PromotionProductButtonStruct getBuyButton() {
        return this.buyButton;
    }

    public final int getCartNum() {
        return this.cartNum;
    }

    public final String getCartUrl() {
        return this.cartUrl;
    }

    public final CategoryInfo getCategoryInfo() {
        return this.categoryInfo;
    }

    public final ImageComponent getCombination() {
        return this.combination;
    }

    public final PromotionCrossBorderStruct getCrossborderInfo() {
        return this.crossborderInfo;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final Boolean getFavorited() {
        return this.favorited;
    }

    public final String getImUrl() {
        return this.imUrl;
    }

    public final List<ImageExtend> getImageExtend() {
        return this.imageExtend;
    }

    public final Map<String, String> getImageSearchParams() {
        return this.imageSearchParams;
    }

    public final String getImgSearchSchema() {
        return this.imgSearchSchema;
    }

    public final String getInnerFlowVerifyInfo() {
        return this.innerFlowVerifyInfo;
    }

    public final List<PromotionLampStruct> getLamps() {
        return this.lamps;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getMarketingChannel() {
        return this.marketingChannel;
    }

    public final List<String> getMobiles() {
        return this.mobiles;
    }

    public final Boolean getNeedCheck() {
        return this.needCheck;
    }

    public final String getOriginId() {
        return this.originId;
    }

    public final String getOriginType() {
        return this.originType;
    }

    public final Integer getPayType() {
        return this.payType;
    }

    public final PromotionVideoInfo getProductVideo() {
        return this.productVideo;
    }

    public final PromotionReplayInfo getReplayInfo() {
        return this.replayInfo;
    }

    public final double getReputationPercentage() {
        return this.reputationPercentage;
    }

    public final double getReputationScore() {
        return this.reputationScore;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getScreenshotSearchSchema() {
        return this.screenshotSearchSchema;
    }

    public final String getShareTemplate() {
        return this.shareTemplate;
    }

    public final PromotionBottomButtonStruct getShopEntry() {
        return this.shopEntry;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final List<PromotionShoppingGuideItemStruct> getShoppingGuideAttr() {
        return this.shoppingGuideAttr;
    }

    public final String getShoppingGuideSchema() {
        return this.shoppingGuideSchema;
    }

    public final String getSimilarProductType() {
        return this.similarProductType;
    }

    public final TimeSkuStruct getTimeSku() {
        return this.timeSku;
    }

    public final String getTitleSearchSchema() {
        return this.titleSearchSchema;
    }

    public final ProductTopicInfo getTopicInfo() {
        return this.topicInfo;
    }

    public final String getTrackExtra() {
        return this.trackExtra;
    }

    public final long getVisitorCount() {
        return this.visitorCount;
    }

    public final Boolean isVirtualProduct() {
        return this.isVirtualProduct;
    }

    public final String getBuyinTrack() {
        if (this.trackExtra == null) {
            return null;
        }
        try {
            return JSONObjectProtectorUtils.getString(new JSONObject(this.trackExtra), "buyin_track");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.mo.res4.anc.pro113", "gbuy3tra", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final String getCBizCombo() {
        if (this.trackExtra == null) {
            return null;
        }
        try {
            return JSONObjectProtectorUtils.getString(new JSONObject(this.trackExtra), "c_biz_combo");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.mo.res4.anc.pro113", "gcbizcom15", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public PromotionProductExtraStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, 0.0d, 0.0d, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAlreadyBuy(Boolean bool) {
        this.alreadyBuy = bool;
    }

    public final void setBigSaleInfo(PromotionBigSaleStruct promotionBigSaleStruct) {
        this.bigSaleInfo = promotionBigSaleStruct;
    }

    public final void setBuyButton(PromotionProductButtonStruct promotionProductButtonStruct) {
        this.buyButton = promotionProductButtonStruct;
    }

    public final void setCartNum(int i) {
        this.cartNum = i;
    }

    public final void setFavorited(Boolean bool) {
        this.favorited = bool;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setNeedCheck(Boolean bool) {
        this.needCheck = bool;
    }

    public final void setPayType(Integer num) {
        this.payType = num;
    }

    public final void setProductVideo(PromotionVideoInfo promotionVideoInfo) {
        this.productVideo = promotionVideoInfo;
    }

    public final void setVirtualProduct(Boolean bool) {
        this.isVirtualProduct = bool;
    }

    public PromotionProductExtraStruct(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, PromotionProductButtonStruct promotionProductButtonStruct, long j, Integer num, List<PromotionLampStruct> list, List<String> list2, double d, double d2, String str8, Integer num2, String str9, PromotionBottomButtonStruct promotionBottomButtonStruct, String str10, Object obj, PromotionAdditionModulesInfoDTO promotionAdditionModulesInfoDTO, PromotionCrossBorderStruct promotionCrossBorderStruct, String str11, PromotionReplayInfo promotionReplayInfo, PromotionVideoInfo promotionVideoInfo, int i, PromotionBigSaleStruct promotionBigSaleStruct, String str12, String str13, List<ImageExtend> list3, List<PromotionShoppingGuideItemStruct> list4, String str14, ImageComponent imageComponent, TimeSkuStruct timeSkuStruct, String str15, ProductTopicInfo productTopicInfo, String str16, CategoryInfo categoryInfo, Map<String, String> map, String str17, String str18, Map<String, String> map2, String str19) {
        this.originType = str;
        this.originId = str2;
        this.allianceKey = str3;
        this.imUrl = str4;
        this.cartUrl = str5;
        this.detailUrl = str6;
        this.shareTemplate = str7;
        this.isVirtualProduct = bool;
        this.alreadyBuy = bool2;
        this.needCheck = bool3;
        this.favorited = bool4;
        this.buyButton = promotionProductButtonStruct;
        this.visitorCount = j;
        this.payType = num;
        this.lamps = list;
        this.mobiles = list2;
        this.reputationScore = d;
        this.reputationPercentage = d2;
        this.shopId = str8;
        this.applyCoupon = num2;
        this.trackExtra = str9;
        this.shopEntry = promotionBottomButtonStruct;
        this.logExtra = str10;
        this.additionModulesData = obj;
        this.additionModulesInfo = promotionAdditionModulesInfoDTO;
        this.crossborderInfo = promotionCrossBorderStruct;
        this.entranceInfo = str11;
        this.replayInfo = promotionReplayInfo;
        this.productVideo = promotionVideoInfo;
        this.cartNum = i;
        this.bigSaleInfo = promotionBigSaleStruct;
        this.scene = str12;
        this.innerFlowVerifyInfo = str13;
        this.imageExtend = list3;
        this.shoppingGuideAttr = list4;
        this.shoppingGuideSchema = str14;
        this.combination = imageComponent;
        this.timeSku = timeSkuStruct;
        this.similarProductType = str15;
        this.topicInfo = productTopicInfo;
        this.marketingChannel = str16;
        this.categoryInfo = categoryInfo;
        this.extra = map;
        this.titleSearchSchema = str17;
        this.imgSearchSchema = str18;
        this.imageSearchParams = map2;
        this.screenshotSearchSchema = str19;
    }
}
