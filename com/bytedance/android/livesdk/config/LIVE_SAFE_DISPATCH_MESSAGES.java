package com.bytedance.android.livesdk.config;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class LIVE_SAFE_DISPATCH_MESSAGES extends SSettingKey<List<? extends String>> {
    public static final LIVE_SAFE_DISPATCH_MESSAGES INSTANCE = new LIVE_SAFE_DISPATCH_MESSAGES();

    public LIVE_SAFE_DISPATCH_MESSAGES() {
        super("live_safe_dispatch_messages", "消息分发安全开关", new ArrayList(), new ArrayList());
    }
}
