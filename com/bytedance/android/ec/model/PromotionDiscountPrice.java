package com.bytedance.android.ec.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionDiscountPrice implements Serializable {

    @SerializedName("header")
    public final String header;

    @SerializedName("discount_max_price")
    public final Long maxPrice;

    @SerializedName("discount_min_price")
    public final Long minPrice;

    @SerializedName("suffix")
    public final String suffix;

    public final PromotionDiscountPrice copy(Long l, Long l2, String header, String suffix) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return new PromotionDiscountPrice(l, l2, header, suffix);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionDiscountPrice)) {
            return false;
        }
        PromotionDiscountPrice promotionDiscountPrice = (PromotionDiscountPrice) obj;
        return Intrinsics.areEqual(this.minPrice, promotionDiscountPrice.minPrice) && Intrinsics.areEqual(this.maxPrice, promotionDiscountPrice.maxPrice) && Intrinsics.areEqual(this.header, promotionDiscountPrice.header) && Intrinsics.areEqual(this.suffix, promotionDiscountPrice.suffix);
    }

    public int hashCode() {
        Long l = this.minPrice;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.maxPrice;
        return ((((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31) + this.header.hashCode()) * 31) + this.suffix.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionDiscountPrice(minPrice=");
        sb.append(this.minPrice);
        sb.append(", maxPrice=");
        sb.append(this.maxPrice);
        sb.append(", header=");
        sb.append(this.header);
        sb.append(", suffix=");
        sb.append(this.suffix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHeader() {
        return this.header;
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public PromotionDiscountPrice() {
        this(null, null, "", "");
    }

    public PromotionDiscountPrice(Long l, Long l2, String header, String suffix) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        this.minPrice = l;
        this.maxPrice = l2;
        this.header = header;
        this.suffix = suffix;
    }
}
