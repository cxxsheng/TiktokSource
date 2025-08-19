package com.bytedance.android.live.soloktv.karaokestation.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class AddSongSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AddSongSourceType[] $VALUES;
    public static final AddSongSourceType KARAOKE_STATION;
    public static final AddSongSourceType RANK_LIST;
    public static final AddSongSourceType SCHEME;
    public static final AddSongSourceType UNKNOWN;
    public final int value;

    public static EnumEntries<AddSongSourceType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AddSongSourceType[] values() {
        return (AddSongSourceType[]) $VALUES.clone();
    }

    static {
        AddSongSourceType addSongSourceType = new AddSongSourceType("UNKNOWN", 0, 0);
        UNKNOWN = addSongSourceType;
        AddSongSourceType addSongSourceType2 = new AddSongSourceType("SCHEME", 1, 1);
        SCHEME = addSongSourceType2;
        AddSongSourceType addSongSourceType3 = new AddSongSourceType("RANK_LIST", 2, 2);
        RANK_LIST = addSongSourceType3;
        AddSongSourceType addSongSourceType4 = new AddSongSourceType("KARAOKE_STATION", 3, 3);
        KARAOKE_STATION = addSongSourceType4;
        AddSongSourceType[] addSongSourceTypeArr = {addSongSourceType, addSongSourceType2, addSongSourceType3, addSongSourceType4};
        $VALUES = addSongSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(addSongSourceTypeArr);
    }

    public static AddSongSourceType valueOf(String str) {
        return (AddSongSourceType) Enum.valueOf(AddSongSourceType.class, str);
    }

    public AddSongSourceType(String str, int i, int i2) {
        this.value = i2;
    }
}
