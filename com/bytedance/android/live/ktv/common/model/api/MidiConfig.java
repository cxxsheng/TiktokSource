package com.bytedance.android.live.ktv.common.model.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MidiConfig {

    @SerializedName("score_reporting_threshold_sung_percent")
    public final Integer LIZ;

    @SerializedName("rate_feedback")
    public final Map<String, RateRange> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MidiConfig)) {
            return false;
        }
        MidiConfig midiConfig = (MidiConfig) obj;
        return Intrinsics.areEqual(this.LIZ, midiConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, midiConfig.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map<String, RateRange> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MidiConfig(percent=");
        sb.append(this.LIZ);
        sb.append(", range=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getPercent() {
        return this.LIZ;
    }

    public final Map<String, RateRange> getRange() {
        return this.LIZIZ;
    }

    public MidiConfig() {
        this(null, null);
    }

    public MidiConfig(Integer num, Map<String, RateRange> map) {
        this.LIZ = num;
        this.LIZIZ = map;
    }
}
