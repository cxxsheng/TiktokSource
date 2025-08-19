package com.bytedance.android.live.profit.lottery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class LotteryTempStatusStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LotteryTempStatusStrategy[] $VALUES;
    public static final LotteryTempStatusStrategy STRATEGY_BEHAVIOR;
    public static final LotteryTempStatusStrategy STRATEGY_COUNT_DOWN;
    public static final LotteryTempStatusStrategy STRATEGY_ENTER;
    public static final LotteryTempStatusStrategy STRATEGY_HOST;
    public static final LotteryTempStatusStrategy STRATEGY_INTEREST;
    public static final LotteryTempStatusStrategy STRATEGY_PARTICIPATION_SURGE;
    public static final LotteryTempStatusStrategy STRATEGY_SINGLE_PLAY;
    public final int strategyNum;

    public static EnumEntries<LotteryTempStatusStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getStrategyNum() {
        return this.strategyNum;
    }

    public static LotteryTempStatusStrategy[] values() {
        return (LotteryTempStatusStrategy[]) $VALUES.clone();
    }

    static {
        LotteryTempStatusStrategy lotteryTempStatusStrategy = new LotteryTempStatusStrategy("STRATEGY_SINGLE_PLAY", 0, 1);
        STRATEGY_SINGLE_PLAY = lotteryTempStatusStrategy;
        LotteryTempStatusStrategy lotteryTempStatusStrategy2 = new LotteryTempStatusStrategy("STRATEGY_PARTICIPATION_SURGE", 1, 2);
        STRATEGY_PARTICIPATION_SURGE = lotteryTempStatusStrategy2;
        LotteryTempStatusStrategy lotteryTempStatusStrategy3 = new LotteryTempStatusStrategy("STRATEGY_COUNT_DOWN", 2, 3);
        STRATEGY_COUNT_DOWN = lotteryTempStatusStrategy3;
        LotteryTempStatusStrategy lotteryTempStatusStrategy4 = new LotteryTempStatusStrategy("STRATEGY_HOST", 3, 4);
        STRATEGY_HOST = lotteryTempStatusStrategy4;
        LotteryTempStatusStrategy lotteryTempStatusStrategy5 = new LotteryTempStatusStrategy("STRATEGY_ENTER", 4, 5);
        STRATEGY_ENTER = lotteryTempStatusStrategy5;
        LotteryTempStatusStrategy lotteryTempStatusStrategy6 = new LotteryTempStatusStrategy("STRATEGY_INTEREST", 5, 6);
        STRATEGY_INTEREST = lotteryTempStatusStrategy6;
        LotteryTempStatusStrategy lotteryTempStatusStrategy7 = new LotteryTempStatusStrategy("STRATEGY_BEHAVIOR", 6, 7);
        STRATEGY_BEHAVIOR = lotteryTempStatusStrategy7;
        LotteryTempStatusStrategy[] lotteryTempStatusStrategyArr = {lotteryTempStatusStrategy, lotteryTempStatusStrategy2, lotteryTempStatusStrategy3, lotteryTempStatusStrategy4, lotteryTempStatusStrategy5, lotteryTempStatusStrategy6, lotteryTempStatusStrategy7};
        $VALUES = lotteryTempStatusStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lotteryTempStatusStrategyArr);
    }

    public static LotteryTempStatusStrategy valueOf(String str) {
        return (LotteryTempStatusStrategy) Enum.valueOf(LotteryTempStatusStrategy.class, str);
    }

    public LotteryTempStatusStrategy(String str, int i, int i2) {
        this.strategyNum = i2;
    }
}
