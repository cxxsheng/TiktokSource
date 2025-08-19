package com.bytedance.android.live.profit.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RedPacketDressType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketDressType[] $VALUES;
    public static final RedPacketDressType BackGround;
    public static final RedPacketDressType BlessIcon;
    public static final RedPacketDressType BlessWord;
    public static final RedPacketDressType Border;
    public static final RedPacketDressType BottomCoverPng;
    public static final RedPacketDressType CountDownBg;
    public static final RedPacketDressType EnterSkinPng;
    public static final RedPacketDressType Name;
    public static final RedPacketDressType ResultCard;
    public static final RedPacketDressType ShortTouchEmptyHideWebp;
    public static final RedPacketDressType ShortTouchEmptyMoreWebp;
    public static final RedPacketDressType ShortTouchRushPng;
    public static final RedPacketDressType ShortTouchWaitingPng;
    public static final RedPacketDressType SurpriseGift;
    public static final RedPacketDressType TopCover;

    public static EnumEntries<RedPacketDressType> getEntries() {
        return $ENTRIES;
    }

    public static RedPacketDressType[] values() {
        return (RedPacketDressType[]) $VALUES.clone();
    }

    static {
        RedPacketDressType redPacketDressType = new RedPacketDressType("Name", 0);
        Name = redPacketDressType;
        RedPacketDressType redPacketDressType2 = new RedPacketDressType("ShortTouchWaitingPng", 1);
        ShortTouchWaitingPng = redPacketDressType2;
        RedPacketDressType redPacketDressType3 = new RedPacketDressType("ShortTouchRushPng", 2);
        ShortTouchRushPng = redPacketDressType3;
        RedPacketDressType redPacketDressType4 = new RedPacketDressType("ShortTouchEmptyHideWebp", 3);
        ShortTouchEmptyHideWebp = redPacketDressType4;
        RedPacketDressType redPacketDressType5 = new RedPacketDressType("ShortTouchEmptyMoreWebp", 4);
        ShortTouchEmptyMoreWebp = redPacketDressType5;
        RedPacketDressType redPacketDressType6 = new RedPacketDressType("EnterSkinPng", 5);
        EnterSkinPng = redPacketDressType6;
        RedPacketDressType redPacketDressType7 = new RedPacketDressType("TopCover", 6);
        TopCover = redPacketDressType7;
        RedPacketDressType redPacketDressType8 = new RedPacketDressType("BottomCoverPng", 7);
        BottomCoverPng = redPacketDressType8;
        RedPacketDressType redPacketDressType9 = new RedPacketDressType("BackGround", 8);
        BackGround = redPacketDressType9;
        RedPacketDressType redPacketDressType10 = new RedPacketDressType("Border", 9);
        Border = redPacketDressType10;
        RedPacketDressType redPacketDressType11 = new RedPacketDressType("ResultCard", 10);
        ResultCard = redPacketDressType11;
        RedPacketDressType redPacketDressType12 = new RedPacketDressType("CountDownBg", 11);
        CountDownBg = redPacketDressType12;
        RedPacketDressType redPacketDressType13 = new RedPacketDressType("BlessIcon", 12);
        BlessIcon = redPacketDressType13;
        RedPacketDressType redPacketDressType14 = new RedPacketDressType("BlessWord", 13);
        BlessWord = redPacketDressType14;
        RedPacketDressType redPacketDressType15 = new RedPacketDressType("SurpriseGift", 14);
        SurpriseGift = redPacketDressType15;
        RedPacketDressType[] redPacketDressTypeArr = {redPacketDressType, redPacketDressType2, redPacketDressType3, redPacketDressType4, redPacketDressType5, redPacketDressType6, redPacketDressType7, redPacketDressType8, redPacketDressType9, redPacketDressType10, redPacketDressType11, redPacketDressType12, redPacketDressType13, redPacketDressType14, redPacketDressType15};
        $VALUES = redPacketDressTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketDressTypeArr);
    }

    public static RedPacketDressType valueOf(String str) {
        return (RedPacketDressType) Enum.valueOf(RedPacketDressType.class, str);
    }

    public RedPacketDressType(String str, int i) {
    }
}
