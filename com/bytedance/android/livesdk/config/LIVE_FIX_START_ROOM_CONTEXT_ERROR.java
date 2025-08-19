package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_FIX_START_ROOM_CONTEXT_ERROR extends SSettingKey<Boolean> {
    public static final LIVE_FIX_START_ROOM_CONTEXT_ERROR INSTANCE = new LIVE_FIX_START_ROOM_CONTEXT_ERROR();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_FIX_START_ROOM_CONTEXT_ERROR() {
        Boolean bool = Boolean.FALSE;
        super("live_fix_start_room_context_error", "修复StartRoom时Context为null的问题", bool, bool, true);
    }
}
