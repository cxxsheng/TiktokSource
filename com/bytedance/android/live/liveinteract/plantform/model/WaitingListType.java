package com.bytedance.android.live.liveinteract.plantform.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class WaitingListType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WaitingListType[] $VALUES;
    public static final WaitingListType NORMAL;
    public static final WaitingListType PAID;
    public static final WaitingListType UNKNOWN;

    public static EnumEntries<WaitingListType> getEntries() {
        return $ENTRIES;
    }

    public static WaitingListType[] values() {
        return (WaitingListType[]) $VALUES.clone();
    }

    static {
        WaitingListType waitingListType = new WaitingListType("UNKNOWN", 0);
        UNKNOWN = waitingListType;
        WaitingListType waitingListType2 = new WaitingListType("NORMAL", 1);
        NORMAL = waitingListType2;
        WaitingListType waitingListType3 = new WaitingListType("PAID", 2);
        PAID = waitingListType3;
        WaitingListType[] waitingListTypeArr = {waitingListType, waitingListType2, waitingListType3};
        $VALUES = waitingListTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(waitingListTypeArr);
    }

    public static WaitingListType valueOf(String str) {
        return (WaitingListType) Enum.valueOf(WaitingListType.class, str);
    }

    public WaitingListType(String str, int i) {
    }
}
