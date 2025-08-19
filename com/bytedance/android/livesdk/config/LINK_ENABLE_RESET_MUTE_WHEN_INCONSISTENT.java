package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LINK_ENABLE_RESET_MUTE_WHEN_INCONSISTENT extends SSettingKey<Boolean> {
    public static final LINK_ENABLE_RESET_MUTE_WHEN_INCONSISTENT INSTANCE = new LINK_ENABLE_RESET_MUTE_WHEN_INCONSISTENT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LINK_ENABLE_RESET_MUTE_WHEN_INCONSISTENT() {
        Boolean bool = Boolean.TRUE;
        super("link_enable_reset_mute_when_inconsistent", "静音UI显示但实际未静音时闭麦自己", bool, bool);
    }
}
