package com.bytedance.android.ec.common.impl.sku.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.sku.ButtonTipComponent;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.ec.model.sku.PriceComponent;
import com.bytedance.android.ec.model.sku.SkuBottomButtons;
import com.bytedance.android.ec.model.sku.SkuStatusDetail;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuItemInfo implements Serializable {

    @SerializedName("activity_icon")
    public final ECUrlModel activityIcon;

    @SerializedName("atmosphere_header")
    public final String atmosphereHeader;

    @SerializedName("benefit_labels")
    public final List<PromotionBenefitLabel> benefitLabels;

    @SerializedName("button_label")
    public final String buttonLabel;

    @SerializedName("button_tip")
    public final ButtonTipComponent buttonTipComponent;

    @SerializedName("buttons")
    public final List<SkuBottomButtons> buttons;

    @SerializedName("campaign_end_time")
    public final Long campaignEndTime;

    @SerializedName("campaign_price_header")
    public final String campaignPriceHeader;

    @SerializedName("campaign_start_time")
    public final Long campaignStartTime;

    @SerializedName("campaign_sub_type")
    public final Integer campaignSubType;

    @SerializedName("can_add_cart")
    public final Boolean canAddCart;

    @SerializedName("can_select")
    public final boolean canSelect;

    @SerializedName("car_adapt_component")
    public final CarAdaptComponent carAdaptComponent;

    @SerializedName("delay_desc_icon")
    public final String delayDescIcon;

    @SerializedName("delay_desc_style")
    public final Integer delayDescStyle;

    @SerializedName("delivery_delay_background")
    public final String deliveryDelayBackground;

    @SerializedName("delivery_delay_desc")
    public final String deliveryDelayDesc;

    @SerializedName("deposit_price")
    public final Long depositPrice;

    @SerializedName("discount_price")
    public Long discountPrice;

    @SerializedName("discount_price_header")
    public String discountPriceText;

    @SerializedName("addition_modules_data")
    public final Object epInfo;

    @SerializedName("hide_trade_in")
    public final Boolean hideTradeIn;

    @SerializedName("sku_id")
    public String id;

    @SerializedName("limit_text")
    public final String limitText;

    @SerializedName("user_min_limit")
    public final long lowerLimit;

    @SerializedName("min_limit_toast")
    public final String lowerLimitToast;

    @SerializedName("regular_price")
    public final Long marketPrice;

    @SerializedName("new_bonus_text")
    public final String newBonusText;

    @SerializedName("now_stock")
    public int nowStock;

    @SerializedName("origin_price")
    public long originPrice;

    @SerializedName("presell_delay_desc")
    public final String presellDelayDesc;

    @SerializedName("price")
    public long price;

    @SerializedName("price_component")
    public final PriceComponent priceComponent;

    @SerializedName("price_header_style")
    public final int priceHeaderStyle;

    @SerializedName("promise_type")
    public final String promiseType;

    @SerializedName("server_time")
    public final Long serverTime;

    @SerializedName("show_event_track")
    public final HashMap<String, String> showEventTrack;

    @SerializedName("sku_extra")
    public final String skuExtra;

    @SerializedName("sku_status_detail")
    public final SkuStatusDetail skuStatusDetail;

    @SerializedName("sku_type")
    public final Long skuType;

    @SerializedName("stock_desc")
    public final String stockDesc;

    @SerializedName("stock_num")
    public long stockNum;

    @SerializedName("unpay_num")
    public final Long unpayNum;

    @SerializedName("limit_toast")
    public final String upperLimitToast;

    @SerializedName("user_limit")
    public final Long userLimit;

    public final SkuItemInfo copy(String str, long j, Long l, long j2, long j3, Long l2, String discountPriceText, Long l3, long j4, String str2, String str3, String str4, int i, Long l4, List<PromotionBenefitLabel> list, String campaignPriceHeader, int i2, String str5, Long l5, Object obj, String str6, String str7, String str8, String str9, Integer num, Long l6, Long l7, ECUrlModel eCUrlModel, String str10, Integer num2, Long l8, String str11, Long l9, boolean z, List<SkuBottomButtons> list2, CarAdaptComponent carAdaptComponent, PriceComponent priceComponent, String str12, SkuStatusDetail skuStatusDetail, String str13, HashMap<String, String> map, ButtonTipComponent buttonTipComponent, Boolean bool, Boolean bool2, String str14) {
        Intrinsics.checkNotNullParameter(discountPriceText, "discountPriceText");
        Intrinsics.checkNotNullParameter(campaignPriceHeader, "campaignPriceHeader");
        return new SkuItemInfo(str, j, l, j2, j3, l2, discountPriceText, l3, j4, str2, str3, str4, i, l4, list, campaignPriceHeader, i2, str5, l5, obj, str6, str7, str8, str9, num, l6, l7, eCUrlModel, str10, num2, l8, str11, l9, z, list2, carAdaptComponent, priceComponent, str12, skuStatusDetail, str13, map, buttonTipComponent, bool, bool2, str14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuItemInfo)) {
            return false;
        }
        SkuItemInfo skuItemInfo = (SkuItemInfo) obj;
        return Intrinsics.areEqual(this.id, skuItemInfo.id) && this.stockNum == skuItemInfo.stockNum && Intrinsics.areEqual(this.unpayNum, skuItemInfo.unpayNum) && this.price == skuItemInfo.price && this.originPrice == skuItemInfo.originPrice && Intrinsics.areEqual(this.discountPrice, skuItemInfo.discountPrice) && Intrinsics.areEqual(this.discountPriceText, skuItemInfo.discountPriceText) && Intrinsics.areEqual(this.userLimit, skuItemInfo.userLimit) && this.lowerLimit == skuItemInfo.lowerLimit && Intrinsics.areEqual(this.upperLimitToast, skuItemInfo.upperLimitToast) && Intrinsics.areEqual(this.lowerLimitToast, skuItemInfo.lowerLimitToast) && Intrinsics.areEqual(this.limitText, skuItemInfo.limitText) && this.nowStock == skuItemInfo.nowStock && Intrinsics.areEqual(this.skuType, skuItemInfo.skuType) && Intrinsics.areEqual(this.benefitLabels, skuItemInfo.benefitLabels) && Intrinsics.areEqual(this.campaignPriceHeader, skuItemInfo.campaignPriceHeader) && this.priceHeaderStyle == skuItemInfo.priceHeaderStyle && Intrinsics.areEqual(this.newBonusText, skuItemInfo.newBonusText) && Intrinsics.areEqual(this.marketPrice, skuItemInfo.marketPrice) && Intrinsics.areEqual(this.epInfo, skuItemInfo.epInfo) && Intrinsics.areEqual(this.presellDelayDesc, skuItemInfo.presellDelayDesc) && Intrinsics.areEqual(this.deliveryDelayDesc, skuItemInfo.deliveryDelayDesc) && Intrinsics.areEqual(this.deliveryDelayBackground, skuItemInfo.deliveryDelayBackground) && Intrinsics.areEqual(this.delayDescIcon, skuItemInfo.delayDescIcon) && Intrinsics.areEqual(this.delayDescStyle, skuItemInfo.delayDescStyle) && Intrinsics.areEqual(this.campaignStartTime, skuItemInfo.campaignStartTime) && Intrinsics.areEqual(this.campaignEndTime, skuItemInfo.campaignEndTime) && Intrinsics.areEqual(this.activityIcon, skuItemInfo.activityIcon) && Intrinsics.areEqual(this.atmosphereHeader, skuItemInfo.atmosphereHeader) && Intrinsics.areEqual(this.campaignSubType, skuItemInfo.campaignSubType) && Intrinsics.areEqual(this.depositPrice, skuItemInfo.depositPrice) && Intrinsics.areEqual(this.buttonLabel, skuItemInfo.buttonLabel) && Intrinsics.areEqual(this.serverTime, skuItemInfo.serverTime) && this.canSelect == skuItemInfo.canSelect && Intrinsics.areEqual(this.buttons, skuItemInfo.buttons) && Intrinsics.areEqual(this.carAdaptComponent, skuItemInfo.carAdaptComponent) && Intrinsics.areEqual(this.priceComponent, skuItemInfo.priceComponent) && Intrinsics.areEqual(this.stockDesc, skuItemInfo.stockDesc) && Intrinsics.areEqual(this.skuStatusDetail, skuItemInfo.skuStatusDetail) && Intrinsics.areEqual(this.skuExtra, skuItemInfo.skuExtra) && Intrinsics.areEqual(this.showEventTrack, skuItemInfo.showEventTrack) && Intrinsics.areEqual(this.buttonTipComponent, skuItemInfo.buttonTipComponent) && Intrinsics.areEqual(this.hideTradeIn, skuItemInfo.hideTradeIn) && Intrinsics.areEqual(this.canAddCart, skuItemInfo.canAddCart) && Intrinsics.areEqual(this.promiseType, skuItemInfo.promiseType);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.stockNum;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.unpayNum;
        int iHashCode2 = l == null ? 0 : l.hashCode();
        long j2 = this.price;
        int i2 = (((i + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.originPrice;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Long l2 = this.discountPrice;
        int iHashCode3 = (((i3 + (l2 == null ? 0 : l2.hashCode())) * 31) + this.discountPriceText.hashCode()) * 31;
        Long l3 = this.userLimit;
        int iHashCode4 = l3 == null ? 0 : l3.hashCode();
        long j4 = this.lowerLimit;
        int i4 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str2 = this.upperLimitToast;
        int iHashCode5 = (i4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lowerLimitToast;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.limitText;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.nowStock) * 31;
        Long l4 = this.skuType;
        int iHashCode8 = (iHashCode7 + (l4 == null ? 0 : l4.hashCode())) * 31;
        List<PromotionBenefitLabel> list = this.benefitLabels;
        int iHashCode9 = (((((iHashCode8 + (list == null ? 0 : list.hashCode())) * 31) + this.campaignPriceHeader.hashCode()) * 31) + this.priceHeaderStyle) * 31;
        String str5 = this.newBonusText;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l5 = this.marketPrice;
        int iHashCode11 = (iHashCode10 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Object obj = this.epInfo;
        int iHashCode12 = (iHashCode11 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str6 = this.presellDelayDesc;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deliveryDelayDesc;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deliveryDelayBackground;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.delayDescIcon;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.delayDescStyle;
        int iHashCode17 = (iHashCode16 + (num == null ? 0 : num.hashCode())) * 31;
        Long l6 = this.campaignStartTime;
        int iHashCode18 = (iHashCode17 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.campaignEndTime;
        int iHashCode19 = (iHashCode18 + (l7 == null ? 0 : l7.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.activityIcon;
        int iHashCode20 = (iHashCode19 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str10 = this.atmosphereHeader;
        int iHashCode21 = (iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.campaignSubType;
        int iHashCode22 = (iHashCode21 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l8 = this.depositPrice;
        int iHashCode23 = (iHashCode22 + (l8 == null ? 0 : l8.hashCode())) * 31;
        String str11 = this.buttonLabel;
        int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Long l9 = this.serverTime;
        int iHashCode25 = (((iHashCode24 + (l9 == null ? 0 : l9.hashCode())) * 31) + (this.canSelect ? 1231 : 1237)) * 31;
        List<SkuBottomButtons> list2 = this.buttons;
        int iHashCode26 = (iHashCode25 + (list2 == null ? 0 : list2.hashCode())) * 31;
        CarAdaptComponent carAdaptComponent = this.carAdaptComponent;
        int iHashCode27 = (iHashCode26 + (carAdaptComponent == null ? 0 : carAdaptComponent.hashCode())) * 31;
        PriceComponent priceComponent = this.priceComponent;
        int iHashCode28 = (iHashCode27 + (priceComponent == null ? 0 : priceComponent.hashCode())) * 31;
        String str12 = this.stockDesc;
        int iHashCode29 = (iHashCode28 + (str12 == null ? 0 : str12.hashCode())) * 31;
        SkuStatusDetail skuStatusDetail = this.skuStatusDetail;
        int iHashCode30 = (iHashCode29 + (skuStatusDetail == null ? 0 : skuStatusDetail.hashCode())) * 31;
        String str13 = this.skuExtra;
        int iHashCode31 = (iHashCode30 + (str13 == null ? 0 : str13.hashCode())) * 31;
        HashMap<String, String> map = this.showEventTrack;
        int iHashCode32 = (iHashCode31 + (map == null ? 0 : map.hashCode())) * 31;
        ButtonTipComponent buttonTipComponent = this.buttonTipComponent;
        int iHashCode33 = (iHashCode32 + (buttonTipComponent == null ? 0 : buttonTipComponent.hashCode())) * 31;
        Boolean bool = this.hideTradeIn;
        int iHashCode34 = (iHashCode33 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.canAddCart;
        int iHashCode35 = (iHashCode34 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str14 = this.promiseType;
        return iHashCode35 + (str14 != null ? str14.hashCode() : 0);
    }

    public String toString() {
        return "SkuItemInfo(id=" + this.id + ", stockNum=" + this.stockNum + ", unpayNum=" + this.unpayNum + ", price=" + this.price + ", originPrice=" + this.originPrice + ", discountPrice=" + this.discountPrice + ", discountPriceText=" + this.discountPriceText + ", userLimit=" + this.userLimit + ", lowerLimit=" + this.lowerLimit + ", upperLimitToast=" + this.upperLimitToast + ", lowerLimitToast=" + this.lowerLimitToast + ", limitText=" + this.limitText + ", nowStock=" + this.nowStock + ", skuType=" + this.skuType + ", benefitLabels=" + this.benefitLabels + ", campaignPriceHeader=" + this.campaignPriceHeader + ", priceHeaderStyle=" + this.priceHeaderStyle + ", newBonusText=" + this.newBonusText + ", marketPrice=" + this.marketPrice + ", epInfo=" + this.epInfo + ", presellDelayDesc=" + this.presellDelayDesc + ", deliveryDelayDesc=" + this.deliveryDelayDesc + ", deliveryDelayBackground=" + this.deliveryDelayBackground + ", delayDescIcon=" + this.delayDescIcon + ", delayDescStyle=" + this.delayDescStyle + ", campaignStartTime=" + this.campaignStartTime + ", campaignEndTime=" + this.campaignEndTime + ", activityIcon=" + this.activityIcon + ", atmosphereHeader=" + this.atmosphereHeader + ", campaignSubType=" + this.campaignSubType + ", depositPrice=" + this.depositPrice + ", buttonLabel=" + this.buttonLabel + ", serverTime=" + this.serverTime + ", canSelect=" + this.canSelect + ", buttons=" + this.buttons + ", carAdaptComponent=" + this.carAdaptComponent + ", priceComponent=" + this.priceComponent + ", stockDesc=" + this.stockDesc + ", skuStatusDetail=" + this.skuStatusDetail + ", skuExtra=" + this.skuExtra + ", showEventTrack=" + this.showEventTrack + ", buttonTipComponent=" + this.buttonTipComponent + ", hideTradeIn=" + this.hideTradeIn + ", canAddCart=" + this.canAddCart + ", promiseType=" + this.promiseType + ')';
    }

    public final ECUrlModel getActivityIcon() {
        return this.activityIcon;
    }

    public final String getAtmosphereHeader() {
        return this.atmosphereHeader;
    }

    public final List<PromotionBenefitLabel> getBenefitLabels() {
        return this.benefitLabels;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final ButtonTipComponent getButtonTipComponent() {
        return this.buttonTipComponent;
    }

    public final List<SkuBottomButtons> getButtons() {
        return this.buttons;
    }

    public final Long getCampaignEndTime() {
        return this.campaignEndTime;
    }

    public final String getCampaignPriceHeader() {
        return this.campaignPriceHeader;
    }

    public final Long getCampaignStartTime() {
        return this.campaignStartTime;
    }

    public final Integer getCampaignSubType() {
        return this.campaignSubType;
    }

    public final Boolean getCanAddCart() {
        return this.canAddCart;
    }

    public final boolean getCanSelect() {
        return this.canSelect;
    }

    public final CarAdaptComponent getCarAdaptComponent() {
        return this.carAdaptComponent;
    }

    public final String getDelayDescIcon() {
        return this.delayDescIcon;
    }

    public final Integer getDelayDescStyle() {
        return this.delayDescStyle;
    }

    public final String getDeliveryDelayBackground() {
        return this.deliveryDelayBackground;
    }

    public final String getDeliveryDelayDesc() {
        return this.deliveryDelayDesc;
    }

    public final Long getDepositPrice() {
        return this.depositPrice;
    }

    public final Long getDiscountPrice() {
        return this.discountPrice;
    }

    public final String getDiscountPriceText() {
        return this.discountPriceText;
    }

    public final Object getEpInfo() {
        return this.epInfo;
    }

    public final Boolean getHideTradeIn() {
        return this.hideTradeIn;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLimitText() {
        return this.limitText;
    }

    public final long getLowerLimit() {
        return this.lowerLimit;
    }

    public final String getLowerLimitToast() {
        return this.lowerLimitToast;
    }

    public final Long getMarketPrice() {
        return this.marketPrice;
    }

    public final String getNewBonusText() {
        return this.newBonusText;
    }

    public final int getNowStock() {
        return this.nowStock;
    }

    public final long getOriginPrice() {
        return this.originPrice;
    }

    public final String getPresellDelayDesc() {
        return this.presellDelayDesc;
    }

    public final long getPrice() {
        return this.price;
    }

    public final PriceComponent getPriceComponent() {
        return this.priceComponent;
    }

    public final int getPriceHeaderStyle() {
        return this.priceHeaderStyle;
    }

    public final String getPromiseType() {
        return this.promiseType;
    }

    public final Long getServerTime() {
        return this.serverTime;
    }

    public final HashMap<String, String> getShowEventTrack() {
        return this.showEventTrack;
    }

    public final String getSkuExtra() {
        return this.skuExtra;
    }

    public final SkuStatusDetail getSkuStatusDetail() {
        return this.skuStatusDetail;
    }

    public final Long getSkuType() {
        return this.skuType;
    }

    public final String getStockDesc() {
        return this.stockDesc;
    }

    public final long getStockNum() {
        return this.stockNum;
    }

    public final Long getUnpayNum() {
        return this.unpayNum;
    }

    public final String getUpperLimitToast() {
        return this.upperLimitToast;
    }

    public final Long getUserLimit() {
        return this.userLimit;
    }

    public final void setDiscountPrice(Long l) {
        this.discountPrice = l;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setNowStock(int i) {
        this.nowStock = i;
    }

    public final void setOriginPrice(long j) {
        this.originPrice = j;
    }

    public final void setPrice(long j) {
        this.price = j;
    }

    public final void setStockNum(long j) {
        this.stockNum = j;
    }

    public final void setDiscountPriceText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.discountPriceText = str;
    }

    public SkuItemInfo(String str, long j, Long l, long j2, long j3, Long l2, String discountPriceText, Long l3, long j4, String str2, String str3, String str4, int i, Long l4, List<PromotionBenefitLabel> list, String campaignPriceHeader, int i2, String str5, Long l5, Object obj, String str6, String str7, String str8, String str9, Integer num, Long l6, Long l7, ECUrlModel eCUrlModel, String str10, Integer num2, Long l8, String str11, Long l9, boolean z, List<SkuBottomButtons> list2, CarAdaptComponent carAdaptComponent, PriceComponent priceComponent, String str12, SkuStatusDetail skuStatusDetail, String str13, HashMap<String, String> map, ButtonTipComponent buttonTipComponent, Boolean bool, Boolean bool2, String str14) {
        Intrinsics.checkNotNullParameter(discountPriceText, "discountPriceText");
        Intrinsics.checkNotNullParameter(campaignPriceHeader, "campaignPriceHeader");
        this.id = str;
        this.stockNum = j;
        this.unpayNum = l;
        this.price = j2;
        this.originPrice = j3;
        this.discountPrice = l2;
        this.discountPriceText = discountPriceText;
        this.userLimit = l3;
        this.lowerLimit = j4;
        this.upperLimitToast = str2;
        this.lowerLimitToast = str3;
        this.limitText = str4;
        this.nowStock = i;
        this.skuType = l4;
        this.benefitLabels = list;
        this.campaignPriceHeader = campaignPriceHeader;
        this.priceHeaderStyle = i2;
        this.newBonusText = str5;
        this.marketPrice = l5;
        this.epInfo = obj;
        this.presellDelayDesc = str6;
        this.deliveryDelayDesc = str7;
        this.deliveryDelayBackground = str8;
        this.delayDescIcon = str9;
        this.delayDescStyle = num;
        this.campaignStartTime = l6;
        this.campaignEndTime = l7;
        this.activityIcon = eCUrlModel;
        this.atmosphereHeader = str10;
        this.campaignSubType = num2;
        this.depositPrice = l8;
        this.buttonLabel = str11;
        this.serverTime = l9;
        this.canSelect = z;
        this.buttons = list2;
        this.carAdaptComponent = carAdaptComponent;
        this.priceComponent = priceComponent;
        this.stockDesc = str12;
        this.skuStatusDetail = skuStatusDetail;
        this.skuExtra = str13;
        this.showEventTrack = map;
        this.buttonTipComponent = buttonTipComponent;
        this.hideTradeIn = bool;
        this.canAddCart = bool2;
        this.promiseType = str14;
    }
}
