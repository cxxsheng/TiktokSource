package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ItemDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemDataType[] $VALUES;
    public static final ItemDataType NORMAL_ITEM = new ItemDataType("NORMAL_ITEM", 0);
    public static final ItemDataType MOSTLY_USED_HEADER = new ItemDataType("MOSTLY_USED_HEADER", 1);
    public static final ItemDataType BOTTOM_LOADING = new ItemDataType("BOTTOM_LOADING", 2);
    public static final ItemDataType BOTTOM_SEARCH_GUIDE = new ItemDataType("BOTTOM_SEARCH_GUIDE", 3);

    public static final /* synthetic */ ItemDataType[] $values() {
        return new ItemDataType[]{NORMAL_ITEM, MOSTLY_USED_HEADER, BOTTOM_LOADING, BOTTOM_SEARCH_GUIDE};
    }

    public static EnumEntries<ItemDataType> getEntries() {
        return $ENTRIES;
    }

    public static ItemDataType[] values() {
        return (ItemDataType[]) $VALUES.clone();
    }

    static {
        ItemDataType[] itemDataTypeArr$values = $values();
        $VALUES = itemDataTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(itemDataTypeArr$values);
    }

    public static ItemDataType valueOf(String str) {
        return (ItemDataType) Enum.valueOf(ItemDataType.class, str);
    }

    public ItemDataType(String str, int i) {
    }
}
