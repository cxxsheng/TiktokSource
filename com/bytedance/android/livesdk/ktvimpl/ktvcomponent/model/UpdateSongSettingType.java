package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class UpdateSongSettingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateSongSettingType[] $VALUES;
    public static final UpdateSongSettingType AUDIENCE_ADD_SONG;
    public static final UpdateSongSettingType AUDIENCE_MULTI_CHORUS;
    public static final UpdateSongSettingType HIDE_LYRICS_SUBTITLE_OPEN;
    public static final UpdateSongSettingType UNKNOWN;
    public final int value;

    public static EnumEntries<UpdateSongSettingType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UpdateSongSettingType[] values() {
        return (UpdateSongSettingType[]) $VALUES.clone();
    }

    static {
        UpdateSongSettingType updateSongSettingType = new UpdateSongSettingType("UNKNOWN", 0, 0);
        UNKNOWN = updateSongSettingType;
        UpdateSongSettingType updateSongSettingType2 = new UpdateSongSettingType("AUDIENCE_ADD_SONG", 1, 1);
        AUDIENCE_ADD_SONG = updateSongSettingType2;
        UpdateSongSettingType updateSongSettingType3 = new UpdateSongSettingType("AUDIENCE_MULTI_CHORUS", 2, 2);
        AUDIENCE_MULTI_CHORUS = updateSongSettingType3;
        UpdateSongSettingType updateSongSettingType4 = new UpdateSongSettingType("HIDE_LYRICS_SUBTITLE_OPEN", 3, 3);
        HIDE_LYRICS_SUBTITLE_OPEN = updateSongSettingType4;
        UpdateSongSettingType[] updateSongSettingTypeArr = {updateSongSettingType, updateSongSettingType2, updateSongSettingType3, updateSongSettingType4};
        $VALUES = updateSongSettingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateSongSettingTypeArr);
    }

    public static UpdateSongSettingType valueOf(String str) {
        return (UpdateSongSettingType) Enum.valueOf(UpdateSongSettingType.class, str);
    }

    public UpdateSongSettingType(String str, int i, int i2) {
        this.value = i2;
    }
}
