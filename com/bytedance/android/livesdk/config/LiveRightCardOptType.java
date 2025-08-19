package com.bytedance.android.livesdk.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LiveRightCardOptType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveRightCardOptType[] $VALUES;
    public static final LiveRightCardOptType ALL_DIRECT;
    public static final LiveRightCardOptType ALL_POST;
    public static final LiveRightCardOptType NOT_GONE;
    public static final LiveRightCardOptType ONLINE;
    public final int value;

    public static EnumEntries<LiveRightCardOptType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LiveRightCardOptType[] values() {
        return (LiveRightCardOptType[]) $VALUES.clone();
    }

    static {
        LiveRightCardOptType liveRightCardOptType = new LiveRightCardOptType("ONLINE", 0, 0);
        ONLINE = liveRightCardOptType;
        LiveRightCardOptType liveRightCardOptType2 = new LiveRightCardOptType("ALL_POST", 1, 1);
        ALL_POST = liveRightCardOptType2;
        LiveRightCardOptType liveRightCardOptType3 = new LiveRightCardOptType("ALL_DIRECT", 2, 2);
        ALL_DIRECT = liveRightCardOptType3;
        LiveRightCardOptType liveRightCardOptType4 = new LiveRightCardOptType("NOT_GONE", 3, 3);
        NOT_GONE = liveRightCardOptType4;
        LiveRightCardOptType[] liveRightCardOptTypeArr = {liveRightCardOptType, liveRightCardOptType2, liveRightCardOptType3, liveRightCardOptType4};
        $VALUES = liveRightCardOptTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveRightCardOptTypeArr);
    }

    public static LiveRightCardOptType valueOf(String str) {
        return (LiveRightCardOptType) Enum.valueOf(LiveRightCardOptType.class, str);
    }

    public LiveRightCardOptType(String str, int i, int i2) {
        this.value = i2;
    }
}
