package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_ROOM_LOG_SERVICE_UPLOAD extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_LOG_SERVICE_UPLOAD INSTANCE = new LIVE_ROOM_LOG_SERVICE_UPLOAD();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_LOG_SERVICE_UPLOAD() {
        Boolean bool = Boolean.FALSE;
        super("live_room_log_service_upload", "RoomLogService上报", bool, bool);
    }
}
