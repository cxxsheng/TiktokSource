package com.bytedance.android.live.profit.vote;

import X.C19907812o5;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class VoteState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoteState[] $VALUES;
    public static final C19907812o5 Companion;
    public static final VoteState FINISHED;
    public static final VoteState PAUSED;
    public static final VoteState RESUMED;
    public final long code;

    public static EnumEntries<VoteState> getEntries() {
        return $ENTRIES;
    }

    public final long getCode() {
        return this.code;
    }

    public static VoteState[] values() {
        return (VoteState[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.12o5] */
    static {
        VoteState voteState = new VoteState("RESUMED", 0, 1L);
        RESUMED = voteState;
        VoteState voteState2 = new VoteState("PAUSED", 1, 2L);
        PAUSED = voteState2;
        VoteState voteState3 = new VoteState("FINISHED", 2, 3L);
        FINISHED = voteState3;
        VoteState[] voteStateArr = {voteState, voteState2, voteState3};
        $VALUES = voteStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voteStateArr);
        Companion = new Object() { // from class: X.12o5
        };
    }

    public static VoteState valueOf(String str) {
        return (VoteState) Enum.valueOf(VoteState.class, str);
    }

    public VoteState(String str, int i, long j) {
        this.code = j;
    }
}
