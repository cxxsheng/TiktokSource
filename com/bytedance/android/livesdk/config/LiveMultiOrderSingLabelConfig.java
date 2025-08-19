package com.bytedance.android.livesdk.config;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public class LiveMultiOrderSingLabelConfig {

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public String video = "表演中";

    @SerializedName("audio")
    public String audio = "演唱中";
}
