package com.bytedance.alligator.tools.now.camera.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DualPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DualPosition[] $VALUES;
    public static final DualPosition LeftTop;
    public static final DualPosition RightTop;

    public static EnumEntries<DualPosition> getEntries() {
        return $ENTRIES;
    }

    public static DualPosition[] values() {
        return (DualPosition[]) $VALUES.clone();
    }

    static {
        DualPosition dualPosition = new DualPosition("LeftTop", 0);
        LeftTop = dualPosition;
        DualPosition dualPosition2 = new DualPosition("RightTop", 1);
        RightTop = dualPosition2;
        DualPosition[] dualPositionArr = {dualPosition, dualPosition2};
        $VALUES = dualPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dualPositionArr);
    }

    public static DualPosition valueOf(String str) {
        return (DualPosition) Enum.valueOf(DualPosition.class, str);
    }

    public DualPosition(String str, int i) {
    }
}
