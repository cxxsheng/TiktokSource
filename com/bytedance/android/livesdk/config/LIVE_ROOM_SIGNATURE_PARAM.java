package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_ROOM_SIGNATURE_PARAM extends SSettingKey<RoomSessionConfig> {
    public static final LIVE_ROOM_SIGNATURE_PARAM INSTANCE = new LIVE_ROOM_SIGNATURE_PARAM();

    public LIVE_ROOM_SIGNATURE_PARAM() {
        super("live_room_signature_param", "直播间请求添加房间公参", new RoomSessionConfig(), new RoomSessionConfig());
    }
}
