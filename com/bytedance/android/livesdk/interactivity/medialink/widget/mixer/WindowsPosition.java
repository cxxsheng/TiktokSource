package com.bytedance.android.livesdk.interactivity.medialink.widget.mixer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class WindowsPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowsPosition[] $VALUES;
    public static final WindowsPosition FOUR_LEFT_BOTTOM;
    public static final WindowsPosition FOUR_LEFT_TOP;
    public static final WindowsPosition FOUR_RIGHT_BOTTOM;
    public static final WindowsPosition FOUR_RIGHT_TOP;
    public static final WindowsPosition IGNORE;
    public static final WindowsPosition SINGLE;
    public static final WindowsPosition THREE_LEFT;
    public static final WindowsPosition THREE_RIGHT_BOTTOM;
    public static final WindowsPosition THREE_RIGHT_TOP;
    public static final WindowsPosition TWO_LEFT;
    public static final WindowsPosition TWO_RIGHT;

    public static EnumEntries<WindowsPosition> getEntries() {
        return $ENTRIES;
    }

    public static WindowsPosition[] values() {
        return (WindowsPosition[]) $VALUES.clone();
    }

    static {
        WindowsPosition windowsPosition = new WindowsPosition("SINGLE", 0);
        SINGLE = windowsPosition;
        WindowsPosition windowsPosition2 = new WindowsPosition("TWO_LEFT", 1);
        TWO_LEFT = windowsPosition2;
        WindowsPosition windowsPosition3 = new WindowsPosition("TWO_RIGHT", 2);
        TWO_RIGHT = windowsPosition3;
        WindowsPosition windowsPosition4 = new WindowsPosition("THREE_LEFT", 3);
        THREE_LEFT = windowsPosition4;
        WindowsPosition windowsPosition5 = new WindowsPosition("THREE_RIGHT_TOP", 4);
        THREE_RIGHT_TOP = windowsPosition5;
        WindowsPosition windowsPosition6 = new WindowsPosition("THREE_RIGHT_BOTTOM", 5);
        THREE_RIGHT_BOTTOM = windowsPosition6;
        WindowsPosition windowsPosition7 = new WindowsPosition("FOUR_LEFT_TOP", 6);
        FOUR_LEFT_TOP = windowsPosition7;
        WindowsPosition windowsPosition8 = new WindowsPosition("FOUR_LEFT_BOTTOM", 7);
        FOUR_LEFT_BOTTOM = windowsPosition8;
        WindowsPosition windowsPosition9 = new WindowsPosition("FOUR_RIGHT_TOP", 8);
        FOUR_RIGHT_TOP = windowsPosition9;
        WindowsPosition windowsPosition10 = new WindowsPosition("FOUR_RIGHT_BOTTOM", 9);
        FOUR_RIGHT_BOTTOM = windowsPosition10;
        WindowsPosition windowsPosition11 = new WindowsPosition("IGNORE", 10);
        IGNORE = windowsPosition11;
        WindowsPosition[] windowsPositionArr = {windowsPosition, windowsPosition2, windowsPosition3, windowsPosition4, windowsPosition5, windowsPosition6, windowsPosition7, windowsPosition8, windowsPosition9, windowsPosition10, windowsPosition11};
        $VALUES = windowsPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowsPositionArr);
    }

    public static WindowsPosition valueOf(String str) {
        return (WindowsPosition) Enum.valueOf(WindowsPosition.class, str);
    }

    public WindowsPosition(String str, int i) {
    }
}
