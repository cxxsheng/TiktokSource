package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_CHAT_CHANNEL_GIFT_BLOCK_FIX extends SettingKey<Boolean> {
    public static final LIVE_CHAT_CHANNEL_GIFT_BLOCK_FIX INSTANCE = new LIVE_CHAT_CHANNEL_GIFT_BLOCK_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CHAT_CHANNEL_GIFT_BLOCK_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_chat_channel_gift_block_fix", "修复聊天频道横屏切竖屏时没有屏蔽礼物特效的问题", bool, bool);
    }
}
