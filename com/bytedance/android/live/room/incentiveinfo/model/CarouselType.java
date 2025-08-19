package com.bytedance.android.live.room.incentiveinfo.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CarouselType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CarouselType[] $VALUES;
    public static final CarouselType ADD;
    public static final CarouselType REMOVE;
    public static final CarouselType UPDATE;

    public static EnumEntries<CarouselType> getEntries() {
        return $ENTRIES;
    }

    public static CarouselType[] values() {
        return (CarouselType[]) $VALUES.clone();
    }

    static {
        CarouselType carouselType = new CarouselType("ADD", 0);
        ADD = carouselType;
        CarouselType carouselType2 = new CarouselType("REMOVE", 1);
        REMOVE = carouselType2;
        CarouselType carouselType3 = new CarouselType("UPDATE", 2);
        UPDATE = carouselType3;
        CarouselType[] carouselTypeArr = {carouselType, carouselType2, carouselType3};
        $VALUES = carouselTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(carouselTypeArr);
    }

    public static CarouselType valueOf(String str) {
        return (CarouselType) Enum.valueOf(CarouselType.class, str);
    }

    public CarouselType(String str, int i) {
    }
}
