package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes52.dex */
public final class VIDEO_TALK_REMEMBER_CAMERA extends SettingKey<Boolean> {
    public static final VIDEO_TALK_REMEMBER_CAMERA INSTANCE = new VIDEO_TALK_REMEMBER_CAMERA();

    /* JADX WARN: Illegal instructions before constructor call */
    public VIDEO_TALK_REMEMBER_CAMERA() {
        Boolean bool = Boolean.TRUE;
        super("big_party_remember_camera", "是否记住开启摄像头状态", bool, bool);
    }
}
