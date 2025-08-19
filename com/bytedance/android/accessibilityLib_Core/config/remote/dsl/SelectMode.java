package com.bytedance.android.accessibilityLib_Core.config.remote.dsl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class SelectMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectMode[] $VALUES;
    public static final SelectMode Default;
    public static final SelectMode Disable;
    public static final SelectMode Enable;

    public static EnumEntries<SelectMode> getEntries() {
        return $ENTRIES;
    }

    public static SelectMode[] values() {
        return (SelectMode[]) $VALUES.clone();
    }

    static {
        SelectMode selectMode = new SelectMode("Enable", 0);
        Enable = selectMode;
        SelectMode selectMode2 = new SelectMode("Disable", 1);
        Disable = selectMode2;
        SelectMode selectMode3 = new SelectMode("Default", 2);
        Default = selectMode3;
        SelectMode[] selectModeArr = {selectMode, selectMode2, selectMode3};
        $VALUES = selectModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectModeArr);
    }

    public static SelectMode valueOf(String str) {
        return (SelectMode) Enum.valueOf(SelectMode.class, str);
    }

    public SelectMode(String str, int i) {
    }
}
