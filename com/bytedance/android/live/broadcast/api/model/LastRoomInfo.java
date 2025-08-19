package com.bytedance.android.live.broadcast.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LastRoomInfo implements Serializable {

    @SerializedName("last_room_id")
    public Integer roomId;

    @SerializedName("last_room_id_str")
    public String roomIdStr;

    public final LastRoomInfo copy(Integer num, String str) {
        return new LastRoomInfo(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LastRoomInfo)) {
            return false;
        }
        LastRoomInfo lastRoomInfo = (LastRoomInfo) obj;
        return Intrinsics.areEqual(this.roomId, lastRoomInfo.roomId) && Intrinsics.areEqual(this.roomIdStr, lastRoomInfo.roomIdStr);
    }

    public int hashCode() {
        Integer num = this.roomId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.roomIdStr;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LastRoomInfo(roomId=");
        sb.append(this.roomId);
        sb.append(", roomIdStr=");
        sb.append(this.roomIdStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getRoomId() {
        return this.roomId;
    }

    public final String getRoomIdStr() {
        return this.roomIdStr;
    }

    public LastRoomInfo() {
        this(null, null);
    }

    public final boolean isEmpty() {
        String str;
        Integer num = this.roomId;
        if (num == null || num.intValue() == 0 || (str = this.roomIdStr) == null || str.length() == 0) {
            return true;
        }
        return false;
    }

    public final void setRoomId(Integer num) {
        this.roomId = num;
    }

    public final void setRoomIdStr(String str) {
        this.roomIdStr = str;
    }

    public LastRoomInfo(Integer num, String str) {
        this.roomId = num;
        this.roomIdStr = str;
    }
}
