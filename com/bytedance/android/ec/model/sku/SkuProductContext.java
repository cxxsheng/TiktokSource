package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuProductContext implements Serializable {

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("is_group_buy")
    public final Boolean isGroupBuy;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("marketing_channel")
    public final String marketingChannel;

    @SerializedName("order_url")
    public final String orderUrl;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("sec_author_id")
    public final String secAuthorId;

    public final SkuProductContext copy(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6) {
        return new SkuProductContext(str, str2, str3, str4, bool, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuProductContext)) {
            return false;
        }
        SkuProductContext skuProductContext = (SkuProductContext) obj;
        return Intrinsics.areEqual(this.authorId, skuProductContext.authorId) && Intrinsics.areEqual(this.secAuthorId, skuProductContext.secAuthorId) && Intrinsics.areEqual(this.marketingChannel, skuProductContext.marketingChannel) && Intrinsics.areEqual(this.roomId, skuProductContext.roomId) && Intrinsics.areEqual(this.isGroupBuy, skuProductContext.isGroupBuy) && Intrinsics.areEqual(this.orderUrl, skuProductContext.orderUrl) && Intrinsics.areEqual(this.itemId, skuProductContext.itemId);
    }

    public int hashCode() {
        String str = this.authorId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secAuthorId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.marketingChannel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.roomId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isGroupBuy;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.orderUrl;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.itemId;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuProductContext(authorId=");
        sb.append(this.authorId);
        sb.append(", secAuthorId=");
        sb.append(this.secAuthorId);
        sb.append(", marketingChannel=");
        sb.append(this.marketingChannel);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", isGroupBuy=");
        sb.append(this.isGroupBuy);
        sb.append(", orderUrl=");
        sb.append(this.orderUrl);
        sb.append(", itemId=");
        sb.append(this.itemId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getMarketingChannel() {
        return this.marketingChannel;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final Boolean isGroupBuy() {
        return this.isGroupBuy;
    }

    public SkuProductContext() {
        this(null, null, null, null, null, null, null);
    }

    public SkuProductContext(String str, String str2, String str3, String str4, Boolean bool, String str5, String str6) {
        this.authorId = str;
        this.secAuthorId = str2;
        this.marketingChannel = str3;
        this.roomId = str4;
        this.isGroupBuy = bool;
        this.orderUrl = str5;
        this.itemId = str6;
    }
}
