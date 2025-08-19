package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_KTV_CAMERA_CLIENT_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_KTV_CAMERA_CLIENT_ENABLE INSTANCE = new LIVE_KTV_CAMERA_CLIENT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_CAMERA_CLIENT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_ktv_camera_client_enable", "KTV摄像头端上开关", bool, bool);
    }
}
