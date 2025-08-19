package com.bytedance.android.gamecp.common.network.preload;

import X.C774520UJr;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreloadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadState[] $VALUES;
    public static final C774520UJr Companion;
    public static final PreloadState FINISH;
    public static final PreloadState RUNNING;
    public static final PreloadState UNKNOWN;
    public final int value;

    public static EnumEntries<PreloadState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PreloadState[] values() {
        return (PreloadState[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0UJr] */
    static {
        PreloadState preloadState = new PreloadState("UNKNOWN", 0, -1);
        UNKNOWN = preloadState;
        PreloadState preloadState2 = new PreloadState("RUNNING", 1, 0);
        RUNNING = preloadState2;
        PreloadState preloadState3 = new PreloadState("FINISH", 2, 1);
        FINISH = preloadState3;
        PreloadState[] preloadStateArr = {preloadState, preloadState2, preloadState3};
        $VALUES = preloadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadStateArr);
        Companion = new Object() { // from class: X.0UJr
        };
    }

    public static PreloadState valueOf(String str) {
        return (PreloadState) Enum.valueOf(PreloadState.class, str);
    }

    public PreloadState(String str, int i, int i2) {
        this.value = i2;
    }
}
