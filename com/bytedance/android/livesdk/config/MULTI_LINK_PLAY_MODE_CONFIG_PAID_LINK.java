package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class MULTI_LINK_PLAY_MODE_CONFIG_PAID_LINK extends SettingKey<Boolean> {
    public static final MULTI_LINK_PLAY_MODE_CONFIG_PAID_LINK INSTANCE = new MULTI_LINK_PLAY_MODE_CONFIG_PAID_LINK();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_PLAY_MODE_CONFIG_PAID_LINK() {
        Boolean bool = Boolean.TRUE;
        super("multi_link_play_mode_config_paid_link", "多人场景玩法配置付费连线开关", bool, bool);
    }
}
