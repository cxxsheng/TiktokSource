package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_VIDEO_SELF_DISCIPLINE_STACK_MONITOR_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_VIDEO_SELF_DISCIPLINE_STACK_MONITOR_ENABLE INSTANCE = new LIVE_VIDEO_SELF_DISCIPLINE_STACK_MONITOR_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VIDEO_SELF_DISCIPLINE_STACK_MONITOR_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_video_self_discipline_stack_monitor_enable", "自律模式开启路径监听开关", bool, bool);
    }
}
