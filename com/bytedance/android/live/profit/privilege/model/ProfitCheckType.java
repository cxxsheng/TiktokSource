package com.bytedance.android.live.profit.privilege.model;

import X.C1642980skP;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ProfitCheckType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfitCheckType[] $VALUES;
    public static final ProfitCheckType ANCHOR_GIFT_EFFECT;
    public static final ProfitCheckType ANCHOR_GIFT_IM;
    public static final ProfitCheckType AUDIENCE_RANK_LIST;
    public static final ProfitCheckType AWMELITE_TASK;
    public static final ProfitCheckType CONSUME_REQUEST;
    public static final C1642980skP Companion;
    public static final ProfitCheckType DRESS_OPEN_EFFECT;
    public static final ProfitCheckType DRESS_SHOW;
    public static final ProfitCheckType ENTER_ROOM_EFFECT;
    public static final ProfitCheckType EXHIBITION_INFO;
    public static final ProfitCheckType FANS_CLUB_PAGE;
    public static final ProfitCheckType GENERAL_TASK;
    public static final ProfitCheckType GIFT_EFFECT;
    public static final ProfitCheckType GIFT_EFFECT_SELF_IM;
    public static final ProfitCheckType GIFT_LIST_INFO;
    public static final ProfitCheckType GIFT_OPTION_RIGHT;
    public static final ProfitCheckType GIFT_PUBLIC_AREA_MSG;
    public static final ProfitCheckType GIFT_TRAY;
    public static final ProfitCheckType GRADE_LEVEL;
    public static final ProfitCheckType LINK_MIC_CONTRIBUTE_RANK_LIST;
    public static final ProfitCheckType PK;
    public static final ProfitCheckType RECHARGE_COUPON_ACTIVITY;
    public static final ProfitCheckType SCREEN_CHAT_DISPLAY;
    public static final ProfitCheckType SHORT_TOUCH_SELF_LUCKYMONEY;
    public static final ProfitCheckType Unknown;
    public static final ProfitCheckType WISH_LIST;
    public long index;
    public boolean localReport;
    public String typeName;

    public static EnumEntries<ProfitCheckType> getEntries() {
        return $ENTRIES;
    }

    public final long getIndex() {
        return this.index;
    }

    public final boolean getLocalReport() {
        return this.localReport;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static ProfitCheckType[] values() {
        return (ProfitCheckType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0skP] */
    static {
        ProfitCheckType profitCheckType = new ProfitCheckType(0, "ANCHOR_GIFT_IM", "anchor_gift_im", -114514L, true);
        ANCHOR_GIFT_IM = profitCheckType;
        ProfitCheckType profitCheckType2 = new ProfitCheckType(1, "ANCHOR_GIFT_EFFECT", "anchor_gift_effect", -114514L, true);
        ANCHOR_GIFT_EFFECT = profitCheckType2;
        ProfitCheckType profitCheckType3 = new ProfitCheckType(2, "Unknown", "unKnown", 0L, false);
        Unknown = profitCheckType3;
        ProfitCheckType profitCheckType4 = new ProfitCheckType(3, "GIFT_TRAY", "gift_tray", 1L, false);
        GIFT_TRAY = profitCheckType4;
        ProfitCheckType profitCheckType5 = new ProfitCheckType(4, "GIFT_EFFECT", "gift_effect", 2L, false);
        GIFT_EFFECT = profitCheckType5;
        ProfitCheckType profitCheckType6 = new ProfitCheckType(5, "GIFT_PUBLIC_AREA_MSG", "gift_public_area_msg", 3L, false);
        GIFT_PUBLIC_AREA_MSG = profitCheckType6;
        ProfitCheckType profitCheckType7 = new ProfitCheckType(6, "ENTER_ROOM_EFFECT", "enter_room_effect", 4L, false);
        ENTER_ROOM_EFFECT = profitCheckType7;
        ProfitCheckType profitCheckType8 = new ProfitCheckType(7, "DRESS_SHOW", "dress_show", 5L, false);
        DRESS_SHOW = profitCheckType8;
        ProfitCheckType profitCheckType9 = new ProfitCheckType(8, "DRESS_OPEN_EFFECT", "dress_open_effect", 6L, false);
        DRESS_OPEN_EFFECT = profitCheckType9;
        ProfitCheckType profitCheckType10 = new ProfitCheckType(9, "GIFT_LIST_INFO", "gift_list_info", 7L, false);
        GIFT_LIST_INFO = profitCheckType10;
        ProfitCheckType profitCheckType11 = new ProfitCheckType(10, "SCREEN_CHAT_DISPLAY", "screenchat_display", 8L, false);
        SCREEN_CHAT_DISPLAY = profitCheckType11;
        ProfitCheckType profitCheckType12 = new ProfitCheckType(11, "FANS_CLUB_PAGE", "fansclub_page", 9L, false);
        FANS_CLUB_PAGE = profitCheckType12;
        ProfitCheckType profitCheckType13 = new ProfitCheckType(12, "PK", "pk", 10L, false);
        PK = profitCheckType13;
        ProfitCheckType profitCheckType14 = new ProfitCheckType(13, "GRADE_LEVEL", "grade_level", 11L, false);
        GRADE_LEVEL = profitCheckType14;
        ProfitCheckType profitCheckType15 = new ProfitCheckType(14, "EXHIBITION_INFO", "exhibition_info", 12L, false);
        EXHIBITION_INFO = profitCheckType15;
        ProfitCheckType profitCheckType16 = new ProfitCheckType(15, "WISH_LIST", "wish_list", 13L, false);
        WISH_LIST = profitCheckType16;
        ProfitCheckType profitCheckType17 = new ProfitCheckType(16, "AUDIENCE_RANK_LIST", "audience_ranklist", 14L, false);
        AUDIENCE_RANK_LIST = profitCheckType17;
        ProfitCheckType profitCheckType18 = new ProfitCheckType(17, "AWMELITE_TASK", "awmelite_task", 15L, false);
        AWMELITE_TASK = profitCheckType18;
        ProfitCheckType profitCheckType19 = new ProfitCheckType(18, "LINK_MIC_CONTRIBUTE_RANK_LIST", "linkmic_contribute_ranklist", 16L, false);
        LINK_MIC_CONTRIBUTE_RANK_LIST = profitCheckType19;
        ProfitCheckType profitCheckType20 = new ProfitCheckType(19, "CONSUME_REQUEST", "consume_request", 17L, false);
        CONSUME_REQUEST = profitCheckType20;
        ProfitCheckType profitCheckType21 = new ProfitCheckType(20, "GIFT_EFFECT_SELF_IM", "gift_effect_self_im", 18L, false);
        GIFT_EFFECT_SELF_IM = profitCheckType21;
        ProfitCheckType profitCheckType22 = new ProfitCheckType(21, "GIFT_OPTION_RIGHT", "gift_option_right", 19L, false);
        GIFT_OPTION_RIGHT = profitCheckType22;
        ProfitCheckType profitCheckType23 = new ProfitCheckType(22, "SHORT_TOUCH_SELF_LUCKYMONEY", "short_touch_self_luckymoney", 21L, false);
        SHORT_TOUCH_SELF_LUCKYMONEY = profitCheckType23;
        ProfitCheckType profitCheckType24 = new ProfitCheckType(23, "RECHARGE_COUPON_ACTIVITY", "recharge_coupon_activity", 22L, true);
        RECHARGE_COUPON_ACTIVITY = profitCheckType24;
        ProfitCheckType profitCheckType25 = new ProfitCheckType(24, "GENERAL_TASK", "general_task", 100L, false);
        GENERAL_TASK = profitCheckType25;
        ProfitCheckType[] profitCheckTypeArr = {profitCheckType, profitCheckType2, profitCheckType3, profitCheckType4, profitCheckType5, profitCheckType6, profitCheckType7, profitCheckType8, profitCheckType9, profitCheckType10, profitCheckType11, profitCheckType12, profitCheckType13, profitCheckType14, profitCheckType15, profitCheckType16, profitCheckType17, profitCheckType18, profitCheckType19, profitCheckType20, profitCheckType21, profitCheckType22, profitCheckType23, profitCheckType24, profitCheckType25};
        $VALUES = profitCheckTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profitCheckTypeArr);
        Companion = new Object() { // from class: X.0skP
        };
    }

    public final void setIndex(long j) {
        this.index = j;
    }

    public final void setLocalReport(boolean z) {
        this.localReport = z;
    }

    public final void setTypeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.typeName = str;
    }

    public static ProfitCheckType valueOf(String str) {
        return (ProfitCheckType) Enum.valueOf(ProfitCheckType.class, str);
    }

    public ProfitCheckType(int i, String str, String str2, long j, boolean z) {
        this.typeName = str2;
        this.index = j;
        this.localReport = z;
    }
}
