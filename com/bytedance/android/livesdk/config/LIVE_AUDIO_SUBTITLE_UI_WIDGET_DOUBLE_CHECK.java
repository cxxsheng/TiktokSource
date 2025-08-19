package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_AUDIO_SUBTITLE_UI_WIDGET_DOUBLE_CHECK extends SSettingKey<Boolean> {
    public static final LIVE_AUDIO_SUBTITLE_UI_WIDGET_DOUBLE_CHECK INSTANCE = new LIVE_AUDIO_SUBTITLE_UI_WIDGET_DOUBLE_CHECK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIO_SUBTITLE_UI_WIDGET_DOUBLE_CHECK() {
        Boolean bool = Boolean.TRUE;
        super("live_audio_subtitle_ui_widget_double_check", "进房后待LinkmicSubtitleUIWidget被加载后再触发一次字幕展示逻辑", bool, bool);
    }
}
