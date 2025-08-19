package com.bytedance.android.ec.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductPriceInfo implements Serializable {
    public final PromotionDiscountPrice discountPrice;
    public final String header;
    public final Long marketPrice;
    public final Long maxPrice;
    public final Long minPrice;

    public final ProductPriceInfo copy(Long l, Long l2, PromotionDiscountPrice discountPrice, Long l3, String str) {
        Intrinsics.checkNotNullParameter(discountPrice, "discountPrice");
        return new ProductPriceInfo(l, l2, discountPrice, l3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductPriceInfo)) {
            return false;
        }
        ProductPriceInfo productPriceInfo = (ProductPriceInfo) obj;
        return Intrinsics.areEqual(this.minPrice, productPriceInfo.minPrice) && Intrinsics.areEqual(this.marketPrice, productPriceInfo.marketPrice) && Intrinsics.areEqual(this.discountPrice, productPriceInfo.discountPrice) && Intrinsics.areEqual(this.maxPrice, productPriceInfo.maxPrice) && Intrinsics.areEqual(this.header, productPriceInfo.header);
    }

    public int hashCode() {
        Long l = this.minPrice;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.marketPrice;
        int iHashCode2 = (((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31) + this.discountPrice.hashCode()) * 31;
        Long l3 = this.maxPrice;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.header;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductPriceInfo(minPrice=");
        sb.append(this.minPrice);
        sb.append(", marketPrice=");
        sb.append(this.marketPrice);
        sb.append(", discountPrice=");
        sb.append(this.discountPrice);
        sb.append(", maxPrice=");
        sb.append(this.maxPrice);
        sb.append(", header=");
        sb.append(this.header);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PromotionDiscountPrice getDiscountPrice() {
        return this.discountPrice;
    }

    public final String getHeader() {
        return this.header;
    }

    public final Long getMarketPrice() {
        return this.marketPrice;
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public ProductPriceInfo(Long l, Long l2, PromotionDiscountPrice discountPrice, Long l3, String str) {
        Intrinsics.checkNotNullParameter(discountPrice, "discountPrice");
        this.minPrice = l;
        this.marketPrice = l2;
        this.discountPrice = discountPrice;
        this.maxPrice = l3;
        this.header = str;
    }

    public /* synthetic */ ProductPriceInfo(Long l, Long l2, PromotionDiscountPrice promotionDiscountPrice, Long l3, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, l2, promotionDiscountPrice, (i & 8) != 0 ? null : l3, (i & 16) == 0 ? str : null);
    }
}
