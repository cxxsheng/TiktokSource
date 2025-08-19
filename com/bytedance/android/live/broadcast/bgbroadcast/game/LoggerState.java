package com.bytedance.android.live.broadcast.bgbroadcast.game;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoggerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoggerState[] $VALUES;
    public static final LoggerState PAUSED;
    public static final LoggerState RESET;
    public static final LoggerState STARTED;

    public static EnumEntries<LoggerState> getEntries() {
        return $ENTRIES;
    }

    public static LoggerState[] values() {
        return (LoggerState[]) $VALUES.clone();
    }

    static {
        LoggerState loggerState = new LoggerState("STARTED", 0);
        STARTED = loggerState;
        LoggerState loggerState2 = new LoggerState("PAUSED", 1);
        PAUSED = loggerState2;
        LoggerState loggerState3 = new LoggerState("RESET", 2);
        RESET = loggerState3;
        LoggerState[] loggerStateArr = {loggerState, loggerState2, loggerState3};
        $VALUES = loggerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loggerStateArr);
    }

    public static LoggerState valueOf(String str) {
        return (LoggerState) Enum.valueOf(LoggerState.class, str);
    }

    public LoggerState(String str, int i) {
    }
}
