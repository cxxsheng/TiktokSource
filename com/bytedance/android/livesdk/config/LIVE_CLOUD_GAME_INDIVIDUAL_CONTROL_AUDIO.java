package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_CLOUD_GAME_INDIVIDUAL_CONTROL_AUDIO extends SSettingKey<Boolean> {
    public static final LIVE_CLOUD_GAME_INDIVIDUAL_CONTROL_AUDIO INSTANCE = new LIVE_CLOUD_GAME_INDIVIDUAL_CONTROL_AUDIO();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CLOUD_GAME_INDIVIDUAL_CONTROL_AUDIO() {
        Boolean bool = Boolean.TRUE;
        super("live_cloud_game_individual_control_audio", "云游戏场景是否能单独控制直播声音的开关", bool, bool);
    }
}
