package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes34.dex */
public final class LIVE_ANIMATION_CENTER_CONTROLLER extends SettingKey<LiveAnimationRuleConfig> {
    public static final LIVE_ANIMATION_CENTER_CONTROLLER INSTANCE;

    static {
        LIVE_ANIMATION_CENTER_CONTROLLER live_animation_center_controller = new LIVE_ANIMATION_CENTER_CONTROLLER();
        INSTANCE = live_animation_center_controller;
        live_animation_center_controller.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_ANIMATION_CENTER_CONTROLLER() {
        super("live_animation_center_controller", "直播动画中心管理器", new LiveAnimationRuleConfig(), new LiveAnimationRuleConfig());
    }
}
