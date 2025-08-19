package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ListActionEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ListActionEnum[] $VALUES;
    public static final ListActionEnum ADD;
    public static final ListActionEnum REFRESH;
    public static final ListActionEnum REMOVE;
    public static final ListActionEnum UPDATE;

    public static EnumEntries<ListActionEnum> getEntries() {
        return $ENTRIES;
    }

    public static ListActionEnum[] values() {
        return (ListActionEnum[]) $VALUES.clone();
    }

    static {
        ListActionEnum listActionEnum = new ListActionEnum("ADD", 0);
        ADD = listActionEnum;
        ListActionEnum listActionEnum2 = new ListActionEnum("REMOVE", 1);
        REMOVE = listActionEnum2;
        ListActionEnum listActionEnum3 = new ListActionEnum("UPDATE", 2);
        UPDATE = listActionEnum3;
        ListActionEnum listActionEnum4 = new ListActionEnum("REFRESH", 3);
        REFRESH = listActionEnum4;
        ListActionEnum[] listActionEnumArr = {listActionEnum, listActionEnum2, listActionEnum3, listActionEnum4};
        $VALUES = listActionEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(listActionEnumArr);
    }

    public static ListActionEnum valueOf(String str) {
        return (ListActionEnum) Enum.valueOf(ListActionEnum.class, str);
    }

    public ListActionEnum(String str, int i) {
    }
}
