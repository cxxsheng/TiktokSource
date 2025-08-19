package com.bytedance.android.accessibilityLib_Core.config.remote.dsl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class LabelMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LabelMode[] $VALUES;
    public static final LabelMode Append;
    public static final LabelMode Replace;

    public static EnumEntries<LabelMode> getEntries() {
        return $ENTRIES;
    }

    public static LabelMode[] values() {
        return (LabelMode[]) $VALUES.clone();
    }

    static {
        LabelMode labelMode = new LabelMode("Append", 0);
        Append = labelMode;
        LabelMode labelMode2 = new LabelMode("Replace", 1);
        Replace = labelMode2;
        LabelMode[] labelModeArr = {labelMode, labelMode2};
        $VALUES = labelModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(labelModeArr);
    }

    public static LabelMode valueOf(String str) {
        return (LabelMode) Enum.valueOf(LabelMode.class, str);
    }

    public LabelMode(String str, int i) {
    }
}
