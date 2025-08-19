package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class CountDown implements Serializable {

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("server_time")
    public final long serverTime;

    @SerializedName("start_time")
    public final long startTime;

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }
}
