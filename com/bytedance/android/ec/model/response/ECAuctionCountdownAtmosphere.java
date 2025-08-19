package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECAuctionCountdownAtmosphere implements Serializable {

    @SerializedName("data")
    public final ECAuctionAtmosphereData data;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("start_time")
    public final long startTime;

    public final ECAuctionCountdownAtmosphere copy(long j, long j2, ECAuctionAtmosphereData eCAuctionAtmosphereData) {
        return new ECAuctionCountdownAtmosphere(j, j2, eCAuctionAtmosphereData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAuctionCountdownAtmosphere)) {
            return false;
        }
        ECAuctionCountdownAtmosphere eCAuctionCountdownAtmosphere = (ECAuctionCountdownAtmosphere) obj;
        return this.startTime == eCAuctionCountdownAtmosphere.startTime && this.endTime == eCAuctionCountdownAtmosphere.endTime && Intrinsics.areEqual(this.data, eCAuctionCountdownAtmosphere.data);
    }

    public int hashCode() {
        long j = this.startTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.endTime;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        ECAuctionAtmosphereData eCAuctionAtmosphereData = this.data;
        return i2 + (eCAuctionAtmosphereData == null ? 0 : eCAuctionAtmosphereData.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAuctionCountdownAtmosphere(startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECAuctionAtmosphereData getData() {
        return this.data;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public ECAuctionCountdownAtmosphere() {
        this(0L, 0L, null);
    }

    public ECAuctionCountdownAtmosphere(long j, long j2, ECAuctionAtmosphereData eCAuctionAtmosphereData) {
        this.startTime = j;
        this.endTime = j2;
        this.data = eCAuctionAtmosphereData;
    }
}
