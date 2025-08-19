package com.bytedance.android.livesdk.dsl.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class DSLActionEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DSLActionEnum[] $VALUES;
    public static final DSLActionEnum CardUpdate;
    public static final DSLActionEnum CustomOpenShopOrDismiss;
    public static final DSLActionEnum CustomProfileCardDismiss;
    public static final DSLActionEnum JSBInvoke;
    public static final DSLActionEnum ListItemRefresh;
    public static final DSLActionEnum LiveLocalALogger;
    public static final DSLActionEnum LiveToast;
    public static final DSLActionEnum Scheme;
    public static final DSLActionEnum SendTrackLog;
    public static final DSLActionEnum SubscribeAnchorPlay;
    public final String text;

    public static EnumEntries<DSLActionEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getText() {
        return this.text;
    }

    public static DSLActionEnum[] values() {
        return (DSLActionEnum[]) $VALUES.clone();
    }

    static {
        DSLActionEnum dSLActionEnum = new DSLActionEnum("CardUpdate", 0, "card_data_update");
        CardUpdate = dSLActionEnum;
        DSLActionEnum dSLActionEnum2 = new DSLActionEnum("Scheme", 1, "scheme");
        Scheme = dSLActionEnum2;
        DSLActionEnum dSLActionEnum3 = new DSLActionEnum("SendTrackLog", 2, "send_track_log");
        SendTrackLog = dSLActionEnum3;
        DSLActionEnum dSLActionEnum4 = new DSLActionEnum("LiveToast", 3, "live_toast_action");
        LiveToast = dSLActionEnum4;
        DSLActionEnum dSLActionEnum5 = new DSLActionEnum("LiveLocalALogger", 4, "live_local_logger");
        LiveLocalALogger = dSLActionEnum5;
        DSLActionEnum dSLActionEnum6 = new DSLActionEnum("SubscribeAnchorPlay", 5, "live_subscribe_anchor_play");
        SubscribeAnchorPlay = dSLActionEnum6;
        DSLActionEnum dSLActionEnum7 = new DSLActionEnum("JSBInvoke", 6, "jsb_invoke");
        JSBInvoke = dSLActionEnum7;
        DSLActionEnum dSLActionEnum8 = new DSLActionEnum("ListItemRefresh", 7, "live_list_item_refresh");
        ListItemRefresh = dSLActionEnum8;
        DSLActionEnum dSLActionEnum9 = new DSLActionEnum("CustomProfileCardDismiss", 8, "live_custom_profile_card_dismiss");
        CustomProfileCardDismiss = dSLActionEnum9;
        DSLActionEnum dSLActionEnum10 = new DSLActionEnum("CustomOpenShopOrDismiss", 9, "shop_custom_method");
        CustomOpenShopOrDismiss = dSLActionEnum10;
        DSLActionEnum[] dSLActionEnumArr = {dSLActionEnum, dSLActionEnum2, dSLActionEnum3, dSLActionEnum4, dSLActionEnum5, dSLActionEnum6, dSLActionEnum7, dSLActionEnum8, dSLActionEnum9, dSLActionEnum10};
        $VALUES = dSLActionEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dSLActionEnumArr);
    }

    public static DSLActionEnum valueOf(String str) {
        return (DSLActionEnum) Enum.valueOf(DSLActionEnum.class, str);
    }

    public DSLActionEnum(String str, int i, String str2) {
        this.text = str2;
    }
}
