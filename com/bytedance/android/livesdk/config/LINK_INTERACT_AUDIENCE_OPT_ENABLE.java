package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LINK_INTERACT_AUDIENCE_OPT_ENABLE extends SSettingKey<Boolean> {
    public static final LINK_INTERACT_AUDIENCE_OPT_ENABLE INSTANCE = new LINK_INTERACT_AUDIENCE_OPT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LINK_INTERACT_AUDIENCE_OPT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("link_interact_audience_opt_enable", "是否开启观众连线异常处理", bool, bool);
    }
}
