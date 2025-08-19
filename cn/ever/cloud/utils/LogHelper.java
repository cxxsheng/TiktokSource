package cn.ever.cloud.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LogHelper {
    public static final LogHelper INSTANCE = new LogHelper();
    public static ILogger logger = DefaultLoggerImpl.INSTANCE;
    public static int logLevel = 2;

    public interface ILogger {
        void print(int i, String str, String str2);
    }

    public static /* synthetic */ void getLogLevel$annotations() {
    }

    public final void setLogLevel(int i) {
        logLevel = i;
    }

    public final void setLogger(ILogger impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        logger = impl;
    }

    public final void d(String tag, String msg) {
        ILogger iLogger;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (logLevel <= 3 && (iLogger = logger) != null) {
            iLogger.print(3, tag, msg);
        }
    }

    public final void e(String tag, String msg) {
        ILogger iLogger;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (logLevel <= 6 && (iLogger = logger) != null) {
            iLogger.print(6, tag, msg);
        }
    }

    public final void i(String tag, String msg) {
        ILogger iLogger;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (logLevel <= 4 && (iLogger = logger) != null) {
            iLogger.print(4, tag, msg);
        }
    }

    public final void v(String tag, String msg) {
        ILogger iLogger;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (logLevel <= 2 && (iLogger = logger) != null) {
            iLogger.print(2, tag, msg);
        }
    }

    public final void w(String tag, String msg) {
        ILogger iLogger;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (logLevel <= 5 && (iLogger = logger) != null) {
            iLogger.print(5, tag, msg);
        }
    }
}
