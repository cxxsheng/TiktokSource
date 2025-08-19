package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_TALK_ROOM_RANK_USER_SCORE extends SSettingKey<Boolean> {
    public static final LIVE_TALK_ROOM_RANK_USER_SCORE INSTANCE = new LIVE_TALK_ROOM_RANK_USER_SCORE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_TALK_ROOM_RANK_USER_SCORE() {
        Boolean bool = Boolean.TRUE;
        super("live_talk_room_rank_user_score", "直播聊天室申请列表按综合计值排序", bool, bool);
    }
}
