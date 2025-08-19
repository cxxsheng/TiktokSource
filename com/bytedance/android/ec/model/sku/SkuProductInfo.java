package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuProductInfo implements Serializable {

    @SerializedName("combination_id")
    public final String combinationId;

    @SerializedName("hot_sale_sku_id")
    public final String hotSaleSkuId;

    @SerializedName("is_multi")
    public final Boolean isMulti;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("promotion_id")
    public final String promotionId;

    @SerializedName("promotion_source")
    public final Long promotionSource;

    @SerializedName("shop_id")
    public final String shopId;

    public final SkuProductInfo copy(String str, String str2, Boolean bool, String str3, String str4, Long l, String str5) {
        return new SkuProductInfo(str, str2, bool, str3, str4, l, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuProductInfo)) {
            return false;
        }
        SkuProductInfo skuProductInfo = (SkuProductInfo) obj;
        return Intrinsics.areEqual(this.promotionId, skuProductInfo.promotionId) && Intrinsics.areEqual(this.productId, skuProductInfo.productId) && Intrinsics.areEqual(this.isMulti, skuProductInfo.isMulti) && Intrinsics.areEqual(this.shopId, skuProductInfo.shopId) && Intrinsics.areEqual(this.combinationId, skuProductInfo.combinationId) && Intrinsics.areEqual(this.promotionSource, skuProductInfo.promotionSource) && Intrinsics.areEqual(this.hotSaleSkuId, skuProductInfo.hotSaleSkuId);
    }

    public int hashCode() {
        String str = this.promotionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isMulti;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.shopId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.combinationId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.promotionSource;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.hotSaleSkuId;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuProductInfo(promotionId=");
        sb.append(this.promotionId);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", isMulti=");
        sb.append(this.isMulti);
        sb.append(", shopId=");
        sb.append(this.shopId);
        sb.append(", combinationId=");
        sb.append(this.combinationId);
        sb.append(", promotionSource=");
        sb.append(this.promotionSource);
        sb.append(", hotSaleSkuId=");
        sb.append(this.hotSaleSkuId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCombinationId() {
        return this.combinationId;
    }

    public final String getHotSaleSkuId() {
        return this.hotSaleSkuId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final Long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final Boolean isMulti() {
        return this.isMulti;
    }

    public SkuProductInfo() {
        this(null, null, null, null, null, null, null);
    }

    public SkuProductInfo(String str, String str2, Boolean bool, String str3, String str4, Long l, String str5) {
        this.promotionId = str;
        this.productId = str2;
        this.isMulti = bool;
        this.shopId = str3;
        this.combinationId = str4;
        this.promotionSource = l;
        this.hotSaleSkuId = str5;
    }
}
