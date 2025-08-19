package com.bytedance.android.livehostapi.business.castscreen.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveCastPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveCastPlayState[] $VALUES;
    public static final LiveCastPlayState COMPLETE;
    public static final LiveCastPlayState LOADING;
    public static final LiveCastPlayState PAUSED;
    public static final LiveCastPlayState PLAYING;
    public static final LiveCastPlayState STOP;
    public static final LiveCastPlayState UNKNOWN;

    public static EnumEntries<LiveCastPlayState> getEntries() {
        return $ENTRIES;
    }

    public static LiveCastPlayState[] values() {
        return (LiveCastPlayState[]) $VALUES.clone();
    }

    static {
        LiveCastPlayState liveCastPlayState = new LiveCastPlayState("UNKNOWN", 0);
        UNKNOWN = liveCastPlayState;
        LiveCastPlayState liveCastPlayState2 = new LiveCastPlayState("LOADING", 1);
        LOADING = liveCastPlayState2;
        LiveCastPlayState liveCastPlayState3 = new LiveCastPlayState("PLAYING", 2);
        PLAYING = liveCastPlayState3;
        LiveCastPlayState liveCastPlayState4 = new LiveCastPlayState("PAUSED", 3);
        PAUSED = liveCastPlayState4;
        LiveCastPlayState liveCastPlayState5 = new LiveCastPlayState("STOP", 4);
        STOP = liveCastPlayState5;
        LiveCastPlayState liveCastPlayState6 = new LiveCastPlayState("COMPLETE", 5);
        COMPLETE = liveCastPlayState6;
        LiveCastPlayState[] liveCastPlayStateArr = {liveCastPlayState, liveCastPlayState2, liveCastPlayState3, liveCastPlayState4, liveCastPlayState5, liveCastPlayState6};
        $VALUES = liveCastPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveCastPlayStateArr);
    }

    public static LiveCastPlayState valueOf(String str) {
        return (LiveCastPlayState) Enum.valueOf(LiveCastPlayState.class, str);
    }

    public LiveCastPlayState(String str, int i) {
    }
}
