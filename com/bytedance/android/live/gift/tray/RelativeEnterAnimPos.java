package com.bytedance.android.live.gift.tray;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RelativeEnterAnimPos {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RelativeEnterAnimPos[] $VALUES;
    public static final RelativeEnterAnimPos DOWN;
    public static final RelativeEnterAnimPos UP;

    public static EnumEntries<RelativeEnterAnimPos> getEntries() {
        return $ENTRIES;
    }

    public static RelativeEnterAnimPos[] values() {
        return (RelativeEnterAnimPos[]) $VALUES.clone();
    }

    static {
        RelativeEnterAnimPos relativeEnterAnimPos = new RelativeEnterAnimPos("UP", 0);
        UP = relativeEnterAnimPos;
        RelativeEnterAnimPos relativeEnterAnimPos2 = new RelativeEnterAnimPos("DOWN", 1);
        DOWN = relativeEnterAnimPos2;
        RelativeEnterAnimPos[] relativeEnterAnimPosArr = {relativeEnterAnimPos, relativeEnterAnimPos2};
        $VALUES = relativeEnterAnimPosArr;
        $ENTRIES = EnumEntriesKt.enumEntries(relativeEnterAnimPosArr);
    }

    public static RelativeEnterAnimPos valueOf(String str) {
        return (RelativeEnterAnimPos) Enum.valueOf(RelativeEnterAnimPos.class, str);
    }

    public RelativeEnterAnimPos(String str, int i) {
    }
}
