package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class VIDEO_KTV_UPDATE_RTC_PARAM_WHEN_SWITCH_CAMERA extends SettingKey<Boolean> {
    public static final VIDEO_KTV_UPDATE_RTC_PARAM_WHEN_SWITCH_CAMERA INSTANCE = new VIDEO_KTV_UPDATE_RTC_PARAM_WHEN_SWITCH_CAMERA();

    /* JADX WARN: Illegal instructions before constructor call */
    public VIDEO_KTV_UPDATE_RTC_PARAM_WHEN_SWITCH_CAMERA() {
        Boolean bool = Boolean.TRUE;
        super("video_ktv_update_rtc_param_when_switch_camera", "视频KTV是否在切换视频上麦时更新RTC参数", bool, bool);
    }
}
