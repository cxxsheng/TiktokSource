package com.bytedance.android.livesdk.gift.platform.core.utils;

import X.C2394441Ihb;
import X.InterfaceC277280An5;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes50.dex */
public final class GiftPanelNitaViewInfo implements InterfaceC277280An5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftPanelNitaViewInfo[] $VALUES;
    public static final GiftPanelNitaViewInfo TTLIVE_BASE_COUNTER_GIFT_ITEM;
    public static final GiftPanelNitaViewInfo TTLIVE_BASE_COUNTER_VIEW_ITEM;
    public static final GiftPanelNitaViewInfo TTLIVE_BASE_GIFT_COMBO_WIDGET;
    public static final GiftPanelNitaViewInfo TTLIVE_BASE_GIFT_RECHARGE_VIEW;
    public static final GiftPanelNitaViewInfo TTLIVE_BASE_GIFT_TAB_VIEW;
    public static final GiftPanelNitaViewInfo TTLIVE_BASE_GIFT_VIEW_HOLDER_NEW_VERTICAL;
    public static final GiftPanelNitaViewInfo TTLIVE_BASE_LOAD_MORE_VIEW_HOLDER_ITEM;
    public static final GiftPanelNitaViewInfo TTLIVE_BASE_PROP_VIEW_HOLDER_NEW_VERTICAL;
    public static final GiftPanelNitaViewInfo TTLIVE_CUSTOM_GIFT_TOPBAR_WIDGET;
    public static final GiftPanelNitaViewInfo TTLIVE_DIALOG_GROUP_LIVE_ROOM_WIDGET_NEW;
    public static final GiftPanelNitaViewInfo TTLIVE_DIALOG_SELECT_GIFT_RECEIVER_WIDGET_NEW;
    public static final GiftPanelNitaViewInfo TTLIVE_DIALOG_TOP_DETAIL_WIDGET;
    public static final GiftPanelNitaViewInfo TTLIVE_GIFT_ACTIVITY_TOP_VIEW;
    public static final GiftPanelNitaViewInfo TTLIVE_GIFT_BACKPACK_CHECK_RECORD_ITEM;
    public static final GiftPanelNitaViewInfo TTLIVE_GIFT_BAG_TOPBAR_WIDGET;
    public static final GiftPanelNitaViewInfo TTLIVE_GIFT_FANS_CLUB_TOP_BAR_WIDGET;
    public static final GiftPanelNitaViewInfo TTLIVE_GIFT_HONOR_LEVEL_VIEW_V3;
    public static final GiftPanelNitaViewInfo TTLIVE_GROWTH_TOUCH_LYNX_VIEW;
    public static final GiftPanelNitaViewInfo TTLIVE_MVI_COUNTER_PAGE;
    public static final GiftPanelNitaViewInfo TTLIVE_MVI_VERTICAL_PAGER;
    public static final GiftPanelNitaViewInfo TTLIVE_MVI_VIEW_PAGER_PAGE;
    public static final GiftPanelNitaViewInfo TTLIVE_TOP_DEFAULT_VIEW;
    public static final GiftPanelNitaViewInfo TTLIVE_TOP_GIFT_BUFF_VIEW;
    public static final GiftPanelNitaViewInfo TTLIVE_TOP_GIFT_DIY_VIEW;
    public static final GiftPanelNitaViewInfo TTLIVE_TOP_GIFT_GROUP_VIEW;
    public static final GiftPanelNitaViewInfo TTLIVE_WIDGET_FORBIDEN_MINORS_CONSUME_NOTICE;

    public static EnumEntries<GiftPanelNitaViewInfo> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC277280An5
    public int getType() {
        return 0;
    }

    @Override // X.InterfaceC277280An5
    public String getTag() {
        return name();
    }

    public static GiftPanelNitaViewInfo[] values() {
        return (GiftPanelNitaViewInfo[]) $VALUES.clone();
    }

    @Override // X.InterfaceC277280An5
    public int getCount() {
        switch (C2394441Ihb.LIZ[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
            case 19:
            case 20:
            case 21:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case 24:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            case 26:
                return 1;
            case 15:
                return 20;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.InterfaceC277280An5
    public int getResId() {
        switch (C2394441Ihb.LIZ[ordinal()]) {
            case 1:
                return R.layout.__res_0x7f0d3aad;
            case 2:
                return R.layout.__res_0x7f0d3985;
            case 3:
                return R.layout.__res_0x7f0d3815;
            case 4:
                return R.layout.__res_0x7f0d3823;
            case 5:
                return R.layout.__res_0x7f0d381e;
            case 6:
                return R.layout.__res_0x7f0d3c2e;
            case 7:
                return R.layout.__res_0x7f0d3c3b;
            case 8:
                return R.layout.__res_0x7f0d41c1;
            case 9:
                return R.layout.__res_0x7f0d3c1e;
            case 10:
                return R.layout.__res_0x7f0d38fd;
            case 11:
                return R.layout.__res_0x7f0d3abc;
            case 12:
                return R.layout.__res_0x7f0d41bf;
            case 13:
                return R.layout.__res_0x7f0d438a;
            case 14:
                return R.layout.__res_0x7f0d41bb;
            case 15:
                return R.layout.__res_0x7f0d3828;
            case 16:
                return R.layout.__res_0x7f0d3c29;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return R.layout.__res_0x7f0d3c22;
            case 18:
                return R.layout.__res_0x7f0d41b8;
            case 19:
                return R.layout.__res_0x7f0d3fb5;
            case 20:
                return R.layout.__res_0x7f0d3fb2;
            case 21:
                return R.layout.__res_0x7f0d3806;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return R.layout.__res_0x7f0d3805;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return R.layout.__res_0x7f0d3c21;
            case 24:
                return R.layout.__res_0x7f0d3830;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return R.layout.__res_0x7f0d382a;
            case 26:
                return R.layout.__res_0x7f0d3fb6;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    static {
        GiftPanelNitaViewInfo giftPanelNitaViewInfo = new GiftPanelNitaViewInfo("TTLIVE_DIALOG_SELECT_GIFT_RECEIVER_WIDGET_NEW", 0);
        TTLIVE_DIALOG_SELECT_GIFT_RECEIVER_WIDGET_NEW = giftPanelNitaViewInfo;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo2 = new GiftPanelNitaViewInfo("TTLIVE_DIALOG_GROUP_LIVE_ROOM_WIDGET_NEW", 1);
        TTLIVE_DIALOG_GROUP_LIVE_ROOM_WIDGET_NEW = giftPanelNitaViewInfo2;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo3 = new GiftPanelNitaViewInfo("TTLIVE_BASE_GIFT_COMBO_WIDGET", 2);
        TTLIVE_BASE_GIFT_COMBO_WIDGET = giftPanelNitaViewInfo3;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo4 = new GiftPanelNitaViewInfo("TTLIVE_BASE_GIFT_TAB_VIEW", 3);
        TTLIVE_BASE_GIFT_TAB_VIEW = giftPanelNitaViewInfo4;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo5 = new GiftPanelNitaViewInfo("TTLIVE_BASE_GIFT_RECHARGE_VIEW", 4);
        TTLIVE_BASE_GIFT_RECHARGE_VIEW = giftPanelNitaViewInfo5;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo6 = new GiftPanelNitaViewInfo("TTLIVE_GIFT_HONOR_LEVEL_VIEW_V3", 5);
        TTLIVE_GIFT_HONOR_LEVEL_VIEW_V3 = giftPanelNitaViewInfo6;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo7 = new GiftPanelNitaViewInfo("TTLIVE_GROWTH_TOUCH_LYNX_VIEW", 6);
        TTLIVE_GROWTH_TOUCH_LYNX_VIEW = giftPanelNitaViewInfo7;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo8 = new GiftPanelNitaViewInfo("TTLIVE_TOP_GIFT_GROUP_VIEW", 7);
        TTLIVE_TOP_GIFT_GROUP_VIEW = giftPanelNitaViewInfo8;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo9 = new GiftPanelNitaViewInfo("TTLIVE_GIFT_ACTIVITY_TOP_VIEW", 8);
        TTLIVE_GIFT_ACTIVITY_TOP_VIEW = giftPanelNitaViewInfo9;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo10 = new GiftPanelNitaViewInfo("TTLIVE_CUSTOM_GIFT_TOPBAR_WIDGET", 9);
        TTLIVE_CUSTOM_GIFT_TOPBAR_WIDGET = giftPanelNitaViewInfo10;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo11 = new GiftPanelNitaViewInfo("TTLIVE_DIALOG_TOP_DETAIL_WIDGET", 10);
        TTLIVE_DIALOG_TOP_DETAIL_WIDGET = giftPanelNitaViewInfo11;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo12 = new GiftPanelNitaViewInfo("TTLIVE_TOP_GIFT_DIY_VIEW", 11);
        TTLIVE_TOP_GIFT_DIY_VIEW = giftPanelNitaViewInfo12;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo13 = new GiftPanelNitaViewInfo("TTLIVE_WIDGET_FORBIDEN_MINORS_CONSUME_NOTICE", 12);
        TTLIVE_WIDGET_FORBIDEN_MINORS_CONSUME_NOTICE = giftPanelNitaViewInfo13;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo14 = new GiftPanelNitaViewInfo("TTLIVE_TOP_GIFT_BUFF_VIEW", 13);
        TTLIVE_TOP_GIFT_BUFF_VIEW = giftPanelNitaViewInfo14;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo15 = new GiftPanelNitaViewInfo("TTLIVE_BASE_GIFT_VIEW_HOLDER_NEW_VERTICAL", 14);
        TTLIVE_BASE_GIFT_VIEW_HOLDER_NEW_VERTICAL = giftPanelNitaViewInfo15;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo16 = new GiftPanelNitaViewInfo("TTLIVE_GIFT_FANS_CLUB_TOP_BAR_WIDGET", 15);
        TTLIVE_GIFT_FANS_CLUB_TOP_BAR_WIDGET = giftPanelNitaViewInfo16;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo17 = new GiftPanelNitaViewInfo("TTLIVE_GIFT_BAG_TOPBAR_WIDGET", 16);
        TTLIVE_GIFT_BAG_TOPBAR_WIDGET = giftPanelNitaViewInfo17;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo18 = new GiftPanelNitaViewInfo("TTLIVE_TOP_DEFAULT_VIEW", 17);
        TTLIVE_TOP_DEFAULT_VIEW = giftPanelNitaViewInfo18;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo19 = new GiftPanelNitaViewInfo("TTLIVE_MVI_VERTICAL_PAGER", 18);
        TTLIVE_MVI_VERTICAL_PAGER = giftPanelNitaViewInfo19;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo20 = new GiftPanelNitaViewInfo("TTLIVE_MVI_COUNTER_PAGE", 19);
        TTLIVE_MVI_COUNTER_PAGE = giftPanelNitaViewInfo20;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo21 = new GiftPanelNitaViewInfo("TTLIVE_BASE_COUNTER_VIEW_ITEM", 20);
        TTLIVE_BASE_COUNTER_VIEW_ITEM = giftPanelNitaViewInfo21;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo22 = new GiftPanelNitaViewInfo("TTLIVE_BASE_COUNTER_GIFT_ITEM", 21);
        TTLIVE_BASE_COUNTER_GIFT_ITEM = giftPanelNitaViewInfo22;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo23 = new GiftPanelNitaViewInfo("TTLIVE_GIFT_BACKPACK_CHECK_RECORD_ITEM", 22);
        TTLIVE_GIFT_BACKPACK_CHECK_RECORD_ITEM = giftPanelNitaViewInfo23;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo24 = new GiftPanelNitaViewInfo("TTLIVE_BASE_PROP_VIEW_HOLDER_NEW_VERTICAL", 23);
        TTLIVE_BASE_PROP_VIEW_HOLDER_NEW_VERTICAL = giftPanelNitaViewInfo24;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo25 = new GiftPanelNitaViewInfo("TTLIVE_MVI_VIEW_PAGER_PAGE", 24);
        TTLIVE_MVI_VIEW_PAGER_PAGE = giftPanelNitaViewInfo25;
        GiftPanelNitaViewInfo giftPanelNitaViewInfo26 = new GiftPanelNitaViewInfo("TTLIVE_BASE_LOAD_MORE_VIEW_HOLDER_ITEM", 25);
        TTLIVE_BASE_LOAD_MORE_VIEW_HOLDER_ITEM = giftPanelNitaViewInfo26;
        GiftPanelNitaViewInfo[] giftPanelNitaViewInfoArr = {giftPanelNitaViewInfo, giftPanelNitaViewInfo2, giftPanelNitaViewInfo3, giftPanelNitaViewInfo4, giftPanelNitaViewInfo5, giftPanelNitaViewInfo6, giftPanelNitaViewInfo7, giftPanelNitaViewInfo8, giftPanelNitaViewInfo9, giftPanelNitaViewInfo10, giftPanelNitaViewInfo11, giftPanelNitaViewInfo12, giftPanelNitaViewInfo13, giftPanelNitaViewInfo14, giftPanelNitaViewInfo15, giftPanelNitaViewInfo16, giftPanelNitaViewInfo17, giftPanelNitaViewInfo18, giftPanelNitaViewInfo19, giftPanelNitaViewInfo20, giftPanelNitaViewInfo21, giftPanelNitaViewInfo22, giftPanelNitaViewInfo23, giftPanelNitaViewInfo24, giftPanelNitaViewInfo25, giftPanelNitaViewInfo26};
        $VALUES = giftPanelNitaViewInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftPanelNitaViewInfoArr);
    }

    public static GiftPanelNitaViewInfo valueOf(String str) {
        return (GiftPanelNitaViewInfo) Enum.valueOf(GiftPanelNitaViewInfo.class, str);
    }

    public GiftPanelNitaViewInfo(String str, int i) {
    }
}
