package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LIVE_KEYBOARD_STRATEGY extends SSettingKey<Integer> {
    public static final LIVE_KEYBOARD_STRATEGY INSTANCE = new LIVE_KEYBOARD_STRATEGY();

    public LIVE_KEYBOARD_STRATEGY() {
        super("ttlive_keyboard_stratgy_version", "键盘策略的开关", 1, 1);
    }
}
