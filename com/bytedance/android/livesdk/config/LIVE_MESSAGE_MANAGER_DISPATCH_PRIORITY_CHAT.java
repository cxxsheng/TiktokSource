package com.bytedance.android.livesdk.config;

/* loaded from: classes27.dex */
public final class LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT extends SSettingKey<Boolean> {
    public static final LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT INSTANCE = new LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT() {
        Boolean bool = Boolean.FALSE;
        super("live_message_manager_dispatch_priority_chat", "MessageManager支持优先分发Chat消息", bool, bool);
    }
}
