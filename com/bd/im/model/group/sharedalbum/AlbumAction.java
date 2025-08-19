package com.bd.im.model.group.sharedalbum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class AlbumAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumAction[] $VALUES;
    public static final AlbumAction ADD;
    public static final AlbumAction DELETE;

    public static EnumEntries<AlbumAction> getEntries() {
        return $ENTRIES;
    }

    public static AlbumAction[] values() {
        return (AlbumAction[]) $VALUES.clone();
    }

    static {
        AlbumAction albumAction = new AlbumAction("ADD", 0);
        ADD = albumAction;
        AlbumAction albumAction2 = new AlbumAction("DELETE", 1);
        DELETE = albumAction2;
        AlbumAction[] albumActionArr = {albumAction, albumAction2};
        $VALUES = albumActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumActionArr);
    }

    public static AlbumAction valueOf(String str) {
        return (AlbumAction) Enum.valueOf(AlbumAction.class, str);
    }

    public AlbumAction(String str, int i) {
    }
}
