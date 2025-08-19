package com.bytedance.android.live.initialize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class WTOThreadWorkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WTOThreadWorkType[] $VALUES;
    public static final WTOThreadWorkType CPU_FIXED = new WTOThreadWorkType("CPU_FIXED", 0, "CPU_FIXED");
    public static final WTOThreadWorkType IO = new WTOThreadWorkType("IO", 1, "IO");
    public static final WTOThreadWorkType TIME_CLOCK = new WTOThreadWorkType("TIME_CLOCK", 2, "TIME_CLOCK");
    public final String tag;

    public static final /* synthetic */ WTOThreadWorkType[] $values() {
        return new WTOThreadWorkType[]{CPU_FIXED, IO, TIME_CLOCK};
    }

    public static EnumEntries<WTOThreadWorkType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static WTOThreadWorkType[] values() {
        return (WTOThreadWorkType[]) $VALUES.clone();
    }

    static {
        WTOThreadWorkType[] wTOThreadWorkTypeArr$values = $values();
        $VALUES = wTOThreadWorkTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(wTOThreadWorkTypeArr$values);
    }

    public static WTOThreadWorkType valueOf(String str) {
        return (WTOThreadWorkType) Enum.valueOf(WTOThreadWorkType.class, str);
    }

    public WTOThreadWorkType(String str, int i, String str2) {
        this.tag = str2;
    }
}
