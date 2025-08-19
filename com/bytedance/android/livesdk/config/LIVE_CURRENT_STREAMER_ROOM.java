package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_CURRENT_STREAMER_ROOM extends SSettingKey<Boolean> {
    public static final LIVE_CURRENT_STREAMER_ROOM INSTANCE = new LIVE_CURRENT_STREAMER_ROOM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CURRENT_STREAMER_ROOM() {
        Boolean bool = Boolean.TRUE;
        super("live_current_streamer_room", "使用streamer room", bool, bool);
    }
}
