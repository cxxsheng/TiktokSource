package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_MCU_PLAY_FAILED_RETRY_TIMES extends SSettingKey<Integer> {
    public static final LIVE_MCU_PLAY_FAILED_RETRY_TIMES INSTANCE = new LIVE_MCU_PLAY_FAILED_RETRY_TIMES();

    public LIVE_MCU_PLAY_FAILED_RETRY_TIMES() {
        super("live_mcu_play_failed_retry_times", "跨房厅战MCU公共流拉流失败重试次数", 2, 2);
    }
}
