package com.bytedance.android.ec.common.impl.sku.model;

import android.os.SystemClock;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.sku.ButtonTipComponent;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.ec.model.sku.SkuBottomButtons;
import com.bytedance.android.ec.model.sku.SkuStatusDetail;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuItemInfoVO implements Serializable {
    public final ECUrlModel activityIcon;
    public long activityStock;
    public final String atmosphereHeader;
    public Integer atmosphereStyle;
    public final List<PromotionBenefitLabel> benefitLabels;
    public String bigImageUrl;
    public final String buttonLabel;
    public ButtonTipComponent buttonTip;
    public final List<SkuBottomButtons> buttons;
    public final long campaignEndTime;
    public final String campaignPriceHeader;
    public final long campaignStartTime;
    public final Integer campaignSubType;
    public final Boolean canAddCart;
    public boolean canSelect;
    public final CarAdaptComponent carAdaptComponent;
    public final String delayDescIcon;
    public final Integer delayDescStyle;
    public final String deliveryDelayBackground;
    public final String deliveryDelayDesc;
    public final long depositPrice;
    public Long discountPrice;
    public String discountPriceText;
    public final Object epInfo;
    public Long firstPrice;
    public Boolean firstPriceIsUnderline;
    public String firstPricePrefix;
    public String firstPriceSuffix;
    public String firstPriceSupplement;
    public final Boolean hideTradeIn;
    public Long hotMaxPrice;
    public Long hotMinPrice;
    public String id;
    public String imageUrl;
    public final boolean isDepositPresale;
    public final boolean isSecKill;
    public final String limitText;
    public final long lowerLimit;
    public final String lowerLimitToast;
    public final Long marketPrice;
    public final String newBonusText;
    public int nowStock;
    public long originPrice;
    public final String presellDelayDesc;
    public long price;
    public final int priceHeaderStyle;
    public Long priceType;
    public String promiseType;
    public Long regularPrice;
    public Boolean regularPriceIsUnderline;
    public String regularPricePrefix;
    public String regularPriceSuffix;
    public String regularPriceSupplement;
    public Long secondPrice;
    public Boolean secondPriceIsReducePrice;
    public Boolean secondPriceIsUnderline;
    public String secondPricePrefix;
    public String secondPriceSuffix;
    public String secondPriceSupplement;
    public final long serverTime;
    public final HashMap<String, String> showEventTrack;
    public String skuExtra;
    public SkuStatusDetail skuStatusDetail;
    public final Long skuType;
    public String stockDesc;
    public long stockNum;
    public final Long unpayNum;
    public final String upperLimitToast;
    public final Long userLimit;

    public final SkuItemInfoVO copy(String str, long j, Long l, long j2, long j3, Long l2, String discountPriceText, Long l3, long j4, String str2, String str3, String str4, int i, Long l4, List<PromotionBenefitLabel> list, String campaignPriceHeader, int i2, String str5, Long l5, Object obj, String str6, String str7, String str8, String str9, Integer num, long j5, long j6, ECUrlModel eCUrlModel, String str10, Integer num2, long j7, String str11, long j8, List<SkuBottomButtons> list2, boolean z, boolean z2, CarAdaptComponent carAdaptComponent, Long l6, String str12, String str13, Boolean bool, String str14, Long l7, String str15, String str16, Boolean bool2, Boolean bool3, String str17, Long l8, String str18, String str19, Boolean bool4, String str20, Long l9, Long l10, Long l11, Integer num3, String str21, SkuStatusDetail skuStatusDetail, String str22, HashMap<String, String> map, ButtonTipComponent buttonTipComponent, Boolean bool5, Boolean bool6, String str23) {
        Intrinsics.checkNotNullParameter(discountPriceText, "discountPriceText");
        Intrinsics.checkNotNullParameter(campaignPriceHeader, "campaignPriceHeader");
        return new SkuItemInfoVO(str, j, l, j2, j3, l2, discountPriceText, l3, j4, str2, str3, str4, i, l4, list, campaignPriceHeader, i2, str5, l5, obj, str6, str7, str8, str9, num, j5, j6, eCUrlModel, str10, num2, j7, str11, j8, list2, z, z2, carAdaptComponent, l6, str12, str13, bool, str14, l7, str15, str16, bool2, bool3, str17, l8, str18, str19, bool4, str20, l9, l10, l11, num3, str21, skuStatusDetail, str22, map, buttonTipComponent, bool5, bool6, str23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuItemInfoVO)) {
            return false;
        }
        SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) obj;
        return Intrinsics.areEqual(this.id, skuItemInfoVO.id) && this.stockNum == skuItemInfoVO.stockNum && Intrinsics.areEqual(this.unpayNum, skuItemInfoVO.unpayNum) && this.price == skuItemInfoVO.price && this.originPrice == skuItemInfoVO.originPrice && Intrinsics.areEqual(this.discountPrice, skuItemInfoVO.discountPrice) && Intrinsics.areEqual(this.discountPriceText, skuItemInfoVO.discountPriceText) && Intrinsics.areEqual(this.userLimit, skuItemInfoVO.userLimit) && this.lowerLimit == skuItemInfoVO.lowerLimit && Intrinsics.areEqual(this.upperLimitToast, skuItemInfoVO.upperLimitToast) && Intrinsics.areEqual(this.lowerLimitToast, skuItemInfoVO.lowerLimitToast) && Intrinsics.areEqual(this.limitText, skuItemInfoVO.limitText) && this.nowStock == skuItemInfoVO.nowStock && Intrinsics.areEqual(this.skuType, skuItemInfoVO.skuType) && Intrinsics.areEqual(this.benefitLabels, skuItemInfoVO.benefitLabels) && Intrinsics.areEqual(this.campaignPriceHeader, skuItemInfoVO.campaignPriceHeader) && this.priceHeaderStyle == skuItemInfoVO.priceHeaderStyle && Intrinsics.areEqual(this.newBonusText, skuItemInfoVO.newBonusText) && Intrinsics.areEqual(this.marketPrice, skuItemInfoVO.marketPrice) && Intrinsics.areEqual(this.epInfo, skuItemInfoVO.epInfo) && Intrinsics.areEqual(this.presellDelayDesc, skuItemInfoVO.presellDelayDesc) && Intrinsics.areEqual(this.deliveryDelayDesc, skuItemInfoVO.deliveryDelayDesc) && Intrinsics.areEqual(this.deliveryDelayBackground, skuItemInfoVO.deliveryDelayBackground) && Intrinsics.areEqual(this.delayDescIcon, skuItemInfoVO.delayDescIcon) && Intrinsics.areEqual(this.delayDescStyle, skuItemInfoVO.delayDescStyle) && this.campaignStartTime == skuItemInfoVO.campaignStartTime && this.campaignEndTime == skuItemInfoVO.campaignEndTime && Intrinsics.areEqual(this.activityIcon, skuItemInfoVO.activityIcon) && Intrinsics.areEqual(this.atmosphereHeader, skuItemInfoVO.atmosphereHeader) && Intrinsics.areEqual(this.campaignSubType, skuItemInfoVO.campaignSubType) && this.depositPrice == skuItemInfoVO.depositPrice && Intrinsics.areEqual(this.buttonLabel, skuItemInfoVO.buttonLabel) && this.serverTime == skuItemInfoVO.serverTime && Intrinsics.areEqual(this.buttons, skuItemInfoVO.buttons) && this.isSecKill == skuItemInfoVO.isSecKill && this.isDepositPresale == skuItemInfoVO.isDepositPresale && Intrinsics.areEqual(this.carAdaptComponent, skuItemInfoVO.carAdaptComponent) && Intrinsics.areEqual(this.firstPrice, skuItemInfoVO.firstPrice) && Intrinsics.areEqual(this.firstPricePrefix, skuItemInfoVO.firstPricePrefix) && Intrinsics.areEqual(this.firstPriceSuffix, skuItemInfoVO.firstPriceSuffix) && Intrinsics.areEqual(this.firstPriceIsUnderline, skuItemInfoVO.firstPriceIsUnderline) && Intrinsics.areEqual(this.firstPriceSupplement, skuItemInfoVO.firstPriceSupplement) && Intrinsics.areEqual(this.secondPrice, skuItemInfoVO.secondPrice) && Intrinsics.areEqual(this.secondPricePrefix, skuItemInfoVO.secondPricePrefix) && Intrinsics.areEqual(this.secondPriceSuffix, skuItemInfoVO.secondPriceSuffix) && Intrinsics.areEqual(this.secondPriceIsUnderline, skuItemInfoVO.secondPriceIsUnderline) && Intrinsics.areEqual(this.secondPriceIsReducePrice, skuItemInfoVO.secondPriceIsReducePrice) && Intrinsics.areEqual(this.secondPriceSupplement, skuItemInfoVO.secondPriceSupplement) && Intrinsics.areEqual(this.regularPrice, skuItemInfoVO.regularPrice) && Intrinsics.areEqual(this.regularPricePrefix, skuItemInfoVO.regularPricePrefix) && Intrinsics.areEqual(this.regularPriceSuffix, skuItemInfoVO.regularPriceSuffix) && Intrinsics.areEqual(this.regularPriceIsUnderline, skuItemInfoVO.regularPriceIsUnderline) && Intrinsics.areEqual(this.regularPriceSupplement, skuItemInfoVO.regularPriceSupplement) && Intrinsics.areEqual(this.priceType, skuItemInfoVO.priceType) && Intrinsics.areEqual(this.hotMinPrice, skuItemInfoVO.hotMinPrice) && Intrinsics.areEqual(this.hotMaxPrice, skuItemInfoVO.hotMaxPrice) && Intrinsics.areEqual(this.atmosphereStyle, skuItemInfoVO.atmosphereStyle) && Intrinsics.areEqual(this.stockDesc, skuItemInfoVO.stockDesc) && Intrinsics.areEqual(this.skuStatusDetail, skuItemInfoVO.skuStatusDetail) && Intrinsics.areEqual(this.skuExtra, skuItemInfoVO.skuExtra) && Intrinsics.areEqual(this.showEventTrack, skuItemInfoVO.showEventTrack) && Intrinsics.areEqual(this.buttonTip, skuItemInfoVO.buttonTip) && Intrinsics.areEqual(this.hideTradeIn, skuItemInfoVO.hideTradeIn) && Intrinsics.areEqual(this.canAddCart, skuItemInfoVO.canAddCart) && Intrinsics.areEqual(this.promiseType, skuItemInfoVO.promiseType);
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
        int iHashCode17 = num == null ? 0 : num.hashCode();
        long j5 = this.campaignStartTime;
        int i5 = (((iHashCode16 + iHashCode17) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.campaignEndTime;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        ECUrlModel eCUrlModel = this.activityIcon;
        int iHashCode18 = (i6 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str10 = this.atmosphereHeader;
        int iHashCode19 = (iHashCode18 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Integer num2 = this.campaignSubType;
        int iHashCode20 = num2 == null ? 0 : num2.hashCode();
        long j7 = this.depositPrice;
        int i7 = (((iHashCode19 + iHashCode20) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        String str11 = this.buttonLabel;
        int iHashCode21 = str11 == null ? 0 : str11.hashCode();
        long j8 = this.serverTime;
        int i8 = (((i7 + iHashCode21) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        List<SkuBottomButtons> list2 = this.buttons;
        int iHashCode22 = (((((i8 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.isSecKill ? 1231 : 1237)) * 31) + (this.isDepositPresale ? 1231 : 1237)) * 31;
        CarAdaptComponent carAdaptComponent = this.carAdaptComponent;
        int iHashCode23 = (iHashCode22 + (carAdaptComponent == null ? 0 : carAdaptComponent.hashCode())) * 31;
        Long l6 = this.firstPrice;
        int iHashCode24 = (iHashCode23 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str12 = this.firstPricePrefix;
        int iHashCode25 = (iHashCode24 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.firstPriceSuffix;
        int iHashCode26 = (iHashCode25 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Boolean bool = this.firstPriceIsUnderline;
        int iHashCode27 = (iHashCode26 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str14 = this.firstPriceSupplement;
        int iHashCode28 = (iHashCode27 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Long l7 = this.secondPrice;
        int iHashCode29 = (iHashCode28 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str15 = this.secondPricePrefix;
        int iHashCode30 = (iHashCode29 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.secondPriceSuffix;
        int iHashCode31 = (iHashCode30 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Boolean bool2 = this.secondPriceIsUnderline;
        int iHashCode32 = (iHashCode31 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.secondPriceIsReducePrice;
        int iHashCode33 = (iHashCode32 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str17 = this.secondPriceSupplement;
        int iHashCode34 = (iHashCode33 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Long l8 = this.regularPrice;
        int iHashCode35 = (iHashCode34 + (l8 == null ? 0 : l8.hashCode())) * 31;
        String str18 = this.regularPricePrefix;
        int iHashCode36 = (iHashCode35 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.regularPriceSuffix;
        int iHashCode37 = (iHashCode36 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Boolean bool4 = this.regularPriceIsUnderline;
        int iHashCode38 = (iHashCode37 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str20 = this.regularPriceSupplement;
        int iHashCode39 = (iHashCode38 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Long l9 = this.priceType;
        int iHashCode40 = (iHashCode39 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.hotMinPrice;
        int iHashCode41 = (iHashCode40 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.hotMaxPrice;
        int iHashCode42 = (iHashCode41 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Integer num3 = this.atmosphereStyle;
        int iHashCode43 = (iHashCode42 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str21 = this.stockDesc;
        int iHashCode44 = (iHashCode43 + (str21 == null ? 0 : str21.hashCode())) * 31;
        SkuStatusDetail skuStatusDetail = this.skuStatusDetail;
        int iHashCode45 = (iHashCode44 + (skuStatusDetail == null ? 0 : skuStatusDetail.hashCode())) * 31;
        String str22 = this.skuExtra;
        int iHashCode46 = (iHashCode45 + (str22 == null ? 0 : str22.hashCode())) * 31;
        HashMap<String, String> map = this.showEventTrack;
        int iHashCode47 = (iHashCode46 + (map == null ? 0 : map.hashCode())) * 31;
        ButtonTipComponent buttonTipComponent = this.buttonTip;
        int iHashCode48 = (iHashCode47 + (buttonTipComponent == null ? 0 : buttonTipComponent.hashCode())) * 31;
        Boolean bool5 = this.hideTradeIn;
        int iHashCode49 = (iHashCode48 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.canAddCart;
        int iHashCode50 = (iHashCode49 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str23 = this.promiseType;
        return iHashCode50 + (str23 != null ? str23.hashCode() : 0);
    }

    public String toString() {
        return "SkuItemInfoVO(id=" + this.id + ", stockNum=" + this.stockNum + ", unpayNum=" + this.unpayNum + ", price=" + this.price + ", originPrice=" + this.originPrice + ", discountPrice=" + this.discountPrice + ", discountPriceText=" + this.discountPriceText + ", userLimit=" + this.userLimit + ", lowerLimit=" + this.lowerLimit + ", upperLimitToast=" + this.upperLimitToast + ", lowerLimitToast=" + this.lowerLimitToast + ", limitText=" + this.limitText + ", nowStock=" + this.nowStock + ", skuType=" + this.skuType + ", benefitLabels=" + this.benefitLabels + ", campaignPriceHeader=" + this.campaignPriceHeader + ", priceHeaderStyle=" + this.priceHeaderStyle + ", newBonusText=" + this.newBonusText + ", marketPrice=" + this.marketPrice + ", epInfo=" + this.epInfo + ", presellDelayDesc=" + this.presellDelayDesc + ", deliveryDelayDesc=" + this.deliveryDelayDesc + ", deliveryDelayBackground=" + this.deliveryDelayBackground + ", delayDescIcon=" + this.delayDescIcon + ", delayDescStyle=" + this.delayDescStyle + ", campaignStartTime=" + this.campaignStartTime + ", campaignEndTime=" + this.campaignEndTime + ", activityIcon=" + this.activityIcon + ", atmosphereHeader=" + this.atmosphereHeader + ", campaignSubType=" + this.campaignSubType + ", depositPrice=" + this.depositPrice + ", buttonLabel=" + this.buttonLabel + ", serverTime=" + this.serverTime + ", buttons=" + this.buttons + ", isSecKill=" + this.isSecKill + ", isDepositPresale=" + this.isDepositPresale + ", carAdaptComponent=" + this.carAdaptComponent + ", firstPrice=" + this.firstPrice + ", firstPricePrefix=" + this.firstPricePrefix + ", firstPriceSuffix=" + this.firstPriceSuffix + ", firstPriceIsUnderline=" + this.firstPriceIsUnderline + ", firstPriceSupplement=" + this.firstPriceSupplement + ", secondPrice=" + this.secondPrice + ", secondPricePrefix=" + this.secondPricePrefix + ", secondPriceSuffix=" + this.secondPriceSuffix + ", secondPriceIsUnderline=" + this.secondPriceIsUnderline + ", secondPriceIsReducePrice=" + this.secondPriceIsReducePrice + ", secondPriceSupplement=" + this.secondPriceSupplement + ", regularPrice=" + this.regularPrice + ", regularPricePrefix=" + this.regularPricePrefix + ", regularPriceSuffix=" + this.regularPriceSuffix + ", regularPriceIsUnderline=" + this.regularPriceIsUnderline + ", regularPriceSupplement=" + this.regularPriceSupplement + ", priceType=" + this.priceType + ", hotMinPrice=" + this.hotMinPrice + ", hotMaxPrice=" + this.hotMaxPrice + ", atmosphereStyle=" + this.atmosphereStyle + ", stockDesc=" + this.stockDesc + ", skuStatusDetail=" + this.skuStatusDetail + ", skuExtra=" + this.skuExtra + ", showEventTrack=" + this.showEventTrack + ", buttonTip=" + this.buttonTip + ", hideTradeIn=" + this.hideTradeIn + ", canAddCart=" + this.canAddCart + ", promiseType=" + this.promiseType + ')';
    }

    public final ECUrlModel getActivityIcon() {
        return this.activityIcon;
    }

    public final long getActivityStock() {
        return this.activityStock;
    }

    public final String getAtmosphereHeader() {
        return this.atmosphereHeader;
    }

    public final Integer getAtmosphereStyle() {
        return this.atmosphereStyle;
    }

    public final List<PromotionBenefitLabel> getBenefitLabels() {
        return this.benefitLabels;
    }

    public final String getBigImageUrl() {
        return this.bigImageUrl;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final ButtonTipComponent getButtonTip() {
        return this.buttonTip;
    }

    public final List<SkuBottomButtons> getButtons() {
        return this.buttons;
    }

    public final long getCampaignEndTime() {
        return this.campaignEndTime;
    }

    public final String getCampaignPriceHeader() {
        return this.campaignPriceHeader;
    }

    public final long getCampaignStartTime() {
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

    public final long getDepositPrice() {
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

    public final Long getFirstPrice() {
        return this.firstPrice;
    }

    public final Boolean getFirstPriceIsUnderline() {
        return this.firstPriceIsUnderline;
    }

    public final String getFirstPricePrefix() {
        return this.firstPricePrefix;
    }

    public final String getFirstPriceSuffix() {
        return this.firstPriceSuffix;
    }

    public final String getFirstPriceSupplement() {
        return this.firstPriceSupplement;
    }

    public final Boolean getHideTradeIn() {
        return this.hideTradeIn;
    }

    public final Long getHotMaxPrice() {
        return this.hotMaxPrice;
    }

    public final Long getHotMinPrice() {
        return this.hotMinPrice;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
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

    public final int getPriceHeaderStyle() {
        return this.priceHeaderStyle;
    }

    public final Long getPriceType() {
        return this.priceType;
    }

    public final String getPromiseType() {
        return this.promiseType;
    }

    public final Long getRegularPrice() {
        return this.regularPrice;
    }

    public final Boolean getRegularPriceIsUnderline() {
        return this.regularPriceIsUnderline;
    }

    public final String getRegularPricePrefix() {
        return this.regularPricePrefix;
    }

    public final String getRegularPriceSuffix() {
        return this.regularPriceSuffix;
    }

    public final String getRegularPriceSupplement() {
        return this.regularPriceSupplement;
    }

    public final Long getSecondPrice() {
        return this.secondPrice;
    }

    public final Boolean getSecondPriceIsReducePrice() {
        return this.secondPriceIsReducePrice;
    }

    public final Boolean getSecondPriceIsUnderline() {
        return this.secondPriceIsUnderline;
    }

    public final String getSecondPricePrefix() {
        return this.secondPricePrefix;
    }

    public final String getSecondPriceSuffix() {
        return this.secondPriceSuffix;
    }

    public final String getSecondPriceSupplement() {
        return this.secondPriceSupplement;
    }

    public final long getServerTime() {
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

    public final boolean isDepositPresale() {
        return this.isDepositPresale;
    }

    public final boolean isSecKill() {
        return this.isSecKill;
    }

    public SkuItemInfoVO(String str, long j, Long l, long j2, long j3, Long l2, String discountPriceText, Long l3, long j4, String str2, String str3, String str4, int i, Long l4, List<PromotionBenefitLabel> list, String campaignPriceHeader, int i2, String str5, Long l5, Object obj, String str6, String str7, String str8, String str9, Integer num, long j5, long j6, ECUrlModel eCUrlModel, String str10, Integer num2, long j7, String str11, long j8, List<SkuBottomButtons> list2, boolean z, boolean z2, CarAdaptComponent carAdaptComponent, Long l6, String str12, String str13, Boolean bool, String str14, Long l7, String str15, String str16, Boolean bool2, Boolean bool3, String str17, Long l8, String str18, String str19, Boolean bool4, String str20, Long l9, Long l10, Long l11, Integer num3, String str21, SkuStatusDetail skuStatusDetail, String str22, HashMap<String, String> map, ButtonTipComponent buttonTipComponent, Boolean bool5, Boolean bool6, String str23) {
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
        this.campaignStartTime = j5;
        this.campaignEndTime = j6;
        this.activityIcon = eCUrlModel;
        this.atmosphereHeader = str10;
        this.campaignSubType = num2;
        this.depositPrice = j7;
        this.buttonLabel = str11;
        this.serverTime = j8;
        this.buttons = list2;
        this.isSecKill = z;
        this.isDepositPresale = z2;
        this.carAdaptComponent = carAdaptComponent;
        this.firstPrice = l6;
        this.firstPricePrefix = str12;
        this.firstPriceSuffix = str13;
        this.firstPriceIsUnderline = bool;
        this.firstPriceSupplement = str14;
        this.secondPrice = l7;
        this.secondPricePrefix = str15;
        this.secondPriceSuffix = str16;
        this.secondPriceIsUnderline = bool2;
        this.secondPriceIsReducePrice = bool3;
        this.secondPriceSupplement = str17;
        this.regularPrice = l8;
        this.regularPricePrefix = str18;
        this.regularPriceSuffix = str19;
        this.regularPriceIsUnderline = bool4;
        this.regularPriceSupplement = str20;
        this.priceType = l9;
        this.hotMinPrice = l10;
        this.hotMaxPrice = l11;
        this.atmosphereStyle = num3;
        this.stockDesc = str21;
        this.skuStatusDetail = skuStatusDetail;
        this.skuExtra = str22;
        this.showEventTrack = map;
        this.buttonTip = buttonTipComponent;
        this.hideTradeIn = bool5;
        this.canAddCart = bool6;
        this.promiseType = str23;
        this.canSelect = true;
    }

    public final boolean isGroupBuy() {
        Long l = this.skuType;
        if (l != null && l.longValue() == 120) {
            return true;
        }
        return false;
    }

    public final boolean isInPreSecKill() {
        Long l = this.skuType;
        if (l != null && l.longValue() == 7 && SystemClock.elapsedRealtime() < this.campaignStartTime) {
            return true;
        }
        return false;
    }

    public final boolean isInDepositPresale() {
        Long l = this.skuType;
        if (l == null || l.longValue() != 10) {
            return false;
        }
        long j = this.campaignStartTime;
        long j2 = this.campaignEndTime;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j > jElapsedRealtime || jElapsedRealtime > j2) {
            return false;
        }
        return true;
    }

    public final boolean isInSecKill() {
        Long l = this.skuType;
        if (l == null || l.longValue() != 7) {
            return false;
        }
        long j = this.campaignStartTime;
        long j2 = this.campaignEndTime;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j > jElapsedRealtime || jElapsedRealtime > j2) {
            return false;
        }
        return true;
    }

    public final void setActivityStock(long j) {
        this.activityStock = j;
    }

    public final void setAtmosphereStyle(Integer num) {
        this.atmosphereStyle = num;
    }

    public final void setBigImageUrl(String str) {
        this.bigImageUrl = str;
    }

    public final void setButtonTip(ButtonTipComponent buttonTipComponent) {
        this.buttonTip = buttonTipComponent;
    }

    public final void setCanSelect(boolean z) {
        this.canSelect = z;
    }

    public final void setDiscountPrice(Long l) {
        this.discountPrice = l;
    }

    public final void setFirstPrice(Long l) {
        this.firstPrice = l;
    }

    public final void setFirstPriceIsUnderline(Boolean bool) {
        this.firstPriceIsUnderline = bool;
    }

    public final void setFirstPricePrefix(String str) {
        this.firstPricePrefix = str;
    }

    public final void setFirstPriceSuffix(String str) {
        this.firstPriceSuffix = str;
    }

    public final void setFirstPriceSupplement(String str) {
        this.firstPriceSupplement = str;
    }

    public final void setHotMaxPrice(Long l) {
        this.hotMaxPrice = l;
    }

    public final void setHotMinPrice(Long l) {
        this.hotMinPrice = l;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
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

    public final void setPriceType(Long l) {
        this.priceType = l;
    }

    public final void setPromiseType(String str) {
        this.promiseType = str;
    }

    public final void setRegularPrice(Long l) {
        this.regularPrice = l;
    }

    public final void setRegularPriceIsUnderline(Boolean bool) {
        this.regularPriceIsUnderline = bool;
    }

    public final void setRegularPricePrefix(String str) {
        this.regularPricePrefix = str;
    }

    public final void setRegularPriceSuffix(String str) {
        this.regularPriceSuffix = str;
    }

    public final void setRegularPriceSupplement(String str) {
        this.regularPriceSupplement = str;
    }

    public final void setSecondPrice(Long l) {
        this.secondPrice = l;
    }

    public final void setSecondPriceIsReducePrice(Boolean bool) {
        this.secondPriceIsReducePrice = bool;
    }

    public final void setSecondPriceIsUnderline(Boolean bool) {
        this.secondPriceIsUnderline = bool;
    }

    public final void setSecondPricePrefix(String str) {
        this.secondPricePrefix = str;
    }

    public final void setSecondPriceSuffix(String str) {
        this.secondPriceSuffix = str;
    }

    public final void setSecondPriceSupplement(String str) {
        this.secondPriceSupplement = str;
    }

    public final void setSkuExtra(String str) {
        this.skuExtra = str;
    }

    public final void setSkuStatusDetail(SkuStatusDetail skuStatusDetail) {
        this.skuStatusDetail = skuStatusDetail;
    }

    public final void setStockDesc(String str) {
        this.stockDesc = str;
    }

    public final void setStockNum(long j) {
        this.stockNum = j;
    }

    public final void setDiscountPriceText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.discountPriceText = str;
    }
}
