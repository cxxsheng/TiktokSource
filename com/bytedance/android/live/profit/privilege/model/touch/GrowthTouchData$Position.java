package com.bytedance.android.live.profit.privilege.model.touch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GrowthTouchData$Position {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GrowthTouchData$Position[] $VALUES;
    public static final GrowthTouchData$Position PositionDiamondListBanner;
    public static final GrowthTouchData$Position PositionGiftPanelEntrance;
    public static final GrowthTouchData$Position PositionGiftPanelTop;
    public static final GrowthTouchData$Position PositionUnknown;
    public final long value;

    public static EnumEntries<GrowthTouchData$Position> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static GrowthTouchData$Position[] values() {
        return (GrowthTouchData$Position[]) $VALUES.clone();
    }

    static {
        GrowthTouchData$Position growthTouchData$Position = new GrowthTouchData$Position("PositionUnknown", 0, 0L);
        PositionUnknown = growthTouchData$Position;
        GrowthTouchData$Position growthTouchData$Position2 = new GrowthTouchData$Position("PositionGiftPanelTop", 1, 1L);
        PositionGiftPanelTop = growthTouchData$Position2;
        GrowthTouchData$Position growthTouchData$Position3 = new GrowthTouchData$Position("PositionDiamondListBanner", 2, 2);
        PositionDiamondListBanner = growthTouchData$Position3;
        GrowthTouchData$Position growthTouchData$Position4 = new GrowthTouchData$Position("PositionGiftPanelEntrance", 3, 22);
        PositionGiftPanelEntrance = growthTouchData$Position4;
        GrowthTouchData$Position[] growthTouchData$PositionArr = {growthTouchData$Position, growthTouchData$Position2, growthTouchData$Position3, growthTouchData$Position4};
        $VALUES = growthTouchData$PositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(growthTouchData$PositionArr);
    }

    public static GrowthTouchData$Position valueOf(String str) {
        return (GrowthTouchData$Position) Enum.valueOf(GrowthTouchData$Position.class, str);
    }

    public GrowthTouchData$Position(String str, int i, long j) {
        this.value = j;
    }
}
