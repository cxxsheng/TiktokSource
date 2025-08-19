package com.bytedance.android.ec.core.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class ECSettingsConfig implements Serializable {

    @SerializedName("batch_size")
    public final int batchSize;

    @SerializedName("cache_enable")
    public final boolean cacheEnable;

    @SerializedName("delay_init_duration")
    public final long delayInitDuration;

    @SerializedName("preload_enable")
    public final boolean preloadEnable;

    @SerializedName("sleep_time")
    public final long sleepTime;

    public final int getBatchSize() {
        return this.batchSize;
    }

    public final boolean getCacheEnable() {
        return this.cacheEnable;
    }

    public final long getDelayInitDuration() {
        return this.delayInitDuration;
    }

    public final boolean getPreloadEnable() {
        return this.preloadEnable;
    }

    public final long getSleepTime() {
        return this.sleepTime;
    }

    public ECSettingsConfig() {
        this(false, false, 0L, 0, 200L);
    }

    public ECSettingsConfig(boolean z, boolean z2, long j, int i, long j2) {
        this.preloadEnable = z;
        this.cacheEnable = z2;
        this.delayInitDuration = j;
        this.batchSize = i;
        this.sleepTime = j2;
    }
}
