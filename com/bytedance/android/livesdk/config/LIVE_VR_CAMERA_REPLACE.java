package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_VR_CAMERA_REPLACE extends SSettingKey<Boolean> {
    public static final LIVE_VR_CAMERA_REPLACE INSTANCE = new LIVE_VR_CAMERA_REPLACE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VR_CAMERA_REPLACE() {
        Boolean bool = Boolean.TRUE;
        super("live_vr_camera_replace", "VR直播间副机位是否直接替换ContentType", bool, bool);
    }
}
