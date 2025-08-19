package com.bytedance.android.live.revlink.link.domain.streammix;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class GridWindowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GridWindowType[] $VALUES;
    public static final GridWindowType Anchor;
    public static final GridWindowType Audience;
    public static final GridWindowType Game;

    public static EnumEntries<GridWindowType> getEntries() {
        return $ENTRIES;
    }

    public static GridWindowType[] values() {
        return (GridWindowType[]) $VALUES.clone();
    }

    static {
        GridWindowType gridWindowType = new GridWindowType("Anchor", 0);
        Anchor = gridWindowType;
        GridWindowType gridWindowType2 = new GridWindowType("Audience", 1);
        Audience = gridWindowType2;
        GridWindowType gridWindowType3 = new GridWindowType("Game", 2);
        Game = gridWindowType3;
        GridWindowType[] gridWindowTypeArr = {gridWindowType, gridWindowType2, gridWindowType3};
        $VALUES = gridWindowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gridWindowTypeArr);
    }

    public static GridWindowType valueOf(String str) {
        return (GridWindowType) Enum.valueOf(GridWindowType.class, str);
    }

    public GridWindowType(String str, int i) {
    }
}
