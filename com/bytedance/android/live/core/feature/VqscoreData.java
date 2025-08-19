package com.bytedance.android.live.core.feature;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class VqscoreData {

    @SerializedName("offline_score")
    public final Double offlineScore;

    @SerializedName("online_score")
    public final VqscoreOnline onlineScore;

    public final Double getOfflineScore() {
        return this.offlineScore;
    }

    public final VqscoreOnline getOnlineScore() {
        return this.onlineScore;
    }
}
