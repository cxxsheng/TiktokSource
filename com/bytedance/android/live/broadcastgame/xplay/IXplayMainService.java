package com.bytedance.android.live.broadcastgame.xplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public interface IXplayMainService {
    void LIZJ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State Preloaded;
        public static final State Preloading;
        public static final State Started;
        public static final State Starting;
        public static final State StartingFailed;
        public static final State Uninitialized;
        public final int precedence;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("Uninitialized", 0, 0);
            Uninitialized = state;
            State state2 = new State("Preloading", 1, 1);
            Preloading = state2;
            State state3 = new State("Preloaded", 2, 2);
            Preloaded = state3;
            State state4 = new State("StartingFailed", 3, 2);
            StartingFailed = state4;
            State state5 = new State("Starting", 4, 3);
            Starting = state5;
            State state6 = new State("Started", 5, 4);
            Started = state6;
            State[] stateArr = {state, state2, state3, state4, state5, state6};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public final boolean isAtLeast(State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (this.precedence >= state.precedence) {
                return true;
            }
            return false;
        }

        public State(String str, int i, int i2) {
            this.precedence = i2;
        }
    }
}
