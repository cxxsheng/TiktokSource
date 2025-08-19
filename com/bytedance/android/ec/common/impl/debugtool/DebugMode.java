package com.bytedance.android.ec.common.impl.debugtool;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class DebugMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DebugMode[] $VALUES;
    public static final DebugMode COPY;
    public static final DebugMode EDIT;
    public static final DebugMode NORMAL;

    public static EnumEntries<DebugMode> getEntries() {
        return $ENTRIES;
    }

    public static DebugMode[] values() {
        return (DebugMode[]) $VALUES.clone();
    }

    static {
        DebugMode debugMode = new DebugMode("NORMAL", 0);
        NORMAL = debugMode;
        DebugMode debugMode2 = new DebugMode("EDIT", 1);
        EDIT = debugMode2;
        DebugMode debugMode3 = new DebugMode("COPY", 2);
        COPY = debugMode3;
        DebugMode[] debugModeArr = {debugMode, debugMode2, debugMode3};
        $VALUES = debugModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(debugModeArr);
    }

    public static DebugMode valueOf(String str) {
        return (DebugMode) Enum.valueOf(DebugMode.class, str);
    }

    public DebugMode(String str, int i) {
    }
}
