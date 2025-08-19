package com.bytedance.android.livesdk.chatroom.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ProbeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProbeState[] $VALUES;
    public static final ProbeState ERROR;
    public static final ProbeState NONE;
    public static final ProbeState RELEASE;
    public static final ProbeState START;
    public static final ProbeState STOP;
    public static final ProbeState SUCCESS;

    public static EnumEntries<ProbeState> getEntries() {
        return $ENTRIES;
    }

    public static ProbeState[] values() {
        return (ProbeState[]) $VALUES.clone();
    }

    static {
        ProbeState probeState = new ProbeState("NONE", 0);
        NONE = probeState;
        ProbeState probeState2 = new ProbeState("START", 1);
        START = probeState2;
        ProbeState probeState3 = new ProbeState("STOP", 2);
        STOP = probeState3;
        ProbeState probeState4 = new ProbeState("ERROR", 3);
        ERROR = probeState4;
        ProbeState probeState5 = new ProbeState("SUCCESS", 4);
        SUCCESS = probeState5;
        ProbeState probeState6 = new ProbeState("RELEASE", 5);
        RELEASE = probeState6;
        ProbeState[] probeStateArr = {probeState, probeState2, probeState3, probeState4, probeState5, probeState6};
        $VALUES = probeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(probeStateArr);
    }

    public static ProbeState valueOf(String str) {
        return (ProbeState) Enum.valueOf(ProbeState.class, str);
    }

    public ProbeState(String str, int i) {
    }
}
