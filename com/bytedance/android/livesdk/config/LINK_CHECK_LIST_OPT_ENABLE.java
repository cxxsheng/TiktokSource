package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LINK_CHECK_LIST_OPT_ENABLE extends SSettingKey<Boolean> {
    public static final LINK_CHECK_LIST_OPT_ENABLE INSTANCE = new LINK_CHECK_LIST_OPT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LINK_CHECK_LIST_OPT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_check_linker_list_opt_enable", "check_linkers首次传参优化，默认开启", bool, bool);
    }
}
