package com.bytedance.android.live.broadcast.alltoolbar.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class AllMoreItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AllMoreItemType[] $VALUES;
    public static final AllMoreItemType DIVIDER;
    public static final AllMoreItemType ITEM;
    public static final AllMoreItemType TITLE;

    public static EnumEntries<AllMoreItemType> getEntries() {
        return $ENTRIES;
    }

    public static AllMoreItemType[] values() {
        return (AllMoreItemType[]) $VALUES.clone();
    }

    static {
        AllMoreItemType allMoreItemType = new AllMoreItemType("TITLE", 0);
        TITLE = allMoreItemType;
        AllMoreItemType allMoreItemType2 = new AllMoreItemType("ITEM", 1);
        ITEM = allMoreItemType2;
        AllMoreItemType allMoreItemType3 = new AllMoreItemType("DIVIDER", 2);
        DIVIDER = allMoreItemType3;
        AllMoreItemType[] allMoreItemTypeArr = {allMoreItemType, allMoreItemType2, allMoreItemType3};
        $VALUES = allMoreItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(allMoreItemTypeArr);
    }

    public static AllMoreItemType valueOf(String str) {
        return (AllMoreItemType) Enum.valueOf(AllMoreItemType.class, str);
    }

    public AllMoreItemType(String str, int i) {
    }
}
