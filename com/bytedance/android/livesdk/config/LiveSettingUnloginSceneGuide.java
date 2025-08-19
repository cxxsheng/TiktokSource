package com.bytedance.android.livesdk.config;

import X.C07LD;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* loaded from: classes34.dex */
public final class LiveSettingUnloginSceneGuide extends SSettingKey<C07LD> {
    public static final LiveSettingUnloginSceneGuide INSTANCE;

    static {
        LiveSettingUnloginSceneGuide liveSettingUnloginSceneGuide = new LiveSettingUnloginSceneGuide();
        INSTANCE = liveSettingUnloginSceneGuide;
        liveSettingUnloginSceneGuide.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    @JvmStatic
    public static final boolean alignNewPanelEnable() {
        return INSTANCE.getValue().LIZ();
    }

    @JvmStatic
    public static final int autoGuideLoginCount() {
        return INSTANCE.getValue().LIZIZ();
    }

    @JvmStatic
    public static final boolean autoGuideLoginEnable() {
        return INSTANCE.getValue().LIZJ();
    }

    @JvmStatic
    public static final int autoGuideLoginPlayTime() {
        return INSTANCE.getValue().LIZLLL();
    }

    @JvmStatic
    public static final List<String> autoGuideLoginPlayTitle() {
        return INSTANCE.getValue().LJ();
    }

    @JvmStatic
    public static final boolean clickJumpLoginEnable() {
        return INSTANCE.getValue().LJFF();
    }

    public LiveSettingUnloginSceneGuide() {
        super("live_unlogin_scene_guide_config", "未登录用户直播场景引导登录配置", new C07LD(), new C07LD());
    }
}
