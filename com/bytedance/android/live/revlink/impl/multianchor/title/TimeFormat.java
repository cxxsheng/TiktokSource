package com.bytedance.android.live.revlink.impl.multianchor.title;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TimeFormat {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TimeFormat[] $VALUES;
    public static final TimeFormat TIME_MM_SS;
    public static final TimeFormat TIME_S;

    public static EnumEntries<TimeFormat> getEntries() {
        return $ENTRIES;
    }

    public static TimeFormat[] values() {
        return (TimeFormat[]) $VALUES.clone();
    }

    static {
        TimeFormat timeFormat = new TimeFormat("TIME_S", 0);
        TIME_S = timeFormat;
        TimeFormat timeFormat2 = new TimeFormat("TIME_MM_SS", 1);
        TIME_MM_SS = timeFormat2;
        TimeFormat[] timeFormatArr = {timeFormat, timeFormat2};
        $VALUES = timeFormatArr;
        $ENTRIES = EnumEntriesKt.enumEntries(timeFormatArr);
    }

    public static TimeFormat valueOf(String str) {
        return (TimeFormat) Enum.valueOf(TimeFormat.class, str);
    }

    public TimeFormat(String str, int i) {
    }
}
