package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuPriceInfo implements Serializable {

    @SerializedName("is_reduce_price")
    public final Boolean isReducePrice;

    @SerializedName("is_underline")
    public final Boolean isUnderline;

    @SerializedName("prefix")
    public final String prefix;

    @SerializedName("price")
    public final Long price;

    @SerializedName("suffix")
    public final String suffix;

    @SerializedName("supplement")
    public final String supplement;

    public final SkuPriceInfo copy(String str, Long l, String str2, Boolean bool, Boolean bool2, String str3) {
        return new SkuPriceInfo(str, l, str2, bool, bool2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuPriceInfo)) {
            return false;
        }
        SkuPriceInfo skuPriceInfo = (SkuPriceInfo) obj;
        return Intrinsics.areEqual(this.prefix, skuPriceInfo.prefix) && Intrinsics.areEqual(this.price, skuPriceInfo.price) && Intrinsics.areEqual(this.suffix, skuPriceInfo.suffix) && Intrinsics.areEqual(this.isUnderline, skuPriceInfo.isUnderline) && Intrinsics.areEqual(this.isReducePrice, skuPriceInfo.isReducePrice) && Intrinsics.areEqual(this.supplement, skuPriceInfo.supplement);
    }

    public int hashCode() {
        String str = this.prefix;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.price;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.suffix;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isUnderline;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isReducePrice;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.supplement;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuPriceInfo(prefix=");
        sb.append(this.prefix);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", suffix=");
        sb.append(this.suffix);
        sb.append(", isUnderline=");
        sb.append(this.isUnderline);
        sb.append(", isReducePrice=");
        sb.append(this.isReducePrice);
        sb.append(", supplement=");
        sb.append(this.supplement);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPrefix() {
        return this.prefix;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public final String getSupplement() {
        return this.supplement;
    }

    public final Boolean isReducePrice() {
        return this.isReducePrice;
    }

    public final Boolean isUnderline() {
        return this.isUnderline;
    }

    public SkuPriceInfo() {
        this(null, null, null, null, Boolean.FALSE, null);
    }

    public SkuPriceInfo(String str, Long l, String str2, Boolean bool, Boolean bool2, String str3) {
        this.prefix = str;
        this.price = l;
        this.suffix = str2;
        this.isUnderline = bool;
        this.isReducePrice = bool2;
        this.supplement = str3;
    }
}
