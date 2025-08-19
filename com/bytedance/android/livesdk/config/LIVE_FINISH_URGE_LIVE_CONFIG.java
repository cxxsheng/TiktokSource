package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.chatroom.model.LiveFinshUrgeLiveConfig;

/* loaded from: classes16.dex */
public final class LIVE_FINISH_URGE_LIVE_CONFIG extends SSettingKey<LiveFinshUrgeLiveConfig> {
    public static final LIVE_FINISH_URGE_LIVE_CONFIG INSTANCE = new LIVE_FINISH_URGE_LIVE_CONFIG();

    public LIVE_FINISH_URGE_LIVE_CONFIG() {
        super("live_finish_urge_live_config", "关播页求开播功能开关", new LiveFinshUrgeLiveConfig(), new LiveFinshUrgeLiveConfig());
    }
}
