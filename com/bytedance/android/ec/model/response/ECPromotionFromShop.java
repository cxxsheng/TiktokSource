package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECPromotionFromShop implements Serializable {

    @SerializedName("carousel_time")
    public final long carouselTime;

    @SerializedName("author_id")
    public final String shopAuthorId;

    @SerializedName("name")
    public final String shopName;

    @SerializedName("schema")
    public final String shopSchema;

    public final ECPromotionFromShop copy(String str, String str2, String str3, long j) {
        return new ECPromotionFromShop(str, str2, str3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPromotionFromShop)) {
            return false;
        }
        ECPromotionFromShop eCPromotionFromShop = (ECPromotionFromShop) obj;
        return Intrinsics.areEqual(this.shopName, eCPromotionFromShop.shopName) && Intrinsics.areEqual(this.shopSchema, eCPromotionFromShop.shopSchema) && Intrinsics.areEqual(this.shopAuthorId, eCPromotionFromShop.shopAuthorId) && this.carouselTime == eCPromotionFromShop.carouselTime;
    }

    public int hashCode() {
        String str = this.shopName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shopSchema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shopAuthorId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.carouselTime;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPromotionFromShop(shopName=");
        sb.append(this.shopName);
        sb.append(", shopSchema=");
        sb.append(this.shopSchema);
        sb.append(", shopAuthorId=");
        sb.append(this.shopAuthorId);
        sb.append(", carouselTime=");
        sb.append(this.carouselTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCarouselTime() {
        return this.carouselTime;
    }

    public final String getShopAuthorId() {
        return this.shopAuthorId;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final String getShopSchema() {
        return this.shopSchema;
    }

    public ECPromotionFromShop() {
        this("", "", "", 0L);
    }

    public ECPromotionFromShop(String str, String str2, String str3, long j) {
        this.shopName = str;
        this.shopSchema = str2;
        this.shopAuthorId = str3;
        this.carouselTime = j;
    }
}
