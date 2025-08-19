package com.bd.im.model.group.sharedalbum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class AlbumState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumState[] $VALUES;
    public static final AlbumState IN_ALBUM;
    public static final AlbumState NOT_IN_ALBUM;
    public static final AlbumState NO_PERMISSION;

    public static EnumEntries<AlbumState> getEntries() {
        return $ENTRIES;
    }

    public static AlbumState[] values() {
        return (AlbumState[]) $VALUES.clone();
    }

    static {
        AlbumState albumState = new AlbumState("NO_PERMISSION", 0);
        NO_PERMISSION = albumState;
        AlbumState albumState2 = new AlbumState("IN_ALBUM", 1);
        IN_ALBUM = albumState2;
        AlbumState albumState3 = new AlbumState("NOT_IN_ALBUM", 2);
        NOT_IN_ALBUM = albumState3;
        AlbumState[] albumStateArr = {albumState, albumState2, albumState3};
        $VALUES = albumStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumStateArr);
    }

    public static AlbumState valueOf(String str) {
        return (AlbumState) Enum.valueOf(AlbumState.class, str);
    }

    public AlbumState(String str, int i) {
    }
}
