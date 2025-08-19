package com.bytedance.android.live.ktv.common.model.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SingingHotResultRankType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SingingHotResultRankType[] $VALUES;
    public static final SingingHotResultRankType DAILY_RANK;

    public static EnumEntries<SingingHotResultRankType> getEntries() {
        return $ENTRIES;
    }

    public static SingingHotResultRankType[] values() {
        return (SingingHotResultRankType[]) $VALUES.clone();
    }

    static {
        SingingHotResultRankType singingHotResultRankType = new SingingHotResultRankType();
        DAILY_RANK = singingHotResultRankType;
        SingingHotResultRankType[] singingHotResultRankTypeArr = {singingHotResultRankType};
        $VALUES = singingHotResultRankTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(singingHotResultRankTypeArr);
    }

    public static SingingHotResultRankType valueOf(String str) {
        return (SingingHotResultRankType) Enum.valueOf(SingingHotResultRankType.class, str);
    }
}
