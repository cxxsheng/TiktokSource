package com.bytedance.android.livesdk.config.link;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public class InteractFrequencyConfig {

    @SerializedName("max_count")
    public int maxCount = 4;

    @SerializedName("gap_time")
    public int gapTime = 30;

    @SerializedName("cd_time")
    public int cdTime = 30;
}
