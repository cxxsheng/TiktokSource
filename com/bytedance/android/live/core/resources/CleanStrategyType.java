package com.bytedance.android.live.core.resources;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CleanStrategyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CleanStrategyType[] $VALUES;
    public static final CleanStrategyType DEFAULT;
    public static final CleanStrategyType LRU;
    public final int value;

    public static EnumEntries<CleanStrategyType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CleanStrategyType[] values() {
        return (CleanStrategyType[]) $VALUES.clone();
    }

    static {
        CleanStrategyType cleanStrategyType = new CleanStrategyType("DEFAULT", 0, 0);
        DEFAULT = cleanStrategyType;
        CleanStrategyType cleanStrategyType2 = new CleanStrategyType("LRU", 1, 1);
        LRU = cleanStrategyType2;
        CleanStrategyType[] cleanStrategyTypeArr = {cleanStrategyType, cleanStrategyType2};
        $VALUES = cleanStrategyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cleanStrategyTypeArr);
    }

    public static CleanStrategyType valueOf(String str) {
        return (CleanStrategyType) Enum.valueOf(CleanStrategyType.class, str);
    }

    public CleanStrategyType(String str, int i, int i2) {
        this.value = i2;
    }
}
