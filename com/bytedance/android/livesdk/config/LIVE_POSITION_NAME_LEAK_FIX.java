package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_POSITION_NAME_LEAK_FIX extends SSettingKey<Boolean> {
    public static final LIVE_POSITION_NAME_LEAK_FIX INSTANCE = new LIVE_POSITION_NAME_LEAK_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_POSITION_NAME_LEAK_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_position_name_leak_fix", "修复麦位名内存泄漏，验证用户体验 @kongjie", bool, bool);
    }
}
