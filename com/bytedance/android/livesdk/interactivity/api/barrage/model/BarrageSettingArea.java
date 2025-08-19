package com.bytedance.android.livesdk.interactivity.api.barrage.model;

import X.C1602870rhi;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class BarrageSettingArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BarrageSettingArea[] $VALUES;
    public static final BarrageSettingArea CLOSE;
    public static final C1602870rhi Companion;
    public static final BarrageSettingArea FULL;
    public static final BarrageSettingArea HALF;
    public static final BarrageSettingArea TOP;
    public final int area;

    public static EnumEntries<BarrageSettingArea> getEntries() {
        return $ENTRIES;
    }

    public final int getArea() {
        return this.area;
    }

    public static BarrageSettingArea[] values() {
        return (BarrageSettingArea[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0rhi] */
    static {
        BarrageSettingArea barrageSettingArea = new BarrageSettingArea("CLOSE", 0, 0);
        CLOSE = barrageSettingArea;
        BarrageSettingArea barrageSettingArea2 = new BarrageSettingArea("TOP", 1, 1);
        TOP = barrageSettingArea2;
        BarrageSettingArea barrageSettingArea3 = new BarrageSettingArea("HALF", 2, 2);
        HALF = barrageSettingArea3;
        BarrageSettingArea barrageSettingArea4 = new BarrageSettingArea("FULL", 3, 3);
        FULL = barrageSettingArea4;
        BarrageSettingArea[] barrageSettingAreaArr = {barrageSettingArea, barrageSettingArea2, barrageSettingArea3, barrageSettingArea4};
        $VALUES = barrageSettingAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(barrageSettingAreaArr);
        Companion = new Object() { // from class: X.0rhi
        };
    }

    public static BarrageSettingArea valueOf(String str) {
        return (BarrageSettingArea) Enum.valueOf(BarrageSettingArea.class, str);
    }

    public BarrageSettingArea(String str, int i, int i2) {
        this.area = i2;
    }
}
