package com.bytedance.android.ec.common.impl.sku.model;

import android.os.SystemClock;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuAddCartGuideInfo;
import com.bytedance.android.ec.common.impl.sku.repository.dto.UpdateActionOption;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.api.LogPbData;
import com.bytedance.android.ec.model.sku.ButtonTipComponent;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.ec.model.sku.DisplayConfig;
import com.bytedance.android.ec.model.sku.OrderComponent;
import com.bytedance.android.ec.model.sku.SafeguardComponent;
import com.bytedance.android.ec.model.sku.SkuBottomButtons;
import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import com.bytedance.android.ec.model.sku.SkuTrustTags;
import com.bytedance.android.ec.model.sku.TopBannerComponent;
import com.bytedance.android.ec.model.sku.TradeModeComponent;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuInfoVO implements Serializable {
    public final ECUrlModel activityIcon;
    public final SkuAddCartGuideInfo addCartGuideInfo;
    public final ECUrlModel atmosphereBackground;
    public final String atmosphereHeader;
    public Integer atmosphereStyle;
    public final String bigCover;
    public final Map<String, String> bigPicMap;
    public final String buttonLabel;
    public final ButtonTipComponent buttonTipComponent;
    public long campaignEndTime;
    public long campaignStartTime;
    public final Integer campaignSubType;
    public final CarAdaptComponent carAdaptComponent;
    public final ClothesSizeAssistantStruct clothesSizeAssistant;
    public final String cover;
    public final List<SkuBottomButtons> defaultButtons;
    public final String deliveryDelayDesc;
    public final long depositPrice;
    public final Long discountPrice;
    public final String discountPriceHeader;
    public final int discountPriceStyleType;
    public final DisplayConfig displayConfig;
    public Long firstPrice;
    public Boolean firstPriceIsUnderline;
    public String firstPricePrefix;
    public String firstPriceSuffix;
    public String firstPriceSupplement;
    public final Integer givenProductStock;
    public final Boolean hasGivenProduct;
    public Long hotMaxPrice;
    public Long hotMinPrice;
    public String hotPricePrefix;
    public String hotPriceSupplement;
    public final SkuInstallmentItemInfo installmentInfo;
    public final String limitText;
    public final String logExtra;
    public final LogPbData logPb;
    public final SkuLimit lowerLimit;
    public final long marketPrice;
    public final long maxPrice;
    public final long minPrice;
    public String newBonusText;
    public final OrderComponent orderComponent;
    public final Map<String, String> pictureMap;
    public final SkuPoiInfo poiInfo;
    public final String presellDelayDesc;
    public final Long presellType;
    public final String priceHeader;
    public Integer priceHeaderStyle;
    public Long priceType;
    public final String productExtra;
    public Long regularPrice;
    public Boolean regularPriceIsUnderline;
    public String regularPricePrefix;
    public String regularPriceSuffix;
    public String regularPriceSupplement;
    public final SafeguardComponent safeguardComponent;
    public Long secondPrice;
    public final Boolean secondPriceIsReducePrice;
    public Boolean secondPriceIsUnderline;
    public String secondPricePrefix;
    public String secondPriceSuffix;
    public String secondPriceSupplement;
    public final long serverTime;
    public final int showPriceStyle;
    public final boolean showStock;
    public final Map<String, String> showTrackParams;
    public final SkuBannerStruct skuBanner;
    public final Map<String, SkuItemInfoVO> skuList;
    public Long skuType;
    public final Map<String, String> smallPicMap;
    public final List<SpecInfo> specInfoList;
    public final int status;
    public final TopBannerComponent topBannerComponent;
    public final TradeModeComponent tradeModeComponent;
    public final SkuTrustTags trustTags;
    public final Long unUseMinPrice;
    public final UpdateActionOption updateActionOption;
    public final SkuLimit upperLimit;

    public final SkuInfoVO copy(Map<String, SkuItemInfoVO> skuList, List<SpecInfo> specInfoList, ClothesSizeAssistantStruct clothesSizeAssistantStruct, String str, String str2, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, long j, long j2, String str3, SkuLimit upperLimit, SkuLimit lowerLimit, Long l, Long l2, String str4, Long l3, String str5, String str6, SkuInstallmentItemInfo skuInstallmentItemInfo, TradeModeComponent tradeModeComponent, SafeguardComponent safeguardComponent, TopBannerComponent topBannerComponent, SkuTrustTags skuTrustTags, String str7, String str8, Integer num, String str9, Long l4, int i, long j3, String str10, long j4, long j5, long j6, long j7, ECUrlModel eCUrlModel, SkuPoiInfo skuPoiInfo, String str11, ECUrlModel eCUrlModel2, Integer num2, Boolean bool, Integer num3, SkuBannerStruct skuBannerStruct, boolean z, int i2, int i3, LogPbData logPbData, List<SkuBottomButtons> list, DisplayConfig displayConfig, CarAdaptComponent carAdaptComponent, OrderComponent orderComponent, Long l5, String str12, String str13, Boolean bool2, String str14, Long l6, String str15, String str16, Boolean bool3, Boolean bool4, String str17, Long l7, Long l8, String str18, String str19, Boolean bool5, String str20, Long l9, Long l10, String str21, String str22, Integer num4, String str23, ButtonTipComponent buttonTipComponent, Map<String, String> map4, SkuAddCartGuideInfo skuAddCartGuideInfo, UpdateActionOption updateActionOption) {
        Intrinsics.checkNotNullParameter(skuList, "skuList");
        Intrinsics.checkNotNullParameter(specInfoList, "specInfoList");
        Intrinsics.checkNotNullParameter(upperLimit, "upperLimit");
        Intrinsics.checkNotNullParameter(lowerLimit, "lowerLimit");
        return new SkuInfoVO(skuList, specInfoList, clothesSizeAssistantStruct, str, str2, map, map2, map3, j, j2, str3, upperLimit, lowerLimit, l, l2, str4, l3, str5, str6, skuInstallmentItemInfo, tradeModeComponent, safeguardComponent, topBannerComponent, skuTrustTags, str7, str8, num, str9, l4, i, j3, str10, j4, j5, j6, j7, eCUrlModel, skuPoiInfo, str11, eCUrlModel2, num2, bool, num3, skuBannerStruct, z, i2, i3, logPbData, list, displayConfig, carAdaptComponent, orderComponent, l5, str12, str13, bool2, str14, l6, str15, str16, bool3, bool4, str17, l7, l8, str18, str19, bool5, str20, l9, l10, str21, str22, num4, str23, buttonTipComponent, map4, skuAddCartGuideInfo, updateActionOption);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuInfoVO)) {
            return false;
        }
        SkuInfoVO skuInfoVO = (SkuInfoVO) obj;
        return Intrinsics.areEqual(this.skuList, skuInfoVO.skuList) && Intrinsics.areEqual(this.specInfoList, skuInfoVO.specInfoList) && Intrinsics.areEqual(this.clothesSizeAssistant, skuInfoVO.clothesSizeAssistant) && Intrinsics.areEqual(this.cover, skuInfoVO.cover) && Intrinsics.areEqual(this.bigCover, skuInfoVO.bigCover) && Intrinsics.areEqual(this.pictureMap, skuInfoVO.pictureMap) && Intrinsics.areEqual(this.bigPicMap, skuInfoVO.bigPicMap) && Intrinsics.areEqual(this.smallPicMap, skuInfoVO.smallPicMap) && this.minPrice == skuInfoVO.minPrice && this.maxPrice == skuInfoVO.maxPrice && Intrinsics.areEqual(this.buttonLabel, skuInfoVO.buttonLabel) && Intrinsics.areEqual(this.upperLimit, skuInfoVO.upperLimit) && Intrinsics.areEqual(this.lowerLimit, skuInfoVO.lowerLimit) && Intrinsics.areEqual(this.unUseMinPrice, skuInfoVO.unUseMinPrice) && Intrinsics.areEqual(this.discountPrice, skuInfoVO.discountPrice) && Intrinsics.areEqual(this.discountPriceHeader, skuInfoVO.discountPriceHeader) && Intrinsics.areEqual(this.presellType, skuInfoVO.presellType) && Intrinsics.areEqual(this.deliveryDelayDesc, skuInfoVO.deliveryDelayDesc) && Intrinsics.areEqual(this.presellDelayDesc, skuInfoVO.presellDelayDesc) && Intrinsics.areEqual(this.installmentInfo, skuInfoVO.installmentInfo) && Intrinsics.areEqual(this.tradeModeComponent, skuInfoVO.tradeModeComponent) && Intrinsics.areEqual(this.safeguardComponent, skuInfoVO.safeguardComponent) && Intrinsics.areEqual(this.topBannerComponent, skuInfoVO.topBannerComponent) && Intrinsics.areEqual(this.trustTags, skuInfoVO.trustTags) && Intrinsics.areEqual(this.logExtra, skuInfoVO.logExtra) && Intrinsics.areEqual(this.priceHeader, skuInfoVO.priceHeader) && Intrinsics.areEqual(this.priceHeaderStyle, skuInfoVO.priceHeaderStyle) && Intrinsics.areEqual(this.newBonusText, skuInfoVO.newBonusText) && Intrinsics.areEqual(this.skuType, skuInfoVO.skuType) && this.status == skuInfoVO.status && this.depositPrice == skuInfoVO.depositPrice && Intrinsics.areEqual(this.limitText, skuInfoVO.limitText) && this.campaignStartTime == skuInfoVO.campaignStartTime && this.campaignEndTime == skuInfoVO.campaignEndTime && this.serverTime == skuInfoVO.serverTime && this.marketPrice == skuInfoVO.marketPrice && Intrinsics.areEqual(this.activityIcon, skuInfoVO.activityIcon) && Intrinsics.areEqual(this.poiInfo, skuInfoVO.poiInfo) && Intrinsics.areEqual(this.atmosphereHeader, skuInfoVO.atmosphereHeader) && Intrinsics.areEqual(this.atmosphereBackground, skuInfoVO.atmosphereBackground) && Intrinsics.areEqual(this.campaignSubType, skuInfoVO.campaignSubType) && Intrinsics.areEqual(this.hasGivenProduct, skuInfoVO.hasGivenProduct) && Intrinsics.areEqual(this.givenProductStock, skuInfoVO.givenProductStock) && Intrinsics.areEqual(this.skuBanner, skuInfoVO.skuBanner) && this.showStock == skuInfoVO.showStock && this.showPriceStyle == skuInfoVO.showPriceStyle && this.discountPriceStyleType == skuInfoVO.discountPriceStyleType && Intrinsics.areEqual(this.logPb, skuInfoVO.logPb) && Intrinsics.areEqual(this.defaultButtons, skuInfoVO.defaultButtons) && Intrinsics.areEqual(this.displayConfig, skuInfoVO.displayConfig) && Intrinsics.areEqual(this.carAdaptComponent, skuInfoVO.carAdaptComponent) && Intrinsics.areEqual(this.orderComponent, skuInfoVO.orderComponent) && Intrinsics.areEqual(this.firstPrice, skuInfoVO.firstPrice) && Intrinsics.areEqual(this.firstPricePrefix, skuInfoVO.firstPricePrefix) && Intrinsics.areEqual(this.firstPriceSuffix, skuInfoVO.firstPriceSuffix) && Intrinsics.areEqual(this.firstPriceIsUnderline, skuInfoVO.firstPriceIsUnderline) && Intrinsics.areEqual(this.firstPriceSupplement, skuInfoVO.firstPriceSupplement) && Intrinsics.areEqual(this.secondPrice, skuInfoVO.secondPrice) && Intrinsics.areEqual(this.secondPricePrefix, skuInfoVO.secondPricePrefix) && Intrinsics.areEqual(this.secondPriceSuffix, skuInfoVO.secondPriceSuffix) && Intrinsics.areEqual(this.secondPriceIsUnderline, skuInfoVO.secondPriceIsUnderline) && Intrinsics.areEqual(this.secondPriceIsReducePrice, skuInfoVO.secondPriceIsReducePrice) && Intrinsics.areEqual(this.secondPriceSupplement, skuInfoVO.secondPriceSupplement) && Intrinsics.areEqual(this.priceType, skuInfoVO.priceType) && Intrinsics.areEqual(this.regularPrice, skuInfoVO.regularPrice) && Intrinsics.areEqual(this.regularPricePrefix, skuInfoVO.regularPricePrefix) && Intrinsics.areEqual(this.regularPriceSuffix, skuInfoVO.regularPriceSuffix) && Intrinsics.areEqual(this.regularPriceIsUnderline, skuInfoVO.regularPriceIsUnderline) && Intrinsics.areEqual(this.regularPriceSupplement, skuInfoVO.regularPriceSupplement) && Intrinsics.areEqual(this.hotMinPrice, skuInfoVO.hotMinPrice) && Intrinsics.areEqual(this.hotMaxPrice, skuInfoVO.hotMaxPrice) && Intrinsics.areEqual(this.hotPricePrefix, skuInfoVO.hotPricePrefix) && Intrinsics.areEqual(this.hotPriceSupplement, skuInfoVO.hotPriceSupplement) && Intrinsics.areEqual(this.atmosphereStyle, skuInfoVO.atmosphereStyle) && Intrinsics.areEqual(this.productExtra, skuInfoVO.productExtra) && Intrinsics.areEqual(this.buttonTipComponent, skuInfoVO.buttonTipComponent) && Intrinsics.areEqual(this.showTrackParams, skuInfoVO.showTrackParams) && Intrinsics.areEqual(this.addCartGuideInfo, skuInfoVO.addCartGuideInfo) && Intrinsics.areEqual(this.updateActionOption, skuInfoVO.updateActionOption);
    }

    public int hashCode() {
        int iHashCode = ((this.skuList.hashCode() * 31) + this.specInfoList.hashCode()) * 31;
        ClothesSizeAssistantStruct clothesSizeAssistantStruct = this.clothesSizeAssistant;
        int iHashCode2 = (iHashCode + (clothesSizeAssistantStruct == null ? 0 : clothesSizeAssistantStruct.hashCode())) * 31;
        String str = this.cover;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bigCover;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.pictureMap;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.bigPicMap;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.smallPicMap;
        int iHashCode7 = map3 == null ? 0 : map3.hashCode();
        long j = this.minPrice;
        int i = (((iHashCode6 + iHashCode7) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.maxPrice;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.buttonLabel;
        int iHashCode8 = (((((i2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.upperLimit.hashCode()) * 31) + this.lowerLimit.hashCode()) * 31;
        Long l = this.unUseMinPrice;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.discountPrice;
        int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.discountPriceHeader;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l3 = this.presellType;
        int iHashCode12 = (iHashCode11 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str5 = this.deliveryDelayDesc;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.presellDelayDesc;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        SkuInstallmentItemInfo skuInstallmentItemInfo = this.installmentInfo;
        int iHashCode15 = (iHashCode14 + (skuInstallmentItemInfo == null ? 0 : skuInstallmentItemInfo.hashCode())) * 31;
        TradeModeComponent tradeModeComponent = this.tradeModeComponent;
        int iHashCode16 = (iHashCode15 + (tradeModeComponent == null ? 0 : tradeModeComponent.hashCode())) * 31;
        SafeguardComponent safeguardComponent = this.safeguardComponent;
        int iHashCode17 = (iHashCode16 + (safeguardComponent == null ? 0 : safeguardComponent.hashCode())) * 31;
        TopBannerComponent topBannerComponent = this.topBannerComponent;
        int iHashCode18 = (iHashCode17 + (topBannerComponent == null ? 0 : topBannerComponent.hashCode())) * 31;
        SkuTrustTags skuTrustTags = this.trustTags;
        int iHashCode19 = (iHashCode18 + (skuTrustTags == null ? 0 : skuTrustTags.hashCode())) * 31;
        String str7 = this.logExtra;
        int iHashCode20 = (iHashCode19 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.priceHeader;
        int iHashCode21 = (iHashCode20 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.priceHeaderStyle;
        int iHashCode22 = (iHashCode21 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.newBonusText;
        int iHashCode23 = (iHashCode22 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l4 = this.skuType;
        int iHashCode24 = (((iHashCode23 + (l4 == null ? 0 : l4.hashCode())) * 31) + this.status) * 31;
        long j3 = this.depositPrice;
        int i3 = (iHashCode24 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str10 = this.limitText;
        int iHashCode25 = str10 == null ? 0 : str10.hashCode();
        long j4 = this.campaignStartTime;
        int i4 = (((i3 + iHashCode25) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.campaignEndTime;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.serverTime;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.marketPrice;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        ECUrlModel eCUrlModel = this.activityIcon;
        int iHashCode26 = (i7 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        SkuPoiInfo skuPoiInfo = this.poiInfo;
        int iHashCode27 = (iHashCode26 + (skuPoiInfo == null ? 0 : skuPoiInfo.hashCode())) * 31;
        String str11 = this.atmosphereHeader;
        int iHashCode28 = (iHashCode27 + (str11 == null ? 0 : str11.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.atmosphereBackground;
        int iHashCode29 = (iHashCode28 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        Integer num2 = this.campaignSubType;
        int iHashCode30 = (iHashCode29 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.hasGivenProduct;
        int iHashCode31 = (iHashCode30 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num3 = this.givenProductStock;
        int iHashCode32 = (iHashCode31 + (num3 == null ? 0 : num3.hashCode())) * 31;
        SkuBannerStruct skuBannerStruct = this.skuBanner;
        int iHashCode33 = (((((((iHashCode32 + (skuBannerStruct == null ? 0 : skuBannerStruct.hashCode())) * 31) + (this.showStock ? 1231 : 1237)) * 31) + this.showPriceStyle) * 31) + this.discountPriceStyleType) * 31;
        LogPbData logPbData = this.logPb;
        int iHashCode34 = (iHashCode33 + (logPbData == null ? 0 : logPbData.hashCode())) * 31;
        List<SkuBottomButtons> list = this.defaultButtons;
        int iHashCode35 = (iHashCode34 + (list == null ? 0 : list.hashCode())) * 31;
        DisplayConfig displayConfig = this.displayConfig;
        int iHashCode36 = (iHashCode35 + (displayConfig == null ? 0 : displayConfig.hashCode())) * 31;
        CarAdaptComponent carAdaptComponent = this.carAdaptComponent;
        int iHashCode37 = (iHashCode36 + (carAdaptComponent == null ? 0 : carAdaptComponent.hashCode())) * 31;
        OrderComponent orderComponent = this.orderComponent;
        int iHashCode38 = (iHashCode37 + (orderComponent == null ? 0 : orderComponent.hashCode())) * 31;
        Long l5 = this.firstPrice;
        int iHashCode39 = (iHashCode38 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str12 = this.firstPricePrefix;
        int iHashCode40 = (iHashCode39 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.firstPriceSuffix;
        int iHashCode41 = (iHashCode40 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Boolean bool2 = this.firstPriceIsUnderline;
        int iHashCode42 = (iHashCode41 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str14 = this.firstPriceSupplement;
        int iHashCode43 = (iHashCode42 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Long l6 = this.secondPrice;
        int iHashCode44 = (iHashCode43 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str15 = this.secondPricePrefix;
        int iHashCode45 = (iHashCode44 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.secondPriceSuffix;
        int iHashCode46 = (iHashCode45 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Boolean bool3 = this.secondPriceIsUnderline;
        int iHashCode47 = (iHashCode46 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.secondPriceIsReducePrice;
        int iHashCode48 = (iHashCode47 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str17 = this.secondPriceSupplement;
        int iHashCode49 = (iHashCode48 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Long l7 = this.priceType;
        int iHashCode50 = (iHashCode49 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.regularPrice;
        int iHashCode51 = (iHashCode50 + (l8 == null ? 0 : l8.hashCode())) * 31;
        String str18 = this.regularPricePrefix;
        int iHashCode52 = (iHashCode51 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.regularPriceSuffix;
        int iHashCode53 = (iHashCode52 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Boolean bool5 = this.regularPriceIsUnderline;
        int iHashCode54 = (iHashCode53 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str20 = this.regularPriceSupplement;
        int iHashCode55 = (iHashCode54 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Long l9 = this.hotMinPrice;
        int iHashCode56 = (iHashCode55 + (l9 == null ? 0 : l9.hashCode())) * 31;
        Long l10 = this.hotMaxPrice;
        int iHashCode57 = (iHashCode56 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str21 = this.hotPricePrefix;
        int iHashCode58 = (iHashCode57 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.hotPriceSupplement;
        int iHashCode59 = (iHashCode58 + (str22 == null ? 0 : str22.hashCode())) * 31;
        Integer num4 = this.atmosphereStyle;
        int iHashCode60 = (iHashCode59 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str23 = this.productExtra;
        int iHashCode61 = (iHashCode60 + (str23 == null ? 0 : str23.hashCode())) * 31;
        ButtonTipComponent buttonTipComponent = this.buttonTipComponent;
        int iHashCode62 = (iHashCode61 + (buttonTipComponent == null ? 0 : buttonTipComponent.hashCode())) * 31;
        Map<String, String> map4 = this.showTrackParams;
        int iHashCode63 = (iHashCode62 + (map4 == null ? 0 : map4.hashCode())) * 31;
        SkuAddCartGuideInfo skuAddCartGuideInfo = this.addCartGuideInfo;
        int iHashCode64 = (iHashCode63 + (skuAddCartGuideInfo == null ? 0 : skuAddCartGuideInfo.hashCode())) * 31;
        UpdateActionOption updateActionOption = this.updateActionOption;
        return iHashCode64 + (updateActionOption != null ? updateActionOption.hashCode() : 0);
    }

    public String toString() {
        return "SkuInfoVO(skuList=" + this.skuList + ", specInfoList=" + this.specInfoList + ", clothesSizeAssistant=" + this.clothesSizeAssistant + ", cover=" + this.cover + ", bigCover=" + this.bigCover + ", pictureMap=" + this.pictureMap + ", bigPicMap=" + this.bigPicMap + ", smallPicMap=" + this.smallPicMap + ", minPrice=" + this.minPrice + ", maxPrice=" + this.maxPrice + ", buttonLabel=" + this.buttonLabel + ", upperLimit=" + this.upperLimit + ", lowerLimit=" + this.lowerLimit + ", unUseMinPrice=" + this.unUseMinPrice + ", discountPrice=" + this.discountPrice + ", discountPriceHeader=" + this.discountPriceHeader + ", presellType=" + this.presellType + ", deliveryDelayDesc=" + this.deliveryDelayDesc + ", presellDelayDesc=" + this.presellDelayDesc + ", installmentInfo=" + this.installmentInfo + ", tradeModeComponent=" + this.tradeModeComponent + ", safeguardComponent=" + this.safeguardComponent + ", topBannerComponent=" + this.topBannerComponent + ", trustTags=" + this.trustTags + ", logExtra=" + this.logExtra + ", priceHeader=" + this.priceHeader + ", priceHeaderStyle=" + this.priceHeaderStyle + ", newBonusText=" + this.newBonusText + ", skuType=" + this.skuType + ", status=" + this.status + ", depositPrice=" + this.depositPrice + ", limitText=" + this.limitText + ", campaignStartTime=" + this.campaignStartTime + ", campaignEndTime=" + this.campaignEndTime + ", serverTime=" + this.serverTime + ", marketPrice=" + this.marketPrice + ", activityIcon=" + this.activityIcon + ", poiInfo=" + this.poiInfo + ", atmosphereHeader=" + this.atmosphereHeader + ", atmosphereBackground=" + this.atmosphereBackground + ", campaignSubType=" + this.campaignSubType + ", hasGivenProduct=" + this.hasGivenProduct + ", givenProductStock=" + this.givenProductStock + ", skuBanner=" + this.skuBanner + ", showStock=" + this.showStock + ", showPriceStyle=" + this.showPriceStyle + ", discountPriceStyleType=" + this.discountPriceStyleType + ", logPb=" + this.logPb + ", defaultButtons=" + this.defaultButtons + ", displayConfig=" + this.displayConfig + ", carAdaptComponent=" + this.carAdaptComponent + ", orderComponent=" + this.orderComponent + ", firstPrice=" + this.firstPrice + ", firstPricePrefix=" + this.firstPricePrefix + ", firstPriceSuffix=" + this.firstPriceSuffix + ", firstPriceIsUnderline=" + this.firstPriceIsUnderline + ", firstPriceSupplement=" + this.firstPriceSupplement + ", secondPrice=" + this.secondPrice + ", secondPricePrefix=" + this.secondPricePrefix + ", secondPriceSuffix=" + this.secondPriceSuffix + ", secondPriceIsUnderline=" + this.secondPriceIsUnderline + ", secondPriceIsReducePrice=" + this.secondPriceIsReducePrice + ", secondPriceSupplement=" + this.secondPriceSupplement + ", priceType=" + this.priceType + ", regularPrice=" + this.regularPrice + ", regularPricePrefix=" + this.regularPricePrefix + ", regularPriceSuffix=" + this.regularPriceSuffix + ", regularPriceIsUnderline=" + this.regularPriceIsUnderline + ", regularPriceSupplement=" + this.regularPriceSupplement + ", hotMinPrice=" + this.hotMinPrice + ", hotMaxPrice=" + this.hotMaxPrice + ", hotPricePrefix=" + this.hotPricePrefix + ", hotPriceSupplement=" + this.hotPriceSupplement + ", atmosphereStyle=" + this.atmosphereStyle + ", productExtra=" + this.productExtra + ", buttonTipComponent=" + this.buttonTipComponent + ", showTrackParams=" + this.showTrackParams + ", addCartGuideInfo=" + this.addCartGuideInfo + ", updateActionOption=" + this.updateActionOption + ')';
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

    public final Integer getAtmosphereStyle() {
        return this.atmosphereStyle;
    }

    public final String getBigCover() {
        return this.bigCover;
    }

    public final Map<String, String> getBigPicMap() {
        return this.bigPicMap;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final ButtonTipComponent getButtonTipComponent() {
        return this.buttonTipComponent;
    }

    public final long getCampaignEndTime() {
        return this.campaignEndTime;
    }

    public final long getCampaignStartTime() {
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

    public final String getCover() {
        return this.cover;
    }

    public final List<SkuBottomButtons> getDefaultButtons() {
        return this.defaultButtons;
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

    public final Integer getGivenProductStock() {
        return this.givenProductStock;
    }

    public final Boolean getHasGivenProduct() {
        return this.hasGivenProduct;
    }

    public final Long getHotMaxPrice() {
        return this.hotMaxPrice;
    }

    public final Long getHotMinPrice() {
        return this.hotMinPrice;
    }

    public final String getHotPricePrefix() {
        return this.hotPricePrefix;
    }

    public final String getHotPriceSupplement() {
        return this.hotPriceSupplement;
    }

    public final SkuInstallmentItemInfo getInstallmentInfo() {
        return this.installmentInfo;
    }

    public final String getLimitText() {
        return this.limitText;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final LogPbData getLogPb() {
        return this.logPb;
    }

    public final SkuLimit getLowerLimit() {
        return this.lowerLimit;
    }

    public final long getMarketPrice() {
        return this.marketPrice;
    }

    public final long getMaxPrice() {
        return this.maxPrice;
    }

    public final long getMinPrice() {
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

    public final String getPresellDelayDesc() {
        return this.presellDelayDesc;
    }

    public final Long getPresellType() {
        return this.presellType;
    }

    public final String getPriceHeader() {
        return this.priceHeader;
    }

    public final Integer getPriceHeaderStyle() {
        return this.priceHeaderStyle;
    }

    public final Long getPriceType() {
        return this.priceType;
    }

    public final String getProductExtra() {
        return this.productExtra;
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

    public final SafeguardComponent getSafeguardComponent() {
        return this.safeguardComponent;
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

    public final int getShowPriceStyle() {
        return this.showPriceStyle;
    }

    public final boolean getShowStock() {
        return this.showStock;
    }

    public final Map<String, String> getShowTrackParams() {
        return this.showTrackParams;
    }

    public final SkuBannerStruct getSkuBanner() {
        return this.skuBanner;
    }

    public final Map<String, SkuItemInfoVO> getSkuList() {
        return this.skuList;
    }

    public final Long getSkuType() {
        return this.skuType;
    }

    public final Map<String, String> getSmallPicMap() {
        return this.smallPicMap;
    }

    public final List<SpecInfo> getSpecInfoList() {
        return this.specInfoList;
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

    public final SkuLimit getUpperLimit() {
        return this.upperLimit;
    }

    public SkuInfoVO(Map<String, SkuItemInfoVO> skuList, List<SpecInfo> specInfoList, ClothesSizeAssistantStruct clothesSizeAssistantStruct, String str, String str2, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, long j, long j2, String str3, SkuLimit upperLimit, SkuLimit lowerLimit, Long l, Long l2, String str4, Long l3, String str5, String str6, SkuInstallmentItemInfo skuInstallmentItemInfo, TradeModeComponent tradeModeComponent, SafeguardComponent safeguardComponent, TopBannerComponent topBannerComponent, SkuTrustTags skuTrustTags, String str7, String str8, Integer num, String str9, Long l4, int i, long j3, String str10, long j4, long j5, long j6, long j7, ECUrlModel eCUrlModel, SkuPoiInfo skuPoiInfo, String str11, ECUrlModel eCUrlModel2, Integer num2, Boolean bool, Integer num3, SkuBannerStruct skuBannerStruct, boolean z, int i2, int i3, LogPbData logPbData, List<SkuBottomButtons> list, DisplayConfig displayConfig, CarAdaptComponent carAdaptComponent, OrderComponent orderComponent, Long l5, String str12, String str13, Boolean bool2, String str14, Long l6, String str15, String str16, Boolean bool3, Boolean bool4, String str17, Long l7, Long l8, String str18, String str19, Boolean bool5, String str20, Long l9, Long l10, String str21, String str22, Integer num4, String str23, ButtonTipComponent buttonTipComponent, Map<String, String> map4, SkuAddCartGuideInfo skuAddCartGuideInfo, UpdateActionOption updateActionOption) {
        Intrinsics.checkNotNullParameter(skuList, "skuList");
        Intrinsics.checkNotNullParameter(specInfoList, "specInfoList");
        Intrinsics.checkNotNullParameter(upperLimit, "upperLimit");
        Intrinsics.checkNotNullParameter(lowerLimit, "lowerLimit");
        this.skuList = skuList;
        this.specInfoList = specInfoList;
        this.clothesSizeAssistant = clothesSizeAssistantStruct;
        this.cover = str;
        this.bigCover = str2;
        this.pictureMap = map;
        this.bigPicMap = map2;
        this.smallPicMap = map3;
        this.minPrice = j;
        this.maxPrice = j2;
        this.buttonLabel = str3;
        this.upperLimit = upperLimit;
        this.lowerLimit = lowerLimit;
        this.unUseMinPrice = l;
        this.discountPrice = l2;
        this.discountPriceHeader = str4;
        this.presellType = l3;
        this.deliveryDelayDesc = str5;
        this.presellDelayDesc = str6;
        this.installmentInfo = skuInstallmentItemInfo;
        this.tradeModeComponent = tradeModeComponent;
        this.safeguardComponent = safeguardComponent;
        this.topBannerComponent = topBannerComponent;
        this.trustTags = skuTrustTags;
        this.logExtra = str7;
        this.priceHeader = str8;
        this.priceHeaderStyle = num;
        this.newBonusText = str9;
        this.skuType = l4;
        this.status = i;
        this.depositPrice = j3;
        this.limitText = str10;
        this.campaignStartTime = j4;
        this.campaignEndTime = j5;
        this.serverTime = j6;
        this.marketPrice = j7;
        this.activityIcon = eCUrlModel;
        this.poiInfo = skuPoiInfo;
        this.atmosphereHeader = str11;
        this.atmosphereBackground = eCUrlModel2;
        this.campaignSubType = num2;
        this.hasGivenProduct = bool;
        this.givenProductStock = num3;
        this.skuBanner = skuBannerStruct;
        this.showStock = z;
        this.showPriceStyle = i2;
        this.discountPriceStyleType = i3;
        this.logPb = logPbData;
        this.defaultButtons = list;
        this.displayConfig = displayConfig;
        this.carAdaptComponent = carAdaptComponent;
        this.orderComponent = orderComponent;
        this.firstPrice = l5;
        this.firstPricePrefix = str12;
        this.firstPriceSuffix = str13;
        this.firstPriceIsUnderline = bool2;
        this.firstPriceSupplement = str14;
        this.secondPrice = l6;
        this.secondPricePrefix = str15;
        this.secondPriceSuffix = str16;
        this.secondPriceIsUnderline = bool3;
        this.secondPriceIsReducePrice = bool4;
        this.secondPriceSupplement = str17;
        this.priceType = l7;
        this.regularPrice = l8;
        this.regularPricePrefix = str18;
        this.regularPriceSuffix = str19;
        this.regularPriceIsUnderline = bool5;
        this.regularPriceSupplement = str20;
        this.hotMinPrice = l9;
        this.hotMaxPrice = l10;
        this.hotPricePrefix = str21;
        this.hotPriceSupplement = str22;
        this.atmosphereStyle = num4;
        this.productExtra = str23;
        this.buttonTipComponent = buttonTipComponent;
        this.showTrackParams = map4;
        this.addCartGuideInfo = skuAddCartGuideInfo;
        this.updateActionOption = updateActionOption;
    }

    public final boolean isRangePrice() {
        if (this.maxPrice > this.minPrice) {
            return true;
        }
        return false;
    }

    public final boolean isGroupBuyDefault() {
        Long l = this.skuType;
        if (l != null && l.longValue() == 120) {
            return true;
        }
        return false;
    }

    public final boolean isInActivityDefault() {
        if (!isInSecKillDefault() && !isInPreSecKillDefault() && !isGroupBuyDefault()) {
            return false;
        }
        return true;
    }

    public final boolean isInPreSecKillDefault() {
        Long l = this.skuType;
        if (l != null && l.longValue() == 7 && SystemClock.elapsedRealtime() < this.campaignStartTime) {
            return true;
        }
        return false;
    }

    public final boolean isInDepositPresaleDefault() {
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

    public final boolean isInSecKillDefault() {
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

    public final boolean isSoldOut() {
        Iterator<T> it = this.skuList.values().iterator();
        long stockNum = 0;
        while (it.hasNext()) {
            stockNum += ((SkuItemInfoVO) it.next()).getStockNum();
        }
        if (stockNum <= 0) {
            return true;
        }
        return false;
    }

    public final boolean isUnderStock() {
        Collection<SkuItemInfoVO> collectionValues = this.skuList.values();
        boolean z = false;
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator<T> it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                SkuItemInfoVO skuItemInfoVO = (SkuItemInfoVO) it.next();
                if (skuItemInfoVO.getStockNum() >= skuItemInfoVO.getLowerLimit()) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    public SkuInfoVO() {
        this(new HashMap(), CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null, 0L, 0L, null, new SkuLimit(Long.MAX_VALUE, null), new SkuLimit(1L, null), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 2, 0L, null, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, true, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAtmosphereStyle(Integer num) {
        this.atmosphereStyle = num;
    }

    public final void setCampaignEndTime(long j) {
        this.campaignEndTime = j;
    }

    public final void setCampaignStartTime(long j) {
        this.campaignStartTime = j;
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

    public final void setHotPricePrefix(String str) {
        this.hotPricePrefix = str;
    }

    public final void setHotPriceSupplement(String str) {
        this.hotPriceSupplement = str;
    }

    public final void setNewBonusText(String str) {
        this.newBonusText = str;
    }

    public final void setPriceHeaderStyle(Integer num) {
        this.priceHeaderStyle = num;
    }

    public final void setPriceType(Long l) {
        this.priceType = l;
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

    public final void setSkuType(Long l) {
        this.skuType = l;
    }
}
