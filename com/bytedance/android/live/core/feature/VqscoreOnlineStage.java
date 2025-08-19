package com.bytedance.android.live.core.feature;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class VqscoreOnlineStage {

    @SerializedName("effect")
    public final VqscoreEffect effect;

    @SerializedName("type")
    public final String type = "";

    @SerializedName("score")
    public final double score = -1.0d;

    public final VqscoreEffect getEffect() {
        return this.effect;
    }

    public final double getScore() {
        return this.score;
    }

    public final String getType() {
        return this.type;
    }
}
