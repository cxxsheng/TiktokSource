package com.bytedance.android.live.broadcast.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class PreInitState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreInitState[] $VALUES;
    public static final PreInitState COMPLETE;
    public static final PreInitState DISABLE;
    public static final PreInitState ERROR;
    public static final PreInitState LOADING;
    public static final PreInitState WAITING;

    public static EnumEntries<PreInitState> getEntries() {
        return $ENTRIES;
    }

    public static PreInitState[] values() {
        return (PreInitState[]) $VALUES.clone();
    }

    static {
        PreInitState preInitState = new PreInitState("COMPLETE", 0);
        COMPLETE = preInitState;
        PreInitState preInitState2 = new PreInitState("WAITING", 1);
        WAITING = preInitState2;
        PreInitState preInitState3 = new PreInitState("LOADING", 2);
        LOADING = preInitState3;
        PreInitState preInitState4 = new PreInitState("DISABLE", 3);
        DISABLE = preInitState4;
        PreInitState preInitState5 = new PreInitState("ERROR", 4);
        ERROR = preInitState5;
        PreInitState[] preInitStateArr = {preInitState, preInitState2, preInitState3, preInitState4, preInitState5};
        $VALUES = preInitStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preInitStateArr);
    }

    public static PreInitState valueOf(String str) {
        return (PreInitState) Enum.valueOf(PreInitState.class, str);
    }

    public final PreInitState plus(PreInitState other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iMax = Math.max(ordinal(), other.ordinal());
        if (iMax != 0) {
            if (iMax != 1) {
                if (iMax != 2) {
                    if (iMax != 3) {
                        if (iMax != 4) {
                            return DISABLE;
                        }
                        return ERROR;
                    }
                    return DISABLE;
                }
                return LOADING;
            }
            return WAITING;
        }
        return COMPLETE;
    }

    public PreInitState(String str, int i) {
    }
}
