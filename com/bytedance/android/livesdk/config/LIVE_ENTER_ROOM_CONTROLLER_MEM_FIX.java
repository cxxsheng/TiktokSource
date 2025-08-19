package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ENTER_ROOM_CONTROLLER_MEM_FIX extends SSettingKey<Boolean> {
    public static final LIVE_ENTER_ROOM_CONTROLLER_MEM_FIX INSTANCE = new LIVE_ENTER_ROOM_CONTROLLER_MEM_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENTER_ROOM_CONTROLLER_MEM_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_enter_room_comtroller_mem_fix", "进房controller内存泄露修复", bool, bool);
    }
}
