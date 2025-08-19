package com.bytedance.android.ec.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TrackInfo {

    @SerializedName("track_event")
    public String LIZ;

    @SerializedName("track_params")
    public Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackInfo)) {
            return false;
        }
        TrackInfo trackInfo = (TrackInfo) obj;
        return Intrinsics.areEqual(this.LIZ, trackInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, trackInfo.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackInfo(trackName=");
        sb.append(this.LIZ);
        sb.append(", trackParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTrackName() {
        return this.LIZ;
    }

    public final Map<String, String> getTrackParams() {
        return this.LIZIZ;
    }

    public TrackInfo() {
        this(null, null);
    }

    public TrackInfo(String str, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
