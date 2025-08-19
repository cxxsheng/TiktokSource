package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_RTC_SEI_FOR_AUDIO extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_RTC_SEI_FOR_AUDIO INSTANCE = new LIVE_ENABLE_RTC_SEI_FOR_AUDIO();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_RTC_SEI_FOR_AUDIO() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_rtc_sei_for_audio", "语音场景开启替换黑帧SEI优化", bool, bool);
    }
}
