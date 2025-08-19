package com.bytedance.android.live.ktv.common.tuningpanel.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class TuningVolumeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TuningVolumeType[] $VALUES;
    public static final TuningVolumeType ACCOMPANIMENT_VOLUME;
    public static final TuningVolumeType CHORUS_SINGER_VOLUME;
    public static final TuningVolumeType EAR_BACK_VOLUME;
    public static final TuningVolumeType TONE_VOLUME;
    public static final TuningVolumeType VOCAL_VOLUME;
    public final String value;

    public static EnumEntries<TuningVolumeType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TuningVolumeType[] values() {
        return (TuningVolumeType[]) $VALUES.clone();
    }

    static {
        TuningVolumeType tuningVolumeType = new TuningVolumeType("CHORUS_SINGER_VOLUME", 0, "other_singer_volume");
        CHORUS_SINGER_VOLUME = tuningVolumeType;
        TuningVolumeType tuningVolumeType2 = new TuningVolumeType("VOCAL_VOLUME", 1, "singer_volume");
        VOCAL_VOLUME = tuningVolumeType2;
        TuningVolumeType tuningVolumeType3 = new TuningVolumeType("ACCOMPANIMENT_VOLUME", 2, "song_volume");
        ACCOMPANIMENT_VOLUME = tuningVolumeType3;
        TuningVolumeType tuningVolumeType4 = new TuningVolumeType("EAR_BACK_VOLUME", 3, "earphone_volume");
        EAR_BACK_VOLUME = tuningVolumeType4;
        TuningVolumeType tuningVolumeType5 = new TuningVolumeType("TONE_VOLUME", 4, "key");
        TONE_VOLUME = tuningVolumeType5;
        TuningVolumeType[] tuningVolumeTypeArr = {tuningVolumeType, tuningVolumeType2, tuningVolumeType3, tuningVolumeType4, tuningVolumeType5};
        $VALUES = tuningVolumeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tuningVolumeTypeArr);
    }

    public static TuningVolumeType valueOf(String str) {
        return (TuningVolumeType) Enum.valueOf(TuningVolumeType.class, str);
    }

    public TuningVolumeType(String str, int i, String str2) {
        this.value = str2;
    }
}
