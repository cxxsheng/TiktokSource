package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class MULTI_LINK_PLAY_MODE_CONFIG_THEMED_COMPETITION extends SettingKey<Boolean> {
    public static final MULTI_LINK_PLAY_MODE_CONFIG_THEMED_COMPETITION INSTANCE = new MULTI_LINK_PLAY_MODE_CONFIG_THEMED_COMPETITION();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_PLAY_MODE_CONFIG_THEMED_COMPETITION() {
        Boolean bool = Boolean.TRUE;
        super("multi_link_play_mode_config_themed_competition", "多人场景玩法配置主题比赛开关", bool, bool);
    }
}
