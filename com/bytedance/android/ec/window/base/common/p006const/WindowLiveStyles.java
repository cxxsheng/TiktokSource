package com.bytedance.android.ec.window.base.common.p006const;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowLiveStyles {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowLiveStyles[] $VALUES;
    public static final WindowLiveStyles FLOATWINDOW;
    public static final WindowLiveStyles HEADERLIVE;
    public static final WindowLiveStyles NOLIVE;
    public static final WindowLiveStyles UNDEFINED;
    public final int type;

    public static EnumEntries<WindowLiveStyles> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static WindowLiveStyles[] values() {
        return (WindowLiveStyles[]) $VALUES.clone();
    }

    static {
        WindowLiveStyles windowLiveStyles = new WindowLiveStyles("UNDEFINED", 0, -1);
        UNDEFINED = windowLiveStyles;
        WindowLiveStyles windowLiveStyles2 = new WindowLiveStyles("HEADERLIVE", 1, 0);
        HEADERLIVE = windowLiveStyles2;
        WindowLiveStyles windowLiveStyles3 = new WindowLiveStyles("FLOATWINDOW", 2, 1);
        FLOATWINDOW = windowLiveStyles3;
        WindowLiveStyles windowLiveStyles4 = new WindowLiveStyles("NOLIVE", 3, 2);
        NOLIVE = windowLiveStyles4;
        WindowLiveStyles[] windowLiveStylesArr = {windowLiveStyles, windowLiveStyles2, windowLiveStyles3, windowLiveStyles4};
        $VALUES = windowLiveStylesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowLiveStylesArr);
    }

    public static WindowLiveStyles valueOf(String str) {
        return (WindowLiveStyles) Enum.valueOf(WindowLiveStyles.class, str);
    }

    public WindowLiveStyles(String str, int i, int i2) {
        this.type = i2;
    }
}
