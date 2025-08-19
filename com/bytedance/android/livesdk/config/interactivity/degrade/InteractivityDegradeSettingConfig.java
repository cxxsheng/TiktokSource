package com.bytedance.android.livesdk.config.interactivity.degrade;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public class InteractivityDegradeSettingConfig {

    @SerializedName("platform_flow_like_degrade_factor_max_value")
    public int flowLikeDegradeFactorMaxValue = 3;

    @SerializedName("platform_tap_like_degrade_factor_max_value")
    public int tapLikeDegradeFactorMaxValue = 2;

    @SerializedName("use_strategy_platform")
    public boolean useStrategyPlatform;
}
