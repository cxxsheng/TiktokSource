package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY INSTANCE = new LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_shorttouch_term_strategy", "短触临态策略展示开关", bool, bool, false);
    }
}
