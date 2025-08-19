package com.bytedance.android.live.ktv.common.karaokestation.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PlaylistTabType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaylistTabType[] $VALUES;
    public static final PlaylistTabType TAB_TYPE_DRESS_LIST;
    public static final PlaylistTabType TAB_TYPE_SONG_LIST;
    public final int value;

    public static EnumEntries<PlaylistTabType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PlaylistTabType[] values() {
        return (PlaylistTabType[]) $VALUES.clone();
    }

    static {
        PlaylistTabType playlistTabType = new PlaylistTabType("TAB_TYPE_SONG_LIST", 0, 0);
        TAB_TYPE_SONG_LIST = playlistTabType;
        PlaylistTabType playlistTabType2 = new PlaylistTabType("TAB_TYPE_DRESS_LIST", 1, 1);
        TAB_TYPE_DRESS_LIST = playlistTabType2;
        PlaylistTabType[] playlistTabTypeArr = {playlistTabType, playlistTabType2};
        $VALUES = playlistTabTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playlistTabTypeArr);
    }

    public static PlaylistTabType valueOf(String str) {
        return (PlaylistTabType) Enum.valueOf(PlaylistTabType.class, str);
    }

    public PlaylistTabType(String str, int i, int i2) {
        this.value = i2;
    }
}
