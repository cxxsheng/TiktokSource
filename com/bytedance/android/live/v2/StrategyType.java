package com.bytedance.android.live.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class StrategyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrategyType[] $VALUES;
    public static final StrategyType ControlGroup;
    public static final StrategyType ExperimentalGroup;
    public static final StrategyType Online;
    public final long value;

    public static EnumEntries<StrategyType> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static StrategyType[] values() {
        return (StrategyType[]) $VALUES.clone();
    }

    static {
        StrategyType strategyType = new StrategyType("Online", 0, 1L);
        Online = strategyType;
        StrategyType strategyType2 = new StrategyType("ControlGroup", 1, 2L);
        ControlGroup = strategyType2;
        StrategyType strategyType3 = new StrategyType("ExperimentalGroup", 2, 3L);
        ExperimentalGroup = strategyType3;
        StrategyType[] strategyTypeArr = {strategyType, strategyType2, strategyType3};
        $VALUES = strategyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(strategyTypeArr);
    }

    public static StrategyType valueOf(String str) {
        return (StrategyType) Enum.valueOf(StrategyType.class, str);
    }

    public StrategyType(String str, int i, long j) {
        this.value = j;
    }
}
