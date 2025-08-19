package com.bytedance.android.livesdk.ktvimpl.base.sei;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PlayFlag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayFlag[] $VALUES;
    public static final PlayFlag NORMAL;
    public static final PlayFlag PREVIEW_SONG;

    public static EnumEntries<PlayFlag> getEntries() {
        return $ENTRIES;
    }

    public static PlayFlag[] values() {
        return (PlayFlag[]) $VALUES.clone();
    }

    static {
        PlayFlag playFlag = new PlayFlag("NORMAL", 0);
        NORMAL = playFlag;
        PlayFlag playFlag2 = new PlayFlag("PREVIEW_SONG", 1);
        PREVIEW_SONG = playFlag2;
        PlayFlag[] playFlagArr = {playFlag, playFlag2};
        $VALUES = playFlagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playFlagArr);
    }

    public static PlayFlag valueOf(String str) {
        return (PlayFlag) Enum.valueOf(PlayFlag.class, str);
    }

    public PlayFlag(String str, int i) {
    }
}
