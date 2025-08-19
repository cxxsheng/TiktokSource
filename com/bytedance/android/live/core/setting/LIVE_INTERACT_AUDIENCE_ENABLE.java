package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_INTERACT_AUDIENCE_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_INTERACT_AUDIENCE_ENABLE INSTANCE = new LIVE_INTERACT_AUDIENCE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_INTERACT_AUDIENCE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_interact_audience_enable", "抖音观众连线入口", bool, bool);
    }
}
