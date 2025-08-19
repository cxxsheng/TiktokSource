package com.bytedance.android.livesdk.chatroom.distribution.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class PreloadModelState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadModelState[] $VALUES;
    public static final PreloadModelState ADDED;
    public static final PreloadModelState INIT;
    public static final PreloadModelState PENDING_ADD;
    public static final PreloadModelState PENDING_REMOVE;

    public static EnumEntries<PreloadModelState> getEntries() {
        return $ENTRIES;
    }

    public static PreloadModelState[] values() {
        return (PreloadModelState[]) $VALUES.clone();
    }

    static {
        PreloadModelState preloadModelState = new PreloadModelState("INIT", 0);
        INIT = preloadModelState;
        PreloadModelState preloadModelState2 = new PreloadModelState("PENDING_ADD", 1);
        PENDING_ADD = preloadModelState2;
        PreloadModelState preloadModelState3 = new PreloadModelState("PENDING_REMOVE", 2);
        PENDING_REMOVE = preloadModelState3;
        PreloadModelState preloadModelState4 = new PreloadModelState("ADDED", 3);
        ADDED = preloadModelState4;
        PreloadModelState[] preloadModelStateArr = {preloadModelState, preloadModelState2, preloadModelState3, preloadModelState4};
        $VALUES = preloadModelStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadModelStateArr);
    }

    public static PreloadModelState valueOf(String str) {
        return (PreloadModelState) Enum.valueOf(PreloadModelState.class, str);
    }

    public PreloadModelState(String str, int i) {
    }
}
