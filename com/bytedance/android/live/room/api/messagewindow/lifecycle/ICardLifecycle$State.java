package com.bytedance.android.live.room.api.messagewindow.lifecycle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ICardLifecycle$State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ICardLifecycle$State[] $VALUES;
    public static final ICardLifecycle$State Created;
    public static final ICardLifecycle$State Destroyed;
    public static final ICardLifecycle$State Hidden;
    public static final ICardLifecycle$State Initialized;
    public static final ICardLifecycle$State Showed;
    public static final ICardLifecycle$State Started;
    public static final ICardLifecycle$State Stored;

    public static EnumEntries<ICardLifecycle$State> getEntries() {
        return $ENTRIES;
    }

    public static ICardLifecycle$State[] values() {
        return (ICardLifecycle$State[]) $VALUES.clone();
    }

    public final boolean isShowOrHide() {
        ICardLifecycle$State iCardLifecycle$State = Showed;
        if (compareTo(Hidden) > 0 || compareTo(iCardLifecycle$State) < 0) {
            return false;
        }
        return true;
    }

    static {
        ICardLifecycle$State iCardLifecycle$State = new ICardLifecycle$State("Initialized", 0);
        Initialized = iCardLifecycle$State;
        ICardLifecycle$State iCardLifecycle$State2 = new ICardLifecycle$State("Created", 1);
        Created = iCardLifecycle$State2;
        ICardLifecycle$State iCardLifecycle$State3 = new ICardLifecycle$State("Stored", 2);
        Stored = iCardLifecycle$State3;
        ICardLifecycle$State iCardLifecycle$State4 = new ICardLifecycle$State("Started", 3);
        Started = iCardLifecycle$State4;
        ICardLifecycle$State iCardLifecycle$State5 = new ICardLifecycle$State("Showed", 4);
        Showed = iCardLifecycle$State5;
        ICardLifecycle$State iCardLifecycle$State6 = new ICardLifecycle$State("Hidden", 5);
        Hidden = iCardLifecycle$State6;
        ICardLifecycle$State iCardLifecycle$State7 = new ICardLifecycle$State("Destroyed", 6);
        Destroyed = iCardLifecycle$State7;
        ICardLifecycle$State[] iCardLifecycle$StateArr = {iCardLifecycle$State, iCardLifecycle$State2, iCardLifecycle$State3, iCardLifecycle$State4, iCardLifecycle$State5, iCardLifecycle$State6, iCardLifecycle$State7};
        $VALUES = iCardLifecycle$StateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iCardLifecycle$StateArr);
    }

    public static ICardLifecycle$State valueOf(String str) {
        return (ICardLifecycle$State) Enum.valueOf(ICardLifecycle$State.class, str);
    }

    public final boolean isAtLeast(ICardLifecycle$State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (compareTo(state) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean isAtMost(ICardLifecycle$State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (compareTo(state) <= 0) {
            return true;
        }
        return false;
    }

    public ICardLifecycle$State(String str, int i) {
    }
}
