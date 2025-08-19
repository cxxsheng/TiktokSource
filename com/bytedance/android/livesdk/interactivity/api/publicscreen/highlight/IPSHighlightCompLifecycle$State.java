package com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class IPSHighlightCompLifecycle$State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IPSHighlightCompLifecycle$State[] $VALUES;
    public static final IPSHighlightCompLifecycle$State Created;
    public static final IPSHighlightCompLifecycle$State Destroyed;
    public static final IPSHighlightCompLifecycle$State Hidden;
    public static final IPSHighlightCompLifecycle$State Initialized;
    public static final IPSHighlightCompLifecycle$State Showed;
    public static final IPSHighlightCompLifecycle$State Started;

    public static EnumEntries<IPSHighlightCompLifecycle$State> getEntries() {
        return $ENTRIES;
    }

    public static IPSHighlightCompLifecycle$State[] values() {
        return (IPSHighlightCompLifecycle$State[]) $VALUES.clone();
    }

    static {
        IPSHighlightCompLifecycle$State iPSHighlightCompLifecycle$State = new IPSHighlightCompLifecycle$State("Initialized", 0);
        Initialized = iPSHighlightCompLifecycle$State;
        IPSHighlightCompLifecycle$State iPSHighlightCompLifecycle$State2 = new IPSHighlightCompLifecycle$State("Created", 1);
        Created = iPSHighlightCompLifecycle$State2;
        IPSHighlightCompLifecycle$State iPSHighlightCompLifecycle$State3 = new IPSHighlightCompLifecycle$State("Started", 2);
        Started = iPSHighlightCompLifecycle$State3;
        IPSHighlightCompLifecycle$State iPSHighlightCompLifecycle$State4 = new IPSHighlightCompLifecycle$State("Showed", 3);
        Showed = iPSHighlightCompLifecycle$State4;
        IPSHighlightCompLifecycle$State iPSHighlightCompLifecycle$State5 = new IPSHighlightCompLifecycle$State("Hidden", 4);
        Hidden = iPSHighlightCompLifecycle$State5;
        IPSHighlightCompLifecycle$State iPSHighlightCompLifecycle$State6 = new IPSHighlightCompLifecycle$State("Destroyed", 5);
        Destroyed = iPSHighlightCompLifecycle$State6;
        IPSHighlightCompLifecycle$State[] iPSHighlightCompLifecycle$StateArr = {iPSHighlightCompLifecycle$State, iPSHighlightCompLifecycle$State2, iPSHighlightCompLifecycle$State3, iPSHighlightCompLifecycle$State4, iPSHighlightCompLifecycle$State5, iPSHighlightCompLifecycle$State6};
        $VALUES = iPSHighlightCompLifecycle$StateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iPSHighlightCompLifecycle$StateArr);
    }

    public static IPSHighlightCompLifecycle$State valueOf(String str) {
        return (IPSHighlightCompLifecycle$State) Enum.valueOf(IPSHighlightCompLifecycle$State.class, str);
    }

    public final boolean isAtLeast(IPSHighlightCompLifecycle$State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (compareTo(state) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean isAtMost(IPSHighlightCompLifecycle$State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (compareTo(state) <= 0) {
            return true;
        }
        return false;
    }

    public IPSHighlightCompLifecycle$State(String str, int i) {
    }
}
