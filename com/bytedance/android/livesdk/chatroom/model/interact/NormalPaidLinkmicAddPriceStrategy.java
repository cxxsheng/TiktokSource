package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class NormalPaidLinkmicAddPriceStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NormalPaidLinkmicAddPriceStrategy[] $VALUES;
    public static final NormalPaidLinkmicAddPriceStrategy Custom;
    public static final NormalPaidLinkmicAddPriceStrategy Multiple;
    public static final NormalPaidLinkmicAddPriceStrategy Unkown;

    public static EnumEntries<NormalPaidLinkmicAddPriceStrategy> getEntries() {
        return $ENTRIES;
    }

    public static NormalPaidLinkmicAddPriceStrategy[] values() {
        return (NormalPaidLinkmicAddPriceStrategy[]) $VALUES.clone();
    }

    static {
        NormalPaidLinkmicAddPriceStrategy normalPaidLinkmicAddPriceStrategy = new NormalPaidLinkmicAddPriceStrategy("Unkown", 0);
        Unkown = normalPaidLinkmicAddPriceStrategy;
        NormalPaidLinkmicAddPriceStrategy normalPaidLinkmicAddPriceStrategy2 = new NormalPaidLinkmicAddPriceStrategy("Multiple", 1);
        Multiple = normalPaidLinkmicAddPriceStrategy2;
        NormalPaidLinkmicAddPriceStrategy normalPaidLinkmicAddPriceStrategy3 = new NormalPaidLinkmicAddPriceStrategy("Custom", 2);
        Custom = normalPaidLinkmicAddPriceStrategy3;
        NormalPaidLinkmicAddPriceStrategy[] normalPaidLinkmicAddPriceStrategyArr = {normalPaidLinkmicAddPriceStrategy, normalPaidLinkmicAddPriceStrategy2, normalPaidLinkmicAddPriceStrategy3};
        $VALUES = normalPaidLinkmicAddPriceStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(normalPaidLinkmicAddPriceStrategyArr);
    }

    public static NormalPaidLinkmicAddPriceStrategy valueOf(String str) {
        return (NormalPaidLinkmicAddPriceStrategy) Enum.valueOf(NormalPaidLinkmicAddPriceStrategy.class, str);
    }

    public NormalPaidLinkmicAddPriceStrategy(String str, int i) {
    }
}
