package com.bytedance.android.live.ktv.common.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RemoveSongSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RemoveSongSource[] $VALUES;
    public static final RemoveSongSource DownloadSongFail;
    public static final RemoveSongSource UNKNOWN;
    public final int value;

    public static EnumEntries<RemoveSongSource> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RemoveSongSource[] values() {
        return (RemoveSongSource[]) $VALUES.clone();
    }

    static {
        RemoveSongSource removeSongSource = new RemoveSongSource("UNKNOWN", 0, 0);
        UNKNOWN = removeSongSource;
        RemoveSongSource removeSongSource2 = new RemoveSongSource("DownloadSongFail", 1, 1);
        DownloadSongFail = removeSongSource2;
        RemoveSongSource[] removeSongSourceArr = {removeSongSource, removeSongSource2};
        $VALUES = removeSongSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(removeSongSourceArr);
    }

    public static RemoveSongSource valueOf(String str) {
        return (RemoveSongSource) Enum.valueOf(RemoveSongSource.class, str);
    }

    public RemoveSongSource(String str, int i, int i2) {
        this.value = i2;
    }
}
