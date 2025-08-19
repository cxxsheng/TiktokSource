package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes52.dex */
public final class LIVE_ROOM_BATTLE_VIDEO_REMOTE_MUTE_FALLBACK extends SettingKey<Boolean> {
    public static final LIVE_ROOM_BATTLE_VIDEO_REMOTE_MUTE_FALLBACK INSTANCE = new LIVE_ROOM_BATTLE_VIDEO_REMOTE_MUTE_FALLBACK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_BATTLE_VIDEO_REMOTE_MUTE_FALLBACK() {
        Boolean bool = Boolean.TRUE;
        super("live_room_battle_video_remote_mute_fallback", "视频厅战兜底muteRemoteVideo false", bool, bool);
    }
}
