package com.bytedance.android.ec.window.base.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WindowScrollOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowScrollOrientation[] $VALUES;
    public static final WindowScrollOrientation BOTTOM_UP;
    public static final WindowScrollOrientation TOP_DOWN;

    public static EnumEntries<WindowScrollOrientation> getEntries() {
        return $ENTRIES;
    }

    public static WindowScrollOrientation[] values() {
        return (WindowScrollOrientation[]) $VALUES.clone();
    }

    static {
        WindowScrollOrientation windowScrollOrientation = new WindowScrollOrientation("BOTTOM_UP", 0);
        BOTTOM_UP = windowScrollOrientation;
        WindowScrollOrientation windowScrollOrientation2 = new WindowScrollOrientation("TOP_DOWN", 1);
        TOP_DOWN = windowScrollOrientation2;
        WindowScrollOrientation[] windowScrollOrientationArr = {windowScrollOrientation, windowScrollOrientation2};
        $VALUES = windowScrollOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowScrollOrientationArr);
    }

    public static WindowScrollOrientation valueOf(String str) {
        return (WindowScrollOrientation) Enum.valueOf(WindowScrollOrientation.class, str);
    }

    public WindowScrollOrientation(String str, int i) {
    }
}
