package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LIVE_GIFT_CLOSE_ANCHOR_BLOCK_SWITCH extends SettingKey<Boolean> {
    public static final LIVE_GIFT_CLOSE_ANCHOR_BLOCK_SWITCH INSTANCE = new LIVE_GIFT_CLOSE_ANCHOR_BLOCK_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_GIFT_CLOSE_ANCHOR_BLOCK_SWITCH() {
        Boolean bool = Boolean.TRUE;
        super("live_gift_close_anchor_block_switch", "主播关闭送礼功能后拦截玩法入口点击", bool, bool);
    }
}
