package com.bytedance.android.ec.window.base.utils.taskmanager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class WindowExecutorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowExecutorType[] $VALUES;
    public static final WindowExecutorType COMPUTE;
    public static final WindowExecutorType COMPUTE_HIGH_LEVEL;
    public static final WindowExecutorType DEFAULT;
    public static final WindowExecutorType IO;
    public final String value;

    public static EnumEntries<WindowExecutorType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static WindowExecutorType[] values() {
        return (WindowExecutorType[]) $VALUES.clone();
    }

    static {
        WindowExecutorType windowExecutorType = new WindowExecutorType("DEFAULT", 0, "ec_default");
        DEFAULT = windowExecutorType;
        WindowExecutorType windowExecutorType2 = new WindowExecutorType("COMPUTE_HIGH_LEVEL", 1, "ec_compute_high_level");
        COMPUTE_HIGH_LEVEL = windowExecutorType2;
        WindowExecutorType windowExecutorType3 = new WindowExecutorType("COMPUTE", 2, "ec_compute");
        COMPUTE = windowExecutorType3;
        WindowExecutorType windowExecutorType4 = new WindowExecutorType("IO", 3, "ec_io");
        IO = windowExecutorType4;
        WindowExecutorType[] windowExecutorTypeArr = {windowExecutorType, windowExecutorType2, windowExecutorType3, windowExecutorType4};
        $VALUES = windowExecutorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowExecutorTypeArr);
    }

    public static WindowExecutorType valueOf(String str) {
        return (WindowExecutorType) Enum.valueOf(WindowExecutorType.class, str);
    }

    public WindowExecutorType(String str, int i, String str2) {
        this.value = str2;
    }
}
