package com.bytedance.android.live.room.api.messagewindow.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CommonCardConstant$Position {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommonCardConstant$Position[] $VALUES;
    public static final CommonCardConstant$Position BOTTOM_RIGHT;
    public static final CommonCardConstant$Position TOP_RIGHT;
    public static final CommonCardConstant$Position UNKNOWN;
    public final int value;

    public static EnumEntries<CommonCardConstant$Position> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CommonCardConstant$Position[] values() {
        return (CommonCardConstant$Position[]) $VALUES.clone();
    }

    static {
        CommonCardConstant$Position commonCardConstant$Position = new CommonCardConstant$Position("UNKNOWN", 0, 0);
        UNKNOWN = commonCardConstant$Position;
        CommonCardConstant$Position commonCardConstant$Position2 = new CommonCardConstant$Position("BOTTOM_RIGHT", 1, 1);
        BOTTOM_RIGHT = commonCardConstant$Position2;
        CommonCardConstant$Position commonCardConstant$Position3 = new CommonCardConstant$Position("TOP_RIGHT", 2, 3);
        TOP_RIGHT = commonCardConstant$Position3;
        CommonCardConstant$Position[] commonCardConstant$PositionArr = {commonCardConstant$Position, commonCardConstant$Position2, commonCardConstant$Position3};
        $VALUES = commonCardConstant$PositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commonCardConstant$PositionArr);
    }

    public static CommonCardConstant$Position valueOf(String str) {
        return (CommonCardConstant$Position) Enum.valueOf(CommonCardConstant$Position.class, str);
    }

    public CommonCardConstant$Position(String str, int i, int i2) {
        this.value = i2;
    }
}
