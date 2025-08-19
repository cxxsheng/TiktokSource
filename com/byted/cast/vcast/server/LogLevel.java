package com.byted.cast.vcast.server;

/* loaded from: classes43.dex */
public enum LogLevel {
    LL_UNKNOWN,
    LL_DEFAULT,
    LL_VERBOSE,
    LL_DEBUG,
    LL_INFO,
    LL_WARN,
    LL_ERROR,
    LL_FATAL,
    LL_SILENT;

    public static LogLevel getLevel(int i) {
        LogLevel[] logLevelArrValues = values();
        if (i < logLevelArrValues.length && i >= 0) {
            return logLevelArrValues[i];
        }
        return null;
    }
}
