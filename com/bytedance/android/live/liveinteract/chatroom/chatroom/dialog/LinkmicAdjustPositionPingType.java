package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LinkmicAdjustPositionPingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkmicAdjustPositionPingType[] $VALUES;
    public static final LinkmicAdjustPositionPingType AdjustPositinoPingType_Continue;
    public static final LinkmicAdjustPositionPingType AdjustPositionPingType_Cancel;
    public static final LinkmicAdjustPositionPingType AdjustPositionPingType_UnKnown;

    public static EnumEntries<LinkmicAdjustPositionPingType> getEntries() {
        return $ENTRIES;
    }

    public static LinkmicAdjustPositionPingType[] values() {
        return (LinkmicAdjustPositionPingType[]) $VALUES.clone();
    }

    static {
        LinkmicAdjustPositionPingType linkmicAdjustPositionPingType = new LinkmicAdjustPositionPingType("AdjustPositionPingType_UnKnown", 0);
        AdjustPositionPingType_UnKnown = linkmicAdjustPositionPingType;
        LinkmicAdjustPositionPingType linkmicAdjustPositionPingType2 = new LinkmicAdjustPositionPingType("AdjustPositinoPingType_Continue", 1);
        AdjustPositinoPingType_Continue = linkmicAdjustPositionPingType2;
        LinkmicAdjustPositionPingType linkmicAdjustPositionPingType3 = new LinkmicAdjustPositionPingType("AdjustPositionPingType_Cancel", 2);
        AdjustPositionPingType_Cancel = linkmicAdjustPositionPingType3;
        LinkmicAdjustPositionPingType[] linkmicAdjustPositionPingTypeArr = {linkmicAdjustPositionPingType, linkmicAdjustPositionPingType2, linkmicAdjustPositionPingType3};
        $VALUES = linkmicAdjustPositionPingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkmicAdjustPositionPingTypeArr);
    }

    public static LinkmicAdjustPositionPingType valueOf(String str) {
        return (LinkmicAdjustPositionPingType) Enum.valueOf(LinkmicAdjustPositionPingType.class, str);
    }

    public LinkmicAdjustPositionPingType(String str, int i) {
    }
}
