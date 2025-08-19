package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class LocalIconState implements Serializable {

    @SerializedName("business_key")
    public String businessKey;

    @SerializedName("cur_room_skip_timestamp")
    public long curRoomSkipTimestamp;

    @SerializedName("cur_room_times")
    public int curRoomTimes;

    @SerializedName("expired_timestamp")
    public long expiredTimestamp = System.currentTimeMillis();

    @SerializedName("icon_key")
    public String iconKey;

    @SerializedName("out_of_times")
    public boolean isOutOfTimes;

    @SerializedName("limit_key")
    public String limitKey;

    @SerializedName("skip_timestamp")
    public long skipTimestamp;

    @SerializedName("total_times")
    public int totalTimes;

    public final String getBusinessKey() {
        return this.businessKey;
    }

    public final long getCurRoomSkipTimestamp() {
        return this.curRoomSkipTimestamp;
    }

    public final int getCurRoomTimes() {
        return this.curRoomTimes;
    }

    public final long getExpiredTimestamp() {
        return this.expiredTimestamp;
    }

    public final String getIconKey() {
        return this.iconKey;
    }

    public final String getLimitKey() {
        return this.limitKey;
    }

    public final long getSkipTimestamp() {
        return this.skipTimestamp;
    }

    public final int getTotalTimes() {
        return this.totalTimes;
    }

    public final boolean isOutOfTimes() {
        return this.isOutOfTimes;
    }

    public final void setBusinessKey(String str) {
        this.businessKey = str;
    }

    public final void setCurRoomSkipTimestamp(long j) {
        this.curRoomSkipTimestamp = j;
    }

    public final void setCurRoomTimes(int i) {
        this.curRoomTimes = i;
    }

    public final void setExpiredTimestamp(long j) {
        this.expiredTimestamp = j;
    }

    public final void setIconKey(String str) {
        this.iconKey = str;
    }

    public final void setLimitKey(String str) {
        this.limitKey = str;
    }

    public final void setOutOfTimes(boolean z) {
        this.isOutOfTimes = z;
    }

    public final void setSkipTimestamp(long j) {
        this.skipTimestamp = j;
    }

    public final void setTotalTimes(int i) {
        this.totalTimes = i;
    }
}
