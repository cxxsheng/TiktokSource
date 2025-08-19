package com.bytedance.android.livesdk.chatroom.model;

import X.C947320aeN;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EndingPageAnchorInfo {

    @SerializedName("appointment")
    public final C947320aeN appointment;

    @SerializedName("count_str")
    public final String countStr;

    @SerializedName("rank_index")
    public final Long rankIndex;

    @SerializedName("room")
    public Room room;

    @SerializedName("total_score")
    public final Long totalScore;

    @SerializedName("total_user_count")
    public final Long totalUserCount;

    @SerializedName("total_user_str")
    public final String totalUserStr;

    public final EndingPageAnchorInfo copy(Room room, Long l, Long l2, Long l3, String str, String str2, C947320aeN c947320aeN) {
        return new EndingPageAnchorInfo(room, l, l2, l3, str, str2, c947320aeN);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndingPageAnchorInfo)) {
            return false;
        }
        EndingPageAnchorInfo endingPageAnchorInfo = (EndingPageAnchorInfo) obj;
        return Intrinsics.areEqual(this.room, endingPageAnchorInfo.room) && Intrinsics.areEqual(this.totalScore, endingPageAnchorInfo.totalScore) && Intrinsics.areEqual(this.rankIndex, endingPageAnchorInfo.rankIndex) && Intrinsics.areEqual(this.totalUserCount, endingPageAnchorInfo.totalUserCount) && Intrinsics.areEqual(this.totalUserStr, endingPageAnchorInfo.totalUserStr) && Intrinsics.areEqual(this.countStr, endingPageAnchorInfo.countStr) && Intrinsics.areEqual(this.appointment, endingPageAnchorInfo.appointment);
    }

    public int hashCode() {
        Room room = this.room;
        int iHashCode = (room == null ? 0 : room.hashCode()) * 31;
        Long l = this.totalScore;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.rankIndex;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.totalUserCount;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.totalUserStr;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.countStr;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C947320aeN c947320aeN = this.appointment;
        return iHashCode6 + (c947320aeN != null ? c947320aeN.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EndingPageAnchorInfo(room=");
        sb.append(this.room);
        sb.append(", totalScore=");
        sb.append(this.totalScore);
        sb.append(", rankIndex=");
        sb.append(this.rankIndex);
        sb.append(", totalUserCount=");
        sb.append(this.totalUserCount);
        sb.append(", totalUserStr=");
        sb.append(this.totalUserStr);
        sb.append(", countStr=");
        sb.append(this.countStr);
        sb.append(", appointment=");
        sb.append(this.appointment);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C947320aeN getAppointment() {
        return this.appointment;
    }

    public final String getCountStr() {
        return this.countStr;
    }

    public final Long getRankIndex() {
        return this.rankIndex;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final Long getTotalScore() {
        return this.totalScore;
    }

    public final Long getTotalUserCount() {
        return this.totalUserCount;
    }

    public final String getTotalUserStr() {
        return this.totalUserStr;
    }

    public EndingPageAnchorInfo() {
        this(null, 0L, 0L, null, null, null, null);
    }

    public final void setRoom(Room room) {
        this.room = room;
    }

    public EndingPageAnchorInfo(Room room, Long l, Long l2, Long l3, String str, String str2, C947320aeN c947320aeN) {
        this.room = room;
        this.totalScore = l;
        this.rankIndex = l2;
        this.totalUserCount = l3;
        this.totalUserStr = str;
        this.countStr = str2;
        this.appointment = c947320aeN;
    }
}
