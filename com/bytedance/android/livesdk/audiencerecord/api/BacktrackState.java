package com.bytedance.android.livesdk.audiencerecord.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class BacktrackState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BacktrackState[] $VALUES;
    public static final BacktrackState BACKTRACK_DOING;
    public static final BacktrackState DONE;
    public static final BacktrackState ERROR;
    public static final BacktrackState IDLE;
    public static final BacktrackState PREVIEWING;
    public static final BacktrackState STARTED;
    public static final BacktrackState TIMEOUT;

    public static EnumEntries<BacktrackState> getEntries() {
        return $ENTRIES;
    }

    public static BacktrackState[] values() {
        return (BacktrackState[]) $VALUES.clone();
    }

    static {
        BacktrackState backtrackState = new BacktrackState("IDLE", 0);
        IDLE = backtrackState;
        BacktrackState backtrackState2 = new BacktrackState("STARTED", 1);
        STARTED = backtrackState2;
        BacktrackState backtrackState3 = new BacktrackState("BACKTRACK_DOING", 2);
        BACKTRACK_DOING = backtrackState3;
        BacktrackState backtrackState4 = new BacktrackState("PREVIEWING", 3);
        PREVIEWING = backtrackState4;
        BacktrackState backtrackState5 = new BacktrackState("TIMEOUT", 4);
        TIMEOUT = backtrackState5;
        BacktrackState backtrackState6 = new BacktrackState("DONE", 5);
        DONE = backtrackState6;
        BacktrackState backtrackState7 = new BacktrackState("ERROR", 6);
        ERROR = backtrackState7;
        BacktrackState[] backtrackStateArr = {backtrackState, backtrackState2, backtrackState3, backtrackState4, backtrackState5, backtrackState6, backtrackState7};
        $VALUES = backtrackStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(backtrackStateArr);
    }

    public static BacktrackState valueOf(String str) {
        return (BacktrackState) Enum.valueOf(BacktrackState.class, str);
    }

    public BacktrackState(String str, int i) {
    }
}
