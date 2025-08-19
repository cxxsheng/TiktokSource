package com.bytedance.android.live.revlink.impl.mergepk.params;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BattleInviteType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BattleInviteType[] $VALUES;
    public static final BattleInviteType AGAIN;
    public static final BattleInviteType CHANGE_MULTI_PK_MODE;

    @Deprecated(message = "")
    public static final BattleInviteType MULTIPLE_ACTIVITY;
    public static final BattleInviteType MULTIPLE_AGAIN;

    @Deprecated(message = "三局两胜已下线")
    public static final BattleInviteType MULTIPLE_MATCHES3;

    @Deprecated(message = "")
    public static final BattleInviteType NORMAL_ACTIVITY;
    public static final BattleInviteType OPEN_GAME_CHANGE_PK_MODE;
    public static final BattleInviteType UNKNOWN;
    public final int type;

    public static EnumEntries<BattleInviteType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BattleInviteType[] values() {
        return (BattleInviteType[]) $VALUES.clone();
    }

    static {
        BattleInviteType battleInviteType = new BattleInviteType("UNKNOWN", 0, 0);
        UNKNOWN = battleInviteType;
        BattleInviteType battleInviteType2 = new BattleInviteType("AGAIN", 1, 1);
        AGAIN = battleInviteType2;
        BattleInviteType battleInviteType3 = new BattleInviteType("MULTIPLE_MATCHES3", 2, 2);
        MULTIPLE_MATCHES3 = battleInviteType3;
        BattleInviteType battleInviteType4 = new BattleInviteType("MULTIPLE_AGAIN", 3, 3);
        MULTIPLE_AGAIN = battleInviteType4;
        BattleInviteType battleInviteType5 = new BattleInviteType("NORMAL_ACTIVITY", 4, 4);
        NORMAL_ACTIVITY = battleInviteType5;
        BattleInviteType battleInviteType6 = new BattleInviteType("MULTIPLE_ACTIVITY", 5, 5);
        MULTIPLE_ACTIVITY = battleInviteType6;
        BattleInviteType battleInviteType7 = new BattleInviteType("CHANGE_MULTI_PK_MODE", 6, 6);
        CHANGE_MULTI_PK_MODE = battleInviteType7;
        BattleInviteType battleInviteType8 = new BattleInviteType("OPEN_GAME_CHANGE_PK_MODE", 7, 7);
        OPEN_GAME_CHANGE_PK_MODE = battleInviteType8;
        BattleInviteType[] battleInviteTypeArr = {battleInviteType, battleInviteType2, battleInviteType3, battleInviteType4, battleInviteType5, battleInviteType6, battleInviteType7, battleInviteType8};
        $VALUES = battleInviteTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(battleInviteTypeArr);
    }

    public static BattleInviteType valueOf(String str) {
        return (BattleInviteType) Enum.valueOf(BattleInviteType.class, str);
    }

    public BattleInviteType(String str, int i, int i2) {
        this.type = i2;
    }
}
