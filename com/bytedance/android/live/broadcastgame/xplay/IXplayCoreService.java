package com.bytedance.android.live.broadcastgame.xplay;

import X.C1477500oRV;
import android.view.View;
import io.reactivex.subjects.PublishSubject;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public interface IXplayCoreService {
    void LJJLIIIJLLLLLLLZ();

    void LJJLIIJ();

    PublishSubject LJJLIL();

    PublishSubject LJJLJ();

    void LJJLL(boolean z);

    Boolean LJJZ();

    View LJJZZI();

    void LJLI(boolean z);

    void LJLIIIL(C1477500oRV c1477500oRV);

    PublishSubject LJLIIL();

    PublishSubject getOnError();

    String getRtcExtInfo();

    C1477500oRV getStartParams();

    State getState();

    View getXplayView();

    void pauseGame();

    void resumeGame();

    void setRtcExtInfo(String str);

    void updateEnableAudioFrame(boolean z);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State Loaded;
        public static final State Loading;
        public static final State Running;
        public static final State Stopped;
        public static final State SwitchToGuide;
        public static final State SwitchToHost;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("Stopped", 0);
            Stopped = state;
            State state2 = new State("Loading", 1);
            Loading = state2;
            State state3 = new State("Loaded", 2);
            Loaded = state3;
            State state4 = new State("Running", 3);
            Running = state4;
            State state5 = new State("SwitchToGuide", 4);
            SwitchToGuide = state5;
            State state6 = new State("SwitchToHost", 5);
            SwitchToHost = state6;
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
