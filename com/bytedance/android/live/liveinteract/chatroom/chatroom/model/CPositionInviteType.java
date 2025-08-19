package com.bytedance.android.live.liveinteract.chatroom.chatroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class CPositionInviteType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CPositionInviteType[] $VALUES;
    public static final CPositionInviteType Enlarge;
    public static final CPositionInviteType Reduce;
    public final int value;

    public static EnumEntries<CPositionInviteType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CPositionInviteType[] values() {
        return (CPositionInviteType[]) $VALUES.clone();
    }

    static {
        CPositionInviteType cPositionInviteType = new CPositionInviteType("Enlarge", 0, 1);
        Enlarge = cPositionInviteType;
        CPositionInviteType cPositionInviteType2 = new CPositionInviteType("Reduce", 1, 2);
        Reduce = cPositionInviteType2;
        CPositionInviteType[] cPositionInviteTypeArr = {cPositionInviteType, cPositionInviteType2};
        $VALUES = cPositionInviteTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cPositionInviteTypeArr);
    }

    public static CPositionInviteType valueOf(String str) {
        return (CPositionInviteType) Enum.valueOf(CPositionInviteType.class, str);
    }

    public CPositionInviteType(String str, int i, int i2) {
        this.value = i2;
    }
}
