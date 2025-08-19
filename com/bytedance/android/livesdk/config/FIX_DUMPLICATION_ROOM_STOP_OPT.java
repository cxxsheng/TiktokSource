package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class FIX_DUMPLICATION_ROOM_STOP_OPT extends SSettingKey<Boolean> {
    public static final FIX_DUMPLICATION_ROOM_STOP_OPT INSTANCE = new FIX_DUMPLICATION_ROOM_STOP_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public FIX_DUMPLICATION_ROOM_STOP_OPT() {
        Boolean bool = Boolean.FALSE;
        super("fix_dumplication_room_stop_opt", "优化直播兜底退房逻辑", bool, bool, true);
    }
}
