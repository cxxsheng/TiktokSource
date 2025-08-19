package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PromotionProductBuyerShowProduct implements Serializable {

    @SerializedName("amount")
    public final long amount;

    @SerializedName("buyer_show_data")
    public final List<BuyerShowDataItemStruct> data;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final PromotionProductBuyerShowProduct copy(String str, long j, List<BuyerShowDataItemStruct> list) {
        return new PromotionProductBuyerShowProduct(str, j, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductBuyerShowProduct)) {
            return false;
        }
        PromotionProductBuyerShowProduct promotionProductBuyerShowProduct = (PromotionProductBuyerShowProduct) obj;
        return Intrinsics.areEqual(this.title, promotionProductBuyerShowProduct.title) && this.amount == promotionProductBuyerShowProduct.amount && Intrinsics.areEqual(this.data, promotionProductBuyerShowProduct.data);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.amount;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<BuyerShowDataItemStruct> list = this.data;
        return i + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductBuyerShowProduct(title=");
        sb.append(this.title);
        sb.append(", amount=");
        sb.append(this.amount);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getAmount() {
        return this.amount;
    }

    public final List<BuyerShowDataItemStruct> getData() {
        return this.data;
    }

    public final String getTitle() {
        return this.title;
    }

    public PromotionProductBuyerShowProduct() {
        this(null, 0L, null);
    }

    public PromotionProductBuyerShowProduct(String str, long j, List<BuyerShowDataItemStruct> list) {
        this.title = str;
        this.amount = j;
        this.data = list;
    }
}
