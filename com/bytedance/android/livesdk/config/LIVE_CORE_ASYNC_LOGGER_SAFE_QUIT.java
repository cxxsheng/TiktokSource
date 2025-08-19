package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_CORE_ASYNC_LOGGER_SAFE_QUIT extends SSettingKey<Boolean> {
    public static final LIVE_CORE_ASYNC_LOGGER_SAFE_QUIT INSTANCE = new LIVE_CORE_ASYNC_LOGGER_SAFE_QUIT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CORE_ASYNC_LOGGER_SAFE_QUIT() {
        Boolean bool = Boolean.FALSE;
        super("live_core_async_logger_safe_quit", "LiveCore日志上报线程是否安全退出", bool, bool);
    }
}
