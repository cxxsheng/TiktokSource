package com.bytedance.android.live.recharge.deal;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FetchFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FetchFrom[] $VALUES;
    public static final FetchFrom LiveRoom;
    public static final FetchFrom PreFetch;
    public static final FetchFrom RechargePanel;
    public static final FetchFrom Unknown;
    public final int value;

    public static EnumEntries<FetchFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FetchFrom[] values() {
        return (FetchFrom[]) $VALUES.clone();
    }

    static {
        FetchFrom fetchFrom = new FetchFrom("Unknown", 0, 0);
        Unknown = fetchFrom;
        FetchFrom fetchFrom2 = new FetchFrom("LiveRoom", 1, 1);
        LiveRoom = fetchFrom2;
        FetchFrom fetchFrom3 = new FetchFrom("RechargePanel", 2, 2);
        RechargePanel = fetchFrom3;
        FetchFrom fetchFrom4 = new FetchFrom("PreFetch", 3, 4);
        PreFetch = fetchFrom4;
        FetchFrom[] fetchFromArr = {fetchFrom, fetchFrom2, fetchFrom3, fetchFrom4};
        $VALUES = fetchFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fetchFromArr);
    }

    public static FetchFrom valueOf(String str) {
        return (FetchFrom) Enum.valueOf(FetchFrom.class, str);
    }

    public FetchFrom(String str, int i, int i2) {
        this.value = i2;
    }
}
