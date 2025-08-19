package com.bytedance.android.livesdk.config;

/* loaded from: classes34.dex */
public final class LINK_INTERCEPT_DISPOSED_ROOMS extends SSettingKey<Boolean> {
    public static final LINK_INTERCEPT_DISPOSED_ROOMS INSTANCE = new LINK_INTERCEPT_DISPOSED_ROOMS();

    /* JADX WARN: Illegal instructions before constructor call */
    public LINK_INTERCEPT_DISPOSED_ROOMS() {
        Boolean bool = Boolean.TRUE;
        super("link_intercept_disposed_rooms", "拦截已停止的房间的连麦初始化过程（风险控制用）", bool, bool);
    }
}
