package com.bytedance.android.live.initialize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class WTOThreadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WTOThreadType[] $VALUES;
    public final String tag;
    public static final WTOThreadType UIThread = new WTOThreadType("UIThread", 0, "UIThread");
    public static final WTOThreadType PeriodThread = new WTOThreadType("PeriodThread", 1, "PeriodThread");
    public static final WTOThreadType WorkerThread = new WTOThreadType("WorkerThread", 2, "WorkThread");

    public static final /* synthetic */ WTOThreadType[] $values() {
        return new WTOThreadType[]{UIThread, PeriodThread, WorkerThread};
    }

    public static EnumEntries<WTOThreadType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static WTOThreadType[] values() {
        return (WTOThreadType[]) $VALUES.clone();
    }

    static {
        WTOThreadType[] wTOThreadTypeArr$values = $values();
        $VALUES = wTOThreadTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(wTOThreadTypeArr$values);
    }

    public static WTOThreadType valueOf(String str) {
        return (WTOThreadType) Enum.valueOf(WTOThreadType.class, str);
    }

    public WTOThreadType(String str, int i, String str2) {
        this.tag = str2;
    }
}
