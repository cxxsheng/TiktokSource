package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_SEEK_GESTURE_FOR_PLAY_BACK_ONLY extends SSettingKey<Boolean> {
    public static final LIVE_SEEK_GESTURE_FOR_PLAY_BACK_ONLY INSTANCE = new LIVE_SEEK_GESTURE_FOR_PLAY_BACK_ONLY();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SEEK_GESTURE_FOR_PLAY_BACK_ONLY() {
        Boolean bool = Boolean.TRUE;
        super("live_seek_gesture_for_play_back_only", "只有实时回放直播打开手势seek", bool, bool);
    }
}
