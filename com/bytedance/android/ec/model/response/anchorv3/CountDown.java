package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class CountDown implements Serializable {

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("server_time")
    public long serverTime;

    @SerializedName("start_time")
    public long startTime;

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setServerTime(long j) {
        this.serverTime = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }
}
