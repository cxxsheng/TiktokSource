package com.bytedance.android.livesdk.end;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ProductItem {

    @SerializedName("img_url_list")
    public List<String> imageList;

    @SerializedName("name")
    public String name;

    @SerializedName("market_price")
    public long originalPrice;

    @SerializedName("price")
    public long price;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("recommend_tag")
    public String recommendTag;

    @SerializedName("short_title")
    public String shortTitle;

    public final ProductItem copy(String str, String str2, List<String> list, String str3, long j, long j2, String str4) {
        return new ProductItem(str, str2, list, str3, j, j2, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductItem)) {
            return false;
        }
        ProductItem productItem = (ProductItem) obj;
        return Intrinsics.areEqual(this.productId, productItem.productId) && Intrinsics.areEqual(this.name, productItem.name) && Intrinsics.areEqual(this.imageList, productItem.imageList) && Intrinsics.areEqual(this.shortTitle, productItem.shortTitle) && this.price == productItem.price && this.originalPrice == productItem.originalPrice && Intrinsics.areEqual(this.recommendTag, productItem.recommendTag);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.imageList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.shortTitle;
        int iHashCode4 = str3 == null ? 0 : str3.hashCode();
        long j = this.price;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.originalPrice;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str4 = this.recommendTag;
        return i2 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductItem(productId=");
        sb.append(this.productId);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", imageList=");
        sb.append(this.imageList);
        sb.append(", shortTitle=");
        sb.append(this.shortTitle);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", originalPrice=");
        sb.append(this.originalPrice);
        sb.append(", recommendTag=");
        sb.append(this.recommendTag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getImageList() {
        return this.imageList;
    }

    public final String getName() {
        return this.name;
    }

    public final long getOriginalPrice() {
        return this.originalPrice;
    }

    public final long getPrice() {
        return this.price;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRecommendTag() {
        return this.recommendTag;
    }

    public final String getShortTitle() {
        return this.shortTitle;
    }

    public ProductItem() {
        this(null, null, null, null, 0L, 0L, null);
    }

    public final void setImageList(List<String> list) {
        this.imageList = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOriginalPrice(long j) {
        this.originalPrice = j;
    }

    public final void setPrice(long j) {
        this.price = j;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setRecommendTag(String str) {
        this.recommendTag = str;
    }

    public final void setShortTitle(String str) {
        this.shortTitle = str;
    }

    public ProductItem(String str, String str2, List<String> list, String str3, long j, long j2, String str4) {
        this.productId = str;
        this.name = str2;
        this.imageList = list;
        this.shortTitle = str3;
        this.price = j;
        this.originalPrice = j2;
        this.recommendTag = str4;
    }
}
