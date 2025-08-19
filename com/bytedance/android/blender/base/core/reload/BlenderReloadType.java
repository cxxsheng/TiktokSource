package com.bytedance.android.blender.base.core.reload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BlenderReloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlenderReloadType[] $VALUES;
    public static final BlenderReloadType PARALLEL;
    public static final BlenderReloadType SERIAL;
    public static final BlenderReloadType UNKNOWN;
    public final String value;

    public static EnumEntries<BlenderReloadType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BlenderReloadType[] values() {
        return (BlenderReloadType[]) $VALUES.clone();
    }

    static {
        BlenderReloadType blenderReloadType = new BlenderReloadType("UNKNOWN", 0, "unknown");
        UNKNOWN = blenderReloadType;
        BlenderReloadType blenderReloadType2 = new BlenderReloadType("PARALLEL", 1, "parallel");
        PARALLEL = blenderReloadType2;
        BlenderReloadType blenderReloadType3 = new BlenderReloadType("SERIAL", 2, "serial");
        SERIAL = blenderReloadType3;
        BlenderReloadType[] blenderReloadTypeArr = {blenderReloadType, blenderReloadType2, blenderReloadType3};
        $VALUES = blenderReloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blenderReloadTypeArr);
    }

    public static BlenderReloadType valueOf(String str) {
        return (BlenderReloadType) Enum.valueOf(BlenderReloadType.class, str);
    }

    public BlenderReloadType(String str, int i, String str2) {
        this.value = str2;
    }
}
