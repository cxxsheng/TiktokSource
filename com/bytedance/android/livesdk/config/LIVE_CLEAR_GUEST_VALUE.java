package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_CLEAR_GUEST_VALUE extends SSettingKey<Boolean> {
    public static final LIVE_CLEAR_GUEST_VALUE INSTANCE = new LIVE_CLEAR_GUEST_VALUE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CLEAR_GUEST_VALUE() {
        Boolean bool = Boolean.FALSE;
        super("live_interact_keep_gift_value_after_leave_mic", "清空嘉宾计值实验入口", bool, bool);
    }
}
