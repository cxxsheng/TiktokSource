package com.bytedance.android.ec.window.base.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerType[] $VALUES;
    public static final ContainerType FLOAT_LYNX_CONTAINER;
    public static final ContainerType MARKETING_CONTAINER;
    public static final ContainerType NATIVE_CONTAINER;
    public static final ContainerType NO_CONTAINER;
    public final int type;

    public static EnumEntries<ContainerType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ContainerType[] values() {
        return (ContainerType[]) $VALUES.clone();
    }

    static {
        ContainerType containerType = new ContainerType("NO_CONTAINER", 0, 0);
        NO_CONTAINER = containerType;
        ContainerType containerType2 = new ContainerType("FLOAT_LYNX_CONTAINER", 1, 1);
        FLOAT_LYNX_CONTAINER = containerType2;
        ContainerType containerType3 = new ContainerType("NATIVE_CONTAINER", 2, 3);
        NATIVE_CONTAINER = containerType3;
        ContainerType containerType4 = new ContainerType("MARKETING_CONTAINER", 3, 4);
        MARKETING_CONTAINER = containerType4;
        ContainerType[] containerTypeArr = {containerType, containerType2, containerType3, containerType4};
        $VALUES = containerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(containerTypeArr);
    }

    public static ContainerType valueOf(String str) {
        return (ContainerType) Enum.valueOf(ContainerType.class, str);
    }

    public ContainerType(String str, int i, int i2) {
        this.type = i2;
    }
}
