package com.bytedance.android.livesdk.chatroom.event.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MonitorMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MonitorMessageType[] $VALUES;
    public static final MonitorMessageType CLOSE_LIVE;
    public static final MonitorMessageType PASS_VERIFY;
    public static final MonitorMessageType SHOW_VERIFY;
    public static final MonitorMessageType UNKNOWN;

    public static EnumEntries<MonitorMessageType> getEntries() {
        return $ENTRIES;
    }

    public static MonitorMessageType[] values() {
        return (MonitorMessageType[]) $VALUES.clone();
    }

    static {
        MonitorMessageType monitorMessageType = new MonitorMessageType("UNKNOWN", 0);
        UNKNOWN = monitorMessageType;
        MonitorMessageType monitorMessageType2 = new MonitorMessageType("SHOW_VERIFY", 1);
        SHOW_VERIFY = monitorMessageType2;
        MonitorMessageType monitorMessageType3 = new MonitorMessageType("CLOSE_LIVE", 2);
        CLOSE_LIVE = monitorMessageType3;
        MonitorMessageType monitorMessageType4 = new MonitorMessageType("PASS_VERIFY", 3);
        PASS_VERIFY = monitorMessageType4;
        MonitorMessageType[] monitorMessageTypeArr = {monitorMessageType, monitorMessageType2, monitorMessageType3, monitorMessageType4};
        $VALUES = monitorMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(monitorMessageTypeArr);
    }

    public static MonitorMessageType valueOf(String str) {
        return (MonitorMessageType) Enum.valueOf(MonitorMessageType.class, str);
    }

    public MonitorMessageType(String str, int i) {
    }
}
