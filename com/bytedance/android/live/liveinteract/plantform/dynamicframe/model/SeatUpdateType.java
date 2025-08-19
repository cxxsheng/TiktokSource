package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class SeatUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeatUpdateType[] $VALUES;
    public static final SeatUpdateType RESET;
    public static final SeatUpdateType UNKNOWN;
    public static final SeatUpdateType UPDATE_ALL;
    public static final SeatUpdateType UPDATE_BY_POS;
    public static final SeatUpdateType UPDATE_BY_UID;
    public static final SeatUpdateType UPDATE_SEAT_UI;
    public static final SeatUpdateType UPDATE_SEAT_WIDGET;

    public static EnumEntries<SeatUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static SeatUpdateType[] values() {
        return (SeatUpdateType[]) $VALUES.clone();
    }

    static {
        SeatUpdateType seatUpdateType = new SeatUpdateType("UNKNOWN", 0);
        UNKNOWN = seatUpdateType;
        SeatUpdateType seatUpdateType2 = new SeatUpdateType("UPDATE_BY_UID", 1);
        UPDATE_BY_UID = seatUpdateType2;
        SeatUpdateType seatUpdateType3 = new SeatUpdateType("UPDATE_BY_POS", 2);
        UPDATE_BY_POS = seatUpdateType3;
        SeatUpdateType seatUpdateType4 = new SeatUpdateType("UPDATE_ALL", 3);
        UPDATE_ALL = seatUpdateType4;
        SeatUpdateType seatUpdateType5 = new SeatUpdateType("UPDATE_SEAT_WIDGET", 4);
        UPDATE_SEAT_WIDGET = seatUpdateType5;
        SeatUpdateType seatUpdateType6 = new SeatUpdateType("RESET", 5);
        RESET = seatUpdateType6;
        SeatUpdateType seatUpdateType7 = new SeatUpdateType("UPDATE_SEAT_UI", 6);
        UPDATE_SEAT_UI = seatUpdateType7;
        SeatUpdateType[] seatUpdateTypeArr = {seatUpdateType, seatUpdateType2, seatUpdateType3, seatUpdateType4, seatUpdateType5, seatUpdateType6, seatUpdateType7};
        $VALUES = seatUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seatUpdateTypeArr);
    }

    public static SeatUpdateType valueOf(String str) {
        return (SeatUpdateType) Enum.valueOf(SeatUpdateType.class, str);
    }

    public SeatUpdateType(String str, int i) {
    }
}
