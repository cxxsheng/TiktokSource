package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_MESSAGE_DISPATCH_STOP_WHEN_SCROLL extends SettingKey<Boolean> {
    public static final LIVE_MESSAGE_DISPATCH_STOP_WHEN_SCROLL INSTANCE = new LIVE_MESSAGE_DISPATCH_STOP_WHEN_SCROLL();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MESSAGE_DISPATCH_STOP_WHEN_SCROLL() {
        Boolean bool = Boolean.FALSE;
        super("live_message_dispatch_stop_when_scroll", "上下滑停止消息分发", bool, bool);
    }
}
