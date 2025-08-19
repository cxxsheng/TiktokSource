package com.bytedance.android.livesdk.end;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EndingPageShopCardInfo extends CommonLiveEndData {

    @SerializedName("product_list")
    public List<ProductItem> productItemList;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shop_schema")
    public String shopSchema;

    public final EndingPageShopCardInfo copy(String str, List<ProductItem> list, String str2) {
        return new EndingPageShopCardInfo(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndingPageShopCardInfo)) {
            return false;
        }
        EndingPageShopCardInfo endingPageShopCardInfo = (EndingPageShopCardInfo) obj;
        return Intrinsics.areEqual(this.shopSchema, endingPageShopCardInfo.shopSchema) && Intrinsics.areEqual(this.productItemList, endingPageShopCardInfo.productItemList) && Intrinsics.areEqual(this.shopId, endingPageShopCardInfo.shopId);
    }

    public int hashCode() {
        String str = this.shopSchema;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ProductItem> list = this.productItemList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.shopId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EndingPageShopCardInfo(shopSchema=");
        sb.append(this.shopSchema);
        sb.append(", productItemList=");
        sb.append(this.productItemList);
        sb.append(", shopId=");
        sb.append(this.shopId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ProductItem> getProductItemList() {
        return this.productItemList;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShopSchema() {
        return this.shopSchema;
    }

    public EndingPageShopCardInfo() {
        this(null, null, null);
    }

    public final void setProductItemList(List<ProductItem> list) {
        this.productItemList = list;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShopSchema(String str) {
        this.shopSchema = str;
    }

    public EndingPageShopCardInfo(String str, List<ProductItem> list, String str2) {
        this.shopSchema = str;
        this.productItemList = list;
        this.shopId = str2;
    }
}
