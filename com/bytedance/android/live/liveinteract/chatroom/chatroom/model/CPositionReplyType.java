package com.bytedance.android.live.liveinteract.chatroom.chatroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class CPositionReplyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CPositionReplyType[] $VALUES;
    public static final CPositionReplyType Accept;
    public static final CPositionReplyType Reject;
    public final int value;

    public static EnumEntries<CPositionReplyType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CPositionReplyType[] values() {
        return (CPositionReplyType[]) $VALUES.clone();
    }

    static {
        CPositionReplyType cPositionReplyType = new CPositionReplyType("Accept", 0, 1);
        Accept = cPositionReplyType;
        CPositionReplyType cPositionReplyType2 = new CPositionReplyType("Reject", 1, 2);
        Reject = cPositionReplyType2;
        CPositionReplyType[] cPositionReplyTypeArr = {cPositionReplyType, cPositionReplyType2};
        $VALUES = cPositionReplyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cPositionReplyTypeArr);
    }

    public static CPositionReplyType valueOf(String str) {
        return (CPositionReplyType) Enum.valueOf(CPositionReplyType.class, str);
    }

    public CPositionReplyType(String str, int i, int i2) {
        this.value = i2;
    }
}
