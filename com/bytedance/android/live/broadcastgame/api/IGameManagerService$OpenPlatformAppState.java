package com.bytedance.android.live.broadcastgame.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class IGameManagerService$OpenPlatformAppState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IGameManagerService$OpenPlatformAppState[] $VALUES;
    public static final IGameManagerService$OpenPlatformAppState OpenPlatformAppStateInitializing;
    public static final IGameManagerService$OpenPlatformAppState OpenPlatformAppStateReady;
    public static final IGameManagerService$OpenPlatformAppState OpenPlatformAppStateRunning;
    public static final IGameManagerService$OpenPlatformAppState OpenPlatformAppStateUnusable;

    public static EnumEntries<IGameManagerService$OpenPlatformAppState> getEntries() {
        return $ENTRIES;
    }

    public static IGameManagerService$OpenPlatformAppState[] values() {
        return (IGameManagerService$OpenPlatformAppState[]) $VALUES.clone();
    }

    static {
        IGameManagerService$OpenPlatformAppState iGameManagerService$OpenPlatformAppState = new IGameManagerService$OpenPlatformAppState("OpenPlatformAppStateUnusable", 0);
        OpenPlatformAppStateUnusable = iGameManagerService$OpenPlatformAppState;
        IGameManagerService$OpenPlatformAppState iGameManagerService$OpenPlatformAppState2 = new IGameManagerService$OpenPlatformAppState("OpenPlatformAppStateReady", 1);
        OpenPlatformAppStateReady = iGameManagerService$OpenPlatformAppState2;
        IGameManagerService$OpenPlatformAppState iGameManagerService$OpenPlatformAppState3 = new IGameManagerService$OpenPlatformAppState("OpenPlatformAppStateInitializing", 2);
        OpenPlatformAppStateInitializing = iGameManagerService$OpenPlatformAppState3;
        IGameManagerService$OpenPlatformAppState iGameManagerService$OpenPlatformAppState4 = new IGameManagerService$OpenPlatformAppState("OpenPlatformAppStateRunning", 3);
        OpenPlatformAppStateRunning = iGameManagerService$OpenPlatformAppState4;
        IGameManagerService$OpenPlatformAppState[] iGameManagerService$OpenPlatformAppStateArr = {iGameManagerService$OpenPlatformAppState, iGameManagerService$OpenPlatformAppState2, iGameManagerService$OpenPlatformAppState3, iGameManagerService$OpenPlatformAppState4};
        $VALUES = iGameManagerService$OpenPlatformAppStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iGameManagerService$OpenPlatformAppStateArr);
    }

    public static IGameManagerService$OpenPlatformAppState valueOf(String str) {
        return (IGameManagerService$OpenPlatformAppState) Enum.valueOf(IGameManagerService$OpenPlatformAppState.class, str);
    }

    public IGameManagerService$OpenPlatformAppState(String str, int i) {
    }
}
