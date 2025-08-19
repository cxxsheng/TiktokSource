package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class INTERACT_ANCHOR_OPT_GROUP extends SettingKey<Integer> {
    public static final INTERACT_ANCHOR_OPT_GROUP INSTANCE = new INTERACT_ANCHOR_OPT_GROUP();

    public INTERACT_ANCHOR_OPT_GROUP() {
        super("live_enable_anchor_chat_opt_group", "双人聊主播端优化", 0, 0);
    }
}
