package com.bytedance.android.live.liveinteract.linkbase.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class SeatItemId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeatItemId[] $VALUES;
    public static final SeatItemId EMPTY_INFO;
    public static final SeatItemId GIFT_ICON;
    public static final SeatItemId RANDOM_EMOJI;
    public static final SeatItemId SEAT_UI_UPDATE;
    public static final SeatItemId SEAT_WIDGET;
    public static final SeatItemId TAG_LABEL_INFO;
    public static final SeatItemId UNKNOWN;
    public static final SeatItemId USER_INFO;

    public static EnumEntries<SeatItemId> getEntries() {
        return $ENTRIES;
    }

    public static SeatItemId[] values() {
        return (SeatItemId[]) $VALUES.clone();
    }

    static {
        SeatItemId seatItemId = new SeatItemId("UNKNOWN", 0);
        UNKNOWN = seatItemId;
        SeatItemId seatItemId2 = new SeatItemId("USER_INFO", 1);
        USER_INFO = seatItemId2;
        SeatItemId seatItemId3 = new SeatItemId("GIFT_ICON", 2);
        GIFT_ICON = seatItemId3;
        SeatItemId seatItemId4 = new SeatItemId("TAG_LABEL_INFO", 3);
        TAG_LABEL_INFO = seatItemId4;
        SeatItemId seatItemId5 = new SeatItemId("EMPTY_INFO", 4);
        EMPTY_INFO = seatItemId5;
        SeatItemId seatItemId6 = new SeatItemId("SEAT_WIDGET", 5);
        SEAT_WIDGET = seatItemId6;
        SeatItemId seatItemId7 = new SeatItemId("RANDOM_EMOJI", 6);
        RANDOM_EMOJI = seatItemId7;
        SeatItemId seatItemId8 = new SeatItemId("SEAT_UI_UPDATE", 7);
        SEAT_UI_UPDATE = seatItemId8;
        SeatItemId[] seatItemIdArr = {seatItemId, seatItemId2, seatItemId3, seatItemId4, seatItemId5, seatItemId6, seatItemId7, seatItemId8};
        $VALUES = seatItemIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seatItemIdArr);
    }

    public static SeatItemId valueOf(String str) {
        return (SeatItemId) Enum.valueOf(SeatItemId.class, str);
    }

    public SeatItemId(String str, int i) {
    }
}
