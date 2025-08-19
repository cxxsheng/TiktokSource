package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_REAL_TIME_PLAYBACK_SEEK_MIN_LIMIT extends SSettingKey<Long> {
    public static final LIVE_REAL_TIME_PLAYBACK_SEEK_MIN_LIMIT INSTANCE = new LIVE_REAL_TIME_PLAYBACK_SEEK_MIN_LIMIT();

    public LIVE_REAL_TIME_PLAYBACK_SEEK_MIN_LIMIT() {
        super("live_match_seek_min_limit", "普通直播时移最小值(秒)", 0L, 0L);
    }
}
