package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_AUDIENCE_OPEN_PANEL extends SSettingKey<Boolean> {
    public static final LIVE_AUDIENCE_OPEN_PANEL INSTANCE = new LIVE_AUDIENCE_OPEN_PANEL();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_AUDIENCE_OPEN_PANEL() {
        Boolean bool = Boolean.FALSE;
        super("live_audience_open_panel", "开启双人聊的时候是否展示开启面板", bool, bool);
    }
}
