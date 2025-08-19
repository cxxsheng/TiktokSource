package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UpdatedSkuItemInfo {
    public Long discountPrice;
    public Long price;
    public String skuId;
    public Long stockNum;

    public final UpdatedSkuItemInfo copy(String str, Long l, Long l2, Long l3) {
        return new UpdatedSkuItemInfo(str, l, l2, l3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdatedSkuItemInfo)) {
            return false;
        }
        UpdatedSkuItemInfo updatedSkuItemInfo = (UpdatedSkuItemInfo) obj;
        return Intrinsics.areEqual(this.skuId, updatedSkuItemInfo.skuId) && Intrinsics.areEqual(this.stockNum, updatedSkuItemInfo.stockNum) && Intrinsics.areEqual(this.price, updatedSkuItemInfo.price) && Intrinsics.areEqual(this.discountPrice, updatedSkuItemInfo.discountPrice);
    }

    public int hashCode() {
        String str = this.skuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.stockNum;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.price;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.discountPrice;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdatedSkuItemInfo(skuId=");
        sb.append(this.skuId);
        sb.append(", stockNum=");
        sb.append(this.stockNum);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", discountPrice=");
        sb.append(this.discountPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getDiscountPrice() {
        return this.discountPrice;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final Long getStockNum() {
        return this.stockNum;
    }

    public UpdatedSkuItemInfo() {
        this(null, null, null, null);
    }

    public final void setDiscountPrice(Long l) {
        this.discountPrice = l;
    }

    public final void setPrice(Long l) {
        this.price = l;
    }

    public final void setSkuId(String str) {
        this.skuId = str;
    }

    public final void setStockNum(Long l) {
        this.stockNum = l;
    }

    public UpdatedSkuItemInfo(String str, Long l, Long l2, Long l3) {
        this.skuId = str;
        this.stockNum = l;
        this.price = l2;
        this.discountPrice = l3;
    }
}
