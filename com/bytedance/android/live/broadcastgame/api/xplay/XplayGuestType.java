package com.bytedance.android.live.broadcastgame.api.xplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class XplayGuestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XplayGuestType[] $VALUES;
    public static final XplayGuestType DEFAULT;
    public static final XplayGuestType SILENCE;
    public final int guestType;

    public static EnumEntries<XplayGuestType> getEntries() {
        return $ENTRIES;
    }

    public final int getGuestType() {
        return this.guestType;
    }

    public static XplayGuestType[] values() {
        return (XplayGuestType[]) $VALUES.clone();
    }

    static {
        XplayGuestType xplayGuestType = new XplayGuestType("DEFAULT", 0, 0);
        DEFAULT = xplayGuestType;
        XplayGuestType xplayGuestType2 = new XplayGuestType("SILENCE", 1, 1);
        SILENCE = xplayGuestType2;
        XplayGuestType[] xplayGuestTypeArr = {xplayGuestType, xplayGuestType2};
        $VALUES = xplayGuestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xplayGuestTypeArr);
    }

    public static XplayGuestType valueOf(String str) {
        return (XplayGuestType) Enum.valueOf(XplayGuestType.class, str);
    }

    public XplayGuestType(String str, int i, int i2) {
        this.guestType = i2;
    }
}
