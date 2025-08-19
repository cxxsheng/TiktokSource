package com.bytedance.android.live.liveinteract.api.chatroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LinkApplyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkApplyType[] $VALUES;
    public static final LinkApplyType CITY;
    public static final LinkApplyType CITYSONG;
    public static final LinkApplyType GUEST_LINK_AGAIN;
    public static final LinkApplyType KTV_MULTI_CHORUS;
    public static final LinkApplyType LINK_FROM_LINK_RESULT;
    public static final LinkApplyType MATCH;
    public static final LinkApplyType NORMAL;
    public static final LinkApplyType PREPARE_APPLY;
    public static final LinkApplyType PUBLIC_AREA_COMMENT;
    public static final LinkApplyType REAL_TIME_CHORUS_INVITE;
    public static final LinkApplyType SONG;
    public static final LinkApplyType STRONG_REACH;
    public final int value;

    public static EnumEntries<LinkApplyType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static LinkApplyType[] values() {
        return (LinkApplyType[]) $VALUES.clone();
    }

    static {
        LinkApplyType linkApplyType = new LinkApplyType("NORMAL", 0, 0);
        NORMAL = linkApplyType;
        LinkApplyType linkApplyType2 = new LinkApplyType("SONG", 1, 1);
        SONG = linkApplyType2;
        LinkApplyType linkApplyType3 = new LinkApplyType("MATCH", 2, 2);
        MATCH = linkApplyType3;
        LinkApplyType linkApplyType4 = new LinkApplyType("CITY", 3, 4);
        CITY = linkApplyType4;
        LinkApplyType linkApplyType5 = new LinkApplyType("CITYSONG", 4, 5);
        CITYSONG = linkApplyType5;
        LinkApplyType linkApplyType6 = new LinkApplyType("STRONG_REACH", 5, 8);
        STRONG_REACH = linkApplyType6;
        LinkApplyType linkApplyType7 = new LinkApplyType("PREPARE_APPLY", 6, 32);
        PREPARE_APPLY = linkApplyType7;
        LinkApplyType linkApplyType8 = new LinkApplyType("PUBLIC_AREA_COMMENT", 7, 256);
        PUBLIC_AREA_COMMENT = linkApplyType8;
        LinkApplyType linkApplyType9 = new LinkApplyType("KTV_MULTI_CHORUS", 8, 512);
        KTV_MULTI_CHORUS = linkApplyType9;
        LinkApplyType linkApplyType10 = new LinkApplyType("GUEST_LINK_AGAIN", 9, 1024);
        GUEST_LINK_AGAIN = linkApplyType10;
        LinkApplyType linkApplyType11 = new LinkApplyType("REAL_TIME_CHORUS_INVITE", 10, 2048);
        REAL_TIME_CHORUS_INVITE = linkApplyType11;
        LinkApplyType linkApplyType12 = new LinkApplyType("LINK_FROM_LINK_RESULT", 11, 4096);
        LINK_FROM_LINK_RESULT = linkApplyType12;
        LinkApplyType[] linkApplyTypeArr = {linkApplyType, linkApplyType2, linkApplyType3, linkApplyType4, linkApplyType5, linkApplyType6, linkApplyType7, linkApplyType8, linkApplyType9, linkApplyType10, linkApplyType11, linkApplyType12};
        $VALUES = linkApplyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkApplyTypeArr);
    }

    public static LinkApplyType valueOf(String str) {
        return (LinkApplyType) Enum.valueOf(LinkApplyType.class, str);
    }

    public LinkApplyType(String str, int i, int i2) {
        this.value = i2;
    }
}
