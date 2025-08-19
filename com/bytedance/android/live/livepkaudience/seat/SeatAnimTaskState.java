package com.bytedance.android.live.livepkaudience.seat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class SeatAnimTaskState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeatAnimTaskState[] $VALUES;
    public static final SeatAnimTaskState DYNAMIC_EMOJI;
    public static final SeatAnimTaskState GUEST_BATTLE_ANIM;
    public static final SeatAnimTaskState IDLE;
    public static final SeatAnimTaskState KTV_SINGER_ANIMA;
    public static final SeatAnimTaskState LINK_SUC_ANIM;

    public static EnumEntries<SeatAnimTaskState> getEntries() {
        return $ENTRIES;
    }

    public static SeatAnimTaskState[] values() {
        return (SeatAnimTaskState[]) $VALUES.clone();
    }

    static {
        SeatAnimTaskState seatAnimTaskState = new SeatAnimTaskState("IDLE", 0);
        IDLE = seatAnimTaskState;
        SeatAnimTaskState seatAnimTaskState2 = new SeatAnimTaskState("LINK_SUC_ANIM", 1);
        LINK_SUC_ANIM = seatAnimTaskState2;
        SeatAnimTaskState seatAnimTaskState3 = new SeatAnimTaskState("DYNAMIC_EMOJI", 2);
        DYNAMIC_EMOJI = seatAnimTaskState3;
        SeatAnimTaskState seatAnimTaskState4 = new SeatAnimTaskState("KTV_SINGER_ANIMA", 3);
        KTV_SINGER_ANIMA = seatAnimTaskState4;
        SeatAnimTaskState seatAnimTaskState5 = new SeatAnimTaskState("GUEST_BATTLE_ANIM", 4);
        GUEST_BATTLE_ANIM = seatAnimTaskState5;
        SeatAnimTaskState[] seatAnimTaskStateArr = {seatAnimTaskState, seatAnimTaskState2, seatAnimTaskState3, seatAnimTaskState4, seatAnimTaskState5};
        $VALUES = seatAnimTaskStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seatAnimTaskStateArr);
    }

    public static SeatAnimTaskState valueOf(String str) {
        return (SeatAnimTaskState) Enum.valueOf(SeatAnimTaskState.class, str);
    }

    public SeatAnimTaskState(String str, int i) {
    }
}
