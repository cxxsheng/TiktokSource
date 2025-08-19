package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionProductPriceStruct implements Serializable {

    @SerializedName("deposit_price")
    public final PromotionDepositPrice depositPrice;

    @SerializedName("discount_price")
    public final PromotionDiscountPrice discountPrice;

    @SerializedName("group_buy_price")
    public final PromotionGroupBuyPrice groupBuyPrice;

    @SerializedName("header")
    public final String header;

    @SerializedName("header_icon")
    public final ECUrlModel headerIcon;

    @SerializedName("max_price")
    public final Long maxPrice;

    @SerializedName("min_price")
    public Long minPrice;
    public long preferentialPrice = Long.MAX_VALUE;

    @SerializedName("price_low_label")
    public final String priceLowLabel;

    @SerializedName("price_tracking_info")
    public final String priceTrackingInfo;

    @SerializedName("regular_price")
    public final Long regularPrice;

    @SerializedName("seckill_price")
    public final PromotionSeckillPrice seckillPrice;

    @SerializedName("suffix")
    public final String suffix;

    public final PromotionDepositPrice getDepositPrice() {
        return this.depositPrice;
    }

    public final PromotionDiscountPrice getDiscountPrice() {
        return this.discountPrice;
    }

    public final PromotionGroupBuyPrice getGroupBuyPrice() {
        return this.groupBuyPrice;
    }

    public final String getHeader() {
        return this.header;
    }

    public final ECUrlModel getHeaderIcon() {
        return this.headerIcon;
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final String getPriceLowLabel() {
        return this.priceLowLabel;
    }

    public final String getPriceTrackingInfo() {
        return this.priceTrackingInfo;
    }

    public final Long getRegularPrice() {
        return this.regularPrice;
    }

    public final PromotionSeckillPrice getSeckillPrice() {
        return this.seckillPrice;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public final long getPreferentialPrice() {
        long jLongValue;
        Long l = this.minPrice;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = Long.MAX_VALUE;
        }
        PromotionDiscountPrice promotionDiscountPrice = this.discountPrice;
        if (promotionDiscountPrice != null) {
            Long minPrice = promotionDiscountPrice.getMinPrice();
            if (minPrice == null) {
                return Long.MAX_VALUE;
            }
            return minPrice.longValue();
        }
        return jLongValue;
    }

    public final void setMinPrice(Long l) {
        this.minPrice = l;
    }

    public final void setPreferentialPrice(long j) {
        this.preferentialPrice = j;
    }
}
