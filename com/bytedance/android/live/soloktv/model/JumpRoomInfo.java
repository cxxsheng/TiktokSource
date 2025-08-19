package com.bytedance.android.live.soloktv.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class JumpRoomInfo {

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("song_id")
    public final String songId;

    @SerializedName("tab_name")
    public final String tabName;

    public final JumpRoomInfo copy(String str, String str2, String str3) {
        return new JumpRoomInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JumpRoomInfo)) {
            return false;
        }
        JumpRoomInfo jumpRoomInfo = (JumpRoomInfo) obj;
        return Intrinsics.areEqual(this.roomId, jumpRoomInfo.roomId) && Intrinsics.areEqual(this.songId, jumpRoomInfo.songId) && Intrinsics.areEqual(this.tabName, jumpRoomInfo.tabName);
    }

    public int hashCode() {
        String str = this.roomId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.songId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tabName;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JumpRoomInfo(roomId=");
        sb.append(this.roomId);
        sb.append(", songId=");
        sb.append(this.songId);
        sb.append(", tabName=");
        sb.append(this.tabName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSongId() {
        return this.songId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public JumpRoomInfo() {
        this("", "", "");
    }

    public JumpRoomInfo(String str, String str2, String str3) {
        this.roomId = str;
        this.songId = str2;
        this.tabName = str3;
    }
}
