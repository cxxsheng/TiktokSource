package com.bytedance.android.atm.api.model.trackconfig;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class TrackConfig implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final TrackContent content;

    @SerializedName("rules")
    public final Map<String, Object> rules;

    @SerializedName("sampling_method")
    public final int samplingMethod;

    @SerializedName("sampling_rate")
    public final float samplingRate;

    public final Object[] LIZ() {
        return new Object[]{this.rules, this.content, Float.valueOf(this.samplingRate), Integer.valueOf(this.samplingMethod)};
    }

    public final TrackConfig copy(Map<String, ? extends Object> map, TrackContent trackContent, float f, int i) {
        return new TrackConfig(map, trackContent, f, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TrackConfig) {
            return CheckNpe.checkEqual(((TrackConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TrackConfig:%s,%s,%s,%s", LIZ());
    }

    public final TrackContent getContent() {
        return this.content;
    }

    public final Map<String, Object> getRules() {
        return this.rules;
    }

    public final int getSamplingMethod() {
        return this.samplingMethod;
    }

    public final float getSamplingRate() {
        return this.samplingRate;
    }

    public TrackConfig() {
        this(null, null, 10000.0f, 1);
    }

    public TrackConfig(Map<String, ? extends Object> map, TrackContent trackContent, float f, int i) {
        this.rules = map;
        this.content = trackContent;
        this.samplingRate = f;
        this.samplingMethod = i;
    }
}
