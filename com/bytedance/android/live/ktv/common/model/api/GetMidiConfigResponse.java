package com.bytedance.android.live.ktv.common.model.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class GetMidiConfigResponse {

    @SerializedName("ktv_midi_config")
    public final MidiConfig LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GetMidiConfigResponse) && Intrinsics.areEqual(this.LIZ, ((GetMidiConfigResponse) obj).LIZ);
    }

    public final int hashCode() {
        MidiConfig midiConfig = this.LIZ;
        if (midiConfig == null) {
            return 0;
        }
        return midiConfig.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetMidiConfigResponse(config=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final MidiConfig getConfig() {
        return this.LIZ;
    }

    public GetMidiConfigResponse() {
        this(null);
    }

    public GetMidiConfigResponse(MidiConfig midiConfig) {
        this.LIZ = midiConfig;
    }
}
