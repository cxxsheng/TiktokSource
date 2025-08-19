package com.bytedance.android.live.revlink.impl.pk.mixer.mapping;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class LayoutMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayoutMode[] $VALUES;
    public static final LayoutMode Center;
    public static final LayoutMode CenterHorizontal;
    public static final LayoutMode CenterVertical;

    public static EnumEntries<LayoutMode> getEntries() {
        return $ENTRIES;
    }

    public static LayoutMode[] values() {
        return (LayoutMode[]) $VALUES.clone();
    }

    static {
        LayoutMode layoutMode = new LayoutMode("Center", 0);
        Center = layoutMode;
        LayoutMode layoutMode2 = new LayoutMode("CenterHorizontal", 1);
        CenterHorizontal = layoutMode2;
        LayoutMode layoutMode3 = new LayoutMode("CenterVertical", 2);
        CenterVertical = layoutMode3;
        LayoutMode[] layoutModeArr = {layoutMode, layoutMode2, layoutMode3};
        $VALUES = layoutModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layoutModeArr);
    }

    public static LayoutMode valueOf(String str) {
        return (LayoutMode) Enum.valueOf(LayoutMode.class, str);
    }

    public LayoutMode(String str, int i) {
    }
}
