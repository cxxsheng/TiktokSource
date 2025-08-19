package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeadVideoExtraInfo {

    @SerializedName("video_type")
    public final Integer LIZ;

    @SerializedName("track_meta")
    public final Map<String, Object> LIZIZ;

    @SerializedName("float_track_meta")
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeadVideoExtraInfo)) {
            return false;
        }
        HeadVideoExtraInfo headVideoExtraInfo = (HeadVideoExtraInfo) obj;
        return Intrinsics.areEqual(this.LIZ, headVideoExtraInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, headVideoExtraInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, headVideoExtraInfo.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LIZJ;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadVideoExtraInfo(videoType=");
        sb.append(this.LIZ);
        sb.append(", trackMeta=");
        sb.append(this.LIZIZ);
        sb.append(", floatTrackMeta=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getFloatTrackMeta() {
        return this.LIZJ;
    }

    public final Map<String, Object> getTrackMeta() {
        return this.LIZIZ;
    }

    public final Integer getVideoType() {
        return this.LIZ;
    }

    static {
        new Object() { // from class: X.0CpI
        };
    }

    public HeadVideoExtraInfo() {
        this(null, null, null);
    }

    public HeadVideoExtraInfo(Integer num, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.LIZ = num;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
