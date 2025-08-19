package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class RequestSongGoldMicrophoneState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestSongGoldMicrophoneState[] $VALUES;
    public static final RequestSongGoldMicrophoneState DIGITAL;
    public static final RequestSongGoldMicrophoneState HIDDEN;
    public static final RequestSongGoldMicrophoneState NOSING;
    public static final RequestSongGoldMicrophoneState PLUS_ANIM;
    public static final RequestSongGoldMicrophoneState SHOW_ANCHOR;
    public static final RequestSongGoldMicrophoneState SINGING;
    public static final RequestSongGoldMicrophoneState START_ANIM;
    public final int value;

    public static EnumEntries<RequestSongGoldMicrophoneState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RequestSongGoldMicrophoneState[] values() {
        return (RequestSongGoldMicrophoneState[]) $VALUES.clone();
    }

    static {
        RequestSongGoldMicrophoneState requestSongGoldMicrophoneState = new RequestSongGoldMicrophoneState("HIDDEN", 0, -1);
        HIDDEN = requestSongGoldMicrophoneState;
        RequestSongGoldMicrophoneState requestSongGoldMicrophoneState2 = new RequestSongGoldMicrophoneState("NOSING", 1, 0);
        NOSING = requestSongGoldMicrophoneState2;
        RequestSongGoldMicrophoneState requestSongGoldMicrophoneState3 = new RequestSongGoldMicrophoneState("SINGING", 2, 1);
        SINGING = requestSongGoldMicrophoneState3;
        RequestSongGoldMicrophoneState requestSongGoldMicrophoneState4 = new RequestSongGoldMicrophoneState("DIGITAL", 3, 2);
        DIGITAL = requestSongGoldMicrophoneState4;
        RequestSongGoldMicrophoneState requestSongGoldMicrophoneState5 = new RequestSongGoldMicrophoneState("PLUS_ANIM", 4, 3);
        PLUS_ANIM = requestSongGoldMicrophoneState5;
        RequestSongGoldMicrophoneState requestSongGoldMicrophoneState6 = new RequestSongGoldMicrophoneState("START_ANIM", 5, 4);
        START_ANIM = requestSongGoldMicrophoneState6;
        RequestSongGoldMicrophoneState requestSongGoldMicrophoneState7 = new RequestSongGoldMicrophoneState("SHOW_ANCHOR", 6, 5);
        SHOW_ANCHOR = requestSongGoldMicrophoneState7;
        RequestSongGoldMicrophoneState[] requestSongGoldMicrophoneStateArr = {requestSongGoldMicrophoneState, requestSongGoldMicrophoneState2, requestSongGoldMicrophoneState3, requestSongGoldMicrophoneState4, requestSongGoldMicrophoneState5, requestSongGoldMicrophoneState6, requestSongGoldMicrophoneState7};
        $VALUES = requestSongGoldMicrophoneStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestSongGoldMicrophoneStateArr);
    }

    public static RequestSongGoldMicrophoneState valueOf(String str) {
        return (RequestSongGoldMicrophoneState) Enum.valueOf(RequestSongGoldMicrophoneState.class, str);
    }

    public RequestSongGoldMicrophoneState(String str, int i, int i2) {
        this.value = i2;
    }
}
