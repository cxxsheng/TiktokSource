package com.bd.im.model.xr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrMobEnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrMobEnterFrom[] $VALUES;
    public static final XrMobEnterFrom CHAT;
    public static final XrMobEnterFrom CHAT_CALL_DETAIL;
    public static final XrMobEnterFrom CHAT_HALF;
    public static final XrMobEnterFrom FEED_POP;
    public static final XrMobEnterFrom INNER_PUSH;
    public static final XrMobEnterFrom KEFU;
    public static final XrMobEnterFrom OTHER;
    public static final XrMobEnterFrom OUTSIDE_NOTIFICATION;
    public static final XrMobEnterFrom OUTSIDE_PUSH;
    public static final XrMobEnterFrom UNKNOWN;
    public static final XrMobEnterFrom USER_SETTING;
    public final String value;

    public static EnumEntries<XrMobEnterFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrMobEnterFrom[] values() {
        return (XrMobEnterFrom[]) $VALUES.clone();
    }

    static {
        XrMobEnterFrom xrMobEnterFrom = new XrMobEnterFrom("CHAT", 0, "chat");
        CHAT = xrMobEnterFrom;
        XrMobEnterFrom xrMobEnterFrom2 = new XrMobEnterFrom("CHAT_HALF", 1, "chat_half");
        CHAT_HALF = xrMobEnterFrom2;
        XrMobEnterFrom xrMobEnterFrom3 = new XrMobEnterFrom("INNER_PUSH", 2, "inner_push");
        INNER_PUSH = xrMobEnterFrom3;
        XrMobEnterFrom xrMobEnterFrom4 = new XrMobEnterFrom("OUTSIDE_PUSH", 3, "outside_push");
        OUTSIDE_PUSH = xrMobEnterFrom4;
        XrMobEnterFrom xrMobEnterFrom5 = new XrMobEnterFrom("OUTSIDE_NOTIFICATION", 4, "outside_notification");
        OUTSIDE_NOTIFICATION = xrMobEnterFrom5;
        XrMobEnterFrom xrMobEnterFrom6 = new XrMobEnterFrom("CHAT_CALL_DETAIL", 5, "chat_call_detail");
        CHAT_CALL_DETAIL = xrMobEnterFrom6;
        XrMobEnterFrom xrMobEnterFrom7 = new XrMobEnterFrom("USER_SETTING", 6, "user_setting");
        USER_SETTING = xrMobEnterFrom7;
        XrMobEnterFrom xrMobEnterFrom8 = new XrMobEnterFrom("FEED_POP", 7, "feed_pop");
        FEED_POP = xrMobEnterFrom8;
        XrMobEnterFrom xrMobEnterFrom9 = new XrMobEnterFrom("KEFU", 8, "kefu");
        KEFU = xrMobEnterFrom9;
        XrMobEnterFrom xrMobEnterFrom10 = new XrMobEnterFrom("OTHER", 9, "other");
        OTHER = xrMobEnterFrom10;
        XrMobEnterFrom xrMobEnterFrom11 = new XrMobEnterFrom("UNKNOWN", 10, "unknown");
        UNKNOWN = xrMobEnterFrom11;
        XrMobEnterFrom[] xrMobEnterFromArr = {xrMobEnterFrom, xrMobEnterFrom2, xrMobEnterFrom3, xrMobEnterFrom4, xrMobEnterFrom5, xrMobEnterFrom6, xrMobEnterFrom7, xrMobEnterFrom8, xrMobEnterFrom9, xrMobEnterFrom10, xrMobEnterFrom11};
        $VALUES = xrMobEnterFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrMobEnterFromArr);
    }

    public static XrMobEnterFrom valueOf(String str) {
        return (XrMobEnterFrom) Enum.valueOf(XrMobEnterFrom.class, str);
    }

    public XrMobEnterFrom(String str, int i, String str2) {
        this.value = str2;
    }
}
