package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_KTV_SETTING_PLAY_PANEL_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_KTV_SETTING_PLAY_PANEL_ENABLE INSTANCE = new LIVE_KTV_SETTING_PLAY_PANEL_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_SETTING_PLAY_PANEL_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_ktv_setting_play_panel_enable", "语音ktv设置面板是否支持展示玩法入口", bool, bool);
    }
}
