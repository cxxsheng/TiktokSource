package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.chatroom.model.LivePreviewExitGuideConfig;

/* loaded from: classes16.dex */
public final class LIVE_CELL_CHANNEL_GUIDE_CONFIG extends SSettingKey<LivePreviewExitGuideConfig> {
    public static final LIVE_CELL_CHANNEL_GUIDE_CONFIG INSTANCE = new LIVE_CELL_CHANNEL_GUIDE_CONFIG();

    public LIVE_CELL_CHANNEL_GUIDE_CONFIG() {
        super("live_cell_channel_guide_config", "返回预览流直播tab引导button配置", new LivePreviewExitGuideConfig(), new LivePreviewExitGuideConfig());
    }
}
