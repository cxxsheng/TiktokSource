package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HotSalePrice implements Serializable {

    @SerializedName("max_price")
    public final Long maxPrice;

    @SerializedName("min_price")
    public final Long minPrice;

    @SerializedName("prefix")
    public final String prefix;

    public final HotSalePrice copy(Long l, Long l2, String str) {
        return new HotSalePrice(l, l2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSalePrice)) {
            return false;
        }
        HotSalePrice hotSalePrice = (HotSalePrice) obj;
        return Intrinsics.areEqual(this.minPrice, hotSalePrice.minPrice) && Intrinsics.areEqual(this.maxPrice, hotSalePrice.maxPrice) && Intrinsics.areEqual(this.prefix, hotSalePrice.prefix);
    }

    public int hashCode() {
        Long l = this.minPrice;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.maxPrice;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.prefix;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSalePrice(minPrice=");
        sb.append(this.minPrice);
        sb.append(", maxPrice=");
        sb.append(this.maxPrice);
        sb.append(", prefix=");
        sb.append(this.prefix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final Long getMinPrice() {
        return this.minPrice;
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public HotSalePrice() {
        this(null, null, null);
    }

    public HotSalePrice(Long l, Long l2, String str) {
        this.minPrice = l;
        this.maxPrice = l2;
        this.prefix = str;
    }
}
