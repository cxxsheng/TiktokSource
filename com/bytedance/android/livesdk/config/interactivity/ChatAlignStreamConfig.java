package com.bytedance.android.livesdk.config.interactivity;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public class ChatAlignStreamConfig {

    @SerializedName("enable_delay")
    public boolean enable;

    @SerializedName("stream_delay_min_value")
    public long streamDelayMinValue;

    @SerializedName("enable_delay_in_multi_queue_buffer_v2")
    public boolean LIZ = true;

    @SerializedName("anchor_chat_delay")
    public long anchorChatDelay = 500;

    @SerializedName("stream_delay_max_value")
    public long streamDelayMaxValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("start_delay_sei_receive_count")
    public int startDelaySEICount = 10;

    @SerializedName("chat_max_delay")
    public long chatMaxDelay = 8000;

    @SerializedName("delay_threshold_coefficient")
    public float thresholdCoefficient = 0.5f;
}
