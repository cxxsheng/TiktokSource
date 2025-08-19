package com.bytedance.android.live.core.feature;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public final class VqscoreOnline {

    @SerializedName("stages")
    public final List<VqscoreOnlineStage> stages;

    @SerializedName("ts")
    public final Long timestamp;

    public final List<VqscoreOnlineStage> getStages() {
        return this.stages;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }
}
