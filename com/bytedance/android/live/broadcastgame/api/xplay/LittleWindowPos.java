package com.bytedance.android.live.broadcastgame.api.xplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LittleWindowPos {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LittleWindowPos[] $VALUES;
    public static final LittleWindowPos CUSTOM;
    public static final LittleWindowPos LEFT;
    public static final LittleWindowPos RIGHT;
    public static final LittleWindowPos RIGHT_BOTTOM;
    public static final LittleWindowPos TOP;
    public final int id;

    public static EnumEntries<LittleWindowPos> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static LittleWindowPos[] values() {
        return (LittleWindowPos[]) $VALUES.clone();
    }

    static {
        LittleWindowPos littleWindowPos = new LittleWindowPos("TOP", 0, 1);
        TOP = littleWindowPos;
        LittleWindowPos littleWindowPos2 = new LittleWindowPos("LEFT", 1, 2);
        LEFT = littleWindowPos2;
        LittleWindowPos littleWindowPos3 = new LittleWindowPos("RIGHT", 2, 3);
        RIGHT = littleWindowPos3;
        LittleWindowPos littleWindowPos4 = new LittleWindowPos("RIGHT_BOTTOM", 3, 4);
        RIGHT_BOTTOM = littleWindowPos4;
        LittleWindowPos littleWindowPos5 = new LittleWindowPos("CUSTOM", 4, 5);
        CUSTOM = littleWindowPos5;
        LittleWindowPos[] littleWindowPosArr = {littleWindowPos, littleWindowPos2, littleWindowPos3, littleWindowPos4, littleWindowPos5};
        $VALUES = littleWindowPosArr;
        $ENTRIES = EnumEntriesKt.enumEntries(littleWindowPosArr);
    }

    public static LittleWindowPos valueOf(String str) {
        return (LittleWindowPos) Enum.valueOf(LittleWindowPos.class, str);
    }

    public LittleWindowPos(String str, int i, int i2) {
        this.id = i2;
    }
}
