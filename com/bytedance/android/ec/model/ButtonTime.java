package com.bytedance.android.ec.model;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ButtonTime extends CommerceBaseResponse {

    @SerializedName("begin_time")
    public final Long beginTime;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("pre_begin_time")
    public final Long preBeginTime;

    @SerializedName("server_time")
    public final Long serverTime;

    public final ButtonTime copy(Long l, Long l2, Long l3, Long l4) {
        return new ButtonTime(l, l2, l3, l4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonTime)) {
            return false;
        }
        ButtonTime buttonTime = (ButtonTime) obj;
        return Intrinsics.areEqual(this.serverTime, buttonTime.serverTime) && Intrinsics.areEqual(this.preBeginTime, buttonTime.preBeginTime) && Intrinsics.areEqual(this.beginTime, buttonTime.beginTime) && Intrinsics.areEqual(this.endTime, buttonTime.endTime);
    }

    public int hashCode() {
        Long l = this.serverTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.preBeginTime;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.beginTime;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.endTime;
        return iHashCode3 + (l4 != null ? l4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonTime(serverTime=");
        sb.append(this.serverTime);
        sb.append(", preBeginTime=");
        sb.append(this.preBeginTime);
        sb.append(", beginTime=");
        sb.append(this.beginTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getBeginTime() {
        return this.beginTime;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getPreBeginTime() {
        return this.preBeginTime;
    }

    public final Long getServerTime() {
        return this.serverTime;
    }

    public ButtonTime() {
        this(null, null, null, null);
    }

    public ButtonTime(Long l, Long l2, Long l3, Long l4) {
        this.serverTime = l;
        this.preBeginTime = l2;
        this.beginTime = l3;
        this.endTime = l4;
    }
}
