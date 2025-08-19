package com.bytedance.android.live.link.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class RevPkState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevPkState[] $VALUES;
    public static final RevPkState DISABLE;
    public static final RevPkState FINISHED;
    public static final RevPkState PENAL;
    public static final RevPkState PK;

    public static EnumEntries<RevPkState> getEntries() {
        return $ENTRIES;
    }

    public static RevPkState[] values() {
        return (RevPkState[]) $VALUES.clone();
    }

    static {
        RevPkState revPkState = new RevPkState("DISABLE", 0);
        DISABLE = revPkState;
        RevPkState revPkState2 = new RevPkState("PK", 1);
        PK = revPkState2;
        RevPkState revPkState3 = new RevPkState("PENAL", 2);
        PENAL = revPkState3;
        RevPkState revPkState4 = new RevPkState("FINISHED", 3);
        FINISHED = revPkState4;
        RevPkState[] revPkStateArr = {revPkState, revPkState2, revPkState3, revPkState4};
        $VALUES = revPkStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revPkStateArr);
    }

    public static RevPkState valueOf(String str) {
        return (RevPkState) Enum.valueOf(RevPkState.class, str);
    }

    public RevPkState(String str, int i) {
    }
}
