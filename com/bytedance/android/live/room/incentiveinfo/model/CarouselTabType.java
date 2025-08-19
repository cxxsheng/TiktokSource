package com.bytedance.android.live.room.incentiveinfo.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CarouselTabType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CarouselTabType[] $VALUES;
    public static final CarouselTabType ANCHOR_TRAFFIC_SUPPORT;
    public static final CarouselTabType DOU_PLUS;
    public static final CarouselTabType FRESHMAN_SUPPORT;
    public static final CarouselTabType ROOM_INDICATOR;
    public final int value;

    public static EnumEntries<CarouselTabType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CarouselTabType[] values() {
        return (CarouselTabType[]) $VALUES.clone();
    }

    static {
        CarouselTabType carouselTabType = new CarouselTabType("DOU_PLUS", 0, 1);
        DOU_PLUS = carouselTabType;
        CarouselTabType carouselTabType2 = new CarouselTabType("FRESHMAN_SUPPORT", 1, 2);
        FRESHMAN_SUPPORT = carouselTabType2;
        CarouselTabType carouselTabType3 = new CarouselTabType("ANCHOR_TRAFFIC_SUPPORT", 2, 3);
        ANCHOR_TRAFFIC_SUPPORT = carouselTabType3;
        CarouselTabType carouselTabType4 = new CarouselTabType("ROOM_INDICATOR", 3, 4);
        ROOM_INDICATOR = carouselTabType4;
        CarouselTabType[] carouselTabTypeArr = {carouselTabType, carouselTabType2, carouselTabType3, carouselTabType4};
        $VALUES = carouselTabTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(carouselTabTypeArr);
    }

    public static CarouselTabType valueOf(String str) {
        return (CarouselTabType) Enum.valueOf(CarouselTabType.class, str);
    }

    public CarouselTabType(String str, int i, int i2) {
        this.value = i2;
    }
}
