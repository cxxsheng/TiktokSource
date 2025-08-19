package com.bytedance.android.livesdk.config;

/* loaded from: classes27.dex */
public final class LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS extends SSettingKey<Boolean> {
    public static final LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS INSTANCE = new LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS() {
        Boolean bool = Boolean.TRUE;
        super("live_messagev2_auto_remove_listeners", "是否自动remove listeners", bool, bool);
    }
}
