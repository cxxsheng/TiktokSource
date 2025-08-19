package com.bytedance.android.ec.hybrid.xelement.ecomdraglist;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class DragDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DragDirection[] $VALUES;
    public static final DragDirection DIRECTION_ALL;
    public static final DragDirection DIRECTION_HORIZONTAL;
    public static final DragDirection DIRECTION_VERTICAL;
    public final int direction;

    public static EnumEntries<DragDirection> getEntries() {
        return $ENTRIES;
    }

    public final int getDirection() {
        return this.direction;
    }

    public static DragDirection[] values() {
        return (DragDirection[]) $VALUES.clone();
    }

    static {
        DragDirection dragDirection = new DragDirection("DIRECTION_ALL", 0, 0);
        DIRECTION_ALL = dragDirection;
        DragDirection dragDirection2 = new DragDirection("DIRECTION_HORIZONTAL", 1, 1);
        DIRECTION_HORIZONTAL = dragDirection2;
        DragDirection dragDirection3 = new DragDirection("DIRECTION_VERTICAL", 2, 2);
        DIRECTION_VERTICAL = dragDirection3;
        DragDirection[] dragDirectionArr = {dragDirection, dragDirection2, dragDirection3};
        $VALUES = dragDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dragDirectionArr);
    }

    public static DragDirection valueOf(String str) {
        return (DragDirection) Enum.valueOf(DragDirection.class, str);
    }

    public DragDirection(String str, int i, int i2) {
        this.direction = i2;
    }
}
