package com.bytedance.android.live.liveinteract.multiscene;

import X.C08H1;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RoomJoinStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RoomJoinStatus[] $VALUES;
    public static final C08H1 Companion;
    public static final RoomJoinStatus ROOM_BATTLE_MATCHING;
    public static final RoomJoinStatus UNKNOWN;
    public final int value;

    public static EnumEntries<RoomJoinStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RoomJoinStatus[] values() {
        return (RoomJoinStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.08H1] */
    static {
        RoomJoinStatus roomJoinStatus = new RoomJoinStatus("UNKNOWN", 0, 0);
        UNKNOWN = roomJoinStatus;
        RoomJoinStatus roomJoinStatus2 = new RoomJoinStatus("ROOM_BATTLE_MATCHING", 1, 1);
        ROOM_BATTLE_MATCHING = roomJoinStatus2;
        RoomJoinStatus[] roomJoinStatusArr = {roomJoinStatus, roomJoinStatus2};
        $VALUES = roomJoinStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(roomJoinStatusArr);
        Companion = new Object() { // from class: X.08H1
        };
    }

    public static RoomJoinStatus valueOf(String str) {
        return (RoomJoinStatus) Enum.valueOf(RoomJoinStatus.class, str);
    }

    public RoomJoinStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
