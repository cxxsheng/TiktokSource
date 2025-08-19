package com.bytedance.android.live.link.player;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class DeviceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeviceType[] $VALUES;
    public static final DeviceType FOLD_FULL;
    public static final DeviceType NORMAL_MOBILE;
    public static final DeviceType NORMAL_MOBILE_H;
    public static final DeviceType PAD_H;
    public static final DeviceType PAD_V;

    public static EnumEntries<DeviceType> getEntries() {
        return $ENTRIES;
    }

    public static DeviceType[] values() {
        return (DeviceType[]) $VALUES.clone();
    }

    static {
        DeviceType deviceType = new DeviceType("NORMAL_MOBILE", 0);
        NORMAL_MOBILE = deviceType;
        DeviceType deviceType2 = new DeviceType("NORMAL_MOBILE_H", 1);
        NORMAL_MOBILE_H = deviceType2;
        DeviceType deviceType3 = new DeviceType("PAD_V", 2);
        PAD_V = deviceType3;
        DeviceType deviceType4 = new DeviceType("PAD_H", 3);
        PAD_H = deviceType4;
        DeviceType deviceType5 = new DeviceType("FOLD_FULL", 4);
        FOLD_FULL = deviceType5;
        DeviceType[] deviceTypeArr = {deviceType, deviceType2, deviceType3, deviceType4, deviceType5};
        $VALUES = deviceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceTypeArr);
    }

    public static DeviceType valueOf(String str) {
        return (DeviceType) Enum.valueOf(DeviceType.class, str);
    }

    public DeviceType(String str, int i) {
    }
}
