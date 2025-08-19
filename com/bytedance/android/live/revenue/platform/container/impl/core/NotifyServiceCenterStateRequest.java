package com.bytedance.android.live.revenue.platform.container.impl.core;

import X.C21122917ea;
import X.InterfaceC21122617eX;
import X.InterfaceC21248317yo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface NotifyServiceCenterStateRequest extends InterfaceC21248317yo<NotifyServiceCenterStateRequest> {
    public static final C21122917ea LJJZZIII = C21122917ea.LIZ;

    String getServiceVersion();

    int getState();

    InterfaceC21122617eX getStateLoaded();

    void setState(int i);

    void setStateLoaded(InterfaceC21122617eX interfaceC21122617eX);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State PRE_STARTED;
        public static final State SCRIPTS_LOADED;
        public static final State SERVICES_LOADED;
        public static final State STARTED;
        public static final State STOPPED;
        public static final State UNKNOWN;
        public final int tag;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final int getTag() {
            return this.tag;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("UNKNOWN", 0, 0);
            UNKNOWN = state;
            State state2 = new State("STARTED", 1, 1);
            STARTED = state2;
            State state3 = new State("SCRIPTS_LOADED", 2, 3);
            SCRIPTS_LOADED = state3;
            State state4 = new State("SERVICES_LOADED", 3, 4);
            SERVICES_LOADED = state4;
            State state5 = new State("STOPPED", 4, 20);
            STOPPED = state5;
            State state6 = new State("PRE_STARTED", 5, 21);
            PRE_STARTED = state6;
            State[] stateArr = {state, state2, state3, state4, state5, state6};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i, int i2) {
            this.tag = i2;
        }
    }
}
