package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class SeatClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeatClickType[] $VALUES;
    public static final SeatClickType EmptyItem;
    public static final SeatClickType Fanticket;
    public static final SeatClickType FantiketThank;
    public static final SeatClickType FastInviteFriend;
    public static final SeatClickType GuestItem;
    public static final SeatClickType SelfDisciplineRecord;
    public static final SeatClickType SpecialItem;
    public final int type;

    public static EnumEntries<SeatClickType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SeatClickType[] values() {
        return (SeatClickType[]) $VALUES.clone();
    }

    static {
        SeatClickType seatClickType = new SeatClickType("GuestItem", 0, 0);
        GuestItem = seatClickType;
        SeatClickType seatClickType2 = new SeatClickType("EmptyItem", 1, 1);
        EmptyItem = seatClickType2;
        SeatClickType seatClickType3 = new SeatClickType("Fanticket", 2, 2);
        Fanticket = seatClickType3;
        SeatClickType seatClickType4 = new SeatClickType("SpecialItem", 3, 3);
        SpecialItem = seatClickType4;
        SeatClickType seatClickType5 = new SeatClickType("FantiketThank", 4, 4);
        FantiketThank = seatClickType5;
        SeatClickType seatClickType6 = new SeatClickType("FastInviteFriend", 5, 5);
        FastInviteFriend = seatClickType6;
        SeatClickType seatClickType7 = new SeatClickType("SelfDisciplineRecord", 6, 6);
        SelfDisciplineRecord = seatClickType7;
        SeatClickType[] seatClickTypeArr = {seatClickType, seatClickType2, seatClickType3, seatClickType4, seatClickType5, seatClickType6, seatClickType7};
        $VALUES = seatClickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seatClickTypeArr);
    }

    public static SeatClickType valueOf(String str) {
        return (SeatClickType) Enum.valueOf(SeatClickType.class, str);
    }

    public SeatClickType(String str, int i, int i2) {
        this.type = i2;
    }
}
