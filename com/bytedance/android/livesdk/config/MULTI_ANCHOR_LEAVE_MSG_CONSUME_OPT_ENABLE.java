package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class MULTI_ANCHOR_LEAVE_MSG_CONSUME_OPT_ENABLE extends SSettingKey<Boolean> {
    public static final MULTI_ANCHOR_LEAVE_MSG_CONSUME_OPT_ENABLE INSTANCE = new MULTI_ANCHOR_LEAVE_MSG_CONSUME_OPT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_ANCHOR_LEAVE_MSG_CONSUME_OPT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("multi_anchor_leave_msg_opt_enable", "多人主播连线消费leave消息不请求list", bool, bool);
    }
}
