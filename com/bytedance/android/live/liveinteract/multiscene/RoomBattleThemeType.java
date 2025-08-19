package com.bytedance.android.live.liveinteract.multiscene;

import X.C2597009zp;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class RoomBattleThemeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomBattleThemeType[] $VALUES;
    public static final C2597009zp Companion;
    public static final RoomBattleThemeType OFFICIAL;
    public static final RoomBattleThemeType UNKNOWN;
    public final int value;

    public static EnumEntries<RoomBattleThemeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RoomBattleThemeType[] values() {
        return (RoomBattleThemeType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.09zp] */
    static {
        RoomBattleThemeType roomBattleThemeType = new RoomBattleThemeType("UNKNOWN", 0, 0);
        UNKNOWN = roomBattleThemeType;
        RoomBattleThemeType roomBattleThemeType2 = new RoomBattleThemeType("OFFICIAL", 1, 1);
        OFFICIAL = roomBattleThemeType2;
        RoomBattleThemeType[] roomBattleThemeTypeArr = {roomBattleThemeType, roomBattleThemeType2};
        $VALUES = roomBattleThemeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomBattleThemeTypeArr);
        Companion = new Object() { // from class: X.09zp
        };
    }

    public static RoomBattleThemeType valueOf(String str) {
        return (RoomBattleThemeType) Enum.valueOf(RoomBattleThemeType.class, str);
    }

    public RoomBattleThemeType(String str, int i, int i2) {
        this.value = i2;
    }
}
