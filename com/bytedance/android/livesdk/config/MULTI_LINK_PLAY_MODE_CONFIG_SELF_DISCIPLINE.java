package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class MULTI_LINK_PLAY_MODE_CONFIG_SELF_DISCIPLINE extends SettingKey<Boolean> {
    public static final MULTI_LINK_PLAY_MODE_CONFIG_SELF_DISCIPLINE INSTANCE = new MULTI_LINK_PLAY_MODE_CONFIG_SELF_DISCIPLINE();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_PLAY_MODE_CONFIG_SELF_DISCIPLINE() {
        Boolean bool = Boolean.TRUE;
        super("multi_link_play_mode_config_self_discipline", "多人场景玩法配置自律模式打卡排行开关", bool, bool);
    }
}
