package com.bytedance.android.ec.model.response.anchorv3;

import X.C339560DCt;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AuctionInfoStruct implements Serializable {
    public static final C339560DCt Companion = new Object() { // from class: X.0DCt
    };

    @SerializedName("auction_id")
    public final String auctionId;

    @SerializedName("auction_type")
    public final int auctionType;

    @SerializedName("auction_user_order_num")
    public final long auctionUserOrderNum;

    @SerializedName("auction_users")
    public final List<AuctionUserOrderInfoStruct> auctionUsers;

    @SerializedName("campaign_id")
    public final String campaignId;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("header_price")
    public final String headerPrice;

    @SerializedName("max_price")
    public final long maxPrice;

    @SerializedName("price")
    public final Price price;

    @SerializedName("server_time")
    public final long serverTime;

    @SerializedName("starting_price")
    public final long startingPrice;

    @SerializedName("status")
    public final int status;

    public final AuctionInfoStruct copy(String auctionId, String campaignId, long j, String headerPrice, int i, List<AuctionUserOrderInfoStruct> list, long j2, long j3, int i2, long j4, long j5, Price price) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(headerPrice, "headerPrice");
        return new AuctionInfoStruct(auctionId, campaignId, j, headerPrice, i, list, j2, j3, i2, j4, j5, price);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuctionInfoStruct)) {
            return false;
        }
        AuctionInfoStruct auctionInfoStruct = (AuctionInfoStruct) obj;
        return Intrinsics.areEqual(this.auctionId, auctionInfoStruct.auctionId) && Intrinsics.areEqual(this.campaignId, auctionInfoStruct.campaignId) && this.maxPrice == auctionInfoStruct.maxPrice && Intrinsics.areEqual(this.headerPrice, auctionInfoStruct.headerPrice) && this.status == auctionInfoStruct.status && Intrinsics.areEqual(this.auctionUsers, auctionInfoStruct.auctionUsers) && this.auctionUserOrderNum == auctionInfoStruct.auctionUserOrderNum && this.startingPrice == auctionInfoStruct.startingPrice && this.auctionType == auctionInfoStruct.auctionType && this.endTime == auctionInfoStruct.endTime && this.serverTime == auctionInfoStruct.serverTime && Intrinsics.areEqual(this.price, auctionInfoStruct.price);
    }

    public int hashCode() {
        int iHashCode = ((this.auctionId.hashCode() * 31) + this.campaignId.hashCode()) * 31;
        long j = this.maxPrice;
        int iHashCode2 = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.headerPrice.hashCode()) * 31) + this.status) * 31;
        List<AuctionUserOrderInfoStruct> list = this.auctionUsers;
        int iHashCode3 = list == null ? 0 : list.hashCode();
        long j2 = this.auctionUserOrderNum;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.startingPrice;
        int i2 = (((i + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.auctionType) * 31;
        long j4 = this.endTime;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.serverTime;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        Price price = this.price;
        return i4 + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "AuctionInfoStruct(auctionId=" + this.auctionId + ", campaignId=" + this.campaignId + ", maxPrice=" + this.maxPrice + ", headerPrice=" + this.headerPrice + ", status=" + this.status + ", auctionUsers=" + this.auctionUsers + ", auctionUserOrderNum=" + this.auctionUserOrderNum + ", startingPrice=" + this.startingPrice + ", auctionType=" + this.auctionType + ", endTime=" + this.endTime + ", serverTime=" + this.serverTime + ", price=" + this.price + ')';
    }

    public final String getAuctionId() {
        return this.auctionId;
    }

    public final int getAuctionType() {
        return this.auctionType;
    }

    public final long getAuctionUserOrderNum() {
        return this.auctionUserOrderNum;
    }

    public final List<AuctionUserOrderInfoStruct> getAuctionUsers() {
        return this.auctionUsers;
    }

    public final String getCampaignId() {
        return this.campaignId;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getHeaderPrice() {
        return this.headerPrice;
    }

    public final long getMaxPrice() {
        return this.maxPrice;
    }

    public final Price getPrice() {
        return this.price;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final long getStartingPrice() {
        return this.startingPrice;
    }

    public final int getStatus() {
        return this.status;
    }

    public AuctionInfoStruct(String auctionId, String campaignId, long j, String headerPrice, int i, List<AuctionUserOrderInfoStruct> list, long j2, long j3, int i2, long j4, long j5, Price price) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(headerPrice, "headerPrice");
        this.auctionId = auctionId;
        this.campaignId = campaignId;
        this.maxPrice = j;
        this.headerPrice = headerPrice;
        this.status = i;
        this.auctionUsers = list;
        this.auctionUserOrderNum = j2;
        this.startingPrice = j3;
        this.auctionType = i2;
        this.endTime = j4;
        this.serverTime = j5;
        this.price = price;
    }
}
