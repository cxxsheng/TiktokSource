package com.bytedance.android.livesdk.chatroom.ui.framework;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class LoadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadState[] $VALUES;
    public static final LoadState FS_BEGIN;
    public static final LoadState FS_END;
    public static final LoadState NONE;
    public static final LoadState P0_BEGIN;
    public static final LoadState P0_END;
    public static final LoadState P0_REAL_END;
    public static final LoadState P1_BEGIN;
    public static final LoadState P1_END;
    public static final LoadState P1_REAL_END;
    public static final LoadState P2_BEGIN;
    public static final LoadState P2_END;
    public static final LoadState P2_REAL_END;
    public static final LoadState P3_BEGIN;
    public static final LoadState P3_END;
    public static final LoadState P3_REAL_END;
    public final int value;

    public static EnumEntries<LoadState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LoadState[] values() {
        return (LoadState[]) $VALUES.clone();
    }

    static {
        LoadState loadState = new LoadState("NONE", 0, 0);
        NONE = loadState;
        LoadState loadState2 = new LoadState("FS_BEGIN", 1, 1);
        FS_BEGIN = loadState2;
        LoadState loadState3 = new LoadState("FS_END", 2, 2);
        FS_END = loadState3;
        LoadState loadState4 = new LoadState("P0_BEGIN", 3, 3);
        P0_BEGIN = loadState4;
        LoadState loadState5 = new LoadState("P0_END", 4, 4);
        P0_END = loadState5;
        LoadState loadState6 = new LoadState("P0_REAL_END", 5, 5);
        P0_REAL_END = loadState6;
        LoadState loadState7 = new LoadState("P1_BEGIN", 6, 6);
        P1_BEGIN = loadState7;
        LoadState loadState8 = new LoadState("P1_END", 7, 7);
        P1_END = loadState8;
        LoadState loadState9 = new LoadState("P1_REAL_END", 8, 8);
        P1_REAL_END = loadState9;
        LoadState loadState10 = new LoadState("P2_BEGIN", 9, 9);
        P2_BEGIN = loadState10;
        LoadState loadState11 = new LoadState("P2_END", 10, 10);
        P2_END = loadState11;
        LoadState loadState12 = new LoadState("P2_REAL_END", 11, 11);
        P2_REAL_END = loadState12;
        LoadState loadState13 = new LoadState("P3_BEGIN", 12, 12);
        P3_BEGIN = loadState13;
        LoadState loadState14 = new LoadState("P3_END", 13, 13);
        P3_END = loadState14;
        LoadState loadState15 = new LoadState("P3_REAL_END", 14, 14);
        P3_REAL_END = loadState15;
        LoadState[] loadStateArr = {loadState, loadState2, loadState3, loadState4, loadState5, loadState6, loadState7, loadState8, loadState9, loadState10, loadState11, loadState12, loadState13, loadState14, loadState15};
        $VALUES = loadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStateArr);
    }

    public static LoadState valueOf(String str) {
        return (LoadState) Enum.valueOf(LoadState.class, str);
    }

    public LoadState(String str, int i, int i2) {
        this.value = i2;
    }
}
