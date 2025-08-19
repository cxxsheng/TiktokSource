package com.bytedance.android.ec.model.response;

import X.C0OR6;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECAuctionInfo implements Serializable {
    public static final C0OR6 Companion = new Object() { // from class: X.0OR6
    };

    @SerializedName("auction_id")
    public final long auctionId;

    @SerializedName("biz_id")
    public final Long bizId;

    @SerializedName("button_label")
    public String buttonLabel;

    @SerializedName("current_user_info")
    public ECAuctionCurrentUserInfo currentUserInfo;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("price")
    public long price;

    @SerializedName("price_label")
    public String priceLabel;

    @SerializedName("status")
    public long status;

    @SerializedName("status_icon")
    public final ECUrlModel statusIcon;

    public final ECAuctionInfo copy(long j, String str, long j2, String str2, String str3, ECAuctionCurrentUserInfo eCAuctionCurrentUserInfo, long j3, long j4, Long l, ECUrlModel eCUrlModel) {
        return new ECAuctionInfo(j, str, j2, str2, str3, eCAuctionCurrentUserInfo, j3, j4, l, eCUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAuctionInfo)) {
            return false;
        }
        ECAuctionInfo eCAuctionInfo = (ECAuctionInfo) obj;
        return this.price == eCAuctionInfo.price && Intrinsics.areEqual(this.priceLabel, eCAuctionInfo.priceLabel) && this.status == eCAuctionInfo.status && Intrinsics.areEqual(this.buttonLabel, eCAuctionInfo.buttonLabel) && Intrinsics.areEqual(this.jumpUrl, eCAuctionInfo.jumpUrl) && Intrinsics.areEqual(this.currentUserInfo, eCAuctionInfo.currentUserInfo) && this.auctionId == eCAuctionInfo.auctionId && this.endTime == eCAuctionInfo.endTime && Intrinsics.areEqual(this.bizId, eCAuctionInfo.bizId) && Intrinsics.areEqual(this.statusIcon, eCAuctionInfo.statusIcon);
    }

    public int hashCode() {
        long j = this.price;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.priceLabel;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.status;
        int i2 = (((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.buttonLabel;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.jumpUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ECAuctionCurrentUserInfo eCAuctionCurrentUserInfo = this.currentUserInfo;
        int iHashCode4 = eCAuctionCurrentUserInfo == null ? 0 : eCAuctionCurrentUserInfo.hashCode();
        long j3 = this.auctionId;
        long j4 = this.endTime;
        int i3 = (((((iHashCode3 + iHashCode4) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) ((j4 >>> 32) ^ j4))) * 31;
        Long l = this.bizId;
        int iHashCode5 = (i3 + (l == null ? 0 : l.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.statusIcon;
        return iHashCode5 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAuctionInfo(price=");
        sb.append(this.price);
        sb.append(", priceLabel=");
        sb.append(this.priceLabel);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", buttonLabel=");
        sb.append(this.buttonLabel);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", currentUserInfo=");
        sb.append(this.currentUserInfo);
        sb.append(", auctionId=");
        sb.append(this.auctionId);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", bizId=");
        sb.append(this.bizId);
        sb.append(", statusIcon=");
        sb.append(this.statusIcon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getAuctionId() {
        return this.auctionId;
    }

    public final Long getBizId() {
        return this.bizId;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final ECAuctionCurrentUserInfo getCurrentUserInfo() {
        return this.currentUserInfo;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final long getPrice() {
        return this.price;
    }

    public final String getPriceLabel() {
        return this.priceLabel;
    }

    public final long getStatus() {
        return this.status;
    }

    public final ECUrlModel getStatusIcon() {
        return this.statusIcon;
    }

    public ECAuctionInfo() {
        this(0L, null, 0L, null, null, null, 0L, 0L, null, null);
    }

    public final void setButtonLabel(String str) {
        this.buttonLabel = str;
    }

    public final void setCurrentUserInfo(ECAuctionCurrentUserInfo eCAuctionCurrentUserInfo) {
        this.currentUserInfo = eCAuctionCurrentUserInfo;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setPrice(long j) {
        this.price = j;
    }

    public final void setPriceLabel(String str) {
        this.priceLabel = str;
    }

    public final void setStatus(long j) {
        this.status = j;
    }

    public ECAuctionInfo(long j, String str, long j2, String str2, String str3, ECAuctionCurrentUserInfo eCAuctionCurrentUserInfo, long j3, long j4, Long l, ECUrlModel eCUrlModel) {
        this.price = j;
        this.priceLabel = str;
        this.status = j2;
        this.buttonLabel = str2;
        this.jumpUrl = str3;
        this.currentUserInfo = eCAuctionCurrentUserInfo;
        this.auctionId = j3;
        this.endTime = j4;
        this.bizId = l;
        this.statusIcon = eCUrlModel;
    }
}
