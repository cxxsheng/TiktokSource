package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdkapi.model.AnchorVStreamPerfConfig;

/* loaded from: classes8.dex */
public final class LIVE_CORE_PERFORMANCE_CALLBACK_LOG extends SSettingKey<AnchorVStreamPerfConfig> {
    public static final LIVE_CORE_PERFORMANCE_CALLBACK_LOG INSTANCE = new LIVE_CORE_PERFORMANCE_CALLBACK_LOG();

    public LIVE_CORE_PERFORMANCE_CALLBACK_LOG() {
        super("live_anchor_video_stream_monitor", "LiveCore性能回调", new AnchorVStreamPerfConfig(), new AnchorVStreamPerfConfig(), true);
    }
}
