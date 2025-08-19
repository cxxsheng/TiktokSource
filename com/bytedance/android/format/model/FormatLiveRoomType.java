package com.bytedance.android.format.model;

import X.C928490aA0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class FormatLiveRoomType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatLiveRoomType[] $VALUES;
    public static final C928490aA0 Companion;
    public static final FormatLiveRoomType SHARED;
    public static final FormatLiveRoomType SINGLE;
    public static final FormatLiveRoomType UNKNOWN;
    public final int value;

    public static EnumEntries<FormatLiveRoomType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FormatLiveRoomType[] values() {
        return (FormatLiveRoomType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0aA0] */
    static {
        FormatLiveRoomType formatLiveRoomType = new FormatLiveRoomType("UNKNOWN", 0, -1);
        UNKNOWN = formatLiveRoomType;
        FormatLiveRoomType formatLiveRoomType2 = new FormatLiveRoomType("SINGLE", 1, 0);
        SINGLE = formatLiveRoomType2;
        FormatLiveRoomType formatLiveRoomType3 = new FormatLiveRoomType("SHARED", 2, 1);
        SHARED = formatLiveRoomType3;
        FormatLiveRoomType[] formatLiveRoomTypeArr = {formatLiveRoomType, formatLiveRoomType2, formatLiveRoomType3};
        $VALUES = formatLiveRoomTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatLiveRoomTypeArr);
        Companion = new Object() { // from class: X.0aA0
        };
    }

    public static FormatLiveRoomType valueOf(String str) {
        return (FormatLiveRoomType) Enum.valueOf(FormatLiveRoomType.class, str);
    }

    public FormatLiveRoomType(String str, int i, int i2) {
        this.value = i2;
    }
}
