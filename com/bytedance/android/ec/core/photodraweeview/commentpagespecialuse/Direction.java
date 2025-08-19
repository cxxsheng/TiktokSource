package com.bytedance.android.ec.core.photodraweeview.commentpagespecialuse;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class Direction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Direction[] $VALUES;
    public static final Direction DOWN;
    public static final Direction LEFT;
    public static final Direction RIGHT;
    public static final Direction UP;
    public final String value;

    public static EnumEntries<Direction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }

    static {
        Direction direction = new Direction("UP", 0, "up");
        UP = direction;
        Direction direction2 = new Direction("DOWN", 1, "down");
        DOWN = direction2;
        Direction direction3 = new Direction("RIGHT", 2, "right");
        RIGHT = direction3;
        Direction direction4 = new Direction("LEFT", 3, "left");
        LEFT = direction4;
        Direction[] directionArr = {direction, direction2, direction3, direction4};
        $VALUES = directionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
    }

    public static Direction valueOf(String str) {
        return (Direction) Enum.valueOf(Direction.class, str);
    }

    public Direction(String str, int i, String str2) {
        this.value = str2;
    }
}
