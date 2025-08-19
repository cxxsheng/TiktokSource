package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveKtvRealtimeChorusDynamicSettingConfig {

    @SerializedName("enable_local_ntp_time")
    public boolean enableLocalNtpTime = true;

    @SerializedName("lyric_seek_threshold_ms")
    public int lyricSeekThresholdMs = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("dynamic_call_duration_max_ms")
    public int dynamicCallDurationMax = 5000;

    @SerializedName("accompaniment_robot_prefix")
    public String accompanimentRobotPrefix = "linkmic_robot_accompaniment_";

    @SerializedName("enable_switch_stream_opt")
    public boolean enableSwitchStreamOpt = true;

    public final String getAccompanimentRobotPrefix() {
        return this.accompanimentRobotPrefix;
    }

    public final int getDynamicCallDurationMax() {
        return this.dynamicCallDurationMax;
    }

    public final boolean getEnableLocalNtpTime() {
        return this.enableLocalNtpTime;
    }

    public final boolean getEnableSwitchStreamOpt() {
        return this.enableSwitchStreamOpt;
    }

    public final int getLyricSeekThresholdMs() {
        return this.lyricSeekThresholdMs;
    }

    public final void setDynamicCallDurationMax(int i) {
        this.dynamicCallDurationMax = i;
    }

    public final void setEnableLocalNtpTime(boolean z) {
        this.enableLocalNtpTime = z;
    }

    public final void setEnableSwitchStreamOpt(boolean z) {
        this.enableSwitchStreamOpt = z;
    }

    public final void setLyricSeekThresholdMs(int i) {
        this.lyricSeekThresholdMs = i;
    }

    public final void setAccompanimentRobotPrefix(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accompanimentRobotPrefix = str;
    }
}
