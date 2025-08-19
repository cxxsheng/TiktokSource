package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_KTV_RETRY_COUNT extends SSettingKey<Integer> {
    public static final LIVE_KTV_RETRY_COUNT INSTANCE = new LIVE_KTV_RETRY_COUNT();

    public LIVE_KTV_RETRY_COUNT() {
        super("live_ktv_retry_delay", "ktv重试次数", 3, 3);
    }
}
