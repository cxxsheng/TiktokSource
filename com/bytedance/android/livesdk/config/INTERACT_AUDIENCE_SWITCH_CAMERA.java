package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class INTERACT_AUDIENCE_SWITCH_CAMERA extends SSettingKey<Boolean> {
    public static final INTERACT_AUDIENCE_SWITCH_CAMERA INSTANCE = new INTERACT_AUDIENCE_SWITCH_CAMERA();

    /* JADX WARN: Illegal instructions before constructor call */
    public INTERACT_AUDIENCE_SWITCH_CAMERA() {
        Boolean bool = Boolean.TRUE;
        super("live_intimatechat_switch_camera_supported", "是否允许切换摄像头", bool, bool);
    }
}
