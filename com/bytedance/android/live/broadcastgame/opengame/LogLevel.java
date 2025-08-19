package com.bytedance.android.live.broadcastgame.opengame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LogLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogLevel[] $VALUES;
    public static final LogLevel DEBUG;
    public static final LogLevel ERROR;
    public static final LogLevel INFO;
    public static final LogLevel WARNING;

    public static EnumEntries<LogLevel> getEntries() {
        return $ENTRIES;
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }

    static {
        LogLevel logLevel = new LogLevel("INFO", 0);
        INFO = logLevel;
        LogLevel logLevel2 = new LogLevel("DEBUG", 1);
        DEBUG = logLevel2;
        LogLevel logLevel3 = new LogLevel("WARNING", 2);
        WARNING = logLevel3;
        LogLevel logLevel4 = new LogLevel("ERROR", 3);
        ERROR = logLevel4;
        LogLevel[] logLevelArr = {logLevel, logLevel2, logLevel3, logLevel4};
        $VALUES = logLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logLevelArr);
    }

    public static LogLevel valueOf(String str) {
        return (LogLevel) Enum.valueOf(LogLevel.class, str);
    }

    public LogLevel(String str, int i) {
    }
}
