package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PopRoomInfo implements Serializable {

    @SerializedName("address_strategy_type")
    public final String addressStrategy;

    @SerializedName("address_type")
    public final String addressType;

    @SerializedName("instant_room_type")
    public final int instantRoomType;

    @SerializedName("receive_address_id")
    public final String receiveAddressId;

    @SerializedName("room_type")
    public final int roomType;

    @SerializedName("virtual_room_id")
    public long virtualRoomId;

    public final PopRoomInfo copy(String str, String str2, int i, long j, String str3, int i2) {
        return new PopRoomInfo(str, str2, i, j, str3, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopRoomInfo)) {
            return false;
        }
        PopRoomInfo popRoomInfo = (PopRoomInfo) obj;
        return Intrinsics.areEqual(this.receiveAddressId, popRoomInfo.receiveAddressId) && Intrinsics.areEqual(this.addressType, popRoomInfo.addressType) && this.roomType == popRoomInfo.roomType && this.virtualRoomId == popRoomInfo.virtualRoomId && Intrinsics.areEqual(this.addressStrategy, popRoomInfo.addressStrategy) && this.instantRoomType == popRoomInfo.instantRoomType;
    }

    public int hashCode() {
        String str = this.receiveAddressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.addressType;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.roomType) * 31;
        long j = this.virtualRoomId;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.addressStrategy;
        return ((i + (str3 != null ? str3.hashCode() : 0)) * 31) + this.instantRoomType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopRoomInfo(receiveAddressId=");
        sb.append(this.receiveAddressId);
        sb.append(", addressType=");
        sb.append(this.addressType);
        sb.append(", roomType=");
        sb.append(this.roomType);
        sb.append(", virtualRoomId=");
        sb.append(this.virtualRoomId);
        sb.append(", addressStrategy=");
        sb.append(this.addressStrategy);
        sb.append(", instantRoomType=");
        sb.append(this.instantRoomType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAddressStrategy() {
        return this.addressStrategy;
    }

    public final String getAddressType() {
        return this.addressType;
    }

    public final int getInstantRoomType() {
        return this.instantRoomType;
    }

    public final String getReceiveAddressId() {
        return this.receiveAddressId;
    }

    public final int getRoomType() {
        return this.roomType;
    }

    public final long getVirtualRoomId() {
        return this.virtualRoomId;
    }

    public PopRoomInfo() {
        this(null, null, 0, 0L, null, 0);
    }

    public final void setVirtualRoomId(long j) {
        this.virtualRoomId = j;
    }

    public PopRoomInfo(String str, String str2, int i, long j, String str3, int i2) {
        this.receiveAddressId = str;
        this.addressType = str2;
        this.roomType = i;
        this.virtualRoomId = j;
        this.addressStrategy = str3;
        this.instantRoomType = i2;
    }
}
