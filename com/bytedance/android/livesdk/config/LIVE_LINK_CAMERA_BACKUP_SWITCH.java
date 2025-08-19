package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes52.dex */
public final class LIVE_LINK_CAMERA_BACKUP_SWITCH extends SettingKey<LiveLinkCameraBackUpConfig> {
    public static final LIVE_LINK_CAMERA_BACKUP_SWITCH INSTANCE = new LIVE_LINK_CAMERA_BACKUP_SWITCH();

    public LIVE_LINK_CAMERA_BACKUP_SWITCH() {
        super("link_link_camera_backup_switch", "多人场景嘉宾摄像头状态bad case兜底", new LiveLinkCameraBackUpConfig(), new LiveLinkCameraBackUpConfig());
    }
}
