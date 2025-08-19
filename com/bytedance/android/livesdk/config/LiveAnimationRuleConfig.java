package com.bytedance.android.livesdk.config;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public class LiveAnimationRuleConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("interval")
    public long interval = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
}
