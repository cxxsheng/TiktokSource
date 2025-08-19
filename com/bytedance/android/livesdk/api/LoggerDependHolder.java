package com.bytedance.android.livesdk.api;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LoggerDependHolder {
    public static ILoggerDepend LIZ;

    static {
        new LoggerDependHolder();
    }

    @JvmStatic
    public static final ILoggerDepend getLoggerDepend() {
        return LIZ;
    }

    @JvmStatic
    public static final void setLoggerDepend(ILoggerDepend loggerDepend) {
        Intrinsics.checkNotNullParameter(loggerDepend, "loggerDepend");
        LIZ = loggerDepend;
    }
}
