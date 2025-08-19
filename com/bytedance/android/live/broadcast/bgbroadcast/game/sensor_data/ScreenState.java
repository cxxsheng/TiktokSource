package com.bytedance.android.live.broadcast.bgbroadcast.game.sensor_data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ScreenState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenState[] $VALUES;
    public static final ScreenState OFF;
    public static final ScreenState ON;
    public static final ScreenState USER_PRESENT;
    public final String value;

    public static EnumEntries<ScreenState> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ScreenState[] values() {
        return (ScreenState[]) $VALUES.clone();
    }

    static {
        ScreenState screenState = new ScreenState("OFF", 0, "onScreenOff");
        OFF = screenState;
        ScreenState screenState2 = new ScreenState("ON", 1, "onScreenOn");
        ON = screenState2;
        ScreenState screenState3 = new ScreenState("USER_PRESENT", 2, "onUserPresent");
        USER_PRESENT = screenState3;
        ScreenState[] screenStateArr = {screenState, screenState2, screenState3};
        $VALUES = screenStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenStateArr);
    }

    public static ScreenState valueOf(String str) {
        return (ScreenState) Enum.valueOf(ScreenState.class, str);
    }

    public ScreenState(String str, int i, String str2) {
        this.value = str2;
    }
}
