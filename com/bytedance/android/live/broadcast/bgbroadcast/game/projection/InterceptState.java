package com.bytedance.android.live.broadcast.bgbroadcast.game.projection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class InterceptState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterceptState[] $VALUES;
    public static final InterceptState INTERCEPTED_STOP;
    public static final InterceptState INTERCEPTED_WAIT;
    public static final InterceptState NONE;
    public static final InterceptState REPUSH_STREAM;
    public static final InterceptState REQUEST_ERROR;
    public static final InterceptState REQUEST_PERMISSION;
    public static final InterceptState TIME_OUT;

    public static EnumEntries<InterceptState> getEntries() {
        return $ENTRIES;
    }

    public static InterceptState[] values() {
        return (InterceptState[]) $VALUES.clone();
    }

    static {
        InterceptState interceptState = new InterceptState("NONE", 0);
        NONE = interceptState;
        InterceptState interceptState2 = new InterceptState("INTERCEPTED_STOP", 1);
        INTERCEPTED_STOP = interceptState2;
        InterceptState interceptState3 = new InterceptState("INTERCEPTED_WAIT", 2);
        INTERCEPTED_WAIT = interceptState3;
        InterceptState interceptState4 = new InterceptState("REQUEST_PERMISSION", 3);
        REQUEST_PERMISSION = interceptState4;
        InterceptState interceptState5 = new InterceptState("REQUEST_ERROR", 4);
        REQUEST_ERROR = interceptState5;
        InterceptState interceptState6 = new InterceptState("REPUSH_STREAM", 5);
        REPUSH_STREAM = interceptState6;
        InterceptState interceptState7 = new InterceptState("TIME_OUT", 6);
        TIME_OUT = interceptState7;
        InterceptState[] interceptStateArr = {interceptState, interceptState2, interceptState3, interceptState4, interceptState5, interceptState6, interceptState7};
        $VALUES = interceptStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interceptStateArr);
    }

    public static InterceptState valueOf(String str) {
        return (InterceptState) Enum.valueOf(InterceptState.class, str);
    }

    public InterceptState(String str, int i) {
    }
}
