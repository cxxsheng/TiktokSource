package com.bytedance.android.live.liveinteract.api.chatroom.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class KtvRoomLyricsStateEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ KtvRoomLyricsStateEventType[] $VALUES;
    public static final KtvRoomLyricsStateEventType CLOSE_KTV_ROOM;
    public static final KtvRoomLyricsStateEventType PAUSE_SING;
    public static final KtvRoomLyricsStateEventType PREPARE;
    public static final KtvRoomLyricsStateEventType RESUME_SING;
    public static final KtvRoomLyricsStateEventType SING;
    public static final KtvRoomLyricsStateEventType SINGER_BEGIN_SING;
    public static final KtvRoomLyricsStateEventType START_KTV_ROOM;
    public static final KtvRoomLyricsStateEventType STOP_SING;
    public static final KtvRoomLyricsStateEventType TURNING_NEXT;
    public static final KtvRoomLyricsStateEventType UNKNOWN;
    public final int value;

    public static EnumEntries<KtvRoomLyricsStateEventType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static KtvRoomLyricsStateEventType[] values() {
        return (KtvRoomLyricsStateEventType[]) $VALUES.clone();
    }

    static {
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType = new KtvRoomLyricsStateEventType("UNKNOWN", 0, 0);
        UNKNOWN = ktvRoomLyricsStateEventType;
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType2 = new KtvRoomLyricsStateEventType("START_KTV_ROOM", 1, 1);
        START_KTV_ROOM = ktvRoomLyricsStateEventType2;
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType3 = new KtvRoomLyricsStateEventType("TURNING_NEXT", 2, 2);
        TURNING_NEXT = ktvRoomLyricsStateEventType3;
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType4 = new KtvRoomLyricsStateEventType("SINGER_BEGIN_SING", 3, 3);
        SINGER_BEGIN_SING = ktvRoomLyricsStateEventType4;
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType5 = new KtvRoomLyricsStateEventType("SING", 4, 4);
        SING = ktvRoomLyricsStateEventType5;
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType6 = new KtvRoomLyricsStateEventType("PAUSE_SING", 5, 5);
        PAUSE_SING = ktvRoomLyricsStateEventType6;
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType7 = new KtvRoomLyricsStateEventType("RESUME_SING", 6, 6);
        RESUME_SING = ktvRoomLyricsStateEventType7;
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType8 = new KtvRoomLyricsStateEventType("STOP_SING", 7, 7);
        STOP_SING = ktvRoomLyricsStateEventType8;
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType9 = new KtvRoomLyricsStateEventType("CLOSE_KTV_ROOM", 8, 8);
        CLOSE_KTV_ROOM = ktvRoomLyricsStateEventType9;
        KtvRoomLyricsStateEventType ktvRoomLyricsStateEventType10 = new KtvRoomLyricsStateEventType("PREPARE", 9, 9);
        PREPARE = ktvRoomLyricsStateEventType10;
        KtvRoomLyricsStateEventType[] ktvRoomLyricsStateEventTypeArr = {ktvRoomLyricsStateEventType, ktvRoomLyricsStateEventType2, ktvRoomLyricsStateEventType3, ktvRoomLyricsStateEventType4, ktvRoomLyricsStateEventType5, ktvRoomLyricsStateEventType6, ktvRoomLyricsStateEventType7, ktvRoomLyricsStateEventType8, ktvRoomLyricsStateEventType9, ktvRoomLyricsStateEventType10};
        $VALUES = ktvRoomLyricsStateEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ktvRoomLyricsStateEventTypeArr);
    }

    public static KtvRoomLyricsStateEventType valueOf(String str) {
        return (KtvRoomLyricsStateEventType) Enum.valueOf(KtvRoomLyricsStateEventType.class, str);
    }

    public KtvRoomLyricsStateEventType(String str, int i, int i2) {
        this.value = i2;
    }
}
