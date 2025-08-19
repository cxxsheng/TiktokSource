package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.anchor.AnchorMockVideoSizeConfig;

/* loaded from: classes25.dex */
public final class LIVE_ANCHOR_VIDEO_MOCK_SIZE_CONFIG extends SSettingKey<AnchorMockVideoSizeConfig> {
    public static final LIVE_ANCHOR_VIDEO_MOCK_SIZE_CONFIG INSTANCE = new LIVE_ANCHOR_VIDEO_MOCK_SIZE_CONFIG();

    public LIVE_ANCHOR_VIDEO_MOCK_SIZE_CONFIG() {
        super("live_anchor_video_mock_size_config", "mock视频宽高", new AnchorMockVideoSizeConfig(), new AnchorMockVideoSizeConfig());
    }
}
