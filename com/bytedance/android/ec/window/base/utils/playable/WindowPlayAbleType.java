package com.bytedance.android.ec.window.base.utils.playable;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowPlayAbleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowPlayAbleType[] $VALUES;
    public static final WindowPlayAbleType MAIN_IMAGE;
    public static final WindowPlayAbleType OTHER;
    public static final WindowPlayAbleType VIDEO;

    public static EnumEntries<WindowPlayAbleType> getEntries() {
        return $ENTRIES;
    }

    public static WindowPlayAbleType[] values() {
        return (WindowPlayAbleType[]) $VALUES.clone();
    }

    static {
        WindowPlayAbleType windowPlayAbleType = new WindowPlayAbleType("OTHER", 0);
        OTHER = windowPlayAbleType;
        WindowPlayAbleType windowPlayAbleType2 = new WindowPlayAbleType("VIDEO", 1);
        VIDEO = windowPlayAbleType2;
        WindowPlayAbleType windowPlayAbleType3 = new WindowPlayAbleType("MAIN_IMAGE", 2);
        MAIN_IMAGE = windowPlayAbleType3;
        WindowPlayAbleType[] windowPlayAbleTypeArr = {windowPlayAbleType, windowPlayAbleType2, windowPlayAbleType3};
        $VALUES = windowPlayAbleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowPlayAbleTypeArr);
    }

    public static WindowPlayAbleType valueOf(String str) {
        return (WindowPlayAbleType) Enum.valueOf(WindowPlayAbleType.class, str);
    }

    public WindowPlayAbleType(String str, int i) {
    }
}
