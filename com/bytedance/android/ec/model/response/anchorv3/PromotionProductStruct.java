package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class PromotionProductStruct implements Serializable {
    public String activityLabel;

    @SerializedName("address_info")
    public final PromotionProductAddressStruct addressInfo;

    @SerializedName("base_info")
    public PromotionProductBaseStruct baseInfo;

    @SerializedName("biz_process")
    public PromotionBizProcessStruct bizProcess;

    @SerializedName("buy_buttons")
    public List<PromotionProductButtonStruct> buyButtonInfos;

    @SerializedName("comment_info")
    public final PromotionProductCommentsStruct commentInfo;

    @SerializedName("custom_biz_button")
    public final PromotionCustomButtonStruct customButton;

    @SerializedName("entry_info")
    public final PromotionProductAuthorEntriesStruct entryInfo;

    @SerializedName("extra_info")
    public final PromotionProductExtraStruct extraInfo;
    public String goodPriceStripData;
    public Map<String, String> goodPriceStripLogExtra;

    @SerializedName("home_mall")
    public final PromotionHomeMallStruct homeMallStruct;

    @SerializedName("hotsoon")
    public final PromotionProductHotsoonStruct hotsoon;

    @SerializedName("inner_flow_schema")
    public final InnerFlowSchema innerflowSchema;
    public boolean isForceRefreshExchangeCouponTips;
    public boolean isForceRefreshGoodPriceStrip;
    public boolean isForceRefreshHeadCard;
    public boolean isOnlyHeadImg;
    public boolean isPreload;
    public boolean isUseAnchorInfo;

    @SerializedName("link")
    public String link;

    @SerializedName("resource_location")
    public final PromotionNewbeeChannelComponent newbeeChannelInfo;

    @SerializedName("page_coms_config")
    public PromotionProductPageConfigStruct pageComsConfig;

    @SerializedName("poi_info")
    public final PromotionPoiInfoStruct poiInfo;

    @SerializedName("privilege_info")
    public final PromotionProductPrivilegesStruct privilegeInfo;

    @SerializedName("product_price")
    public PromotionProductPriceStruct productPrice;

    @SerializedName("product_price_v2")
    public PromotionProductPriceStructV2 productPriceV2;

    @SerializedName("small_window_video_component")
    public final SmallWindowVideoComponent smallVideoWindowComponentInfo;

    @SerializedName("good_goods_video_component")
    public final AuthorGoodsVideoComponent videoComponentInfo;

    public final String getActivityLabel() {
        return this.activityLabel;
    }

    public final PromotionProductAddressStruct getAddressInfo() {
        return this.addressInfo;
    }

    public final PromotionProductBaseStruct getBaseInfo() {
        return this.baseInfo;
    }

    public final PromotionBizProcessStruct getBizProcess() {
        return this.bizProcess;
    }

    public final List<PromotionProductButtonStruct> getBuyButtonInfos() {
        return this.buyButtonInfos;
    }

    public final PromotionProductCommentsStruct getCommentInfo() {
        return this.commentInfo;
    }

    public final PromotionCustomButtonStruct getCustomButton() {
        return this.customButton;
    }

    public final PromotionProductAuthorEntriesStruct getEntryInfo() {
        return this.entryInfo;
    }

    public final PromotionProductExtraStruct getExtraInfo() {
        return this.extraInfo;
    }

    public final String getGoodPriceStripData() {
        return this.goodPriceStripData;
    }

    public final Map<String, String> getGoodPriceStripLogExtra() {
        return this.goodPriceStripLogExtra;
    }

    public final PromotionHomeMallStruct getHomeMallStruct() {
        return this.homeMallStruct;
    }

    public final PromotionProductHotsoonStruct getHotsoon() {
        return this.hotsoon;
    }

    public final InnerFlowSchema getInnerflowSchema() {
        return this.innerflowSchema;
    }

    public final String getLink() {
        return this.link;
    }

    public final PromotionNewbeeChannelComponent getNewbeeChannelInfo() {
        return this.newbeeChannelInfo;
    }

    public final PromotionProductPageConfigStruct getPageComsConfig() {
        return this.pageComsConfig;
    }

    public final PromotionPoiInfoStruct getPoiInfo() {
        return this.poiInfo;
    }

    public final PromotionProductPrivilegesStruct getPrivilegeInfo() {
        return this.privilegeInfo;
    }

    public final PromotionProductPriceStruct getProductPrice() {
        return this.productPrice;
    }

    public final PromotionProductPriceStructV2 getProductPriceV2() {
        return this.productPriceV2;
    }

    public final SmallWindowVideoComponent getSmallVideoWindowComponentInfo() {
        return this.smallVideoWindowComponentInfo;
    }

    public final AuthorGoodsVideoComponent getVideoComponentInfo() {
        return this.videoComponentInfo;
    }

    public final boolean isForceRefreshExchangeCouponTips() {
        return this.isForceRefreshExchangeCouponTips;
    }

    public final boolean isForceRefreshGoodPriceStrip() {
        return this.isForceRefreshGoodPriceStrip;
    }

    public final boolean isForceRefreshHeadCard() {
        return this.isForceRefreshHeadCard;
    }

    public final boolean isOnlyHeadImg() {
        return this.isOnlyHeadImg;
    }

    public final boolean isPreload() {
        return this.isPreload;
    }

    public final boolean isUseAnchorInfo() {
        return this.isUseAnchorInfo;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public final boolean isInited() {
        if (this.baseInfo != null) {
            return true;
        }
        return false;
    }

    public final int getCartProductCount() {
        PromotionProductExtraStruct promotionProductExtraStruct = this.extraInfo;
        if (promotionProductExtraStruct != null) {
            return promotionProductExtraStruct.getCartNum();
        }
        return 0;
    }

    public final boolean isApiBack() {
        if (!this.isOnlyHeadImg && !this.isUseAnchorInfo) {
            return true;
        }
        return false;
    }

    public final boolean isShowDiscount() {
        PromotionProductPageConfigStruct promotionProductPageConfigStruct = this.pageComsConfig;
        if (promotionProductPageConfigStruct != null) {
            return promotionProductPageConfigStruct.getDisplayDiscount();
        }
        return false;
    }

    public final boolean hasPlatformActivity() {
        PromotionProductActivitiesStruct activities;
        PromotionMarketFloor platformTextActivity;
        PromotionProductPrivilegesStruct promotionProductPrivilegesStruct = this.privilegeInfo;
        if (promotionProductPrivilegesStruct != null && (activities = promotionProductPrivilegesStruct.getActivities()) != null && (platformTextActivity = activities.getPlatformTextActivity()) != null && platformTextActivity.getIcon() != null) {
            return true;
        }
        return false;
    }

    public final boolean hasSecKillActivity() {
        PromotionProductActivitiesStruct activities;
        PromotionProductPrivilegesStruct promotionProductPrivilegesStruct = this.privilegeInfo;
        if (promotionProductPrivilegesStruct != null && (activities = promotionProductPrivilegesStruct.getActivities()) != null && activities.getSecKillActivity() != null) {
            return true;
        }
        return false;
    }

    public final boolean isInGroupActivity() {
        PromotionProductActivitiesStruct activities;
        GroupInfo groupInfoActivity;
        PromotionProductPrivilegesStruct promotionProductPrivilegesStruct = this.privilegeInfo;
        if (promotionProductPrivilegesStruct != null && (activities = promotionProductPrivilegesStruct.getActivities()) != null && (groupInfoActivity = activities.getGroupInfoActivity()) != null) {
            return groupInfoActivity.isInGroup();
        }
        return false;
    }

    public final boolean isInSecKillActivity() {
        PromotionProductActivitiesStruct activities;
        SeckillInfo secKillActivity;
        PromotionProductPrivilegesStruct promotionProductPrivilegesStruct = this.privilegeInfo;
        if (promotionProductPrivilegesStruct != null && (activities = promotionProductPrivilegesStruct.getActivities()) != null && (secKillActivity = activities.getSecKillActivity()) != null) {
            return secKillActivity.isInSecKill();
        }
        return false;
    }

    public final boolean isSelfGood() {
        long jIntValue;
        Integer promotionSource;
        SourceType.Companion companion = SourceType.Companion;
        PromotionProductBaseStruct promotionProductBaseStruct = this.baseInfo;
        if (promotionProductBaseStruct != null && (promotionSource = promotionProductBaseStruct.getPromotionSource()) != null) {
            jIntValue = promotionSource.intValue();
        } else {
            jIntValue = 0;
        }
        return companion.isSelfGood(jIntValue);
    }

    public final boolean isShowInstallmentDiscountInfo() {
        PromotionProductInstallmentStruct installment;
        PromotionDiscountInfo mPromotionDiscountInfo;
        PromotionProductPrivilegesStruct promotionProductPrivilegesStruct = this.privilegeInfo;
        if (promotionProductPrivilegesStruct != null && (installment = promotionProductPrivilegesStruct.getInstallment()) != null && (mPromotionDiscountInfo = installment.getMPromotionDiscountInfo()) != null) {
            return Intrinsics.areEqual(mPromotionDiscountInfo.getShowFlag(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean isThirdParty() {
        long jIntValue;
        Integer promotionSource;
        SourceType.Companion companion = SourceType.Companion;
        PromotionProductBaseStruct promotionProductBaseStruct = this.baseInfo;
        if (promotionProductBaseStruct != null && (promotionSource = promotionProductBaseStruct.getPromotionSource()) != null) {
            jIntValue = promotionSource.intValue();
        } else {
            jIntValue = 0;
        }
        return companion.isThirdParty(jIntValue);
    }

    public final boolean isVirtualGood() {
        Boolean boolIsVirtualProduct;
        PromotionProductExtraStruct promotionProductExtraStruct = this.extraInfo;
        if (promotionProductExtraStruct != null && (boolIsVirtualProduct = promotionProductExtraStruct.isVirtualProduct()) != null) {
            return boolIsVirtualProduct.booleanValue();
        }
        return false;
    }

    public PromotionProductStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, null, null);
    }

    public final boolean hasPlatformDiscountCoupon() {
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionProductPrivilegesStruct promotionProductPrivilegesStruct = this.privilegeInfo;
        if (promotionProductPrivilegesStruct != null && (coupons = promotionProductPrivilegesStruct.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null) {
            Iterator<T> it = discountLabels.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((PromotionDiscountLabel) next).getType() == 3) {
                    if (next != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean isInGroupOrNGroupActivity() {
        PromotionProductPrivilegesStruct promotionProductPrivilegesStruct;
        PromotionProductActivitiesStruct activities;
        GroupInfo nGroupInfoActivity;
        PromotionProductActivitiesStruct activities2;
        GroupInfo groupInfoActivity;
        PromotionProductPrivilegesStruct promotionProductPrivilegesStruct2 = this.privilegeInfo;
        if ((promotionProductPrivilegesStruct2 == null || (activities2 = promotionProductPrivilegesStruct2.getActivities()) == null || (groupInfoActivity = activities2.getGroupInfoActivity()) == null || !groupInfoActivity.isInGroup()) && ((promotionProductPrivilegesStruct = this.privilegeInfo) == null || (activities = promotionProductPrivilegesStruct.getActivities()) == null || (nGroupInfoActivity = activities.getNGroupInfoActivity()) == null || !nGroupInfoActivity.isInGroup())) {
            return false;
        }
        return true;
    }

    public final boolean hasCoupon() {
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionProductCouponsStruct coupons2;
        List<String> couponMetaLabels;
        PromotionProductButtonStruct buyButton;
        Integer couponAmount;
        PromotionProductExtraStruct promotionProductExtraStruct = this.extraInfo;
        if (promotionProductExtraStruct == null || (buyButton = promotionProductExtraStruct.getBuyButton()) == null || (couponAmount = buyButton.getCouponAmount()) == null || couponAmount.intValue() <= 0) {
            PromotionProductPrivilegesStruct promotionProductPrivilegesStruct = this.privilegeInfo;
            if (promotionProductPrivilegesStruct == null || (coupons2 = promotionProductPrivilegesStruct.getCoupons()) == null || (couponMetaLabels = coupons2.getCouponMetaLabels()) == null || couponMetaLabels.isEmpty()) {
                PromotionProductPrivilegesStruct promotionProductPrivilegesStruct2 = this.privilegeInfo;
                if (promotionProductPrivilegesStruct2 == null || (coupons = promotionProductPrivilegesStruct2.getCoupons()) == null || (discountLabels = coupons.getDiscountLabels()) == null || discountLabels.isEmpty()) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void setActivityLabel(String str) {
        this.activityLabel = str;
    }

    public final void setBaseInfo(PromotionProductBaseStruct promotionProductBaseStruct) {
        this.baseInfo = promotionProductBaseStruct;
    }

    public final void setBizProcess(PromotionBizProcessStruct promotionBizProcessStruct) {
        this.bizProcess = promotionBizProcessStruct;
    }

    public final void setBuyButtonInfos(List<PromotionProductButtonStruct> list) {
        this.buyButtonInfos = list;
    }

    public final void setForceRefreshExchangeCouponTips(boolean z) {
        this.isForceRefreshExchangeCouponTips = z;
    }

    public final void setForceRefreshGoodPriceStrip(boolean z) {
        this.isForceRefreshGoodPriceStrip = z;
    }

    public final void setForceRefreshHeadCard(boolean z) {
        this.isForceRefreshHeadCard = z;
    }

    public final void setGoodPriceStripData(String str) {
        this.goodPriceStripData = str;
    }

    public final void setGoodPriceStripLogExtra(Map<String, String> map) {
        this.goodPriceStripLogExtra = map;
    }

    public final void setLink(String str) {
        this.link = str;
    }

    public final void setOnlyHeadImg(boolean z) {
        this.isOnlyHeadImg = z;
    }

    public final void setPageComsConfig(PromotionProductPageConfigStruct promotionProductPageConfigStruct) {
        this.pageComsConfig = promotionProductPageConfigStruct;
    }

    public final void setPreload(boolean z) {
        this.isPreload = z;
    }

    public final void setProductPrice(PromotionProductPriceStruct promotionProductPriceStruct) {
        this.productPrice = promotionProductPriceStruct;
    }

    public final void setProductPriceV2(PromotionProductPriceStructV2 promotionProductPriceStructV2) {
        this.productPriceV2 = promotionProductPriceStructV2;
    }

    public final void setUseAnchorInfo(boolean z) {
        this.isUseAnchorInfo = z;
    }

    public boolean equals(Object obj) {
        if (!this.isForceRefreshExchangeCouponTips && !this.isForceRefreshHeadCard) {
            return super.equals(obj);
        }
        return false;
    }

    public PromotionProductStruct(PromotionProductBaseStruct promotionProductBaseStruct, PromotionProductPrivilegesStruct promotionProductPrivilegesStruct, PromotionProductCommentsStruct promotionProductCommentsStruct, PromotionProductAuthorEntriesStruct promotionProductAuthorEntriesStruct, PromotionProductPageConfigStruct promotionProductPageConfigStruct, PromotionProductExtraStruct promotionProductExtraStruct, PromotionProductHotsoonStruct promotionProductHotsoonStruct, PromotionProductAddressStruct promotionProductAddressStruct, PromotionProductPriceStruct promotionProductPriceStruct, PromotionProductPriceStructV2 promotionProductPriceStructV2, InnerFlowSchema innerFlowSchema, String str, List<PromotionProductButtonStruct> list, PromotionCustomButtonStruct promotionCustomButtonStruct, PromotionBizProcessStruct promotionBizProcessStruct, PromotionPoiInfoStruct promotionPoiInfoStruct, AuthorGoodsVideoComponent authorGoodsVideoComponent, SmallWindowVideoComponent smallWindowVideoComponent, PromotionNewbeeChannelComponent promotionNewbeeChannelComponent, PromotionHomeMallStruct promotionHomeMallStruct, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str2, boolean z6, String str3, Map<String, String> map) {
        this.baseInfo = promotionProductBaseStruct;
        this.privilegeInfo = promotionProductPrivilegesStruct;
        this.commentInfo = promotionProductCommentsStruct;
        this.entryInfo = promotionProductAuthorEntriesStruct;
        this.pageComsConfig = promotionProductPageConfigStruct;
        this.extraInfo = promotionProductExtraStruct;
        this.hotsoon = promotionProductHotsoonStruct;
        this.addressInfo = promotionProductAddressStruct;
        this.productPrice = promotionProductPriceStruct;
        this.productPriceV2 = promotionProductPriceStructV2;
        this.innerflowSchema = innerFlowSchema;
        this.link = str;
        this.buyButtonInfos = list;
        this.customButton = promotionCustomButtonStruct;
        this.bizProcess = promotionBizProcessStruct;
        this.poiInfo = promotionPoiInfoStruct;
        this.videoComponentInfo = authorGoodsVideoComponent;
        this.smallVideoWindowComponentInfo = smallWindowVideoComponent;
        this.newbeeChannelInfo = promotionNewbeeChannelComponent;
        this.homeMallStruct = promotionHomeMallStruct;
        this.isOnlyHeadImg = z;
        this.isUseAnchorInfo = z2;
        this.isForceRefreshExchangeCouponTips = z3;
        this.isForceRefreshHeadCard = z4;
        this.isPreload = z5;
        this.activityLabel = str2;
        this.isForceRefreshGoodPriceStrip = z6;
        this.goodPriceStripData = str3;
        this.goodPriceStripLogExtra = map;
    }
}
