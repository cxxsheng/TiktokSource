package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECAuctionDigitalAtmosphere implements Serializable {

    @SerializedName("data")
    public final ECAuctionAtmosphereData data;

    @SerializedName("frequency_count")
    public final long frequencyCount;

    @SerializedName("frequency_key")
    public final String frequencyKey;

    public final ECAuctionDigitalAtmosphere copy(String str, long j, ECAuctionAtmosphereData eCAuctionAtmosphereData) {
        return new ECAuctionDigitalAtmosphere(str, j, eCAuctionAtmosphereData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECAuctionDigitalAtmosphere)) {
            return false;
        }
        ECAuctionDigitalAtmosphere eCAuctionDigitalAtmosphere = (ECAuctionDigitalAtmosphere) obj;
        return Intrinsics.areEqual(this.frequencyKey, eCAuctionDigitalAtmosphere.frequencyKey) && this.frequencyCount == eCAuctionDigitalAtmosphere.frequencyCount && Intrinsics.areEqual(this.data, eCAuctionDigitalAtmosphere.data);
    }

    public int hashCode() {
        String str = this.frequencyKey;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.frequencyCount;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        ECAuctionAtmosphereData eCAuctionAtmosphereData = this.data;
        return i + (eCAuctionAtmosphereData != null ? eCAuctionAtmosphereData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECAuctionDigitalAtmosphere(frequencyKey=");
        sb.append(this.frequencyKey);
        sb.append(", frequencyCount=");
        sb.append(this.frequencyCount);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECAuctionAtmosphereData getData() {
        return this.data;
    }

    public final long getFrequencyCount() {
        return this.frequencyCount;
    }

    public final String getFrequencyKey() {
        return this.frequencyKey;
    }

    public ECAuctionDigitalAtmosphere() {
        this(null, 0L, null);
    }

    public ECAuctionDigitalAtmosphere(String str, long j, ECAuctionAtmosphereData eCAuctionAtmosphereData) {
        this.frequencyKey = str;
        this.frequencyCount = j;
        this.data = eCAuctionAtmosphereData;
    }
}
