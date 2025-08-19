package com.bytedance.android.live.liveinteract.component.api.multilink.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class MultiLinkInfoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkInfoType[] $VALUES;
    public static final MultiLinkInfoType KTV_COMPONENT;
    public final int value = 1;

    public static EnumEntries<MultiLinkInfoType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MultiLinkInfoType[] values() {
        return (MultiLinkInfoType[]) $VALUES.clone();
    }

    static {
        MultiLinkInfoType multiLinkInfoType = new MultiLinkInfoType();
        KTV_COMPONENT = multiLinkInfoType;
        MultiLinkInfoType[] multiLinkInfoTypeArr = {multiLinkInfoType};
        $VALUES = multiLinkInfoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkInfoTypeArr);
    }

    public static MultiLinkInfoType valueOf(String str) {
        return (MultiLinkInfoType) Enum.valueOf(MultiLinkInfoType.class, str);
    }
}
