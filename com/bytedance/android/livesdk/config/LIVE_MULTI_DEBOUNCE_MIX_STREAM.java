package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_DEBOUNCE_MIX_STREAM extends SSettingKey<Boolean> {
    public static final LIVE_MULTI_DEBOUNCE_MIX_STREAM INSTANCE = new LIVE_MULTI_DEBOUNCE_MIX_STREAM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_DEBOUNCE_MIX_STREAM() {
        Boolean bool = Boolean.TRUE;
        super("live_multi_debounce_mix_stream", "debounce避免瞬时大量合流参数更新", bool, bool);
    }
}
