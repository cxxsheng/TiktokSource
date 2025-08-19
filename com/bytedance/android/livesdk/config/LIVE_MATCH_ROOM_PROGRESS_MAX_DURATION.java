package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_MATCH_ROOM_PROGRESS_MAX_DURATION extends SSettingKey<Long> {
    public static final LIVE_MATCH_ROOM_PROGRESS_MAX_DURATION INSTANCE = new LIVE_MATCH_ROOM_PROGRESS_MAX_DURATION();

    public LIVE_MATCH_ROOM_PROGRESS_MAX_DURATION() {
        super("live_match_room_progress_max_duration", "赛事直播进度条最大拖动范围ms", 10800000L, 10800000L);
    }
}
