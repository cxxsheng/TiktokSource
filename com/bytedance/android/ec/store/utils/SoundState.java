package com.bytedance.android.ec.store.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SoundState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SoundState[] $VALUES;
    public static final SoundState MUTE;
    public static final SoundState PLAY;
    public final boolean isMute;

    public static EnumEntries<SoundState> getEntries() {
        return $ENTRIES;
    }

    public final boolean isMute() {
        return this.isMute;
    }

    public static SoundState[] values() {
        return (SoundState[]) $VALUES.clone();
    }

    static {
        SoundState soundState = new SoundState("MUTE", 0, true);
        MUTE = soundState;
        SoundState soundState2 = new SoundState("PLAY", 1, false);
        PLAY = soundState2;
        SoundState[] soundStateArr = {soundState, soundState2};
        $VALUES = soundStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(soundStateArr);
    }

    public static SoundState valueOf(String str) {
        return (SoundState) Enum.valueOf(SoundState.class, str);
    }

    public SoundState(String str, int i, boolean z) {
        this.isMute = z;
    }
}
