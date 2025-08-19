package com.bytedance.android.live.initialize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WTOPriorityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WTOPriorityType[] $VALUES;
    public final String tag;
    public static final WTOPriorityType NOW = new WTOPriorityType("NOW", 0, "NOW");
    public static final WTOPriorityType SCHEDULE = new WTOPriorityType("SCHEDULE", 1, "SCHEDULE");
    public static final WTOPriorityType PARSE = new WTOPriorityType("PARSE", 2, "PARSE");
    public static final WTOPriorityType BACKGROUND = new WTOPriorityType("BACKGROUND", 3, "BACKGROUND");

    public static final /* synthetic */ WTOPriorityType[] $values() {
        return new WTOPriorityType[]{NOW, SCHEDULE, PARSE, BACKGROUND};
    }

    public static EnumEntries<WTOPriorityType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static WTOPriorityType[] values() {
        return (WTOPriorityType[]) $VALUES.clone();
    }

    static {
        WTOPriorityType[] wTOPriorityTypeArr$values = $values();
        $VALUES = wTOPriorityTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(wTOPriorityTypeArr$values);
    }

    public static WTOPriorityType valueOf(String str) {
        return (WTOPriorityType) Enum.valueOf(WTOPriorityType.class, str);
    }

    public WTOPriorityType(String str, int i, String str2) {
        this.tag = str2;
    }
}
