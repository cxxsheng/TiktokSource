package com.bytedance.android.livesdk.interactivity.medialink.ui.window;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class WindowLayoutType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowLayoutType[] $VALUES;
    public static final WindowLayoutType EnlargeBig;
    public static final WindowLayoutType EnlargeSmall;
    public static final WindowLayoutType Normal;

    public static EnumEntries<WindowLayoutType> getEntries() {
        return $ENTRIES;
    }

    public static WindowLayoutType[] values() {
        return (WindowLayoutType[]) $VALUES.clone();
    }

    static {
        WindowLayoutType windowLayoutType = new WindowLayoutType("Normal", 0);
        Normal = windowLayoutType;
        WindowLayoutType windowLayoutType2 = new WindowLayoutType("EnlargeBig", 1);
        EnlargeBig = windowLayoutType2;
        WindowLayoutType windowLayoutType3 = new WindowLayoutType("EnlargeSmall", 2);
        EnlargeSmall = windowLayoutType3;
        WindowLayoutType[] windowLayoutTypeArr = {windowLayoutType, windowLayoutType2, windowLayoutType3};
        $VALUES = windowLayoutTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowLayoutTypeArr);
    }

    public static WindowLayoutType valueOf(String str) {
        return (WindowLayoutType) Enum.valueOf(WindowLayoutType.class, str);
    }

    public WindowLayoutType(String str, int i) {
    }
}
