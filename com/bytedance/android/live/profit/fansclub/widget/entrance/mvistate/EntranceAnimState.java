package com.bytedance.android.live.profit.fansclub.widget.entrance.mvistate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class EntranceAnimState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntranceAnimState[] $VALUES;
    public static final EntranceAnimState ACTIVATED_HIDING;
    public static final EntranceAnimState ACTIVATED_SHOWING;
    public static final EntranceAnimState FOLLOWED_HIDING;
    public static final EntranceAnimState FOLLOWED_SHOWING;
    public static final EntranceAnimState FOLLOWED_TICKING;
    public static final EntranceAnimState NONE;

    public static EnumEntries<EntranceAnimState> getEntries() {
        return $ENTRIES;
    }

    public static EntranceAnimState[] values() {
        return (EntranceAnimState[]) $VALUES.clone();
    }

    static {
        EntranceAnimState entranceAnimState = new EntranceAnimState("NONE", 0);
        NONE = entranceAnimState;
        EntranceAnimState entranceAnimState2 = new EntranceAnimState("FOLLOWED_TICKING", 1);
        FOLLOWED_TICKING = entranceAnimState2;
        EntranceAnimState entranceAnimState3 = new EntranceAnimState("FOLLOWED_HIDING", 2);
        FOLLOWED_HIDING = entranceAnimState3;
        EntranceAnimState entranceAnimState4 = new EntranceAnimState("FOLLOWED_SHOWING", 3);
        FOLLOWED_SHOWING = entranceAnimState4;
        EntranceAnimState entranceAnimState5 = new EntranceAnimState("ACTIVATED_HIDING", 4);
        ACTIVATED_HIDING = entranceAnimState5;
        EntranceAnimState entranceAnimState6 = new EntranceAnimState("ACTIVATED_SHOWING", 5);
        ACTIVATED_SHOWING = entranceAnimState6;
        EntranceAnimState[] entranceAnimStateArr = {entranceAnimState, entranceAnimState2, entranceAnimState3, entranceAnimState4, entranceAnimState5, entranceAnimState6};
        $VALUES = entranceAnimStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceAnimStateArr);
    }

    public static EntranceAnimState valueOf(String str) {
        return (EntranceAnimState) Enum.valueOf(EntranceAnimState.class, str);
    }

    public EntranceAnimState(String str, int i) {
    }
}
