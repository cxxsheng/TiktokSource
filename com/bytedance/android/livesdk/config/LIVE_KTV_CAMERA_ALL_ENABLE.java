package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_KTV_CAMERA_ALL_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_KTV_CAMERA_ALL_ENABLE INSTANCE = new LIVE_KTV_CAMERA_ALL_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_CAMERA_ALL_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("ktv_audience_enable_open_camera", "KTV摄像头全量开关", bool, bool);
    }
}
