package com.benchmark.port;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class BXDefined$BXStrategyInfoEvent {
    public static final /* synthetic */ BXDefined$BXStrategyInfoEvent[] $VALUES;
    public static final BXDefined$BXStrategyInfoEvent BX_STRATEGY_PULL_DONE;

    static {
        BXDefined$BXStrategyInfoEvent bXDefined$BXStrategyInfoEvent = new BXDefined$BXStrategyInfoEvent();
        BX_STRATEGY_PULL_DONE = bXDefined$BXStrategyInfoEvent;
        $VALUES = new BXDefined$BXStrategyInfoEvent[]{bXDefined$BXStrategyInfoEvent};
    }

    public static BXDefined$BXStrategyInfoEvent[] values() {
        return (BXDefined$BXStrategyInfoEvent[]) $VALUES.clone();
    }

    public static BXDefined$BXStrategyInfoEvent valueOf(String str) {
        return (BXDefined$BXStrategyInfoEvent) Enum.valueOf(BXDefined$BXStrategyInfoEvent.class, str);
    }
}
