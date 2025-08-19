package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_RETRY_ENTER_ROOM extends SSettingKey<RetryEnterRoomConfig> {
    public static final LIVE_RETRY_ENTER_ROOM INSTANCE = new LIVE_RETRY_ENTER_ROOM();

    public LIVE_RETRY_ENTER_ROOM() {
        super("live_retry_enter_room", "进房重试", new RetryEnterRoomConfig(), new RetryEnterRoomConfig());
    }
}
