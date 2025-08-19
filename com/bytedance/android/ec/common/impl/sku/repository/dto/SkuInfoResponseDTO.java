package com.bytedance.android.ec.common.impl.sku.repository.dto;

import com.bytedance.android.ec.common.impl.sku.model.ClothesSizeAssistantStruct;
import com.bytedance.android.ec.common.impl.sku.model.SkuBannerStruct;
import com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfo;
import com.bytedance.android.ec.common.impl.sku.model.SpecInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.api.LogPbData;
import com.bytedance.android.ec.model.sku.ButtonTipComponent;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.ec.model.sku.DisplayConfig;
import com.bytedance.android.ec.model.sku.OrderComponent;
import com.bytedance.android.ec.model.sku.PriceComponent;
import com.bytedance.android.ec.model.sku.SafeguardComponent;
import com.bytedance.android.ec.model.sku.SkuBottomButtons;
import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import com.bytedance.android.ec.model.sku.SkuTrustTags;
import com.bytedance.android.ec.model.sku.TopBannerComponent;
import com.bytedance.android.ec.model.sku.TradeModeComponent;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuInfoResponseDTO extends CommerceBaseResponse {

    @SerializedName("activity_icon")
    public final ECUrlModel activityIcon;

    @SerializedName("sku_add_cart_guide_info")
    public final SkuAddCartGuideInfo addCartGuideInfo;

    @SerializedName("atmosphere_background")
    public final ECUrlModel atmosphereBackground;

    @SerializedName("atmosphere_header")
    public final String atmosphereHeader;

    @SerializedName("banner")
    public final SkuBannerStruct banner;

    @SerializedName("benefit_label_text_style")
    public final int benefitLabelTextStyle;

    @SerializedName("big_cover")
    public final String bigCover;

    @SerializedName("big_pic")
    public final Map<String, String> bigPic;

    @SerializedName("button_label")
    public final String buttonLabel;

    @SerializedName("button_tip")
    public final ButtonTipComponent buttonTipComponent;

    @SerializedName("campaign_end_time")
    public final Long campaignEndTime;

    @SerializedName("campaign_start_time")
    public final Long campaignStartTime;

    @SerializedName("campaign_sub_type")
    public final Integer campaignSubType;

    @SerializedName("car_adapt_component")
    public final CarAdaptComponent carAdaptComponent;

    @SerializedName("clothes_size_assistant")
    public final ClothesSizeAssistantStruct clothesSizeAssistant;

    @SerializedName("combo_limit")
    public final Long comboLimit;

    @SerializedName("cover")
    public final String cover;

    @SerializedName("default_buttons")
    public final List<SkuBottomButtons> defaultButtons;

    @SerializedName("delivery_delay_day")
    public final Integer deliveryDelayDay;

    @SerializedName("delivery_delay_desc")
    public final String deliveryDelayDesc;

    @SerializedName("deposit_price")
    public final long depositPrice;

    @SerializedName("discount_price")
    public final Long discountPrice;

    @SerializedName("discount_price_header")
    public final String discountPriceHeader;

    @SerializedName("discount_price_header_style")
    public final int discountPriceStyleType;

    @SerializedName("display_config")
    public final DisplayConfig displayConfig;

    @SerializedName("given_product_stock")
    public final Integer givenProductStock;

    @SerializedName("has_given_product")
    public final Boolean hasGivenProduct;

    @SerializedName("installment_info")
    public final SkuInstallmentItemInfo installmentInfo;

    @SerializedName("limit_text")
    public final String limitText;

    @SerializedName("limit_toast")
    public final String limitToast;

    @SerializedName("log_extra")
    public final String logExtra;

    @SerializedName("log_pb")
    public final LogPbData logPb;

    @SerializedName("regular_price")
    public final Long marketPrice;

    @SerializedName("max_price")
    public final Long maxPrice;

    @SerializedName("min_limit_toast")
    public final String minLimitToast;

    @SerializedName("min_price")
    public final Long minPrice;

    @SerializedName("new_bonus_text")
    public String newBonusText;

    @SerializedName("order_component")
    public final OrderComponent orderComponent;

    @SerializedName("pic")
    public final Map<String, String> pictureMap;

    @SerializedName("poi_info")
    public final SkuPoiInfo poiInfo;

    @SerializedName("presell_delay_day")
    public final Integer presellDelayDay;

    @SerializedName("presell_delay_desc")
    public final String presellDelayDesc;

    @SerializedName("presell_type")
    public final Long presellType;

    @SerializedName("price_component")
    public final PriceComponent priceComponent;

    @SerializedName("price_header")
    public final String priceHeader;

    @SerializedName("price_header_style")
    public Integer priceHeaderStyle;

    @SerializedName("product_extra")
    public final String productExtra;

    @SerializedName("decision_infos")
    public final List<SafeguardComponent> safeguardComponents;

    @SerializedName("server_time")
    public final Long serverTime;

    @SerializedName("show_price_style")
    public final int showPriceStyle;

    @SerializedName("show_stock")
    public final boolean showStock;

    @SerializedName("show_event_track")
    public final Map<String, String> showTrackParams;

    @SerializedName("sku_type")
    public final Long skuType;

    @SerializedName("skus")
    public final Map<String, SkuItemInfo> skus;

    @SerializedName("small_pic")
    public final Map<String, String> smallPic;

    @SerializedName("specs")
    public final List<SpecInfo> specList;

    @SerializedName("status")
    public final int status;

    @SerializedName("top_banner")
    public final TopBannerComponent topBannerComponent;

    @SerializedName("trade_mode_component")
    public final TradeModeComponent tradeModeComponent;

    @SerializedName("trust_tags")
    public final SkuTrustTags trustTags;

    @SerializedName("unuse_min_price")
    public final Long unUseMinPrice;

    @SerializedName("update_action_option")
    public final UpdateActionOption updateActionOption;

    @SerializedName("user_min_limit")
    public final Long userMinLimit;

    public final SkuInfoResponseDTO copy(Map<String, SkuItemInfo> map, List<SpecInfo> list, String str, String str2, Map<String, String> map2, Map<String, String> map3, Map<String, String> map4, Long l, Long l2, String str3, Long l3, Long l4, String str4, String str5, Long l5, Long l6, String str6, Long l7, String str7, String str8, SkuInstallmentItemInfo skuInstallmentItemInfo, String str9, String str10, Integer num, String str11, Long l8, int i, long j, String str12, Long l9, Long l10, Long l11, Long l12, ECUrlModel eCUrlModel, SkuPoiInfo skuPoiInfo, LogPbData logPbData, Integer num2, Integer num3, String str13, ECUrlModel eCUrlModel2, Integer num4, Boolean bool, Integer num5, SkuBannerStruct skuBannerStruct, int i2, ClothesSizeAssistantStruct clothesSizeAssistantStruct, boolean z, int i3, int i4, List<SkuBottomButtons> list2, DisplayConfig displayConfig, CarAdaptComponent carAdaptComponent, OrderComponent orderComponent, PriceComponent priceComponent, String str14, TradeModeComponent tradeModeComponent, TopBannerComponent topBannerComponent, SkuTrustTags skuTrustTags, List<SafeguardComponent> list3, ButtonTipComponent buttonTipComponent, Map<String, String> map5, SkuAddCartGuideInfo skuAddCartGuideInfo, UpdateActionOption updateActionOption) {
        return new SkuInfoResponseDTO(map, list, str, str2, map2, map3, map4, l, l2, str3, l3, l4, str4, str5, l5, l6, str6, l7, str7, str8, skuInstallmentItemInfo, str9, str10, num, str11, l8, i, j, str12, l9, l10, l11, l12, eCUrlModel, skuPoiInfo, logPbData, num2, num3, str13, eCUrlModel2, num4, bool, num5, skuBannerStruct, i2, clothesSizeAssistantStruct, z, i3, i4, list2, displayConfig, carAdaptComponent, orderComponent, priceComponent, str14, tradeModeComponent, topBannerComponent, skuTrustTags, list3, buttonTipComponent, map5, skuAddCartGuideInfo, updateActionOption);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuInfoResponseDTO)) {
            return false;
        }
        SkuInfoResponseDTO skuInfoResponseDTO = (SkuInfoResponseDTO) obj;
        return Intrinsics.areEqual(this.skus, skuInfoResponseDTO.skus) && Intrinsics.areEqual(this.specList, skuInfoResponseDTO.specList) && Intrinsics.areEqual(this.cover, skuInfoResponseDTO.cover) && Intrinsics.areEqual(this.bigCover, skuInfoResponseDTO.bigCover) && Intrinsics.areEqual(this.pictureMap, skuInfoResponseDTO.pictureMap) && Intrinsics.areEqual(this.bigPic, skuInfoResponseDTO.bigPic) && Intrinsics.areEqual(this.smallPic, skuInfoResponseDTO.smallPic) && Intrinsics.areEqual(this.minPrice, skuInfoResponseDTO.minPrice) && Intrinsics.areEqual(this.maxPrice, skuInfoResponseDTO.maxPrice) && Intrinsics.areEqual(this.buttonLabel, skuInfoResponseDTO.buttonLabel) && Intrinsics.areEqual(this.comboLimit, skuInfoResponseDTO.comboLimit) && Intrinsics.areEqual(this.userMinLimit, skuInfoResponseDTO.userMinLimit) && Intrinsics.areEqual(this.limitToast, skuInfoResponseDTO.limitToast) && Intrinsics.areEqual(this.minLimitToast, skuInfoResponseDTO.minLimitToast) && Intrinsics.areEqual(this.unUseMinPrice, skuInfoResponseDTO.unUseMinPrice) && Intrinsics.areEqual(this.discountPrice, skuInfoResponseDTO.discountPrice) && Intrinsics.areEqual(this.discountPriceHeader, skuInfoResponseDTO.discountPriceHeader) && Intrinsics.areEqual(this.presellType, skuInfoResponseDTO.presellType) && Intrinsics.areEqual(this.deliveryDelayDesc, skuInfoResponseDTO.deliveryDelayDesc) && Intrinsics.areEqual(this.presellDelayDesc, skuInfoResponseDTO.presellDelayDesc) && Intrinsics.areEqual(this.installmentInfo, skuInfoResponseDTO.installmentInfo) && Intrinsics.areEqual(this.logExtra, skuInfoResponseDTO.logExtra) && Intrinsics.areEqual(this.priceHeader, skuInfoResponseDTO.priceHeader) && Intrinsics.areEqual(this.priceHeaderStyle, skuInfoResponseDTO.priceHeaderStyle) && Intrinsics.areEqual(this.newBonusText, skuInfoResponseDTO.newBonusText) && Intrinsics.areEqual(this.skuType, skuInfoResponseDTO.skuType) && this.status == skuInfoResponseDTO.status && this.depositPrice == skuInfoResponseDTO.depositPrice && Intrinsics.areEqual(this.limitText, skuInfoResponseDTO.limitText) && Intrinsics.areEqual(this.campaignStartTime, skuInfoResponseDTO.campaignStartTime) && Intrinsics.areEqual(this.campaignEndTime, skuInfoResponseDTO.campaignEndTime) && Intrinsics.areEqual(this.serverTime, skuInfoResponseDTO.serverTime) && Intrinsics.areEqual(this.marketPrice, skuInfoResponseDTO.marketPrice) && Intrinsics.areEqual(this.activityIcon, skuInfoResponseDTO.activityIcon) && Intrinsics.areEqual(this.poiInfo, skuInfoResponseDTO.poiInfo) && Intrinsics.areEqual(this.logPb, skuInfoResponseDTO.logPb) && Intrinsics.areEqual(this.presellDelayDay, skuInfoResponseDTO.presellDelayDay) && Intrinsics.areEqual(this.deliveryDelayDay, skuInfoResponseDTO.deliveryDelayDay) && Intrinsics.areEqual(this.atmosphereHeader, skuInfoResponseDTO.atmosphereHeader) && Intrinsics.areEqual(this.atmosphereBackground, skuInfoResponseDTO.atmosphereBackground) && Intrinsics.areEqual(this.campaignSubType, skuInfoResponseDTO.campaignSubType) && Intrinsics.areEqual(this.hasGivenProduct, skuInfoResponseDTO.hasGivenProduct) && Intrinsics.areEqual(this.givenProductStock, skuInfoResponseDTO.givenProductStock) && Intrinsics.areEqual(this.banner, skuInfoResponseDTO.banner) && this.benefitLabelTextStyle == skuInfoResponseDTO.benefitLabelTextStyle && Intrinsics.areEqual(this.clothesSizeAssistant, skuInfoResponseDTO.clothesSizeAssistant) && this.showStock == skuInfoResponseDTO.showStock && this.showPriceStyle == skuInfoResponseDTO.showPriceStyle && this.discountPriceStyleType == skuInfoResponseDTO.discountPriceStyleType && Intrinsics.areEqual(this.defaultButtons, skuInfoResponseDTO.defaultButtons) && Intrinsics.areEqual(this.displayConfig, skuInfoResponseDTO.displayConfig) && Intrinsics.areEqual(this.carAdaptComponent, skuInfoResponseDTO.carAdaptComponent) && Intrinsics.areEqual(this.orderComponent, skuInfoResponseDTO.orderComponent) && Intrinsics.areEqual(this.priceComponent, skuInfoResponseDTO.priceComponent) && Intrinsics.areEqual(this.productExtra, skuInfoResponseDTO.productExtra) && Intrinsics.areEqual(this.tradeModeComponent, skuInfoResponseDTO.tradeModeComponent) && Intrinsics.areEqual(this.topBannerComponent, skuInfoResponseDTO.topBannerComponent) && Intrinsics.areEqual(this.trustTags, skuInfoResponseDTO.trustTags) && Intrinsics.areEqual(this.safeguardComponents, skuInfoResponseDTO.safeguardComponents) && Intrinsics.areEqual(this.buttonTipComponent, skuInfoResponseDTO.buttonTipComponent) && Intrinsics.areEqual(this.showTrackParams, skuInfoResponseDTO.showTrackParams) && Intrinsics.areEqual(this.addCartGuideInfo, skuInfoResponseDTO.addCartGuideInfo) && Intrinsics.areEqual(this.updateActionOption, skuInfoResponseDTO.updateActionOption);
    }

    public int hashCode() {
        Map<String, SkuItemInfo> map = this.skus;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<SpecInfo> list = this.specList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.cover;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bigCover;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map2 = this.pictureMap;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.bigPic;
        int iHashCode6 = (iHashCode5 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, String> map4 = this.smallPic;
        int iHashCode7 = (iHashCode6 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Long l = this.minPrice;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.maxPrice;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.buttonLabel;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.comboLimit;
        int iHashCode11 = (iHashCode10 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.userMinLimit;
        int iHashCode12 = (iHashCode11 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str4 = this.limitToast;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.minLimitToast;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l5 = this.unUseMinPrice;
        int iHashCode15 = (iHashCode14 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.discountPrice;
        int iHashCode16 = (iHashCode15 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str6 = this.discountPriceHeader;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l7 = this.presellType;
        int iHashCode18 = (iHashCode17 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str7 = this.deliveryDelayDesc;
        int iHashCode19 = (iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.presellDelayDesc;
        int iHashCode20 = (iHashCode19 + (str8 == null ? 0 : str8.hashCode())) * 31;
        SkuInstallmentItemInfo skuInstallmentItemInfo = this.installmentInfo;
        int iHashCode21 = (iHashCode20 + (skuInstallmentItemInfo == null ? 0 : skuInstallmentItemInfo.hashCode())) * 31;
        String str9 = this.logExtra;
        int iHashCode22 = (iHashCode21 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.priceHeader;
        int iHashCode23 = (iHashCode22 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num = this.priceHeaderStyle;
        int iHashCode24 = (iHashCode23 + (num == null ? 0 : num.hashCode())) * 31;
        String str11 = this.newBonusText;
        int iHashCode25 = (iHashCode24 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Long l8 = this.skuType;
        int iHashCode26 = (((iHashCode25 + (l8 == null ? 0 : l8.hashCode())) * 31) + this.status) * 31;
        long j = this.depositPrice;
        int i = (iHashCode26 + ((int) (j ^ (j >>> 32)))) * 31;
        String str12 = this.limitText;
        int iHashCode27 = (i + (str12 == null ? 0 : str12.hashCode())) * 31;
        Long l9 = this.campaignStartTime;
        int iHashCode28 = (iHashCode27 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.campaignEndTime;
        int iHashCode29 = (iHashCode28 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.serverTime;
        int iHashCode30 = (iHashCode29 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.marketPrice;
        int iHashCode31 = (iHashCode30 + (l12 == null ? 0 : l12.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.activityIcon;
        int iHashCode32 = (iHashCode31 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        SkuPoiInfo skuPoiInfo = this.poiInfo;
        int iHashCode33 = (iHashCode32 + (skuPoiInfo == null ? 0 : skuPoiInfo.hashCode())) * 31;
        LogPbData logPbData = this.logPb;
        int iHashCode34 = (iHashCode33 + (logPbData == null ? 0 : logPbData.hashCode())) * 31;
        Integer num2 = this.presellDelayDay;
        int iHashCode35 = (iHashCode34 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.deliveryDelayDay;
        int iHashCode36 = (iHashCode35 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str13 = this.atmosphereHeader;
        int iHashCode37 = (iHashCode36 + (str13 == null ? 0 : str13.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.atmosphereBackground;
        int iHashCode38 = (iHashCode37 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        Integer num4 = this.campaignSubType;
        int iHashCode39 = (iHashCode38 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool = this.hasGivenProduct;
        int iHashCode40 = (iHashCode39 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num5 = this.givenProductStock;
        int iHashCode41 = (iHashCode40 + (num5 == null ? 0 : num5.hashCode())) * 31;
        SkuBannerStruct skuBannerStruct = this.banner;
        int iHashCode42 = (((iHashCode41 + (skuBannerStruct == null ? 0 : skuBannerStruct.hashCode())) * 31) + this.benefitLabelTextStyle) * 31;
        ClothesSizeAssistantStruct clothesSizeAssistantStruct = this.clothesSizeAssistant;
        int iHashCode43 = (((((((iHashCode42 + (clothesSizeAssistantStruct == null ? 0 : clothesSizeAssistantStruct.hashCode())) * 31) + (this.showStock ? 1231 : 1237)) * 31) + this.showPriceStyle) * 31) + this.discountPriceStyleType) * 31;
        List<SkuBottomButtons> list2 = this.defaultButtons;
        int iHashCode44 = (iHashCode43 + (list2 == null ? 0 : list2.hashCode())) * 31;
        DisplayConfig displayConfig = this.displayConfig;
        int iHashCode45 = (iHashCode44 + (displayConfig == null ? 0 : displayConfig.hashCode())) * 31;
        CarAdaptComponent carAdaptComponent = this.carAdaptComponent;
        int iHashCode46 = (iHashCode45 + (carAdaptComponent == null ? 0 : carAdaptComponent.hashCode())) * 31;
        OrderComponent orderComponent = this.orderComponent;
        int iHashCode47 = (iHashCode46 + (orderComponent == null ? 0 : orderComponent.hashCode())) * 31;
        PriceComponent priceComponent = this.priceComponent;
        int iHashCode48 = (iHashCode47 + (priceComponent == null ? 0 : priceComponent.hashCode())) * 31;
        String str14 = this.productExtra;
        int iHashCode49 = (iHashCode48 + (str14 == null ? 0 : str14.hashCode())) * 31;
        TradeModeComponent tradeModeComponent = this.tradeModeComponent;
        int iHashCode50 = (iHashCode49 + (tradeModeComponent == null ? 0 : tradeModeComponent.hashCode())) * 31;
        TopBannerComponent topBannerComponent = this.topBannerComponent;
        int iHashCode51 = (iHashCode50 + (topBannerComponent == null ? 0 : topBannerComponent.hashCode())) * 31;
        SkuTrustTags skuTrustTags = this.trustTags;
        int iHashCode52 = (iHashCode51 + (skuTrustTags == null ? 0 : skuTrustTags.hashCode())) * 31;
        List<SafeguardComponent> list3 = this.safeguardComponents;
        int iHashCode53 = (iHashCode52 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ButtonTipComponent buttonTipComponent = this.buttonTipComponent;
        int iHashCode54 = (iHashCode53 + (buttonTipComponent == null ? 0 : buttonTipComponent.hashCode())) * 31;
        Map<String, String> map5 = this.showTrackParams;
        int iHashCode55 = (iHashCode54 + (map5 == null ? 0 : map5.hashCode())) * 31;
        SkuAddCartGuideInfo skuAddCartGuideInfo = this.addCartGuideInfo;
        int iHashCode56 = (iHashCode55 + (skuAddCartGuideInfo == null ? 0 : skuAddCartGuideInfo.hashCode())) * 31;
        UpdateActionOption updateActionOption = this.updateActionOption;
        return iHashCode56 + (updateActionOption != null ? updateActionOption.hashCode() : 0);
    }

    public String toString() {
        return "SkuInfoResponseDTO(skus=" + this.skus + ", specList=" + this.specList + ", cover=" + this.cover + ", bigCover=" + this.bigCover + ", pictureMap=" + this.pictureMap + ", bigPic=" + this.bigPic + ", smallPic=" + this.smallPic + ", minPrice=" + this.minPrice + ", maxPrice=" + this.maxPrice + ", buttonLabel=" + this.buttonLabel + ", comboLimit=" + this.comboLimit + ", userMinLimit=" + this.userMinLimit + ", limitToast=" + this.limitToast + ", minLimitToast=" + this.minLimitToast + ", unUseMinPrice=" + this.unUseMinPrice + ", discountPrice=" + this.discountPrice + ", discountPriceHeader=" + this.discountPriceHeader + ", presellType=" + this.presellType + ", deliveryDelayDesc=" + this.deliveryDelayDesc + ", presellDelayDesc=" + this.presellDelayDesc + ", installmentInfo=" + this.installmentInfo + ", logExtra=" + this.logExtra + ", priceHeader=" + this.priceHeader + ", priceHeaderStyle=" + this.priceHeaderStyle + ", newBonusText=" + this.newBonusText + ", skuType=" + this.skuType + ", status=" + this.status + ", depositPrice=" + this.depositPrice + ", limitText=" + this.limitText + ", campaignStartTime=" + this.campaignStartTime + ", campaignEndTime=" + this.campaignEndTime + ", serverTime=" + this.serverTime + ", marketPrice=" + this.marketPrice + ", activityIcon=" + this.activityIcon + ", poiInfo=" + this.poiInfo + ", logPb=" + this.logPb + ", presellDelayDay=" + this.presellDelayDay + ", deliveryDelayDay=" + this.deliveryDelayDay + ", atmosphereHeader=" + this.atmosphereHeader + ", atmosphereBackground=" + this.atmosphereBackground + ", campaignSubType=" + this.campaignSubType + ", hasGivenProduct=" + this.hasGivenProduct + ", givenProductStock=" + this.givenProductStock + ", banner=" + this.banner + ", benefitLabelTextStyle=" + this.benefitLabelTextStyle + ", clothesSizeAssistant=" + this.clothesSizeAssistant + ", showStock=" + this.showStock + ", showPriceStyle=" + this.showPriceStyle + ", discountPriceStyleType=" + this.discountPriceStyleType + ", defaultButtons=" + this.defaultButtons + ", displayConfig=" + this.displayConfig + ", carAdaptComponent=" + this.carAdaptComponent + ", orderComponent=" + this.orderComponent + ", priceComponent=" + this.priceComponent + ", productExtra=" + this.productExtra + ", tradeModeComponent=" + this.tradeModeComponent + ", topBannerComponent=" + this.topBannerComponent + ", trustTags=" + this.trustTags + ", safeguardComponents=" + this.safeguardComponents + ", buttonTipComponent=" + this.buttonTipComponent + ", showTrackParams=" + this.showTrackParams + ", addCartGuideInfo=" + this.addCartGuideInfo + ", updateActionOption=" + this.updateActionOption + ')';
    }

    public final ECUrlModel getActivityIcon() {
        return this.activityIcon;
    }

    public final SkuAddCartGuideInfo getAddCartGuideInfo() {
        return this.addCartGuideInfo;
    }

    public final ECUrlModel getAtmosphereBackground() {
        return this.atmosphereBackground;
    }

    public final String getAtmosphereHeader() {
        return this.atmosphereHeader;
    }

    public final SkuBannerStruct getBanner() {
        return this.banner;
    }

    public final int getBenefitLabelTextStyle() {
        return this.benefitLabelTextStyle;
    }

    public final String getBigCover() {
        return this.bigCover;
    }

    public final Map<String, String> getBigPic() {
        return this.bigPic;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final ButtonTipComponent getButtonTipComponent() {
        return this.buttonTipComponent;
    }

    public final Long getCampaignEndTime() {
        return this.campaignEndTime;
    }

    public final Long getCampaignStartTime() {
        return this.campaignStartTime;
    }

    public final Integer getCampaignSubType() {
        return this.campaignSubType;
    }

    public final CarAdaptComponent getCarAdaptComponent() {
        return this.carAdaptComponent;
    }

    public final ClothesSizeAssistantStruct getClothesSizeAssistant() {
        return this.clothesSizeAssistant;
    }

    public final Long getComboLimit() {
        return this.comboLimit;
    }

    public final String getCover() {
        return this.cover;
    }

    public final List<SkuBottomButtons> getDefaultButtons() {
        return this.defaultButtons;
    }

    public final Integer getDeliveryDelayDay() {
        return this.deliveryDelayDay;
    }

    public final String getDeliveryDelayDesc() {
        return this.deliveryDelayDesc;
    }

    public final long getDepositPrice() {
        return this.depositPrice;
    }

    public final Long getDiscountPrice() {
        return this.discountPrice;
    }

    public final String getDiscountPriceHeader() {
        return this.discountPriceHeader;
    }

    public final int getDiscountPriceStyleType() {
        return this.discountPriceStyleType;
    }

    public final DisplayConfig getDisplayConfig() {
        return this.displayConfig;
    }

    public final Integer getGivenProductStock() {
        return this.givenProductStock;
    }

    public final Boolean getHasGivenProduct() {
        return this.hasGivenProduct;
    }

    public final SkuInstallmentItemInfo getInstallmentInfo() {
        return this.installmentInfo;
    }

    public final String getLimitText() {
        return this.limitText;
    }

    public final String getLimitToast() {
        return this.limitToast;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final LogPbData getLogPb() {
        return this.logPb;
    }

    public final Long getMarketPrice() {
        return this.marketPrice;
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final String getMinLimitToast() {
        return this.minLimitToast;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final String getNewBonusText() {
        return this.newBonusText;
    }

    public final OrderComponent getOrderComponent() {
        return this.orderComponent;
    }

    public final Map<String, String> getPictureMap() {
        return this.pictureMap;
    }

    public final SkuPoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final Integer getPresellDelayDay() {
        return this.presellDelayDay;
    }

    public final String getPresellDelayDesc() {
        return this.presellDelayDesc;
    }

    public final Long getPresellType() {
        return this.presellType;
    }

    public final PriceComponent getPriceComponent() {
        return this.priceComponent;
    }

    public final String getPriceHeader() {
        return this.priceHeader;
    }

    public final Integer getPriceHeaderStyle() {
        return this.priceHeaderStyle;
    }

    public final String getProductExtra() {
        return this.productExtra;
    }

    public final List<SafeguardComponent> getSafeguardComponents() {
        return this.safeguardComponents;
    }

    public final Long getServerTime() {
        return this.serverTime;
    }

    public final int getShowPriceStyle() {
        return this.showPriceStyle;
    }

    public final boolean getShowStock() {
        return this.showStock;
    }

    public final Map<String, String> getShowTrackParams() {
        return this.showTrackParams;
    }

    public final Long getSkuType() {
        return this.skuType;
    }

    public final Map<String, SkuItemInfo> getSkus() {
        return this.skus;
    }

    public final Map<String, String> getSmallPic() {
        return this.smallPic;
    }

    public final List<SpecInfo> getSpecList() {
        return this.specList;
    }

    public final int getStatus() {
        return this.status;
    }

    public final TopBannerComponent getTopBannerComponent() {
        return this.topBannerComponent;
    }

    public final TradeModeComponent getTradeModeComponent() {
        return this.tradeModeComponent;
    }

    public final SkuTrustTags getTrustTags() {
        return this.trustTags;
    }

    public final Long getUnUseMinPrice() {
        return this.unUseMinPrice;
    }

    public final UpdateActionOption getUpdateActionOption() {
        return this.updateActionOption;
    }

    public final Long getUserMinLimit() {
        return this.userMinLimit;
    }

    public SkuInfoResponseDTO() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 2, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2, null, true, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setNewBonusText(String str) {
        this.newBonusText = str;
    }

    public final void setPriceHeaderStyle(Integer num) {
        this.priceHeaderStyle = num;
    }

    public SkuInfoResponseDTO(Map<String, SkuItemInfo> map, List<SpecInfo> list, String str, String str2, Map<String, String> map2, Map<String, String> map3, Map<String, String> map4, Long l, Long l2, String str3, Long l3, Long l4, String str4, String str5, Long l5, Long l6, String str6, Long l7, String str7, String str8, SkuInstallmentItemInfo skuInstallmentItemInfo, String str9, String str10, Integer num, String str11, Long l8, int i, long j, String str12, Long l9, Long l10, Long l11, Long l12, ECUrlModel eCUrlModel, SkuPoiInfo skuPoiInfo, LogPbData logPbData, Integer num2, Integer num3, String str13, ECUrlModel eCUrlModel2, Integer num4, Boolean bool, Integer num5, SkuBannerStruct skuBannerStruct, int i2, ClothesSizeAssistantStruct clothesSizeAssistantStruct, boolean z, int i3, int i4, List<SkuBottomButtons> list2, DisplayConfig displayConfig, CarAdaptComponent carAdaptComponent, OrderComponent orderComponent, PriceComponent priceComponent, String str14, TradeModeComponent tradeModeComponent, TopBannerComponent topBannerComponent, SkuTrustTags skuTrustTags, List<SafeguardComponent> list3, ButtonTipComponent buttonTipComponent, Map<String, String> map5, SkuAddCartGuideInfo skuAddCartGuideInfo, UpdateActionOption updateActionOption) {
        this.skus = map;
        this.specList = list;
        this.cover = str;
        this.bigCover = str2;
        this.pictureMap = map2;
        this.bigPic = map3;
        this.smallPic = map4;
        this.minPrice = l;
        this.maxPrice = l2;
        this.buttonLabel = str3;
        this.comboLimit = l3;
        this.userMinLimit = l4;
        this.limitToast = str4;
        this.minLimitToast = str5;
        this.unUseMinPrice = l5;
        this.discountPrice = l6;
        this.discountPriceHeader = str6;
        this.presellType = l7;
        this.deliveryDelayDesc = str7;
        this.presellDelayDesc = str8;
        this.installmentInfo = skuInstallmentItemInfo;
        this.logExtra = str9;
        this.priceHeader = str10;
        this.priceHeaderStyle = num;
        this.newBonusText = str11;
        this.skuType = l8;
        this.status = i;
        this.depositPrice = j;
        this.limitText = str12;
        this.campaignStartTime = l9;
        this.campaignEndTime = l10;
        this.serverTime = l11;
        this.marketPrice = l12;
        this.activityIcon = eCUrlModel;
        this.poiInfo = skuPoiInfo;
        this.logPb = logPbData;
        this.presellDelayDay = num2;
        this.deliveryDelayDay = num3;
        this.atmosphereHeader = str13;
        this.atmosphereBackground = eCUrlModel2;
        this.campaignSubType = num4;
        this.hasGivenProduct = bool;
        this.givenProductStock = num5;
        this.banner = skuBannerStruct;
        this.benefitLabelTextStyle = i2;
        this.clothesSizeAssistant = clothesSizeAssistantStruct;
        this.showStock = z;
        this.showPriceStyle = i3;
        this.discountPriceStyleType = i4;
        this.defaultButtons = list2;
        this.displayConfig = displayConfig;
        this.carAdaptComponent = carAdaptComponent;
        this.orderComponent = orderComponent;
        this.priceComponent = priceComponent;
        this.productExtra = str14;
        this.tradeModeComponent = tradeModeComponent;
        this.topBannerComponent = topBannerComponent;
        this.trustTags = skuTrustTags;
        this.safeguardComponents = list3;
        this.buttonTipComponent = buttonTipComponent;
        this.showTrackParams = map5;
        this.addCartGuideInfo = skuAddCartGuideInfo;
        this.updateActionOption = updateActionOption;
    }
}
