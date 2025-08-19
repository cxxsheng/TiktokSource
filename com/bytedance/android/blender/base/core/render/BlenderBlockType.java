package com.bytedance.android.blender.base.core.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class BlenderBlockType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlenderBlockType[] $VALUES;
    public static final BlenderBlockType LYNX_VIEW;
    public static final BlenderBlockType NATIVE;
    public final String value;

    public static EnumEntries<BlenderBlockType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BlenderBlockType[] values() {
        return (BlenderBlockType[]) $VALUES.clone();
    }

    static {
        BlenderBlockType blenderBlockType = new BlenderBlockType("LYNX_VIEW", 0, "lynx_view");
        LYNX_VIEW = blenderBlockType;
        BlenderBlockType blenderBlockType2 = new BlenderBlockType("NATIVE", 1, "native");
        NATIVE = blenderBlockType2;
        BlenderBlockType[] blenderBlockTypeArr = {blenderBlockType, blenderBlockType2};
        $VALUES = blenderBlockTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blenderBlockTypeArr);
    }

    public static BlenderBlockType valueOf(String str) {
        return (BlenderBlockType) Enum.valueOf(BlenderBlockType.class, str);
    }

    public BlenderBlockType(String str, int i, String str2) {
        this.value = str2;
    }
}
