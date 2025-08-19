package com.bytedance.android.live.core.setting;

/* loaded from: classes13.dex */
public interface LiveSettingConfig {
    public static final SettingKey<Boolean> LIVE_ENABLE_SETTING_MONITOR;

    static {
        Boolean bool = Boolean.TRUE;
        LIVE_ENABLE_SETTING_MONITOR = new SettingKey<>("live_enable_setting_guard_monitor", "是否上报setting流程中的异常", bool, bool, true);
    }
}
