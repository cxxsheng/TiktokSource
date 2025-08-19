package com.bytedance.android.livesdk.end;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VipLiveEndData extends CommonLiveEndData {

    @SerializedName("is_member")
    public final Boolean isVip;

    @SerializedName("new_room_id")
    public final long newRoomID;

    public final VipLiveEndData copy(Boolean bool, long j) {
        return new VipLiveEndData(bool, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VipLiveEndData)) {
            return false;
        }
        VipLiveEndData vipLiveEndData = (VipLiveEndData) obj;
        return Intrinsics.areEqual(this.isVip, vipLiveEndData.isVip) && this.newRoomID == vipLiveEndData.newRoomID;
    }

    public int hashCode() {
        Boolean bool = this.isVip;
        int iHashCode = bool == null ? 0 : bool.hashCode();
        long j = this.newRoomID;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VipLiveEndData(isVip=");
        sb.append(this.isVip);
        sb.append(", newRoomID=");
        sb.append(this.newRoomID);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getNewRoomID() {
        return this.newRoomID;
    }

    public final Boolean isVip() {
        return this.isVip;
    }

    public VipLiveEndData() {
        this(Boolean.FALSE, 0L);
    }

    public VipLiveEndData(Boolean bool, long j) {
        this.isVip = bool;
        this.newRoomID = j;
    }
}
