package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_INTERACT_EMOJI_DISABLE extends SettingKey<Boolean> {
    public static final LIVE_INTERACT_EMOJI_DISABLE INSTANCE = new LIVE_INTERACT_EMOJI_DISABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_INTERACT_EMOJI_DISABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_interact_emoji_disable", "聊天室是否禁止使用麦上表情", bool, bool);
    }
}
