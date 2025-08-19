package com.bytedance.android.livesdk.interactivity.api.publicscreen.pin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PublicScreenPinType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenPinType[] $VALUES;
    public static final PublicScreenPinType HOVER_MESSAGE;
    public static final PublicScreenPinType MENTION_CHAT;
    public static final PublicScreenPinType ROOM_INTRO;
    public static final PublicScreenPinType ROOM_NOTICE;

    public static EnumEntries<PublicScreenPinType> getEntries() {
        return $ENTRIES;
    }

    public static PublicScreenPinType[] values() {
        return (PublicScreenPinType[]) $VALUES.clone();
    }

    static {
        PublicScreenPinType publicScreenPinType = new PublicScreenPinType("ROOM_INTRO", 0);
        ROOM_INTRO = publicScreenPinType;
        PublicScreenPinType publicScreenPinType2 = new PublicScreenPinType("ROOM_NOTICE", 1);
        ROOM_NOTICE = publicScreenPinType2;
        PublicScreenPinType publicScreenPinType3 = new PublicScreenPinType("HOVER_MESSAGE", 2);
        HOVER_MESSAGE = publicScreenPinType3;
        PublicScreenPinType publicScreenPinType4 = new PublicScreenPinType("MENTION_CHAT", 3);
        MENTION_CHAT = publicScreenPinType4;
        PublicScreenPinType[] publicScreenPinTypeArr = {publicScreenPinType, publicScreenPinType2, publicScreenPinType3, publicScreenPinType4};
        $VALUES = publicScreenPinTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenPinTypeArr);
    }

    public static PublicScreenPinType valueOf(String str) {
        return (PublicScreenPinType) Enum.valueOf(PublicScreenPinType.class, str);
    }

    public PublicScreenPinType(String str, int i) {
    }
}
