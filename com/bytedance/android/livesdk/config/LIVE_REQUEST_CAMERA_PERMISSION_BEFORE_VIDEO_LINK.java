package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_REQUEST_CAMERA_PERMISSION_BEFORE_VIDEO_LINK extends SettingKey<Boolean> {
    public static final LIVE_REQUEST_CAMERA_PERMISSION_BEFORE_VIDEO_LINK INSTANCE = new LIVE_REQUEST_CAMERA_PERMISSION_BEFORE_VIDEO_LINK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_REQUEST_CAMERA_PERMISSION_BEFORE_VIDEO_LINK() {
        Boolean bool = Boolean.FALSE;
        super("live_request_camera_permission_before_video_link", "视频上麦是否前置申请相机权限", bool, bool);
    }
}
