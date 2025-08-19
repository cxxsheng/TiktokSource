package com.bytedance.android.live.profit.vote;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class VoteCompare {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VoteCompare[] $VALUES;
    public static final VoteCompare Draw;
    public static final VoteCompare LeftWin;
    public static final VoteCompare RightWin;

    public static EnumEntries<VoteCompare> getEntries() {
        return $ENTRIES;
    }

    public static VoteCompare[] values() {
        return (VoteCompare[]) $VALUES.clone();
    }

    static {
        VoteCompare voteCompare = new VoteCompare("Draw", 0);
        Draw = voteCompare;
        VoteCompare voteCompare2 = new VoteCompare("LeftWin", 1);
        LeftWin = voteCompare2;
        VoteCompare voteCompare3 = new VoteCompare("RightWin", 2);
        RightWin = voteCompare3;
        VoteCompare[] voteCompareArr = {voteCompare, voteCompare2, voteCompare3};
        $VALUES = voteCompareArr;
        $ENTRIES = EnumEntriesKt.enumEntries(voteCompareArr);
    }

    public static VoteCompare valueOf(String str) {
        return (VoteCompare) Enum.valueOf(VoteCompare.class, str);
    }

    public VoteCompare(String str, int i) {
    }
}
