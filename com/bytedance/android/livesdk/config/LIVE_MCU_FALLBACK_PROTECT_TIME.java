package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_MCU_FALLBACK_PROTECT_TIME extends SSettingKey<Integer> {
    public static final LIVE_MCU_FALLBACK_PROTECT_TIME INSTANCE = new LIVE_MCU_FALLBACK_PROTECT_TIME();

    public LIVE_MCU_FALLBACK_PROTECT_TIME() {
        super("live_mcu_fallback_protect_time", "跨房厅战MCU公共流拉流失败兜底超时时间", 3, 3);
    }
}
