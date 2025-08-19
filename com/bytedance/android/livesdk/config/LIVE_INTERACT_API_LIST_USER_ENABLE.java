package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_INTERACT_API_LIST_USER_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_INTERACT_API_LIST_USER_ENABLE INSTANCE = new LIVE_INTERACT_API_LIST_USER_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_INTERACT_API_LIST_USER_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_interact_api_list_enable", "观众连麦是否使用接口返回的listuser信息", bool, bool);
    }
}
