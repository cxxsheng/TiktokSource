package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class INTERCEPT_DISPOSED_ROOMS extends SSettingKey<Boolean> {
    public static final INTERCEPT_DISPOSED_ROOMS INSTANCE = new INTERCEPT_DISPOSED_ROOMS();

    /* JADX WARN: Illegal instructions before constructor call */
    public INTERCEPT_DISPOSED_ROOMS() {
        Boolean bool = Boolean.TRUE;
        super("intercept_disposed_rooms", "拦截已停止的房间的初始化过程（风险控制用）", bool, bool);
    }
}
