package com.bytedance.android.live.revlink.impl.multianchor.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class WindowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowType[] $VALUES;
    public static final WindowType Anchor;
    public static final WindowType Game;
    public static final WindowType Guest;

    public static EnumEntries<WindowType> getEntries() {
        return $ENTRIES;
    }

    public static WindowType[] values() {
        return (WindowType[]) $VALUES.clone();
    }

    static {
        WindowType windowType = new WindowType("Anchor", 0);
        Anchor = windowType;
        WindowType windowType2 = new WindowType("Guest", 1);
        Guest = windowType2;
        WindowType windowType3 = new WindowType("Game", 2);
        Game = windowType3;
        WindowType[] windowTypeArr = {windowType, windowType2, windowType3};
        $VALUES = windowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowTypeArr);
    }

    public static WindowType valueOf(String str) {
        return (WindowType) Enum.valueOf(WindowType.class, str);
    }

    public WindowType(String str, int i) {
    }
}
