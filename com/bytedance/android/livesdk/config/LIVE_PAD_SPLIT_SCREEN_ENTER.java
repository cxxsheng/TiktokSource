package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_PAD_SPLIT_SCREEN_ENTER extends SSettingKey<Boolean> {
    public static final LIVE_PAD_SPLIT_SCREEN_ENTER INSTANCE = new LIVE_PAD_SPLIT_SCREEN_ENTER();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PAD_SPLIT_SCREEN_ENTER() {
        Boolean bool = Boolean.TRUE;
        super("live_pad_split_screen_enter", "pad分屏进房拦截功能", bool, bool);
    }
}
