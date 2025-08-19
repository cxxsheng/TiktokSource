package com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class RoomStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomStatus[] $VALUES;
    public static final RoomStatus CLOSED;
    public static final RoomStatus LIVING;
    public static final RoomStatus PAUSE;
    public final int type;

    public static EnumEntries<RoomStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static RoomStatus[] values() {
        return (RoomStatus[]) $VALUES.clone();
    }

    static {
        RoomStatus roomStatus = new RoomStatus("LIVING", 0, 2);
        LIVING = roomStatus;
        RoomStatus roomStatus2 = new RoomStatus("PAUSE", 1, 3);
        PAUSE = roomStatus2;
        RoomStatus roomStatus3 = new RoomStatus("CLOSED", 2, 4);
        CLOSED = roomStatus3;
        RoomStatus[] roomStatusArr = {roomStatus, roomStatus2, roomStatus3};
        $VALUES = roomStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomStatusArr);
    }

    public static RoomStatus valueOf(String str) {
        return (RoomStatus) Enum.valueOf(RoomStatus.class, str);
    }

    public RoomStatus(String str, int i, int i2) {
        this.type = i2;
    }
}
