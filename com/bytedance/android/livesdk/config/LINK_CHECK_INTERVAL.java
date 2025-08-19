package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LINK_CHECK_INTERVAL extends SSettingKey<Integer> {
    public static final LINK_CHECK_INTERVAL INSTANCE = new LINK_CHECK_INTERVAL();

    public LINK_CHECK_INTERVAL() {
        super("live_check_linker_interval", "连线id上传轮训间隔", 20, 20);
    }
}
