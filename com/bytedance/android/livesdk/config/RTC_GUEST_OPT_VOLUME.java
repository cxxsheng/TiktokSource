package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class RTC_GUEST_OPT_VOLUME extends SSettingKey<Integer> {
    public static final RTC_GUEST_OPT_VOLUME INSTANCE = new RTC_GUEST_OPT_VOLUME();

    public RTC_GUEST_OPT_VOLUME() {
        super("rtc_guest_opt_volume", "嘉宾侧音量增益", 30, 30);
    }
}
