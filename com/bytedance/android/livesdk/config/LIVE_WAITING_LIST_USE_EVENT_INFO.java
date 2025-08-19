package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_WAITING_LIST_USE_EVENT_INFO extends SSettingKey<Boolean> {
    public static final LIVE_WAITING_LIST_USE_EVENT_INFO INSTANCE = new LIVE_WAITING_LIST_USE_EVENT_INFO();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_WAITING_LIST_USE_EVENT_INFO() {
        Boolean bool = Boolean.TRUE;
        super("live_waiting_list_use_event_info", "直播多人的申请/邀请列表是否使用统一的event_info字段", bool, bool);
    }
}
