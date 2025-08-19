package com.bytedance.android.blender.base.core.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ScreenType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenType[] $VALUES;
    public static final ScreenType FULL_SCREEN;
    public static final ScreenType NORMAL_SCREEN;
    public static final ScreenType UNKNOWN;

    public static EnumEntries<ScreenType> getEntries() {
        return $ENTRIES;
    }

    public static ScreenType[] values() {
        return (ScreenType[]) $VALUES.clone();
    }

    static {
        ScreenType screenType = new ScreenType("FULL_SCREEN", 0);
        FULL_SCREEN = screenType;
        ScreenType screenType2 = new ScreenType("NORMAL_SCREEN", 1);
        NORMAL_SCREEN = screenType2;
        ScreenType screenType3 = new ScreenType("UNKNOWN", 2);
        UNKNOWN = screenType3;
        ScreenType[] screenTypeArr = {screenType, screenType2, screenType3};
        $VALUES = screenTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenTypeArr);
    }

    public static ScreenType valueOf(String str) {
        return (ScreenType) Enum.valueOf(ScreenType.class, str);
    }

    public ScreenType(String str, int i) {
    }
}
