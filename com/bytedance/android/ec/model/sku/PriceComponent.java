package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PriceComponent implements Serializable {

    @SerializedName("atmosphere_style")
    public final Integer atmosphereStyle;

    @SerializedName("first_price")
    public final SkuPriceInfo firstPrice;

    @SerializedName("hot_sale_price")
    public final HotSalePrice hotSalePrice;

    @SerializedName("regular_price")
    public final SkuPriceInfo regularPrice;

    @SerializedName("second_price")
    public final SkuPriceInfo secondPrice;

    @SerializedName("sku_price_type")
    public final Long skuPriceType;

    public final PriceComponent copy(SkuPriceInfo skuPriceInfo, SkuPriceInfo skuPriceInfo2, SkuPriceInfo skuPriceInfo3, HotSalePrice hotSalePrice, Integer num, Long l) {
        return new PriceComponent(skuPriceInfo, skuPriceInfo2, skuPriceInfo3, hotSalePrice, num, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceComponent)) {
            return false;
        }
        PriceComponent priceComponent = (PriceComponent) obj;
        return Intrinsics.areEqual(this.firstPrice, priceComponent.firstPrice) && Intrinsics.areEqual(this.secondPrice, priceComponent.secondPrice) && Intrinsics.areEqual(this.regularPrice, priceComponent.regularPrice) && Intrinsics.areEqual(this.hotSalePrice, priceComponent.hotSalePrice) && Intrinsics.areEqual(this.atmosphereStyle, priceComponent.atmosphereStyle) && Intrinsics.areEqual(this.skuPriceType, priceComponent.skuPriceType);
    }

    public int hashCode() {
        SkuPriceInfo skuPriceInfo = this.firstPrice;
        int iHashCode = (skuPriceInfo == null ? 0 : skuPriceInfo.hashCode()) * 31;
        SkuPriceInfo skuPriceInfo2 = this.secondPrice;
        int iHashCode2 = (iHashCode + (skuPriceInfo2 == null ? 0 : skuPriceInfo2.hashCode())) * 31;
        SkuPriceInfo skuPriceInfo3 = this.regularPrice;
        int iHashCode3 = (iHashCode2 + (skuPriceInfo3 == null ? 0 : skuPriceInfo3.hashCode())) * 31;
        HotSalePrice hotSalePrice = this.hotSalePrice;
        int iHashCode4 = (iHashCode3 + (hotSalePrice == null ? 0 : hotSalePrice.hashCode())) * 31;
        Integer num = this.atmosphereStyle;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.skuPriceType;
        return iHashCode5 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PriceComponent(firstPrice=");
        sb.append(this.firstPrice);
        sb.append(", secondPrice=");
        sb.append(this.secondPrice);
        sb.append(", regularPrice=");
        sb.append(this.regularPrice);
        sb.append(", hotSalePrice=");
        sb.append(this.hotSalePrice);
        sb.append(", atmosphereStyle=");
        sb.append(this.atmosphereStyle);
        sb.append(", skuPriceType=");
        sb.append(this.skuPriceType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAtmosphereStyle() {
        return this.atmosphereStyle;
    }

    public final SkuPriceInfo getFirstPrice() {
        return this.firstPrice;
    }

    public final HotSalePrice getHotSalePrice() {
        return this.hotSalePrice;
    }

    public final SkuPriceInfo getRegularPrice() {
        return this.regularPrice;
    }

    public final SkuPriceInfo getSecondPrice() {
        return this.secondPrice;
    }

    public final Long getSkuPriceType() {
        return this.skuPriceType;
    }

    public PriceComponent() {
        this(null, null, null, null, null, null);
    }

    public PriceComponent(SkuPriceInfo skuPriceInfo, SkuPriceInfo skuPriceInfo2, SkuPriceInfo skuPriceInfo3, HotSalePrice hotSalePrice, Integer num, Long l) {
        this.firstPrice = skuPriceInfo;
        this.secondPrice = skuPriceInfo2;
        this.regularPrice = skuPriceInfo3;
        this.hotSalePrice = hotSalePrice;
        this.atmosphereStyle = num;
        this.skuPriceType = l;
    }
}
