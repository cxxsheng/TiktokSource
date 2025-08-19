package com.bytedance.android.gamecp.base.gamedetail;

import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NewReverseConfig implements IUniversalBtnConfig {
    public final State LIZ;
    public final IUniversalBtnConfig LIZIZ;

    public final State getState() {
        return this.LIZ;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State CANCELRESERVE;
        public static final State GAMEONLINE;
        public static final State RESERVE;
        public static final State UNSUPPORT;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("RESERVE", 0);
            RESERVE = state;
            State state2 = new State("CANCELRESERVE", 1);
            CANCELRESERVE = state2;
            State state3 = new State("UNSUPPORT", 2);
            UNSUPPORT = state3;
            State state4 = new State("GAMEONLINE", 3);
            GAMEONLINE = state4;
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

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public final int getBackground(Context context) {
        return this.LIZIZ.getBackground(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public final String getMainText(Context context) {
        return this.LIZIZ.getMainText(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public final int getMainTextColor(Context context) {
        return this.LIZIZ.getMainTextColor(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public final String getSubText(Context context) {
        return this.LIZIZ.getSubText(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public final int getSubTextColor(Context context) {
        return this.LIZIZ.getSubTextColor(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public final int getSubTextStyle(Context context) {
        return this.LIZIZ.getSubTextStyle(context);
    }

    public NewReverseConfig(State state, IUniversalBtnConfig uiConfig) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZ = state;
        this.LIZIZ = uiConfig;
    }
}
