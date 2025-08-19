package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_DISABLE_ENTER_ACHOR_IDENTITY_PARAM extends SSettingKey<Boolean> {
    public static final LIVE_DISABLE_ENTER_ACHOR_IDENTITY_PARAM INSTANCE = new LIVE_DISABLE_ENTER_ACHOR_IDENTITY_PARAM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_DISABLE_ENTER_ACHOR_IDENTITY_PARAM() {
        Boolean bool = Boolean.FALSE;
        super("live_disable_enter_anchor_identity_param", "关闭进房接口的anchor_identity参数透传", bool, bool);
    }
}
