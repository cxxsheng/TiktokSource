package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_KTV_ANCHOR_CAMERA_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_KTV_ANCHOR_CAMERA_ENABLE INSTANCE = new LIVE_KTV_ANCHOR_CAMERA_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_ANCHOR_CAMERA_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("ktv_enable_open_camera", "KTV主播是否支持摄像头能力端上开关", bool, bool);
    }
}
