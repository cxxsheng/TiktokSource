package com.bytedance.android.livesdk.landscape;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes34.dex */
public interface ILandscapeSpiltManager {
    PropertyOwner getState();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State HIDE;
        public static final State HIDE_ANIMATING;
        public static final State SHOW;
        public static final State SHOW_ANIMATING;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final boolean willShow() {
            if (this != SHOW && this != SHOW_ANIMATING) {
                return false;
            }
            return true;
        }

        static {
            State state = new State("HIDE", 0);
            HIDE = state;
            State state2 = new State("HIDE_ANIMATING", 1);
            HIDE_ANIMATING = state2;
            State state3 = new State("SHOW_ANIMATING", 2);
            SHOW_ANIMATING = state3;
            State state4 = new State("SHOW", 3);
            SHOW = state4;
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
}
