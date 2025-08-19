package com.bytedance.android.goldboxentrance.container.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class FloatStaySide {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FloatStaySide[] $VALUES;
    public static final FloatStaySide SideAuto;
    public static final FloatStaySide SideLeft;
    public static final FloatStaySide SideRight;

    public static EnumEntries<FloatStaySide> getEntries() {
        return $ENTRIES;
    }

    public static FloatStaySide[] values() {
        return (FloatStaySide[]) $VALUES.clone();
    }

    static {
        FloatStaySide floatStaySide = new FloatStaySide("SideLeft", 0);
        SideLeft = floatStaySide;
        FloatStaySide floatStaySide2 = new FloatStaySide("SideRight", 1);
        SideRight = floatStaySide2;
        FloatStaySide floatStaySide3 = new FloatStaySide("SideAuto", 2);
        SideAuto = floatStaySide3;
        FloatStaySide[] floatStaySideArr = {floatStaySide, floatStaySide2, floatStaySide3};
        $VALUES = floatStaySideArr;
        $ENTRIES = EnumEntriesKt.enumEntries(floatStaySideArr);
    }

    public static FloatStaySide valueOf(String str) {
        return (FloatStaySide) Enum.valueOf(FloatStaySide.class, str);
    }

    public FloatStaySide(String str, int i) {
    }
}
