package com.bytedance.android.livesdk.link.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class RandomMatchStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RandomMatchStrategy[] $VALUES;
    public static final RandomMatchStrategy LargeMatch;
    public static final RandomMatchStrategy Normal;
    public static final RandomMatchStrategy Unknown;

    public static EnumEntries<RandomMatchStrategy> getEntries() {
        return $ENTRIES;
    }

    public static RandomMatchStrategy[] values() {
        return (RandomMatchStrategy[]) $VALUES.clone();
    }

    static {
        RandomMatchStrategy randomMatchStrategy = new RandomMatchStrategy("Unknown", 0);
        Unknown = randomMatchStrategy;
        RandomMatchStrategy randomMatchStrategy2 = new RandomMatchStrategy("Normal", 1);
        Normal = randomMatchStrategy2;
        RandomMatchStrategy randomMatchStrategy3 = new RandomMatchStrategy("LargeMatch", 2);
        LargeMatch = randomMatchStrategy3;
        RandomMatchStrategy[] randomMatchStrategyArr = {randomMatchStrategy, randomMatchStrategy2, randomMatchStrategy3};
        $VALUES = randomMatchStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(randomMatchStrategyArr);
    }

    public static RandomMatchStrategy valueOf(String str) {
        return (RandomMatchStrategy) Enum.valueOf(RandomMatchStrategy.class, str);
    }

    public RandomMatchStrategy(String str, int i) {
    }
}
