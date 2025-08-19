package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECCombinationProduct implements Serializable {

    @SerializedName("cover_url")
    public final String coverUrl;

    @SerializedName("id")
    public final String id;

    @SerializedName("max_price")
    public final Long maxPrice;

    @SerializedName("min_price")
    public final long minPrice;

    @SerializedName("name")
    public final String name;

    @SerializedName("promotion_id")
    public final String promotionId;

    public final ECCombinationProduct copy(String str, String str2, String str3, String str4, long j, Long l) {
        return new ECCombinationProduct(str, str2, str3, str4, j, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECCombinationProduct)) {
            return false;
        }
        ECCombinationProduct eCCombinationProduct = (ECCombinationProduct) obj;
        return Intrinsics.areEqual(this.id, eCCombinationProduct.id) && Intrinsics.areEqual(this.promotionId, eCCombinationProduct.promotionId) && Intrinsics.areEqual(this.coverUrl, eCCombinationProduct.coverUrl) && Intrinsics.areEqual(this.name, eCCombinationProduct.name) && this.minPrice == eCCombinationProduct.minPrice && Intrinsics.areEqual(this.maxPrice, eCCombinationProduct.maxPrice);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promotionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        long j = this.minPrice;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.maxPrice;
        return i + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECCombinationProduct(id=");
        sb.append(this.id);
        sb.append(", promotionId=");
        sb.append(this.promotionId);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", minPrice=");
        sb.append(this.minPrice);
        sb.append(", maxPrice=");
        sb.append(this.maxPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final Long getMaxPrice() {
        return this.maxPrice;
    }

    public final long getMinPrice() {
        return this.minPrice;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public ECCombinationProduct() {
        this(null, null, null, null, 0L, null);
    }

    public ECCombinationProduct(String str, String str2, String str3, String str4, long j, Long l) {
        this.id = str;
        this.promotionId = str2;
        this.coverUrl = str3;
        this.name = str4;
        this.minPrice = j;
        this.maxPrice = l;
    }
}
