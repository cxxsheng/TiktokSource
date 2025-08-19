package com.bytedance.android.livesdk.interactivity.zdanmaku.attributes;

import X.InterfaceC775090ULw;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class DanmakuType implements InterfaceC775090ULw {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DanmakuType[] $VALUES;
    public static final DanmakuType Admin;
    public static final DanmakuType Business;
    public static final DanmakuType Carnival;
    public static final DanmakuType CarnivalEgg;
    public static final DanmakuType Chat;
    public static final DanmakuType ChatChannel;
    public static final DanmakuType Gift;
    public static final DanmakuType Normal;
    public static final DanmakuType NotifyEffect;
    public static final DanmakuType Official;
    public static final DanmakuType Privilege;
    public static final DanmakuType RedPacketEgg;
    public static final DanmakuType Talent;
    public static final DanmakuType UnDefined;

    public static EnumEntries<DanmakuType> getEntries() {
        return $ENTRIES;
    }

    public static DanmakuType[] values() {
        return (DanmakuType[]) $VALUES.clone();
    }

    static {
        DanmakuType danmakuType = new DanmakuType("UnDefined", 0);
        UnDefined = danmakuType;
        DanmakuType danmakuType2 = new DanmakuType("Chat", 1);
        Chat = danmakuType2;
        DanmakuType danmakuType3 = new DanmakuType("Carnival", 2);
        Carnival = danmakuType3;
        DanmakuType danmakuType4 = new DanmakuType("CarnivalEgg", 3);
        CarnivalEgg = danmakuType4;
        DanmakuType danmakuType5 = new DanmakuType("Gift", 4);
        Gift = danmakuType5;
        DanmakuType danmakuType6 = new DanmakuType("Business", 5);
        Business = danmakuType6;
        DanmakuType danmakuType7 = new DanmakuType("Admin", 6);
        Admin = danmakuType7;
        DanmakuType danmakuType8 = new DanmakuType("Normal", 7);
        Normal = danmakuType8;
        DanmakuType danmakuType9 = new DanmakuType("Talent", 8);
        Talent = danmakuType9;
        DanmakuType danmakuType10 = new DanmakuType("Official", 9);
        Official = danmakuType10;
        DanmakuType danmakuType11 = new DanmakuType("Privilege", 10);
        Privilege = danmakuType11;
        DanmakuType danmakuType12 = new DanmakuType("ChatChannel", 11);
        ChatChannel = danmakuType12;
        DanmakuType danmakuType13 = new DanmakuType("NotifyEffect", 12);
        NotifyEffect = danmakuType13;
        DanmakuType danmakuType14 = new DanmakuType("RedPacketEgg", 13);
        RedPacketEgg = danmakuType14;
        DanmakuType[] danmakuTypeArr = {danmakuType, danmakuType2, danmakuType3, danmakuType4, danmakuType5, danmakuType6, danmakuType7, danmakuType8, danmakuType9, danmakuType10, danmakuType11, danmakuType12, danmakuType13, danmakuType14};
        $VALUES = danmakuTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(danmakuTypeArr);
    }

    public static DanmakuType valueOf(String str) {
        return (DanmakuType) Enum.valueOf(DanmakuType.class, str);
    }

    public DanmakuType(String str, int i) {
    }
}
