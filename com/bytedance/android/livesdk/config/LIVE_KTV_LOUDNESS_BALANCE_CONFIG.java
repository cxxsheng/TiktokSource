package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_KTV_LOUDNESS_BALANCE_CONFIG extends SSettingKey<LiveKtvLoudnessBalanceConfig> {
    public static final LIVE_KTV_LOUDNESS_BALANCE_CONFIG INSTANCE = new LIVE_KTV_LOUDNESS_BALANCE_CONFIG();

    public LIVE_KTV_LOUDNESS_BALANCE_CONFIG() {
        super("live_ktv_loudness_balance", "音量均衡开关及其配置", new LiveKtvLoudnessBalanceConfig(), new LiveKtvLoudnessBalanceConfig());
    }
}
