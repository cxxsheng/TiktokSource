package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* loaded from: classes23.dex */
public final class AUDIENCE_PING_INTERVAL extends SSettingKey<Integer> {
    public static final AUDIENCE_PING_INTERVAL INSTANCE = new AUDIENCE_PING_INTERVAL();

    /* JADX WARN: Illegal instructions before constructor call */
    public AUDIENCE_PING_INTERVAL() {
        int i;
        if (LiveFlavorUtils.isDouyin) {
            i = 120;
        } else {
            i = 60;
        }
        super("audience_ping_interval", Integer.valueOf(i), "观众ping间隔");
    }
}
