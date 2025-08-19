package com.bytedance.android.blender.base.core.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class ContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerType[] $VALUES;
    public static final ContainerType FULLSCREEN;
    public static final ContainerType POPUP;
    public final String value;

    public static EnumEntries<ContainerType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ContainerType[] values() {
        return (ContainerType[]) $VALUES.clone();
    }

    static {
        ContainerType containerType = new ContainerType("POPUP", 0, "popup");
        POPUP = containerType;
        ContainerType containerType2 = new ContainerType("FULLSCREEN", 1, "fullscreen");
        FULLSCREEN = containerType2;
        ContainerType[] containerTypeArr = {containerType, containerType2};
        $VALUES = containerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(containerTypeArr);
    }

    public static ContainerType valueOf(String str) {
        return (ContainerType) Enum.valueOf(ContainerType.class, str);
    }

    public ContainerType(String str, int i, String str2) {
        this.value = str2;
    }
}
