package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_DISABLE_ANNIE_IM_USAGE_RELASE extends SSettingKey<Boolean> {
    public static final LIVE_DISABLE_ANNIE_IM_USAGE_RELASE INSTANCE = new LIVE_DISABLE_ANNIE_IM_USAGE_RELASE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_DISABLE_ANNIE_IM_USAGE_RELASE() {
        Boolean bool = Boolean.FALSE;
        super("ttlive_disable_annie_im_usage_release", "关闭annie 的release for im", bool, bool);
    }
}
