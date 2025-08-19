package com.bytedance.android.livesdk.interactivity.api.publicscreen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PublicScreenConfig$MessageModelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenConfig$MessageModelType[] $VALUES;
    public static final PublicScreenConfig$MessageModelType AI_AUTO_REPLY;
    public static final PublicScreenConfig$MessageModelType COMMERCE_NOTICE;
    public static final PublicScreenConfig$MessageModelType DISABLE_GIFT_NOTICE;
    public static final PublicScreenConfig$MessageModelType DOUBLE_LIKE_SUMMARY;
    public static final PublicScreenConfig$MessageModelType EMOJI_CHAT;
    public static final PublicScreenConfig$MessageModelType GAME_ANCHOR_GAME_STATE;
    public static final PublicScreenConfig$MessageModelType GAME_OPEN_APP_STATUS;
    public static final PublicScreenConfig$MessageModelType GAME_ZHUFEN_BUBBLE_TEXT;
    public static final PublicScreenConfig$MessageModelType HOVER_AREA;
    public static final PublicScreenConfig$MessageModelType INTERACTIVITY_SHARE;
    public static final PublicScreenConfig$MessageModelType JSB_CUSTOM_VIEW;
    public static final PublicScreenConfig$MessageModelType OPEN_PLATFORM_MICRO_APP_START_MESSAGE;
    public static final PublicScreenConfig$MessageModelType ROOM_MESSAGE;
    public static final PublicScreenConfig$MessageModelType SECRET_CHAT;
    public static final PublicScreenConfig$MessageModelType TEST_CUSTOM_VIEW;
    public static final PublicScreenConfig$MessageModelType TEST_TEXT;
    public static final PublicScreenConfig$MessageModelType VIDEO_SHARE;
    public static final PublicScreenConfig$MessageModelType VIRTUAL_INTERACT;

    public static EnumEntries<PublicScreenConfig$MessageModelType> getEntries() {
        return $ENTRIES;
    }

    public static PublicScreenConfig$MessageModelType[] values() {
        return (PublicScreenConfig$MessageModelType[]) $VALUES.clone();
    }

    static {
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType = new PublicScreenConfig$MessageModelType("GAME_ZHUFEN_BUBBLE_TEXT", 0);
        GAME_ZHUFEN_BUBBLE_TEXT = publicScreenConfig$MessageModelType;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType2 = new PublicScreenConfig$MessageModelType("GAME_ANCHOR_GAME_STATE", 1);
        GAME_ANCHOR_GAME_STATE = publicScreenConfig$MessageModelType2;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType3 = new PublicScreenConfig$MessageModelType("GAME_OPEN_APP_STATUS", 2);
        GAME_OPEN_APP_STATUS = publicScreenConfig$MessageModelType3;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType4 = new PublicScreenConfig$MessageModelType("DOUBLE_LIKE_SUMMARY", 3);
        DOUBLE_LIKE_SUMMARY = publicScreenConfig$MessageModelType4;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType5 = new PublicScreenConfig$MessageModelType("TEST_TEXT", 4);
        TEST_TEXT = publicScreenConfig$MessageModelType5;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType6 = new PublicScreenConfig$MessageModelType("TEST_CUSTOM_VIEW", 5);
        TEST_CUSTOM_VIEW = publicScreenConfig$MessageModelType6;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType7 = new PublicScreenConfig$MessageModelType("JSB_CUSTOM_VIEW", 6);
        JSB_CUSTOM_VIEW = publicScreenConfig$MessageModelType7;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType8 = new PublicScreenConfig$MessageModelType("EMOJI_CHAT", 7);
        EMOJI_CHAT = publicScreenConfig$MessageModelType8;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType9 = new PublicScreenConfig$MessageModelType("VIDEO_SHARE", 8);
        VIDEO_SHARE = publicScreenConfig$MessageModelType9;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType10 = new PublicScreenConfig$MessageModelType("INTERACTIVITY_SHARE", 9);
        INTERACTIVITY_SHARE = publicScreenConfig$MessageModelType10;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType11 = new PublicScreenConfig$MessageModelType("COMMERCE_NOTICE", 10);
        COMMERCE_NOTICE = publicScreenConfig$MessageModelType11;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType12 = new PublicScreenConfig$MessageModelType("DISABLE_GIFT_NOTICE", 11);
        DISABLE_GIFT_NOTICE = publicScreenConfig$MessageModelType12;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType13 = new PublicScreenConfig$MessageModelType("VIRTUAL_INTERACT", 12);
        VIRTUAL_INTERACT = publicScreenConfig$MessageModelType13;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType14 = new PublicScreenConfig$MessageModelType("ROOM_MESSAGE", 13);
        ROOM_MESSAGE = publicScreenConfig$MessageModelType14;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType15 = new PublicScreenConfig$MessageModelType("OPEN_PLATFORM_MICRO_APP_START_MESSAGE", 14);
        OPEN_PLATFORM_MICRO_APP_START_MESSAGE = publicScreenConfig$MessageModelType15;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType16 = new PublicScreenConfig$MessageModelType("HOVER_AREA", 15);
        HOVER_AREA = publicScreenConfig$MessageModelType16;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType17 = new PublicScreenConfig$MessageModelType("AI_AUTO_REPLY", 16);
        AI_AUTO_REPLY = publicScreenConfig$MessageModelType17;
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType18 = new PublicScreenConfig$MessageModelType("SECRET_CHAT", 17);
        SECRET_CHAT = publicScreenConfig$MessageModelType18;
        PublicScreenConfig$MessageModelType[] publicScreenConfig$MessageModelTypeArr = {publicScreenConfig$MessageModelType, publicScreenConfig$MessageModelType2, publicScreenConfig$MessageModelType3, publicScreenConfig$MessageModelType4, publicScreenConfig$MessageModelType5, publicScreenConfig$MessageModelType6, publicScreenConfig$MessageModelType7, publicScreenConfig$MessageModelType8, publicScreenConfig$MessageModelType9, publicScreenConfig$MessageModelType10, publicScreenConfig$MessageModelType11, publicScreenConfig$MessageModelType12, publicScreenConfig$MessageModelType13, publicScreenConfig$MessageModelType14, publicScreenConfig$MessageModelType15, publicScreenConfig$MessageModelType16, publicScreenConfig$MessageModelType17, publicScreenConfig$MessageModelType18};
        $VALUES = publicScreenConfig$MessageModelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenConfig$MessageModelTypeArr);
    }

    public static PublicScreenConfig$MessageModelType valueOf(String str) {
        return (PublicScreenConfig$MessageModelType) Enum.valueOf(PublicScreenConfig$MessageModelType.class, str);
    }

    public PublicScreenConfig$MessageModelType(String str, int i) {
    }
}
