package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class RTC_ADJUST_AUDIO_ENABLE extends SSettingKey<Boolean> {
    public static final RTC_ADJUST_AUDIO_ENABLE INSTANCE = new RTC_ADJUST_AUDIO_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public RTC_ADJUST_AUDIO_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("rtc_adjust_enable", "开启RTC同步媒体音量", bool, bool);
    }
}
