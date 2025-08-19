package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdkapi.model.VideoDigitAvatarBgConfig;

/* loaded from: classes52.dex */
public final class LIVE_VIDEO_AVATAR_BG_CONFIG extends SSettingKey<VideoDigitAvatarBgConfig> {
    public static final LIVE_VIDEO_AVATAR_BG_CONFIG INSTANCE = new LIVE_VIDEO_AVATAR_BG_CONFIG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VIDEO_AVATAR_BG_CONFIG() {
        VideoDigitAvatarBgConfig.Companion companion = VideoDigitAvatarBgConfig.Companion;
        super("live_video_avatar_bg_config", "视频聊天室avatar虚拟形象背景图配置", companion.defaultInstance(), companion.defaultInstance());
    }
}
