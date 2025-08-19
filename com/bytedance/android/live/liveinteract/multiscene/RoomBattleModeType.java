package com.bytedance.android.live.liveinteract.multiscene;

import X.C08H0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RoomBattleModeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomBattleModeType[] $VALUES;
    public static final C08H0 Companion;
    public static final RoomBattleModeType THEME_BATTLE;
    public static final RoomBattleModeType UNKNOWN;
    public final int value;

    public static EnumEntries<RoomBattleModeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RoomBattleModeType[] values() {
        return (RoomBattleModeType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.08H0] */
    static {
        RoomBattleModeType roomBattleModeType = new RoomBattleModeType("UNKNOWN", 0, 0);
        UNKNOWN = roomBattleModeType;
        RoomBattleModeType roomBattleModeType2 = new RoomBattleModeType("THEME_BATTLE", 1, 1);
        THEME_BATTLE = roomBattleModeType2;
        RoomBattleModeType[] roomBattleModeTypeArr = {roomBattleModeType, roomBattleModeType2};
        $VALUES = roomBattleModeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomBattleModeTypeArr);
        Companion = new Object() { // from class: X.08H0
        };
    }

    public static RoomBattleModeType valueOf(String str) {
        return (RoomBattleModeType) Enum.valueOf(RoomBattleModeType.class, str);
    }

    public RoomBattleModeType(String str, int i, int i2) {
        this.value = i2;
    }
}
