package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public class LiveInitSettingKeysForSaas {
    public static boolean canReadPerformanceSettings;

    public static boolean isSettingOpt() {
        return false;
    }

    public static boolean get_LIVE_ONLINE_EMOJI_ENABLE() {
        if (isSettingOpt()) {
            return LiveConfigSimplifySettingKeys.LIVE_ONLINE_EMOJI_ENABLE.getValue().booleanValue();
        }
        return LiveConfigSimplifySettingKeys.LIVE_ONLINE_EMOJI_ENABLE.getValue().booleanValue();
    }
}
