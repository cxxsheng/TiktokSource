package com.bytedance.android.livesdk.interactivity.like.controller;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ State[] $VALUES;
    public static final State CLEAR;
    public static final State ENDING;
    public static final State LARGE;
    public static final State PROGRESS;
    public static final State SHOWING;
    public static final State TURNING_LARGE;

    public static EnumEntries<State> getEntries() {
        return $ENTRIES;
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }

    static {
        State state = new State("CLEAR", 0);
        CLEAR = state;
        State state2 = new State("SHOWING", 1);
        SHOWING = state2;
        State state3 = new State("PROGRESS", 2);
        PROGRESS = state3;
        State state4 = new State("TURNING_LARGE", 3);
        TURNING_LARGE = state4;
        State state5 = new State("LARGE", 4);
        LARGE = state5;
        State state6 = new State("ENDING", 5);
        ENDING = state6;
        State[] stateArr = {state, state2, state3, state4, state5, state6};
        $VALUES = stateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
    }

    public static State valueOf(String str) {
        return (State) Enum.valueOf(State.class, str);
    }

    public State(String str, int i) {
    }
}
