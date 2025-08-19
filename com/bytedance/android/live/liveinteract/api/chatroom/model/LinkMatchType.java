package com.bytedance.android.live.liveinteract.api.chatroom.model;

import X.C302900BnJ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LinkMatchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkMatchType[] $VALUES;
    public static final LinkMatchType AGAIN_MATCH;
    public static final LinkMatchType AGAIN_SHAKE;
    public static final C302900BnJ Companion;
    public static final LinkMatchType MATCH;
    public static final LinkMatchType MORE;
    public static final LinkMatchType MORE_ROOM;
    public static final LinkMatchType NONE;
    public static final LinkMatchType RECOMMEND_ROOM;
    public static final LinkMatchType SHAKE_MATCH;
    public static final LinkMatchType SING_MATCH;
    public static final LinkMatchType TRY_AGAIN;
    public final String value;

    public static EnumEntries<LinkMatchType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final LinkMatchType getMatchType(String str) {
        Companion.getClass();
        return C302900BnJ.LIZ(str);
    }

    public final String getValue() {
        return this.value;
    }

    public static LinkMatchType[] values() {
        return (LinkMatchType[]) $VALUES.clone();
    }

    static {
        LinkMatchType linkMatchType = new LinkMatchType("NONE", 0, "none");
        NONE = linkMatchType;
        LinkMatchType linkMatchType2 = new LinkMatchType("MATCH", 1, "match");
        MATCH = linkMatchType2;
        LinkMatchType linkMatchType3 = new LinkMatchType("SHAKE_MATCH", 2, "shake_match");
        SHAKE_MATCH = linkMatchType3;
        LinkMatchType linkMatchType4 = new LinkMatchType("SING_MATCH", 3, "sing_match");
        SING_MATCH = linkMatchType4;
        LinkMatchType linkMatchType5 = new LinkMatchType("MORE", 4, "more");
        MORE = linkMatchType5;
        LinkMatchType linkMatchType6 = new LinkMatchType("AGAIN_MATCH", 5, "again_match");
        AGAIN_MATCH = linkMatchType6;
        LinkMatchType linkMatchType7 = new LinkMatchType("AGAIN_SHAKE", 6, "again_shake");
        AGAIN_SHAKE = linkMatchType7;
        LinkMatchType linkMatchType8 = new LinkMatchType("MORE_ROOM", 7, "more_room");
        MORE_ROOM = linkMatchType8;
        LinkMatchType linkMatchType9 = new LinkMatchType("RECOMMEND_ROOM", 8, "recommend_room");
        RECOMMEND_ROOM = linkMatchType9;
        LinkMatchType linkMatchType10 = new LinkMatchType("TRY_AGAIN", 9, "try_again");
        TRY_AGAIN = linkMatchType10;
        LinkMatchType[] linkMatchTypeArr = {linkMatchType, linkMatchType2, linkMatchType3, linkMatchType4, linkMatchType5, linkMatchType6, linkMatchType7, linkMatchType8, linkMatchType9, linkMatchType10};
        $VALUES = linkMatchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkMatchTypeArr);
        Companion = new C302900BnJ();
    }

    public static LinkMatchType valueOf(String str) {
        return (LinkMatchType) Enum.valueOf(LinkMatchType.class, str);
    }

    public LinkMatchType(String str, int i, String str2) {
        this.value = str2;
    }
}
