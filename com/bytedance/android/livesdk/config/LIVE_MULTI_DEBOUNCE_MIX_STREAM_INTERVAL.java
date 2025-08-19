package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_MULTI_DEBOUNCE_MIX_STREAM_INTERVAL extends SSettingKey<Long> {
    public static final LIVE_MULTI_DEBOUNCE_MIX_STREAM_INTERVAL INSTANCE = new LIVE_MULTI_DEBOUNCE_MIX_STREAM_INTERVAL();

    public LIVE_MULTI_DEBOUNCE_MIX_STREAM_INTERVAL() {
        super("live_multi_debounce_mix_stream_interval", "debounce避免瞬时大量合流参数更新【debounce时间，单位毫秒】", 300L, 300L);
    }
}
