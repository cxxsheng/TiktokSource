package com.bd.im.model.xr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class XrMobEnterMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrMobEnterMethod[] $VALUES;
    public static final XrMobEnterMethod ACTION_BAR;
    public static final XrMobEnterMethod CALL_BACK_PUSH;
    public static final XrMobEnterMethod CHAT_CALL_CARD;
    public static final XrMobEnterMethod CHAT_CALL_DETAIL_ANSWER_BTN;
    public static final XrMobEnterMethod CHAT_PANEL;
    public static final XrMobEnterMethod CHAT_TOP_BAR;
    public static final XrMobEnterMethod CLICK_RECALL_NOTICE;
    public static final XrMobEnterMethod FEED_POP;
    public static final XrMobEnterMethod INNER_PUSH;
    public static final XrMobEnterMethod JOIN_BANNER;
    public static final XrMobEnterMethod KEFU;
    public static final XrMobEnterMethod OTHER;
    public static final XrMobEnterMethod OUTSIDE_NOTIFICATION;
    public static final XrMobEnterMethod OUTSIDE_PUSH;
    public static final XrMobEnterMethod UNKNOWN;
    public static final XrMobEnterMethod USER_SETTING;
    public final String value;

    public static EnumEntries<XrMobEnterMethod> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static XrMobEnterMethod[] values() {
        return (XrMobEnterMethod[]) $VALUES.clone();
    }

    static {
        XrMobEnterMethod xrMobEnterMethod = new XrMobEnterMethod("CHAT_TOP_BAR", 0, "chat_top_bar");
        CHAT_TOP_BAR = xrMobEnterMethod;
        XrMobEnterMethod xrMobEnterMethod2 = new XrMobEnterMethod("ACTION_BAR", 1, "action_bar");
        ACTION_BAR = xrMobEnterMethod2;
        XrMobEnterMethod xrMobEnterMethod3 = new XrMobEnterMethod("CHAT_PANEL", 2, "chat_panel");
        CHAT_PANEL = xrMobEnterMethod3;
        XrMobEnterMethod xrMobEnterMethod4 = new XrMobEnterMethod("CHAT_CALL_CARD", 3, "chat_call_card");
        CHAT_CALL_CARD = xrMobEnterMethod4;
        XrMobEnterMethod xrMobEnterMethod5 = new XrMobEnterMethod("CLICK_RECALL_NOTICE", 4, "click_recall_notice");
        CLICK_RECALL_NOTICE = xrMobEnterMethod5;
        XrMobEnterMethod xrMobEnterMethod6 = new XrMobEnterMethod("CALL_BACK_PUSH", 5, "call_back_push");
        CALL_BACK_PUSH = xrMobEnterMethod6;
        XrMobEnterMethod xrMobEnterMethod7 = new XrMobEnterMethod("JOIN_BANNER", 6, "join_banner");
        JOIN_BANNER = xrMobEnterMethod7;
        XrMobEnterMethod xrMobEnterMethod8 = new XrMobEnterMethod("USER_SETTING", 7, "user_setting");
        USER_SETTING = xrMobEnterMethod8;
        XrMobEnterMethod xrMobEnterMethod9 = new XrMobEnterMethod("FEED_POP", 8, "feed_pop");
        FEED_POP = xrMobEnterMethod9;
        XrMobEnterMethod xrMobEnterMethod10 = new XrMobEnterMethod("OUTSIDE_PUSH", 9, "outside_push");
        OUTSIDE_PUSH = xrMobEnterMethod10;
        XrMobEnterMethod xrMobEnterMethod11 = new XrMobEnterMethod("INNER_PUSH", 10, "inner_push");
        INNER_PUSH = xrMobEnterMethod11;
        XrMobEnterMethod xrMobEnterMethod12 = new XrMobEnterMethod("OUTSIDE_NOTIFICATION", 11, "outside_notification");
        OUTSIDE_NOTIFICATION = xrMobEnterMethod12;
        XrMobEnterMethod xrMobEnterMethod13 = new XrMobEnterMethod("CHAT_CALL_DETAIL_ANSWER_BTN", 12, "chat_call_detail_answer_btn");
        CHAT_CALL_DETAIL_ANSWER_BTN = xrMobEnterMethod13;
        XrMobEnterMethod xrMobEnterMethod14 = new XrMobEnterMethod("KEFU", 13, "kefu");
        KEFU = xrMobEnterMethod14;
        XrMobEnterMethod xrMobEnterMethod15 = new XrMobEnterMethod("OTHER", 14, "other");
        OTHER = xrMobEnterMethod15;
        XrMobEnterMethod xrMobEnterMethod16 = new XrMobEnterMethod("UNKNOWN", 15, "unknown");
        UNKNOWN = xrMobEnterMethod16;
        XrMobEnterMethod[] xrMobEnterMethodArr = {xrMobEnterMethod, xrMobEnterMethod2, xrMobEnterMethod3, xrMobEnterMethod4, xrMobEnterMethod5, xrMobEnterMethod6, xrMobEnterMethod7, xrMobEnterMethod8, xrMobEnterMethod9, xrMobEnterMethod10, xrMobEnterMethod11, xrMobEnterMethod12, xrMobEnterMethod13, xrMobEnterMethod14, xrMobEnterMethod15, xrMobEnterMethod16};
        $VALUES = xrMobEnterMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrMobEnterMethodArr);
    }

    public static XrMobEnterMethod valueOf(String str) {
        return (XrMobEnterMethod) Enum.valueOf(XrMobEnterMethod.class, str);
    }

    public XrMobEnterMethod(String str, int i, String str2) {
        this.value = str2;
    }
}
