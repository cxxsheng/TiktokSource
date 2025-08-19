package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_LINK_UI_FIRST_FRAME_OPT extends SSettingKey<MultiLinkFirstFrameOptConfig> {
    public static final LIVE_MULTI_LINK_UI_FIRST_FRAME_OPT INSTANCE = new LIVE_MULTI_LINK_UI_FIRST_FRAME_OPT();

    public LIVE_MULTI_LINK_UI_FIRST_FRAME_OPT() {
        super("live_multi_link_first_frame_opt", "是否支持多人场景内流首帧加载优化", new MultiLinkFirstFrameOptConfig(), new MultiLinkFirstFrameOptConfig());
    }
}
