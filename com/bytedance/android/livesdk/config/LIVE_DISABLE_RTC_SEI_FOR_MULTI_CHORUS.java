package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_DISABLE_RTC_SEI_FOR_MULTI_CHORUS extends SSettingKey<Boolean> {
    public static final LIVE_DISABLE_RTC_SEI_FOR_MULTI_CHORUS INSTANCE = new LIVE_DISABLE_RTC_SEI_FOR_MULTI_CHORUS();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_DISABLE_RTC_SEI_FOR_MULTI_CHORUS() {
        Boolean bool = Boolean.TRUE;
        super("live_disable_rtc_sei_for_multi_chorus", "一起唱在语音场景关闭替换黑帧SEI优化", bool, bool);
    }
}
