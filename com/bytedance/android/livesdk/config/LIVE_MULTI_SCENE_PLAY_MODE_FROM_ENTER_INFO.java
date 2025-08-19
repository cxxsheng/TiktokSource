package com.bytedance.android.livesdk.config;

import X.C310740Bzx;
import X.C310750Bzy;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes52.dex */
public final class LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO extends SettingKey<C310750Bzy> {
    public static final LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO INSTANCE;

    static {
        LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO live_multi_scene_play_mode_from_enter_info = new LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO();
        INSTANCE = live_multi_scene_play_mode_from_enter_info;
        live_multi_scene_play_mode_from_enter_info.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO() {
        super("live_multi_scene_play_mode_from_enter_info", "多人场景玩法信息提前获取", C310740Bzx.LIZ(), C310740Bzx.LIZ());
    }
}
