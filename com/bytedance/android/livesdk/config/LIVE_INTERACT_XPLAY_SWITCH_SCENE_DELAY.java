package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_INTERACT_XPLAY_SWITCH_SCENE_DELAY extends SettingKey<Long> {
    public static final LIVE_INTERACT_XPLAY_SWITCH_SCENE_DELAY INSTANCE = new LIVE_INTERACT_XPLAY_SWITCH_SCENE_DELAY();

    public LIVE_INTERACT_XPLAY_SWITCH_SCENE_DELAY() {
        super("live_interact_xplay_switch_scene_delay", "多人场景开启云游戏后的布局切换delay等待时间", 500L, 500L);
    }
}
