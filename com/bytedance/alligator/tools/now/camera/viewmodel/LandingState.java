package com.bytedance.alligator.tools.now.camera.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class LandingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LandingState[] $VALUES;
    public static final LandingState CHANGE;
    public static final LandingState LANDING;
    public final String str;

    public static EnumEntries<LandingState> getEntries() {
        return $ENTRIES;
    }

    public final String getStr() {
        return this.str;
    }

    public static LandingState[] values() {
        return (LandingState[]) $VALUES.clone();
    }

    static {
        LandingState landingState = new LandingState("LANDING", 0, "landing");
        LANDING = landingState;
        LandingState landingState2 = new LandingState("CHANGE", 1, "change");
        CHANGE = landingState2;
        LandingState[] landingStateArr = {landingState, landingState2};
        $VALUES = landingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(landingStateArr);
    }

    public static LandingState valueOf(String str) {
        return (LandingState) Enum.valueOf(LandingState.class, str);
    }

    public LandingState(String str, int i, String str2) {
        this.str = str2;
    }
}
