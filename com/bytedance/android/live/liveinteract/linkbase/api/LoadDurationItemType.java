package com.bytedance.android.live.liveinteract.linkbase.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LoadDurationItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadDurationItemType[] $VALUES;
    public static final LoadDurationItemType LYNX_DYNAMIC_ITEM_TYPE;
    public static final LoadDurationItemType NONE_ITEM_TYPE;
    public final int value;

    public static EnumEntries<LoadDurationItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LoadDurationItemType[] values() {
        return (LoadDurationItemType[]) $VALUES.clone();
    }

    static {
        LoadDurationItemType loadDurationItemType = new LoadDurationItemType("NONE_ITEM_TYPE", 0, 0);
        NONE_ITEM_TYPE = loadDurationItemType;
        LoadDurationItemType loadDurationItemType2 = new LoadDurationItemType("LYNX_DYNAMIC_ITEM_TYPE", 1, 1);
        LYNX_DYNAMIC_ITEM_TYPE = loadDurationItemType2;
        LoadDurationItemType[] loadDurationItemTypeArr = {loadDurationItemType, loadDurationItemType2};
        $VALUES = loadDurationItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadDurationItemTypeArr);
    }

    public static LoadDurationItemType valueOf(String str) {
        return (LoadDurationItemType) Enum.valueOf(LoadDurationItemType.class, str);
    }

    public LoadDurationItemType(String str, int i, int i2) {
        this.value = i2;
    }
}
