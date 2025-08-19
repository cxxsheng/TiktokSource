package com.bytedance.android.live.recharge.order;

import X.AbstractC21156117jw;
import X.C21158117kG;
import X.C21167817lp;
import X.C21174317ms;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes39.dex */
public interface Order {
    C21167817lp LIZ();

    AbstractC21156117jw getDeal();

    C21158117kG getProgress();

    Object getResult();

    C21158117kG getState();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State Accepted;
        public static final State Canceled;
        public static final State Failed;
        public static final State Open;
        public static final State Successful;
        public static final State Transmitting;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final boolean isClosed() {
            int i = C21174317ms.LIZ[ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                return true;
            }
            return false;
        }

        static {
            State state = new State("Open", 0);
            Open = state;
            State state2 = new State("Accepted", 1);
            Accepted = state2;
            State state3 = new State("Successful", 2);
            Successful = state3;
            State state4 = new State("Failed", 3);
            Failed = state4;
            State state5 = new State("Canceled", 4);
            Canceled = state5;
            State state6 = new State("Transmitting", 5);
            Transmitting = state6;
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
}
