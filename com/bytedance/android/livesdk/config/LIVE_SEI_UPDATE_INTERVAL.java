package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_SEI_UPDATE_INTERVAL extends SSettingKey<Long> {
    public static final LIVE_SEI_UPDATE_INTERVAL INSTANCE = new LIVE_SEI_UPDATE_INTERVAL();

    public LIVE_SEI_UPDATE_INTERVAL() {
        super("live_sei_update_interval", "sei更新时长", 500L, 500L);
    }
}
