package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes53.dex */
public final class PromotionProductCouponsStruct implements Serializable {

    @SerializedName("auto_apply_coupons")
    public final List<CommerceGoodCoupon> autoApplyCoupons;

    @SerializedName("benefit_component")
    public final BenefitComponent benefitComponent;

    @SerializedName("can_apply_coupons")
    public final List<CommerceGoodCoupon> canApplyCoupons;

    @SerializedName("can_use_coupons")
    public final List<CommerceGoodCoupon> canUseCoupons;

    @SerializedName("coupon_meta_labels")
    public final List<String> couponMetaLabels;

    @SerializedName("discount_labels")
    public final List<PromotionDiscountLabel> discountLabels;

    @SerializedName("exchange_coupons")
    public ExchangeCoupons exchangeCoupons;

    @SerializedName("inner_flow_coupon_extra")
    public InnerFlowCouponExtra innerFlowCouponExtra;

    @SerializedName("marketing_banner")
    public MarketingBanner marketingBanner;

    @SerializedName("marketing_tip")
    public MarketingTip marketingTip;

    public final List<CommerceGoodCoupon> getAutoApplyCoupons() {
        return this.autoApplyCoupons;
    }

    public final BenefitComponent getBenefitComponent() {
        return this.benefitComponent;
    }

    public final List<CommerceGoodCoupon> getCanApplyCoupons() {
        return this.canApplyCoupons;
    }

    public final List<CommerceGoodCoupon> getCanUseCoupons() {
        return this.canUseCoupons;
    }

    public final List<String> getCouponMetaLabels() {
        return this.couponMetaLabels;
    }

    public final List<PromotionDiscountLabel> getDiscountLabels() {
        return this.discountLabels;
    }

    public final ExchangeCoupons getExchangeCoupons() {
        return this.exchangeCoupons;
    }

    public final InnerFlowCouponExtra getInnerFlowCouponExtra() {
        return this.innerFlowCouponExtra;
    }

    public final MarketingBanner getMarketingBanner() {
        return this.marketingBanner;
    }

    public final MarketingTip getMarketingTip() {
        return this.marketingTip;
    }

    public final List<PromotionDiscountLabel> discounts() {
        List<PromotionDiscountLabel> list = this.discountLabels;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Object obj : list) {
            if (z) {
                arrayList.add(obj);
            } else if (((PromotionDiscountLabel) obj).getType() == 1) {
                arrayList.add(obj);
                z = true;
            }
        }
        return arrayList;
    }

    public final void setExchangeCoupons(ExchangeCoupons exchangeCoupons) {
        this.exchangeCoupons = exchangeCoupons;
    }

    public final void setInnerFlowCouponExtra(InnerFlowCouponExtra innerFlowCouponExtra) {
        this.innerFlowCouponExtra = innerFlowCouponExtra;
    }

    public final void setMarketingBanner(MarketingBanner marketingBanner) {
        this.marketingBanner = marketingBanner;
    }

    public final void setMarketingTip(MarketingTip marketingTip) {
        this.marketingTip = marketingTip;
    }
}
