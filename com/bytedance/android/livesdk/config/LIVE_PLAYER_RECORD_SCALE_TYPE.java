package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_PLAYER_RECORD_SCALE_TYPE extends SSettingKey<Boolean> {
    public static final LIVE_PLAYER_RECORD_SCALE_TYPE INSTANCE = new LIVE_PLAYER_RECORD_SCALE_TYPE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PLAYER_RECORD_SCALE_TYPE() {
        Boolean bool = Boolean.TRUE;
        super("live_player_screen_record_scale_type", "预览流录屏直播scaleType替换", bool, bool);
    }
}
