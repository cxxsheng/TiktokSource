package com.bytedance.android.livesdk.config.interactivity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public final class DiggOptConfig {

    @SerializedName("enter_room_flow_like_delay_time")
    public int flowLikeDelayTime;

    @SerializedName("performance_monitor_interval")
    public int performanceMonitorInterval = 1;

    @SerializedName("value_anim_consecutive_failed_time")
    public int valueAnimConsecutiveFailedTime = 1;

    @SerializedName("flow_like_view_cache_num")
    public int flowLikeViewCacheNum = 5;

    public final int getFlowLikeDelayTime() {
        return this.flowLikeDelayTime;
    }

    public final int getFlowLikeViewCacheNum() {
        return this.flowLikeViewCacheNum;
    }

    public final int getPerformanceMonitorInterval() {
        return this.performanceMonitorInterval;
    }

    public final int getValueAnimConsecutiveFailedTime() {
        return this.valueAnimConsecutiveFailedTime;
    }

    public final void setFlowLikeDelayTime(int i) {
        this.flowLikeDelayTime = i;
    }

    public final void setFlowLikeViewCacheNum(int i) {
        this.flowLikeViewCacheNum = i;
    }

    public final void setPerformanceMonitorInterval(int i) {
        this.performanceMonitorInterval = i;
    }

    public final void setValueAnimConsecutiveFailedTime(int i) {
        this.valueAnimConsecutiveFailedTime = i;
    }
}
