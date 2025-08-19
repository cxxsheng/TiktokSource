package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_KTV_CAMERA_PREVIEW_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_KTV_CAMERA_PREVIEW_ENABLE INSTANCE = new LIVE_KTV_CAMERA_PREVIEW_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_CAMERA_PREVIEW_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("ktv_video_preview_enable", "KTV摄像头预览流开关", bool, bool);
    }
}
