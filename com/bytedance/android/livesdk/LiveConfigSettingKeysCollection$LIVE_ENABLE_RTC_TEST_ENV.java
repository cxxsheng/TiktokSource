package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes52.dex */
public final class LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV extends SSettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV INSTANCE = new LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_rtc_test_env", "是否开启RTC测试环境", bool, bool);
    }
}
