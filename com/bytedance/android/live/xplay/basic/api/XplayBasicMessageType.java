package com.bytedance.android.live.xplay.basic.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class XplayBasicMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XplayBasicMessageType[] $VALUES;
    public static final XplayBasicMessageType Orser_Song_Message;

    public static EnumEntries<XplayBasicMessageType> getEntries() {
        return $ENTRIES;
    }

    public static XplayBasicMessageType[] values() {
        return (XplayBasicMessageType[]) $VALUES.clone();
    }

    static {
        XplayBasicMessageType xplayBasicMessageType = new XplayBasicMessageType();
        Orser_Song_Message = xplayBasicMessageType;
        XplayBasicMessageType[] xplayBasicMessageTypeArr = {xplayBasicMessageType};
        $VALUES = xplayBasicMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xplayBasicMessageTypeArr);
    }

    public static XplayBasicMessageType valueOf(String str) {
        return (XplayBasicMessageType) Enum.valueOf(XplayBasicMessageType.class, str);
    }
}
