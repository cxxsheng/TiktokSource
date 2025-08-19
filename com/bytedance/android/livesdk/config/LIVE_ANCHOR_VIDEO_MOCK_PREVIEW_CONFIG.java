package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.anchor.AnchorMockVideoPreviewConfig;

/* loaded from: classes25.dex */
public final class LIVE_ANCHOR_VIDEO_MOCK_PREVIEW_CONFIG extends SSettingKey<AnchorMockVideoPreviewConfig> {
    public static final LIVE_ANCHOR_VIDEO_MOCK_PREVIEW_CONFIG INSTANCE = new LIVE_ANCHOR_VIDEO_MOCK_PREVIEW_CONFIG();

    public LIVE_ANCHOR_VIDEO_MOCK_PREVIEW_CONFIG() {
        super("live_anchor_video_mock_preview_config", "开播页mock配置", new AnchorMockVideoPreviewConfig(), new AnchorMockVideoPreviewConfig());
    }
}
