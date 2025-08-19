package com.bytedance.android.livesdk.interactivity.api.chatchannel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ContainerType[] $VALUES;
    public static final ContainerType MultiTab;
    public static final ContainerType PublicScreen;

    public static EnumEntries<ContainerType> getEntries() {
        return $ENTRIES;
    }

    public static ContainerType[] values() {
        return (ContainerType[]) $VALUES.clone();
    }

    static {
        ContainerType containerType = new ContainerType("PublicScreen", 0);
        PublicScreen = containerType;
        ContainerType containerType2 = new ContainerType("MultiTab", 1);
        MultiTab = containerType2;
        ContainerType[] containerTypeArr = {containerType, containerType2};
        $VALUES = containerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(containerTypeArr);
    }

    public static ContainerType valueOf(String str) {
        return (ContainerType) Enum.valueOf(ContainerType.class, str);
    }

    public ContainerType(String str, int i) {
    }
}
