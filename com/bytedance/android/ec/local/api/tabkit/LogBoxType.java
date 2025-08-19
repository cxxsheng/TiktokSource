package com.bytedance.android.ec.local.api.tabkit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LogBoxType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogBoxType[] $VALUES;
    public static final LogBoxType POPUP_TYPE_ERROR;
    public static final LogBoxType POPUP_TYPE_NOTICE;
    public static final LogBoxType POPUP_TYPE_WARNNING;

    public static EnumEntries<LogBoxType> getEntries() {
        return $ENTRIES;
    }

    public static LogBoxType[] values() {
        return (LogBoxType[]) $VALUES.clone();
    }

    static {
        LogBoxType logBoxType = new LogBoxType("POPUP_TYPE_ERROR", 0);
        POPUP_TYPE_ERROR = logBoxType;
        LogBoxType logBoxType2 = new LogBoxType("POPUP_TYPE_WARNNING", 1);
        POPUP_TYPE_WARNNING = logBoxType2;
        LogBoxType logBoxType3 = new LogBoxType("POPUP_TYPE_NOTICE", 2);
        POPUP_TYPE_NOTICE = logBoxType3;
        LogBoxType[] logBoxTypeArr = {logBoxType, logBoxType2, logBoxType3};
        $VALUES = logBoxTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logBoxTypeArr);
    }

    public static LogBoxType valueOf(String str) {
        return (LogBoxType) Enum.valueOf(LogBoxType.class, str);
    }

    public LogBoxType(String str, int i) {
    }
}
