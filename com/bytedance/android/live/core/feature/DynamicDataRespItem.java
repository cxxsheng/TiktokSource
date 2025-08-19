package com.bytedance.android.live.core.feature;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes13.dex */
public final class DynamicDataRespItem {

    @SerializedName("anchor_interaction")
    public final Integer anchorInteraction;

    @SerializedName("anchor_layer")
    public final Integer anchorLayer;

    @SerializedName("cae")
    public final Map<String, Object> cae;

    @SerializedName("room_id")
    public final Long roomId;
    public long timeStrap;

    @SerializedName("tone")
    public final Map<String, Object> tone;

    @SerializedName("vqscore")
    public final VqscoreData vqScoreData;

    public final Integer getAnchorInteraction() {
        return this.anchorInteraction;
    }

    public final Integer getAnchorLayer() {
        return this.anchorLayer;
    }

    public final Map<String, Object> getCae() {
        return this.cae;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final long getTimeStrap() {
        return this.timeStrap;
    }

    public final Map<String, Object> getTone() {
        return this.tone;
    }

    public final VqscoreData getVqScoreData() {
        return this.vqScoreData;
    }

    public final void setTimeStrap(long j) {
        this.timeStrap = j;
    }
}
