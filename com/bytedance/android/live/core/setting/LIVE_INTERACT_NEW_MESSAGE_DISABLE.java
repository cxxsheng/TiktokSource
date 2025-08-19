package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_INTERACT_NEW_MESSAGE_DISABLE extends SSettingKey<Boolean> {
    public static final LIVE_INTERACT_NEW_MESSAGE_DISABLE INSTANCE = new LIVE_INTERACT_NEW_MESSAGE_DISABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_INTERACT_NEW_MESSAGE_DISABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_interact_new_message_disable", "连麦接入新消息开关", bool, bool);
    }
}
