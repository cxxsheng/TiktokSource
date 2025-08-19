package com.bytedance.android.livesdk.chatroom.clearscreen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ClearScreenConst$GuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClearScreenConst$GuideType[] $VALUES;
    public static final ClearScreenConst$GuideType CLEAR_MODE_CHECK;
    public static final ClearScreenConst$GuideType SHOW_CLEAR;
    public static final ClearScreenConst$GuideType SHOW_CLICK_CLEAR;
    public static final ClearScreenConst$GuideType SHOW_CLICK_CLEAR_ENTER_ROOM;
    public static final ClearScreenConst$GuideType ZOOM;
    public final int id;

    public static EnumEntries<ClearScreenConst$GuideType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static ClearScreenConst$GuideType[] values() {
        return (ClearScreenConst$GuideType[]) $VALUES.clone();
    }

    static {
        ClearScreenConst$GuideType clearScreenConst$GuideType = new ClearScreenConst$GuideType("SHOW_CLEAR", 0, 0);
        SHOW_CLEAR = clearScreenConst$GuideType;
        ClearScreenConst$GuideType clearScreenConst$GuideType2 = new ClearScreenConst$GuideType("CLEAR_MODE_CHECK", 1, 1);
        CLEAR_MODE_CHECK = clearScreenConst$GuideType2;
        ClearScreenConst$GuideType clearScreenConst$GuideType3 = new ClearScreenConst$GuideType("ZOOM", 2, 2);
        ZOOM = clearScreenConst$GuideType3;
        ClearScreenConst$GuideType clearScreenConst$GuideType4 = new ClearScreenConst$GuideType("SHOW_CLICK_CLEAR", 3, 3);
        SHOW_CLICK_CLEAR = clearScreenConst$GuideType4;
        ClearScreenConst$GuideType clearScreenConst$GuideType5 = new ClearScreenConst$GuideType("SHOW_CLICK_CLEAR_ENTER_ROOM", 4, 4);
        SHOW_CLICK_CLEAR_ENTER_ROOM = clearScreenConst$GuideType5;
        ClearScreenConst$GuideType[] clearScreenConst$GuideTypeArr = {clearScreenConst$GuideType, clearScreenConst$GuideType2, clearScreenConst$GuideType3, clearScreenConst$GuideType4, clearScreenConst$GuideType5};
        $VALUES = clearScreenConst$GuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clearScreenConst$GuideTypeArr);
    }

    public static ClearScreenConst$GuideType valueOf(String str) {
        return (ClearScreenConst$GuideType) Enum.valueOf(ClearScreenConst$GuideType.class, str);
    }

    public ClearScreenConst$GuideType(String str, int i, int i2) {
        this.id = i2;
    }
}
