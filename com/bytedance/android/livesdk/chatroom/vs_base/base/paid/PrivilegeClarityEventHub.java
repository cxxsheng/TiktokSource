package com.bytedance.android.livesdk.chatroom.vs_base.base.paid;

import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes34.dex */
public final class PrivilegeClarityEventHub {
    public final NextLiveData<State> LIZ;
    public final NextLiveData<String> LIZIZ;
    public final NextLiveData<String> LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CLARITY_GUIDE;
        public static final State CLARITY_TEMP_WATCH;
        public static final State CLARITY_TEMP_WATCH_END;
        public static final State NONE;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final boolean isActive() {
            if (this != NONE) {
                return true;
            }
            return false;
        }

        public final boolean showPlayerCard() {
            if (this == CLARITY_TEMP_WATCH) {
                return true;
            }
            return false;
        }

        public final boolean showPlayerTips() {
            return isActive();
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("NONE", 0);
            NONE = state;
            State state2 = new State("CLARITY_GUIDE", 1);
            CLARITY_GUIDE = state2;
            State state3 = new State("CLARITY_TEMP_WATCH", 2);
            CLARITY_TEMP_WATCH = state3;
            State state4 = new State("CLARITY_TEMP_WATCH_END", 3);
            CLARITY_TEMP_WATCH_END = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public PrivilegeClarityEventHub() {
        NextLiveData<State> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(State.NONE);
        this.LIZ = nextLiveData;
        this.LIZIZ = new NextLiveData<>();
        this.LIZJ = new NextLiveData<>();
    }
}
