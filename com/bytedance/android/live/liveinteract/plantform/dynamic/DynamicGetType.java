package com.bytedance.android.live.liveinteract.plantform.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class DynamicGetType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicGetType[] $VALUES;
    public static final DynamicGetType AVATAR;
    public static final DynamicGetType CHANNEL_INFO;
    public static final DynamicGetType CHORUS;
    public static final DynamicGetType COMMON_GET_DATA;
    public static final DynamicGetType CREATE_CHECK;
    public static final DynamicGetType DRESS;
    public static final DynamicGetType ENTER_INFO;
    public static final DynamicGetType FRAME_INFO;
    public static final DynamicGetType GET_DATA;
    public static final DynamicGetType INTERACT_PANEL_CONFIG;
    public static final DynamicGetType KARAOKE;
    public static final DynamicGetType KTV_ORDER_INFO;
    public static final DynamicGetType LINKMIC;
    public static final DynamicGetType LINK_SERVICE;
    public static final DynamicGetType LIVE_STREAM_DELAY_TIME;
    public static final DynamicGetType NONE;
    public static final DynamicGetType PLAYMODE;
    public static final DynamicGetType ROOM;
    public static final DynamicGetType SEAT;
    public static final DynamicGetType SETTING_PANEL_CONFIG;
    public static final DynamicGetType SUBTITLE;
    public static final DynamicGetType TEAM_FIGHT;

    public static EnumEntries<DynamicGetType> getEntries() {
        return $ENTRIES;
    }

    public static DynamicGetType[] values() {
        return (DynamicGetType[]) $VALUES.clone();
    }

    static {
        DynamicGetType dynamicGetType = new DynamicGetType("NONE", 0);
        NONE = dynamicGetType;
        DynamicGetType dynamicGetType2 = new DynamicGetType("LINKMIC", 1);
        LINKMIC = dynamicGetType2;
        DynamicGetType dynamicGetType3 = new DynamicGetType("PLAYMODE", 2);
        PLAYMODE = dynamicGetType3;
        DynamicGetType dynamicGetType4 = new DynamicGetType("SEAT", 3);
        SEAT = dynamicGetType4;
        DynamicGetType dynamicGetType5 = new DynamicGetType("GET_DATA", 4);
        GET_DATA = dynamicGetType5;
        DynamicGetType dynamicGetType6 = new DynamicGetType("COMMON_GET_DATA", 5);
        COMMON_GET_DATA = dynamicGetType6;
        DynamicGetType dynamicGetType7 = new DynamicGetType("DRESS", 6);
        DRESS = dynamicGetType7;
        DynamicGetType dynamicGetType8 = new DynamicGetType("FRAME_INFO", 7);
        FRAME_INFO = dynamicGetType8;
        DynamicGetType dynamicGetType9 = new DynamicGetType("ENTER_INFO", 8);
        ENTER_INFO = dynamicGetType9;
        DynamicGetType dynamicGetType10 = new DynamicGetType("ROOM", 9);
        ROOM = dynamicGetType10;
        DynamicGetType dynamicGetType11 = new DynamicGetType("TEAM_FIGHT", 10);
        TEAM_FIGHT = dynamicGetType11;
        DynamicGetType dynamicGetType12 = new DynamicGetType("CREATE_CHECK", 11);
        CREATE_CHECK = dynamicGetType12;
        DynamicGetType dynamicGetType13 = new DynamicGetType("LIVE_STREAM_DELAY_TIME", 12);
        LIVE_STREAM_DELAY_TIME = dynamicGetType13;
        DynamicGetType dynamicGetType14 = new DynamicGetType("CHANNEL_INFO", 13);
        CHANNEL_INFO = dynamicGetType14;
        DynamicGetType dynamicGetType15 = new DynamicGetType("LINK_SERVICE", 14);
        LINK_SERVICE = dynamicGetType15;
        DynamicGetType dynamicGetType16 = new DynamicGetType("KTV_ORDER_INFO", 15);
        KTV_ORDER_INFO = dynamicGetType16;
        DynamicGetType dynamicGetType17 = new DynamicGetType("INTERACT_PANEL_CONFIG", 16);
        INTERACT_PANEL_CONFIG = dynamicGetType17;
        DynamicGetType dynamicGetType18 = new DynamicGetType("SETTING_PANEL_CONFIG", 17);
        SETTING_PANEL_CONFIG = dynamicGetType18;
        DynamicGetType dynamicGetType19 = new DynamicGetType("SUBTITLE", 18);
        SUBTITLE = dynamicGetType19;
        DynamicGetType dynamicGetType20 = new DynamicGetType("CHORUS", 19);
        CHORUS = dynamicGetType20;
        DynamicGetType dynamicGetType21 = new DynamicGetType("KARAOKE", 20);
        KARAOKE = dynamicGetType21;
        DynamicGetType dynamicGetType22 = new DynamicGetType("AVATAR", 21);
        AVATAR = dynamicGetType22;
        DynamicGetType[] dynamicGetTypeArr = {dynamicGetType, dynamicGetType2, dynamicGetType3, dynamicGetType4, dynamicGetType5, dynamicGetType6, dynamicGetType7, dynamicGetType8, dynamicGetType9, dynamicGetType10, dynamicGetType11, dynamicGetType12, dynamicGetType13, dynamicGetType14, dynamicGetType15, dynamicGetType16, dynamicGetType17, dynamicGetType18, dynamicGetType19, dynamicGetType20, dynamicGetType21, dynamicGetType22};
        $VALUES = dynamicGetTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicGetTypeArr);
    }

    public static DynamicGetType valueOf(String str) {
        return (DynamicGetType) Enum.valueOf(DynamicGetType.class, str);
    }

    public DynamicGetType(String str, int i) {
    }
}
