package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_SWITCH_SCENE_IF_CREATE_TEAMFIGHT_FAILED extends SSettingKey<Boolean> {
    public static final LIVE_SWITCH_SCENE_IF_CREATE_TEAMFIGHT_FAILED INSTANCE = new LIVE_SWITCH_SCENE_IF_CREATE_TEAMFIGHT_FAILED();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SWITCH_SCENE_IF_CREATE_TEAMFIGHT_FAILED() {
        Boolean bool = Boolean.FALSE;
        super("live_switch_scene_if_create_teamfight_failed", "创建团战失败后是否需要switch_scene兜底", bool, bool);
    }
}
