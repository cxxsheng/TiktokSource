package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_TRACE_DECODE_ERROR_MAX_COUNT extends SSettingKey<Integer> {
    public static final LIVE_TRACE_DECODE_ERROR_MAX_COUNT INSTANCE = new LIVE_TRACE_DECODE_ERROR_MAX_COUNT();

    public LIVE_TRACE_DECODE_ERROR_MAX_COUNT() {
        super("live_trace_decode_error_max_count", "消息Trace解析失败上报数量限制", 15, 15);
    }
}
