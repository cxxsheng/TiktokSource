package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RequestSongSingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestSongSingState[] $VALUES;
    public static final RequestSongSingState STATE_NOSING;
    public static final RequestSongSingState STATE_SINGING;
    public static final RequestSongSingState STATE_START_SING;
    public final int value;

    public static EnumEntries<RequestSongSingState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RequestSongSingState[] values() {
        return (RequestSongSingState[]) $VALUES.clone();
    }

    static {
        RequestSongSingState requestSongSingState = new RequestSongSingState("STATE_NOSING", 0, 0);
        STATE_NOSING = requestSongSingState;
        RequestSongSingState requestSongSingState2 = new RequestSongSingState("STATE_SINGING", 1, 1);
        STATE_SINGING = requestSongSingState2;
        RequestSongSingState requestSongSingState3 = new RequestSongSingState("STATE_START_SING", 2, 2);
        STATE_START_SING = requestSongSingState3;
        RequestSongSingState[] requestSongSingStateArr = {requestSongSingState, requestSongSingState2, requestSongSingState3};
        $VALUES = requestSongSingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestSongSingStateArr);
    }

    public static RequestSongSingState valueOf(String str) {
        return (RequestSongSingState) Enum.valueOf(RequestSongSingState.class, str);
    }

    public RequestSongSingState(String str, int i, int i2) {
        this.value = i2;
    }
}
