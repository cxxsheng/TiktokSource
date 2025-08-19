package com.bytedance.android.livesdk.arch.lifecycle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface ITbLifecycle {
    void LIZ(State state);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State Created;
        public static final State Destroyed;
        public static final State Hidden;
        public static final State Initialized;
        public static final State Showed;
        public static final State Started;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final boolean isShowOrHide() {
            State state = Showed;
            if (compareTo(Hidden) > 0 || compareTo(state) < 0) {
                return false;
            }
            return true;
        }

        static {
            State state = new State("Initialized", 0);
            Initialized = state;
            State state2 = new State("Created", 1);
            Created = state2;
            State state3 = new State("Started", 2);
            Started = state3;
            State state4 = new State("Showed", 3);
            Showed = state4;
            State state5 = new State("Hidden", 4);
            Hidden = state5;
            State state6 = new State("Destroyed", 5);
            Destroyed = state6;
            State[] stateArr = {state, state2, state3, state4, state5, state6};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public final boolean isAtLeast(State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (compareTo(state) >= 0) {
                return true;
            }
            return false;
        }

        public final boolean isAtMost(State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (compareTo(state) <= 0) {
                return true;
            }
            return false;
        }

        public State(String str, int i) {
        }
    }
}
