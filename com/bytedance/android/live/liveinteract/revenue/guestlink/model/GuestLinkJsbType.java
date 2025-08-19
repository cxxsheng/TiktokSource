package com.bytedance.android.live.liveinteract.revenue.guestlink.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class GuestLinkJsbType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuestLinkJsbType[] $VALUES;
    public static final GuestLinkJsbType ENTER_CHANNEL;
    public static final GuestLinkJsbType HANDLE_SERVER_EXCEPTION;

    public static EnumEntries<GuestLinkJsbType> getEntries() {
        return $ENTRIES;
    }

    public static GuestLinkJsbType[] values() {
        return (GuestLinkJsbType[]) $VALUES.clone();
    }

    static {
        GuestLinkJsbType guestLinkJsbType = new GuestLinkJsbType("ENTER_CHANNEL", 0);
        ENTER_CHANNEL = guestLinkJsbType;
        GuestLinkJsbType guestLinkJsbType2 = new GuestLinkJsbType("HANDLE_SERVER_EXCEPTION", 1);
        HANDLE_SERVER_EXCEPTION = guestLinkJsbType2;
        GuestLinkJsbType[] guestLinkJsbTypeArr = {guestLinkJsbType, guestLinkJsbType2};
        $VALUES = guestLinkJsbTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guestLinkJsbTypeArr);
    }

    public static GuestLinkJsbType valueOf(String str) {
        return (GuestLinkJsbType) Enum.valueOf(GuestLinkJsbType.class, str);
    }

    public GuestLinkJsbType(String str, int i) {
    }
}
