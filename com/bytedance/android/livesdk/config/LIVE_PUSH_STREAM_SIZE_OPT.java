package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_PUSH_STREAM_SIZE_OPT extends SSettingKey<Boolean> {
    public static final LIVE_PUSH_STREAM_SIZE_OPT INSTANCE = new LIVE_PUSH_STREAM_SIZE_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PUSH_STREAM_SIZE_OPT() {
        Boolean bool = Boolean.FALSE;
        super("live_push_stream_size_opt", "推流尺寸优化", bool, bool, true);
    }
}
