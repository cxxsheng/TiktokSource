package com.bytedance.android.livesdk.chatroom.vs_base.base.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ReplayRoomState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplayRoomState[] $VALUES;
    public static final ReplayRoomState DETACHED;
    public static final ReplayRoomState IDLE;
    public static final ReplayRoomState INITIALIZED;
    public static final ReplayRoomState PREPARED;
    public static final ReplayRoomState PREPARING;
    public static final ReplayRoomState PREPARING_WITH_PRE_SHOW;
    public static final ReplayRoomState VIDEO_FINISHED;
    public static final ReplayRoomState VIDEO_STARTED;

    public static EnumEntries<ReplayRoomState> getEntries() {
        return $ENTRIES;
    }

    public static ReplayRoomState[] values() {
        return (ReplayRoomState[]) $VALUES.clone();
    }

    static {
        ReplayRoomState replayRoomState = new ReplayRoomState("IDLE", 0);
        IDLE = replayRoomState;
        ReplayRoomState replayRoomState2 = new ReplayRoomState("INITIALIZED", 1);
        INITIALIZED = replayRoomState2;
        ReplayRoomState replayRoomState3 = new ReplayRoomState("PREPARING", 2);
        PREPARING = replayRoomState3;
        ReplayRoomState replayRoomState4 = new ReplayRoomState("PREPARING_WITH_PRE_SHOW", 3);
        PREPARING_WITH_PRE_SHOW = replayRoomState4;
        ReplayRoomState replayRoomState5 = new ReplayRoomState("PREPARED", 4);
        PREPARED = replayRoomState5;
        ReplayRoomState replayRoomState6 = new ReplayRoomState("VIDEO_STARTED", 5);
        VIDEO_STARTED = replayRoomState6;
        ReplayRoomState replayRoomState7 = new ReplayRoomState("VIDEO_FINISHED", 6);
        VIDEO_FINISHED = replayRoomState7;
        ReplayRoomState replayRoomState8 = new ReplayRoomState("DETACHED", 7);
        DETACHED = replayRoomState8;
        ReplayRoomState[] replayRoomStateArr = {replayRoomState, replayRoomState2, replayRoomState3, replayRoomState4, replayRoomState5, replayRoomState6, replayRoomState7, replayRoomState8};
        $VALUES = replayRoomStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replayRoomStateArr);
    }

    public static ReplayRoomState valueOf(String str) {
        return (ReplayRoomState) Enum.valueOf(ReplayRoomState.class, str);
    }

    public ReplayRoomState(String str, int i) {
    }
}
