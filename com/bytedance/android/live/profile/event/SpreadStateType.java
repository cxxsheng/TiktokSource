package com.bytedance.android.live.profile.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class SpreadStateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SpreadStateType[] $VALUES;
    public static final SpreadStateType Close;
    public static final SpreadStateType Open;

    public static EnumEntries<SpreadStateType> getEntries() {
        return $ENTRIES;
    }

    public static SpreadStateType[] values() {
        return (SpreadStateType[]) $VALUES.clone();
    }

    static {
        SpreadStateType spreadStateType = new SpreadStateType("Close", 0);
        Close = spreadStateType;
        SpreadStateType spreadStateType2 = new SpreadStateType("Open", 1);
        Open = spreadStateType2;
        SpreadStateType[] spreadStateTypeArr = {spreadStateType, spreadStateType2};
        $VALUES = spreadStateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(spreadStateTypeArr);
    }

    public static SpreadStateType valueOf(String str) {
        return (SpreadStateType) Enum.valueOf(SpreadStateType.class, str);
    }

    public SpreadStateType(String str, int i) {
    }
}
