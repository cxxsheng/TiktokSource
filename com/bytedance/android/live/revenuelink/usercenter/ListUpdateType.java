package com.bytedance.android.live.revenuelink.usercenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class ListUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ListUpdateType[] $VALUES;
    public static final ListUpdateType CLEAR;
    public static final ListUpdateType ENTER_MSG;
    public static final ListUpdateType LEAVE_MSG;
    public static final ListUpdateType LINKED_CHANGE_MSG;
    public static final ListUpdateType LIST_API;
    public static final ListUpdateType NONE;
    public static final ListUpdateType REFRESH_WITH_VERSION;
    public static final ListUpdateType WAITING_MSG;

    public static EnumEntries<ListUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static ListUpdateType[] values() {
        return (ListUpdateType[]) $VALUES.clone();
    }

    public final boolean isVersionMsg() {
        if (this != ENTER_MSG && this != LINKED_CHANGE_MSG) {
            return false;
        }
        return true;
    }

    public final boolean isVersionMsgV2() {
        if (this != ENTER_MSG && this != LINKED_CHANGE_MSG && this != LEAVE_MSG && this != LIST_API && this != WAITING_MSG && this != REFRESH_WITH_VERSION) {
            return false;
        }
        return true;
    }

    static {
        ListUpdateType listUpdateType = new ListUpdateType("NONE", 0);
        NONE = listUpdateType;
        ListUpdateType listUpdateType2 = new ListUpdateType("WAITING_MSG", 1);
        WAITING_MSG = listUpdateType2;
        ListUpdateType listUpdateType3 = new ListUpdateType("ENTER_MSG", 2);
        ENTER_MSG = listUpdateType3;
        ListUpdateType listUpdateType4 = new ListUpdateType("LINKED_CHANGE_MSG", 3);
        LINKED_CHANGE_MSG = listUpdateType4;
        ListUpdateType listUpdateType5 = new ListUpdateType("LEAVE_MSG", 4);
        LEAVE_MSG = listUpdateType5;
        ListUpdateType listUpdateType6 = new ListUpdateType("LIST_API", 5);
        LIST_API = listUpdateType6;
        ListUpdateType listUpdateType7 = new ListUpdateType("REFRESH_WITH_VERSION", 6);
        REFRESH_WITH_VERSION = listUpdateType7;
        ListUpdateType listUpdateType8 = new ListUpdateType("CLEAR", 7);
        CLEAR = listUpdateType8;
        ListUpdateType[] listUpdateTypeArr = {listUpdateType, listUpdateType2, listUpdateType3, listUpdateType4, listUpdateType5, listUpdateType6, listUpdateType7, listUpdateType8};
        $VALUES = listUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(listUpdateTypeArr);
    }

    public static ListUpdateType valueOf(String str) {
        return (ListUpdateType) Enum.valueOf(ListUpdateType.class, str);
    }

    public ListUpdateType(String str, int i) {
    }
}
