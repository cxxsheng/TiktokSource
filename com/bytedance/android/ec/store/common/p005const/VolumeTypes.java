package com.bytedance.android.ec.store.common.p005const;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class VolumeTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VolumeTypes[] $VALUES;
    public static final VolumeTypes MUTE;
    public static final VolumeTypes UNMUTE;
    public final int type;

    public static EnumEntries<VolumeTypes> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static VolumeTypes[] values() {
        return (VolumeTypes[]) $VALUES.clone();
    }

    static {
        VolumeTypes volumeTypes = new VolumeTypes("MUTE", 0, 2);
        MUTE = volumeTypes;
        VolumeTypes volumeTypes2 = new VolumeTypes("UNMUTE", 1, 1);
        UNMUTE = volumeTypes2;
        VolumeTypes[] volumeTypesArr = {volumeTypes, volumeTypes2};
        $VALUES = volumeTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(volumeTypesArr);
    }

    public static VolumeTypes valueOf(String str) {
        return (VolumeTypes) Enum.valueOf(VolumeTypes.class, str);
    }

    public VolumeTypes(String str, int i, int i2) {
        this.type = i2;
    }
}
