package com.bytedance.android.live.broadcastgame.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SupportLiveEntrance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SupportLiveEntrance[] $VALUES;
    public static final SupportLiveEntrance ALL_ENTRANCE;
    public static final SupportLiveEntrance DOUBLE;
    public static final SupportLiveEntrance MULTI;
    public static final SupportLiveEntrance SINGLE;
    public final long value;

    public static EnumEntries<SupportLiveEntrance> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static SupportLiveEntrance[] values() {
        return (SupportLiveEntrance[]) $VALUES.clone();
    }

    static {
        SupportLiveEntrance supportLiveEntrance = new SupportLiveEntrance("ALL_ENTRANCE", 0, 0L);
        ALL_ENTRANCE = supportLiveEntrance;
        SupportLiveEntrance supportLiveEntrance2 = new SupportLiveEntrance("SINGLE", 1, 1L);
        SINGLE = supportLiveEntrance2;
        SupportLiveEntrance supportLiveEntrance3 = new SupportLiveEntrance("DOUBLE", 2, 2L);
        DOUBLE = supportLiveEntrance3;
        SupportLiveEntrance supportLiveEntrance4 = new SupportLiveEntrance("MULTI", 3, 3L);
        MULTI = supportLiveEntrance4;
        SupportLiveEntrance[] supportLiveEntranceArr = {supportLiveEntrance, supportLiveEntrance2, supportLiveEntrance3, supportLiveEntrance4};
        $VALUES = supportLiveEntranceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(supportLiveEntranceArr);
    }

    public static SupportLiveEntrance valueOf(String str) {
        return (SupportLiveEntrance) Enum.valueOf(SupportLiveEntrance.class, str);
    }

    public SupportLiveEntrance(String str, int i, long j) {
        this.value = j;
    }
}
