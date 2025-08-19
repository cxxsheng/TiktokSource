package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AuctionUserOrderInfoStruct implements Serializable {

    @SerializedName("price")
    public final long price;

    @SerializedName("record_time")
    public final String recordTime;

    @SerializedName("text_status")
    public final String textStatus;

    @SerializedName("user_avatar")
    public final String userAvatar;

    @SerializedName("user_name")
    public final String userName;

    public final AuctionUserOrderInfoStruct copy(String str, String str2, long j, String recordTime, String textStatus) {
        Intrinsics.checkNotNullParameter(recordTime, "recordTime");
        Intrinsics.checkNotNullParameter(textStatus, "textStatus");
        return new AuctionUserOrderInfoStruct(str, str2, j, recordTime, textStatus);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuctionUserOrderInfoStruct)) {
            return false;
        }
        AuctionUserOrderInfoStruct auctionUserOrderInfoStruct = (AuctionUserOrderInfoStruct) obj;
        return Intrinsics.areEqual(this.userName, auctionUserOrderInfoStruct.userName) && Intrinsics.areEqual(this.userAvatar, auctionUserOrderInfoStruct.userAvatar) && this.price == auctionUserOrderInfoStruct.price && Intrinsics.areEqual(this.recordTime, auctionUserOrderInfoStruct.recordTime) && Intrinsics.areEqual(this.textStatus, auctionUserOrderInfoStruct.textStatus);
    }

    public int hashCode() {
        String str = this.userName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userAvatar;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.price;
        return ((((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.recordTime.hashCode()) * 31) + this.textStatus.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuctionUserOrderInfoStruct(userName=");
        sb.append(this.userName);
        sb.append(", userAvatar=");
        sb.append(this.userAvatar);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", recordTime=");
        sb.append(this.recordTime);
        sb.append(", textStatus=");
        sb.append(this.textStatus);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getPrice() {
        return this.price;
    }

    public final String getRecordTime() {
        return this.recordTime;
    }

    public final String getTextStatus() {
        return this.textStatus;
    }

    public final String getUserAvatar() {
        return this.userAvatar;
    }

    public final String getUserName() {
        return this.userName;
    }

    public AuctionUserOrderInfoStruct(String str, String str2, long j, String recordTime, String textStatus) {
        Intrinsics.checkNotNullParameter(recordTime, "recordTime");
        Intrinsics.checkNotNullParameter(textStatus, "textStatus");
        this.userName = str;
        this.userAvatar = str2;
        this.price = j;
        this.recordTime = recordTime;
        this.textStatus = textStatus;
    }
}
