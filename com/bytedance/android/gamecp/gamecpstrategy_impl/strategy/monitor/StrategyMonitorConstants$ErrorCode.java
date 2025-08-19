package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class StrategyMonitorConstants$ErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrategyMonitorConstants$ErrorCode[] $VALUES;
    public static final StrategyMonitorConstants$ErrorCode SUCC;
    public static final StrategyMonitorConstants$ErrorCode UNKNOWN_ERROR;
    public final int errorCode;

    public static EnumEntries<StrategyMonitorConstants$ErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public static StrategyMonitorConstants$ErrorCode[] values() {
        return (StrategyMonitorConstants$ErrorCode[]) $VALUES.clone();
    }

    static {
        StrategyMonitorConstants$ErrorCode strategyMonitorConstants$ErrorCode = new StrategyMonitorConstants$ErrorCode("SUCC", 0, 0);
        SUCC = strategyMonitorConstants$ErrorCode;
        StrategyMonitorConstants$ErrorCode strategyMonitorConstants$ErrorCode2 = new StrategyMonitorConstants$ErrorCode("UNKNOWN_ERROR", 1, 1);
        UNKNOWN_ERROR = strategyMonitorConstants$ErrorCode2;
        StrategyMonitorConstants$ErrorCode[] strategyMonitorConstants$ErrorCodeArr = {strategyMonitorConstants$ErrorCode, strategyMonitorConstants$ErrorCode2};
        $VALUES = strategyMonitorConstants$ErrorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(strategyMonitorConstants$ErrorCodeArr);
    }

    public static StrategyMonitorConstants$ErrorCode valueOf(String str) {
        return (StrategyMonitorConstants$ErrorCode) Enum.valueOf(StrategyMonitorConstants$ErrorCode.class, str);
    }

    public StrategyMonitorConstants$ErrorCode(String str, int i, int i2) {
        this.errorCode = i2;
    }
}
