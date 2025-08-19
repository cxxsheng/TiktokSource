package com.bytedance.android.livesdk.link.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BattleNotifyMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BattleNotifyMessageType[] $VALUES;
    public static final BattleNotifyMessageType LargeMatchEnd;
    public static final BattleNotifyMessageType LargeMatchStart;
    public static final BattleNotifyMessageType Unknown;

    public static EnumEntries<BattleNotifyMessageType> getEntries() {
        return $ENTRIES;
    }

    public static BattleNotifyMessageType[] values() {
        return (BattleNotifyMessageType[]) $VALUES.clone();
    }

    static {
        BattleNotifyMessageType battleNotifyMessageType = new BattleNotifyMessageType("Unknown", 0);
        Unknown = battleNotifyMessageType;
        BattleNotifyMessageType battleNotifyMessageType2 = new BattleNotifyMessageType("LargeMatchStart", 1);
        LargeMatchStart = battleNotifyMessageType2;
        BattleNotifyMessageType battleNotifyMessageType3 = new BattleNotifyMessageType("LargeMatchEnd", 2);
        LargeMatchEnd = battleNotifyMessageType3;
        BattleNotifyMessageType[] battleNotifyMessageTypeArr = {battleNotifyMessageType, battleNotifyMessageType2, battleNotifyMessageType3};
        $VALUES = battleNotifyMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(battleNotifyMessageTypeArr);
    }

    public static BattleNotifyMessageType valueOf(String str) {
        return (BattleNotifyMessageType) Enum.valueOf(BattleNotifyMessageType.class, str);
    }

    public BattleNotifyMessageType(String str, int i) {
    }
}
