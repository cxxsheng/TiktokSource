package com.bytedance.android.ec.model.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class ECCountDown {

    @SerializedName("start_time")
    public final long LIZ;

    @SerializedName("end_time")
    public final long LIZIZ;

    @SerializedName("server_time")
    public final long LIZJ;

    public final long getEndTime() {
        return this.LIZIZ;
    }

    public final long getServerTime() {
        return this.LIZJ;
    }

    public final long getStartTime() {
        return this.LIZ;
    }

    public ECCountDown() {
        this(0L, 0L, 0L);
    }

    public ECCountDown(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
