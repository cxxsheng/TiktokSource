package com.bytedance.android.live.liveinteract.plantform.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class PublicStreamPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicStreamPlayState[] $VALUES;
    public static final PublicStreamPlayState End;
    public static final PublicStreamPlayState Fallback;
    public static final PublicStreamPlayState None;
    public static final PublicStreamPlayState Playing;
    public static final PublicStreamPlayState Pulling;

    public static EnumEntries<PublicStreamPlayState> getEntries() {
        return $ENTRIES;
    }

    public final boolean usingMcu() {
        if (this == Playing) {
            return true;
        }
        return false;
    }

    public static PublicStreamPlayState[] values() {
        return (PublicStreamPlayState[]) $VALUES.clone();
    }

    static {
        PublicStreamPlayState publicStreamPlayState = new PublicStreamPlayState("None", 0);
        None = publicStreamPlayState;
        PublicStreamPlayState publicStreamPlayState2 = new PublicStreamPlayState("Pulling", 1);
        Pulling = publicStreamPlayState2;
        PublicStreamPlayState publicStreamPlayState3 = new PublicStreamPlayState("Playing", 2);
        Playing = publicStreamPlayState3;
        PublicStreamPlayState publicStreamPlayState4 = new PublicStreamPlayState("Fallback", 3);
        Fallback = publicStreamPlayState4;
        PublicStreamPlayState publicStreamPlayState5 = new PublicStreamPlayState("End", 4);
        End = publicStreamPlayState5;
        PublicStreamPlayState[] publicStreamPlayStateArr = {publicStreamPlayState, publicStreamPlayState2, publicStreamPlayState3, publicStreamPlayState4, publicStreamPlayState5};
        $VALUES = publicStreamPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicStreamPlayStateArr);
    }

    public static PublicStreamPlayState valueOf(String str) {
        return (PublicStreamPlayState) Enum.valueOf(PublicStreamPlayState.class, str);
    }

    public PublicStreamPlayState(String str, int i) {
    }
}
