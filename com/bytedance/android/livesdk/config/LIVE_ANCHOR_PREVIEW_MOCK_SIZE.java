package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.anchor.AnchorPreviewMockSize;

/* loaded from: classes40.dex */
public final class LIVE_ANCHOR_PREVIEW_MOCK_SIZE extends SSettingKey<AnchorPreviewMockSize> {
    public static final LIVE_ANCHOR_PREVIEW_MOCK_SIZE INSTANCE = new LIVE_ANCHOR_PREVIEW_MOCK_SIZE();

    public LIVE_ANCHOR_PREVIEW_MOCK_SIZE() {
        super("live_anchor_preview_mock_size", "开播页预览流mock大小配置", new AnchorPreviewMockSize(), new AnchorPreviewMockSize());
    }
}
