package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_ROOM_BACKEND extends SSettingKey<BackendConfig> {
    public static final LIVE_ROOM_BACKEND INSTANCE = new LIVE_ROOM_BACKEND();

    public LIVE_ROOM_BACKEND() {
        super("live_backend_request_config", "进房增加backend业务总开关", new BackendConfig(), new BackendConfig());
    }
}
