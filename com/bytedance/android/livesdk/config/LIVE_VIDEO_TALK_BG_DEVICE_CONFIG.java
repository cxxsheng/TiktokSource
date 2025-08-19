package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdkapi.model.VideoTalkBgDeviceConfig;

/* loaded from: classes8.dex */
public final class LIVE_VIDEO_TALK_BG_DEVICE_CONFIG extends SSettingKey<VideoTalkBgDeviceConfig> {
    public static final LIVE_VIDEO_TALK_BG_DEVICE_CONFIG INSTANCE = new LIVE_VIDEO_TALK_BG_DEVICE_CONFIG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VIDEO_TALK_BG_DEVICE_CONFIG() {
        VideoTalkBgDeviceConfig.Companion companion = VideoTalkBgDeviceConfig.Companion;
        super("live_video_talk_bg_device_config", "视频聊天室静态背景降级机型打分", companion.defaultConfig(), companion.defaultConfig());
    }
}
