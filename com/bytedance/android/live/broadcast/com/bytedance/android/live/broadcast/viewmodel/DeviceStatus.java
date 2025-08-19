package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class DeviceStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeviceStatus[] $VALUES;
    public static final DeviceStatus CONNECTING;
    public static final DeviceStatus DISCONNECTED;
    public static final DeviceStatus PLAYING;
    public final int type;

    public static EnumEntries<DeviceStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static DeviceStatus[] values() {
        return (DeviceStatus[]) $VALUES.clone();
    }

    static {
        DeviceStatus deviceStatus = new DeviceStatus("CONNECTING", 0, 1);
        CONNECTING = deviceStatus;
        DeviceStatus deviceStatus2 = new DeviceStatus("PLAYING", 1, 2);
        PLAYING = deviceStatus2;
        DeviceStatus deviceStatus3 = new DeviceStatus("DISCONNECTED", 2, 3);
        DISCONNECTED = deviceStatus3;
        DeviceStatus[] deviceStatusArr = {deviceStatus, deviceStatus2, deviceStatus3};
        $VALUES = deviceStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceStatusArr);
    }

    public static DeviceStatus valueOf(String str) {
        return (DeviceStatus) Enum.valueOf(DeviceStatus.class, str);
    }

    public DeviceStatus(String str, int i, int i2) {
        this.type = i2;
    }
}
