package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class LiveConfigSettingKeysCollection$LIVE_ACTIVITY_EMOJI_AUTO_TEST_ENABLE extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_ACTIVITY_EMOJI_AUTO_TEST_ENABLE INSTANCE = new LiveConfigSettingKeysCollection$LIVE_ACTIVITY_EMOJI_AUTO_TEST_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_ACTIVITY_EMOJI_AUTO_TEST_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_activity_emoji_auto_test_enable", "活动表情自动化测试开关", bool, bool);
    }
}
