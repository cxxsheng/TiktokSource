package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class Product implements Serializable {

    @SerializedName("auction_type")
    public long auctionType;

    @SerializedName("biz_identity")
    public String bizIdentity;

    @SerializedName("channel_id")
    public String channelId;

    @SerializedName("channel_type")
    public Integer channelType;

    @SerializedName("detail_url")
    public String detailUrl;

    @SerializedName("is_auction")
    public boolean isAuction;

    @SerializedName("is_lottery")
    public boolean isLottery;

    @SerializedName("item_type")
    public Long itemType;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("shop_id")
    public String shopId;

    public final long getAuctionType() {
        return this.auctionType;
    }

    public final String getBizIdentity() {
        return this.bizIdentity;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final Long getItemType() {
        return this.itemType;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final boolean isAuction() {
        return this.isAuction;
    }

    public final boolean isLottery() {
        return this.isLottery;
    }

    public final void setAuction(boolean z) {
        this.isAuction = z;
    }

    public final void setAuctionType(long j) {
        this.auctionType = j;
    }

    public final void setBizIdentity(String str) {
        this.bizIdentity = str;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelType(Integer num) {
        this.channelType = num;
    }

    public final void setDetailUrl(String str) {
        this.detailUrl = str;
    }

    public final void setItemType(Long l) {
        this.itemType = l;
    }

    public final void setLottery(boolean z) {
        this.isLottery = z;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }
}
