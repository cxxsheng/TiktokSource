package com.bytedance.android.live.profit.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RedPacketTempStatusStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketTempStatusStrategy[] $VALUES;
    public static final RedPacketTempStatusStrategy STRATEGY_COUNT_DOWN;
    public static final RedPacketTempStatusStrategy STRATEGY_HOST;
    public static final RedPacketTempStatusStrategy STRATEGY_PARTICIPATION_SURGE;
    public static final RedPacketTempStatusStrategy STRATEGY_SINGLE_PLAY;
    public final int strategyNum;

    public static EnumEntries<RedPacketTempStatusStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getStrategyNum() {
        return this.strategyNum;
    }

    public static RedPacketTempStatusStrategy[] values() {
        return (RedPacketTempStatusStrategy[]) $VALUES.clone();
    }

    static {
        RedPacketTempStatusStrategy redPacketTempStatusStrategy = new RedPacketTempStatusStrategy("STRATEGY_SINGLE_PLAY", 0, 1);
        STRATEGY_SINGLE_PLAY = redPacketTempStatusStrategy;
        RedPacketTempStatusStrategy redPacketTempStatusStrategy2 = new RedPacketTempStatusStrategy("STRATEGY_PARTICIPATION_SURGE", 1, 2);
        STRATEGY_PARTICIPATION_SURGE = redPacketTempStatusStrategy2;
        RedPacketTempStatusStrategy redPacketTempStatusStrategy3 = new RedPacketTempStatusStrategy("STRATEGY_COUNT_DOWN", 2, 3);
        STRATEGY_COUNT_DOWN = redPacketTempStatusStrategy3;
        RedPacketTempStatusStrategy redPacketTempStatusStrategy4 = new RedPacketTempStatusStrategy("STRATEGY_HOST", 3, 4);
        STRATEGY_HOST = redPacketTempStatusStrategy4;
        RedPacketTempStatusStrategy[] redPacketTempStatusStrategyArr = {redPacketTempStatusStrategy, redPacketTempStatusStrategy2, redPacketTempStatusStrategy3, redPacketTempStatusStrategy4};
        $VALUES = redPacketTempStatusStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketTempStatusStrategyArr);
    }

    public static RedPacketTempStatusStrategy valueOf(String str) {
        return (RedPacketTempStatusStrategy) Enum.valueOf(RedPacketTempStatusStrategy.class, str);
    }

    public RedPacketTempStatusStrategy(String str, int i, int i2) {
        this.strategyNum = i2;
    }
}
