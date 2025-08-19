package com.bytedance.android.live.profit.player;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PlayPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayPriority[] $VALUES;
    public static final PlayPriority Normal;

    public static EnumEntries<PlayPriority> getEntries() {
        return $ENTRIES;
    }

    public static PlayPriority[] values() {
        return (PlayPriority[]) $VALUES.clone();
    }

    static {
        PlayPriority playPriority = new PlayPriority();
        Normal = playPriority;
        PlayPriority[] playPriorityArr = {playPriority};
        $VALUES = playPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playPriorityArr);
    }

    public static PlayPriority valueOf(String str) {
        return (PlayPriority) Enum.valueOf(PlayPriority.class, str);
    }
}
