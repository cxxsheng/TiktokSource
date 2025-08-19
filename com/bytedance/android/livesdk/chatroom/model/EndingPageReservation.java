package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EndingPageReservation {

    @SerializedName("anchor_id")
    public final Long anchorId;

    @SerializedName("appointment_id")
    public final Long appointmentId;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("is_reserved")
    public Boolean isReserved;

    @SerializedName("room_id")
    public final Long roomId;

    @SerializedName("start_time")
    public final Long startTime;

    public final EndingPageReservation copy(Long l, Long l2, Long l3, Long l4, Long l5, Boolean bool, String str) {
        return new EndingPageReservation(l, l2, l3, l4, l5, bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndingPageReservation)) {
            return false;
        }
        EndingPageReservation endingPageReservation = (EndingPageReservation) obj;
        return Intrinsics.areEqual(this.appointmentId, endingPageReservation.appointmentId) && Intrinsics.areEqual(this.anchorId, endingPageReservation.anchorId) && Intrinsics.areEqual(this.roomId, endingPageReservation.roomId) && Intrinsics.areEqual(this.startTime, endingPageReservation.startTime) && Intrinsics.areEqual(this.endTime, endingPageReservation.endTime) && Intrinsics.areEqual(this.isReserved, endingPageReservation.isReserved) && Intrinsics.areEqual(this.content, endingPageReservation.content);
    }

    public int hashCode() {
        Long l = this.appointmentId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.anchorId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.roomId;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.startTime;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.endTime;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Boolean bool = this.isReserved;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.content;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EndingPageReservation(appointmentId=");
        sb.append(this.appointmentId);
        sb.append(", anchorId=");
        sb.append(this.anchorId);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", isReserved=");
        sb.append(this.isReserved);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getAnchorId() {
        return this.anchorId;
    }

    public final Long getAppointmentId() {
        return this.appointmentId;
    }

    public final String getContent() {
        return this.content;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final Boolean isReserved() {
        return this.isReserved;
    }

    public EndingPageReservation() {
        this(0L, 0L, 0L, 0L, 0L, Boolean.FALSE, "");
    }

    public final void setReserved(Boolean bool) {
        this.isReserved = bool;
    }

    public EndingPageReservation(Long l, Long l2, Long l3, Long l4, Long l5, Boolean bool, String str) {
        this.appointmentId = l;
        this.anchorId = l2;
        this.roomId = l3;
        this.startTime = l4;
        this.endTime = l5;
        this.isReserved = bool;
        this.content = str;
    }
}
