package com.bytedance.android.live.liveinteract.revenue.adventure.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class AdventureUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdventureUpdateType[] $VALUES;
    public static final AdventureUpdateType CHECK_RTC_ROOM;
    public static final AdventureUpdateType JOIN_RTC_ROOM;
    public static final AdventureUpdateType LEAVE_RTC_ROOM;
    public static final AdventureUpdateType UPDATE;

    public static EnumEntries<AdventureUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static AdventureUpdateType[] values() {
        return (AdventureUpdateType[]) $VALUES.clone();
    }

    static {
        AdventureUpdateType adventureUpdateType = new AdventureUpdateType("UPDATE", 0);
        UPDATE = adventureUpdateType;
        AdventureUpdateType adventureUpdateType2 = new AdventureUpdateType("JOIN_RTC_ROOM", 1);
        JOIN_RTC_ROOM = adventureUpdateType2;
        AdventureUpdateType adventureUpdateType3 = new AdventureUpdateType("LEAVE_RTC_ROOM", 2);
        LEAVE_RTC_ROOM = adventureUpdateType3;
        AdventureUpdateType adventureUpdateType4 = new AdventureUpdateType("CHECK_RTC_ROOM", 3);
        CHECK_RTC_ROOM = adventureUpdateType4;
        AdventureUpdateType[] adventureUpdateTypeArr = {adventureUpdateType, adventureUpdateType2, adventureUpdateType3, adventureUpdateType4};
        $VALUES = adventureUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adventureUpdateTypeArr);
    }

    public static AdventureUpdateType valueOf(String str) {
        return (AdventureUpdateType) Enum.valueOf(AdventureUpdateType.class, str);
    }

    public AdventureUpdateType(String str, int i) {
    }
}
