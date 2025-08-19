package com.bytedance.android.livesdk.interactivity.interactive.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class MovingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MovingType[] $VALUES;
    public static final MovingType DEFAULT;
    public static final MovingType MOVE_TO_BOTTOM;
    public static final MovingType MOVE_TO_LEFT;
    public static final MovingType MOVE_TO_RIGHT;
    public static final MovingType MOVE_TO_TOP;
    public static final MovingType STOP;

    public static EnumEntries<MovingType> getEntries() {
        return $ENTRIES;
    }

    public static MovingType[] values() {
        return (MovingType[]) $VALUES.clone();
    }

    static {
        MovingType movingType = new MovingType("DEFAULT", 0);
        DEFAULT = movingType;
        MovingType movingType2 = new MovingType("MOVE_TO_LEFT", 1);
        MOVE_TO_LEFT = movingType2;
        MovingType movingType3 = new MovingType("MOVE_TO_RIGHT", 2);
        MOVE_TO_RIGHT = movingType3;
        MovingType movingType4 = new MovingType("STOP", 3);
        STOP = movingType4;
        MovingType movingType5 = new MovingType("MOVE_TO_TOP", 4);
        MOVE_TO_TOP = movingType5;
        MovingType movingType6 = new MovingType("MOVE_TO_BOTTOM", 5);
        MOVE_TO_BOTTOM = movingType6;
        MovingType[] movingTypeArr = {movingType, movingType2, movingType3, movingType4, movingType5, movingType6};
        $VALUES = movingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(movingTypeArr);
    }

    public static MovingType valueOf(String str) {
        return (MovingType) Enum.valueOf(MovingType.class, str);
    }

    public MovingType(String str, int i) {
    }
}
