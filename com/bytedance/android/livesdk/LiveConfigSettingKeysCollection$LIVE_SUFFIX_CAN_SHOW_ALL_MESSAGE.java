package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes27.dex */
public final class LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE INSTANCE = new LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_SUFFIX_CAN_SHOW_ALL_MESSAGE() {
        Boolean bool = Boolean.TRUE;
        super("live_suffix_can_show_all_message", "消息后缀扩大展示范围", bool, bool);
    }
}
