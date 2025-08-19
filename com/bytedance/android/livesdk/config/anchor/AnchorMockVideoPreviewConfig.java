package com.bytedance.android.livesdk.config.anchor;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class AnchorMockVideoPreviewConfig {

    @SerializedName("start_delay_time")
    public long LIZ = 1000;

    @SerializedName("sample_margin_time")
    public long LIZIZ = 67;

    public final long getSampleMarginTime() {
        return this.LIZIZ;
    }

    public final long getStartDelayTime() {
        return this.LIZ;
    }

    public final void setSampleMarginTime(long j) {
        this.LIZIZ = j;
    }

    public final void setStartDelayTime(long j) {
        this.LIZ = j;
    }
}
