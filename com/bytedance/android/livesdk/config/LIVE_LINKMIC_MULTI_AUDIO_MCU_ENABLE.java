package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINKMIC_MULTI_AUDIO_MCU_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_LINKMIC_MULTI_AUDIO_MCU_ENABLE INSTANCE = new LIVE_LINKMIC_MULTI_AUDIO_MCU_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINKMIC_MULTI_AUDIO_MCU_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_linkmic_multi_audio_mcu_enable", "跨房厅战语音场景使用mcu方案", bool, bool);
    }
}
