package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENABLE_ANCHOR_MUTE_SELF extends SSettingKey<Boolean> {
    public static final LIVE_ENABLE_ANCHOR_MUTE_SELF INSTANCE = new LIVE_ENABLE_ANCHOR_MUTE_SELF();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_ANCHOR_MUTE_SELF() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_anchor_mute_self", "主播是否允许静音自己", bool, bool);
    }
}
