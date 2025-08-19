package com.bytedance.android.livesdk.link.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BattleSeasonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BattleSeasonStatus[] $VALUES;
    public static final BattleSeasonStatus OffSeason;
    public static final BattleSeasonStatus RunningSeason;
    public static final BattleSeasonStatus UnknownSeason;

    public static EnumEntries<BattleSeasonStatus> getEntries() {
        return $ENTRIES;
    }

    public static BattleSeasonStatus[] values() {
        return (BattleSeasonStatus[]) $VALUES.clone();
    }

    static {
        BattleSeasonStatus battleSeasonStatus = new BattleSeasonStatus("UnknownSeason", 0);
        UnknownSeason = battleSeasonStatus;
        BattleSeasonStatus battleSeasonStatus2 = new BattleSeasonStatus("RunningSeason", 1);
        RunningSeason = battleSeasonStatus2;
        BattleSeasonStatus battleSeasonStatus3 = new BattleSeasonStatus("OffSeason", 2);
        OffSeason = battleSeasonStatus3;
        BattleSeasonStatus[] battleSeasonStatusArr = {battleSeasonStatus, battleSeasonStatus2, battleSeasonStatus3};
        $VALUES = battleSeasonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(battleSeasonStatusArr);
    }

    public static BattleSeasonStatus valueOf(String str) {
        return (BattleSeasonStatus) Enum.valueOf(BattleSeasonStatus.class, str);
    }

    public BattleSeasonStatus(String str, int i) {
    }
}
