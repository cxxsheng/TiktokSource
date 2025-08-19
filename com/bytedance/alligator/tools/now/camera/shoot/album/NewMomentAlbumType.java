package com.bytedance.alligator.tools.now.camera.shoot.album;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class NewMomentAlbumType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NewMomentAlbumType[] $VALUES;
    public static final NewMomentAlbumType NORMAL_ALBUM;
    public final String tag = "normal_type";

    public static EnumEntries<NewMomentAlbumType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static NewMomentAlbumType[] values() {
        return (NewMomentAlbumType[]) $VALUES.clone();
    }

    static {
        NewMomentAlbumType newMomentAlbumType = new NewMomentAlbumType();
        NORMAL_ALBUM = newMomentAlbumType;
        NewMomentAlbumType[] newMomentAlbumTypeArr = {newMomentAlbumType};
        $VALUES = newMomentAlbumTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(newMomentAlbumTypeArr);
    }

    public static NewMomentAlbumType valueOf(String str) {
        return (NewMomentAlbumType) Enum.valueOf(NewMomentAlbumType.class, str);
    }
}
