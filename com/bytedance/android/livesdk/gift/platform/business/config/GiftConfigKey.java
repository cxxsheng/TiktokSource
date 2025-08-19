package com.bytedance.android.livesdk.gift.platform.business.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GiftConfigKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftConfigKey[] $VALUES;
    public static final GiftConfigKey KET_GIFT_GUIDE_SHOW_BLANK_HINT;
    public static final GiftConfigKey KEY_BACKPACK_GIFT_LIST_EMPTY_CHECK_RECORD_ICON;
    public static final GiftConfigKey KEY_BACKPACK_GIFT_LIST_EMPTY_CHECK_RECORD_TEXT;
    public static final GiftConfigKey KEY_CORE_DOWNLOAD_ENSURE_INIT_IN_SDK;
    public static final GiftConfigKey KEY_CORE_DOWNLOAD_RES_MAX_TASK_COUNT;
    public static final GiftConfigKey KEY_CORE_EFFECT_MESSAGE_DES_NEED_DETAIL;
    public static final GiftConfigKey KEY_CORE_HONOR_VIEW_USE_PIC;
    public static final GiftConfigKey KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR;
    public static final GiftConfigKey KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR_RES;
    public static final GiftConfigKey KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE;
    public static final GiftConfigKey KEY_CORE_HONOR_WIDGET_USE_NEW_MARGIN;
    public static final GiftConfigKey KEY_GIFT_BOTTOM_RECHARGE_COLOR;
    public static final GiftConfigKey KEY_GIFT_DEFAULT_ICON;
    public static final GiftConfigKey KEY_GIFT_DIALOG_DEFAULT_TOP_TEXT;
    public static final GiftConfigKey KEY_GIFT_DIALOG_DIAMOND;
    public static final GiftConfigKey KEY_GIFT_DIALOG_ENABLE_FIRST_CHARGE;
    public static final GiftConfigKey KEY_GIFT_DIALOG_ENABLE_HONOR_LEVEL;
    public static final GiftConfigKey KEY_GIFT_DIALOG_ENABLE_NEW_STYLE_VH;
    public static final GiftConfigKey KEY_GIFT_DIALOG_GROUP_DESC;
    public static final GiftConfigKey KEY_GIFT_DIALOG_ITEM_HEIGHT_DIP;
    public static final GiftConfigKey KEY_GIFT_DIALOG_LANDSCAPE_SINGLE_LIST;
    public static final GiftConfigKey KEY_GIFT_DIALOG_NEED_PROMOTION_AD;
    public static final GiftConfigKey KEY_GIFT_DIALOG_NEW_GROUP;
    public static final GiftConfigKey KEY_GIFT_DIALOG_PROP_PANEL_UPDATE_ON_SEND_FINISH;
    public static final GiftConfigKey KEY_GIFT_DIALOG_SEND_GIFT_FANS_CLUB_PRE_CHECK;
    public static final GiftConfigKey KEY_GIFT_DIALOG_SHOW_FIRST_RECHARGE_NOT_LOGIN;
    public static final GiftConfigKey KEY_GIFT_DIALOG_SYNC_XG_COIN;
    public static final GiftConfigKey KEY_GIFT_EMPTY_SEND_VIEW_ICON;
    public static final GiftConfigKey KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN;
    public static final GiftConfigKey KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN_RTL;
    public static final GiftConfigKey KEY_GIFT_GUIDE_PROTECT_UNDERAGE_STR;
    public static final GiftConfigKey KEY_GIFT_GUIDE_SEND_GIFT_TIP_STR;
    public static final GiftConfigKey KEY_GIFT_GUIDE_SHOW;
    public static final GiftConfigKey KEY_GIFT_GUIDE_SHOW_AUTO_DISMISS;
    public static final GiftConfigKey KEY_GIFT_GUIDE_SHOW_FIRST_CHARGE_GUIDE;
    public static final GiftConfigKey KEY_GIFT_GUIDE_SHOW_SPECIAL_NICK;
    public static final GiftConfigKey KEY_GIFT_LIST_EMPTY_ICON;
    public static final GiftConfigKey KEY_GIFT_SELECTED_IMAGE_BG;
    public static final GiftConfigKey KEY_GIFT_SEND_VIEW_ICON;
    public static final GiftConfigKey KEY_GIFT_SHOW_AVATAR_BORDER;
    public static final GiftConfigKey KEY_GIFT_SHOW_HONOR_ICON;
    public static final GiftConfigKey KEY_GIFT_SPLIT_NAME;
    public static final GiftConfigKey KEY_GIFT_TAB_TEXT_COLOR;
    public static final GiftConfigKey KEY_GIFT_TRAY_ADJUST_WITH_DIALOG_IN_LANDSCAPE;
    public static final GiftConfigKey KEY_GROUP_SELECTOR_BACKGROUND_ICON;
    public static final GiftConfigKey KEY_GROUP_SELECTOR_SIZE;
    public static final GiftConfigKey KEY_NEED_INIT_RECHARGE_GUIDE;
    public static final GiftConfigKey KEY_NORMAL_GIFT_COMBO_ANIM_STYLE;
    public static final GiftConfigKey KEY_NORMAL_GIFT_ENABLE_LANDSCAPE_ANIM_IN_MEDIA;
    public static final GiftConfigKey KEY_NORMAL_GIFT_ENABLE_TRAY_GRADIENT;
    public static final GiftConfigKey KEY_NORMAL_GIFT_NEED_HAND_SHOW;
    public static final GiftConfigKey KEY_NORMAL_GIFT_NEED_RESET_VISIBILITY;
    public static final GiftConfigKey KEY_PAGER_BOTTOM_SHOWER_ICON;
    public static final GiftConfigKey KEY_PAGER_BOTTOM_SHOWER_MARGIN;
    public static final GiftConfigKey KEY_PAGER_BOTTOM_SHOWER_MARGIN_TOP;
    public static final GiftConfigKey KEY_PROP_FIX_TEXT;
    public static final GiftConfigKey KEY_PROP_SHOW_NUM;
    public static final GiftConfigKey KEY_SHOW_SPECIAL_RECHARGE_GUIDE;
    public static final GiftConfigKey KEY_VIDEO_GIFT_ENABLE_DISPLAY_USER_NAME;
    public static final GiftConfigKey KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT;
    public static final GiftConfigKey KEY_VIDEO_GIFT_ENABLE_TRAY_BG_EFFECT;
    public final String des;

    public static EnumEntries<GiftConfigKey> getEntries() {
        return $ENTRIES;
    }

    public final String getDes() {
        return this.des;
    }

    public static GiftConfigKey[] values() {
        return (GiftConfigKey[]) $VALUES.clone();
    }

    static {
        GiftConfigKey giftConfigKey = new GiftConfigKey("KEY_GIFT_DIALOG_SYNC_XG_COIN", 0, "是否更新西瓜币");
        KEY_GIFT_DIALOG_SYNC_XG_COIN = giftConfigKey;
        GiftConfigKey giftConfigKey2 = new GiftConfigKey("KEY_GIFT_DIALOG_DIAMOND", 1, "礼物面板货币配置");
        KEY_GIFT_DIALOG_DIAMOND = giftConfigKey2;
        GiftConfigKey giftConfigKey3 = new GiftConfigKey("KEY_GIFT_DIALOG_ITEM_HEIGHT_DIP", 2, "礼物item高度");
        KEY_GIFT_DIALOG_ITEM_HEIGHT_DIP = giftConfigKey3;
        GiftConfigKey giftConfigKey4 = new GiftConfigKey("KEY_GIFT_DIALOG_ENABLE_FIRST_CHARGE", 3, "首冲");
        KEY_GIFT_DIALOG_ENABLE_FIRST_CHARGE = giftConfigKey4;
        GiftConfigKey giftConfigKey5 = new GiftConfigKey("KEY_GIFT_DIALOG_ENABLE_HONOR_LEVEL", 4, "荣誉等级是否启用");
        KEY_GIFT_DIALOG_ENABLE_HONOR_LEVEL = giftConfigKey5;
        GiftConfigKey giftConfigKey6 = new GiftConfigKey("KEY_GIFT_DIALOG_DEFAULT_TOP_TEXT", 5, "topbar未登陆默认显示文案");
        KEY_GIFT_DIALOG_DEFAULT_TOP_TEXT = giftConfigKey6;
        GiftConfigKey giftConfigKey7 = new GiftConfigKey("KEY_GIFT_DIALOG_GROUP_DESC", 6, "成组送礼组index是否逆序");
        KEY_GIFT_DIALOG_GROUP_DESC = giftConfigKey7;
        GiftConfigKey giftConfigKey8 = new GiftConfigKey("KEY_GIFT_DIALOG_NEED_PROMOTION_AD", 7, "是否需要快上热门埋点");
        KEY_GIFT_DIALOG_NEED_PROMOTION_AD = giftConfigKey8;
        GiftConfigKey giftConfigKey9 = new GiftConfigKey("KEY_GIFT_DIALOG_ENABLE_NEW_STYLE_VH", 8, "礼物面板是否启用新样式ViewHolder");
        KEY_GIFT_DIALOG_ENABLE_NEW_STYLE_VH = giftConfigKey9;
        GiftConfigKey giftConfigKey10 = new GiftConfigKey("KEY_GIFT_DIALOG_LANDSCAPE_SINGLE_LIST", 9, "礼物面板横屏是否单行展示");
        KEY_GIFT_DIALOG_LANDSCAPE_SINGLE_LIST = giftConfigKey10;
        GiftConfigKey giftConfigKey11 = new GiftConfigKey("KEY_GIFT_DIALOG_SHOW_FIRST_RECHARGE_NOT_LOGIN", 10, "礼物面板未登录时是否展示首充");
        KEY_GIFT_DIALOG_SHOW_FIRST_RECHARGE_NOT_LOGIN = giftConfigKey11;
        GiftConfigKey giftConfigKey12 = new GiftConfigKey("KEY_GIFT_DIALOG_PROP_PANEL_UPDATE_ON_SEND_FINISH", 11, "道具数量后刷新");
        KEY_GIFT_DIALOG_PROP_PANEL_UPDATE_ON_SEND_FINISH = giftConfigKey12;
        GiftConfigKey giftConfigKey13 = new GiftConfigKey("KEY_GIFT_DIALOG_SEND_GIFT_FANS_CLUB_PRE_CHECK", 12, "粉丝团礼物送出前置检查");
        KEY_GIFT_DIALOG_SEND_GIFT_FANS_CLUB_PRE_CHECK = giftConfigKey13;
        GiftConfigKey giftConfigKey14 = new GiftConfigKey("KEY_GIFT_DIALOG_NEW_GROUP", 13, "新成组送礼");
        KEY_GIFT_DIALOG_NEW_GROUP = giftConfigKey14;
        GiftConfigKey giftConfigKey15 = new GiftConfigKey("KEY_VIDEO_GIFT_ENABLE_TRAY_BG_EFFECT", 14, "是否开启礼物大礼物托盘背景特效");
        KEY_VIDEO_GIFT_ENABLE_TRAY_BG_EFFECT = giftConfigKey15;
        GiftConfigKey giftConfigKey16 = new GiftConfigKey("KEY_VIDEO_GIFT_ENABLE_DISPLAY_USER_NAME", 15, "是否使用display name作为nickname");
        KEY_VIDEO_GIFT_ENABLE_DISPLAY_USER_NAME = giftConfigKey16;
        GiftConfigKey giftConfigKey17 = new GiftConfigKey("KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT", 16, "是否开启横屏特效播放");
        KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT = giftConfigKey17;
        GiftConfigKey giftConfigKey18 = new GiftConfigKey("KEY_NORMAL_GIFT_ENABLE_LANDSCAPE_ANIM_IN_MEDIA", 17, "媒体直播间横屏是否展示小礼物特效");
        KEY_NORMAL_GIFT_ENABLE_LANDSCAPE_ANIM_IN_MEDIA = giftConfigKey18;
        GiftConfigKey giftConfigKey19 = new GiftConfigKey("KEY_NORMAL_GIFT_NEED_RESET_VISIBILITY", 18, "小礼物组件是否需要reset");
        KEY_NORMAL_GIFT_NEED_RESET_VISIBILITY = giftConfigKey19;
        GiftConfigKey giftConfigKey20 = new GiftConfigKey("KEY_NORMAL_GIFT_NEED_HAND_SHOW", 19, "小礼物combo是否跟手播放");
        KEY_NORMAL_GIFT_NEED_HAND_SHOW = giftConfigKey20;
        GiftConfigKey giftConfigKey21 = new GiftConfigKey("KEY_NORMAL_GIFT_COMBO_ANIM_STYLE", 20, "小礼物combo动画风格，0-火山风格，1-抖音风格，2-ppx风格");
        KEY_NORMAL_GIFT_COMBO_ANIM_STYLE = giftConfigKey21;
        GiftConfigKey giftConfigKey22 = new GiftConfigKey("KEY_NORMAL_GIFT_ENABLE_TRAY_GRADIENT", 21, "小礼物托盘是否开启gradient特效");
        KEY_NORMAL_GIFT_ENABLE_TRAY_GRADIENT = giftConfigKey22;
        GiftConfigKey giftConfigKey23 = new GiftConfigKey("KEY_GIFT_SHOW_HONOR_ICON", 22, "礼物托盘是否展示荣誉勋章");
        KEY_GIFT_SHOW_HONOR_ICON = giftConfigKey23;
        GiftConfigKey giftConfigKey24 = new GiftConfigKey("KEY_GIFT_SHOW_AVATAR_BORDER", 23, "礼物托盘是否展示头像框");
        KEY_GIFT_SHOW_AVATAR_BORDER = giftConfigKey24;
        GiftConfigKey giftConfigKey25 = new GiftConfigKey("KEY_GIFT_TRAY_ADJUST_WITH_DIALOG_IN_LANDSCAPE", 24, "礼物托盘横屏是否调整到礼物面板上方");
        KEY_GIFT_TRAY_ADJUST_WITH_DIALOG_IN_LANDSCAPE = giftConfigKey25;
        GiftConfigKey giftConfigKey26 = new GiftConfigKey("KEY_CORE_DOWNLOAD_RES_MAX_TASK_COUNT", 25, "加载礼物资源最大允许的task数量");
        KEY_CORE_DOWNLOAD_RES_MAX_TASK_COUNT = giftConfigKey26;
        GiftConfigKey giftConfigKey27 = new GiftConfigKey("KEY_CORE_DOWNLOAD_ENSURE_INIT_IN_SDK", 26, "中台内部是否初始化Downloader");
        KEY_CORE_DOWNLOAD_ENSURE_INIT_IN_SDK = giftConfigKey27;
        GiftConfigKey giftConfigKey28 = new GiftConfigKey("KEY_CORE_EFFECT_MESSAGE_DES_NEED_DETAIL", 27, "特效消息描述是否使用礼物数量和礼物名字");
        KEY_CORE_EFFECT_MESSAGE_DES_NEED_DETAIL = giftConfigKey28;
        GiftConfigKey giftConfigKey29 = new GiftConfigKey("KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE", 28, "荣誉等级组件是否使用新数据源（XT在用另一种数据源）");
        KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE = giftConfigKey29;
        GiftConfigKey giftConfigKey30 = new GiftConfigKey("KEY_CORE_HONOR_WIDGET_USE_NEW_MARGIN", 29, "荣誉等级组件是否用新的margin（抖音用）");
        KEY_CORE_HONOR_WIDGET_USE_NEW_MARGIN = giftConfigKey30;
        GiftConfigKey giftConfigKey31 = new GiftConfigKey("KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR", 30, "荣誉等级组件是否需要 label color");
        KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR = giftConfigKey31;
        GiftConfigKey giftConfigKey32 = new GiftConfigKey("KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR_RES", 31, "荣誉等级组件的label color res");
        KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR_RES = giftConfigKey32;
        GiftConfigKey giftConfigKey33 = new GiftConfigKey("KEY_CORE_HONOR_VIEW_USE_PIC", 32, "是否使用pic");
        KEY_CORE_HONOR_VIEW_USE_PIC = giftConfigKey33;
        GiftConfigKey giftConfigKey34 = new GiftConfigKey("KEY_GIFT_DEFAULT_ICON", 33, "默认礼物icon(作为占位图和加载失败图)");
        KEY_GIFT_DEFAULT_ICON = giftConfigKey34;
        GiftConfigKey giftConfigKey35 = new GiftConfigKey("KEY_GIFT_SELECTED_IMAGE_BG", 34, "v1礼物选中背景");
        KEY_GIFT_SELECTED_IMAGE_BG = giftConfigKey35;
        GiftConfigKey giftConfigKey36 = new GiftConfigKey("KEY_GIFT_SPLIT_NAME", 35, "是否分割礼物名称");
        KEY_GIFT_SPLIT_NAME = giftConfigKey36;
        GiftConfigKey giftConfigKey37 = new GiftConfigKey("KEY_PROP_SHOW_NUM", 36, "是否展示道具数量");
        KEY_PROP_SHOW_NUM = giftConfigKey37;
        GiftConfigKey giftConfigKey38 = new GiftConfigKey("KEY_PROP_FIX_TEXT", 37, "是否修复提示文本size(目前只有vigo需要)");
        KEY_PROP_FIX_TEXT = giftConfigKey38;
        GiftConfigKey giftConfigKey39 = new GiftConfigKey("KEY_PAGER_BOTTOM_SHOWER_ICON", 38, "礼物面板底部分页指示器图标");
        KEY_PAGER_BOTTOM_SHOWER_ICON = giftConfigKey39;
        GiftConfigKey giftConfigKey40 = new GiftConfigKey("KEY_PAGER_BOTTOM_SHOWER_MARGIN_TOP", 39, "礼物面板底部分页指示器距顶部间距");
        KEY_PAGER_BOTTOM_SHOWER_MARGIN_TOP = giftConfigKey40;
        GiftConfigKey giftConfigKey41 = new GiftConfigKey("KEY_PAGER_BOTTOM_SHOWER_MARGIN", 40, "礼物面板底部分页指示器中间间距");
        KEY_PAGER_BOTTOM_SHOWER_MARGIN = giftConfigKey41;
        GiftConfigKey giftConfigKey42 = new GiftConfigKey("KEY_GIFT_LIST_EMPTY_ICON", 41, "礼物列表空图标");
        KEY_GIFT_LIST_EMPTY_ICON = giftConfigKey42;
        GiftConfigKey giftConfigKey43 = new GiftConfigKey("KEY_BACKPACK_GIFT_LIST_EMPTY_CHECK_RECORD_TEXT", 42, "背包礼物列表空展示文字");
        KEY_BACKPACK_GIFT_LIST_EMPTY_CHECK_RECORD_TEXT = giftConfigKey43;
        GiftConfigKey giftConfigKey44 = new GiftConfigKey("KEY_BACKPACK_GIFT_LIST_EMPTY_CHECK_RECORD_ICON", 43, "背包礼物列表空展示icon");
        KEY_BACKPACK_GIFT_LIST_EMPTY_CHECK_RECORD_ICON = giftConfigKey44;
        GiftConfigKey giftConfigKey45 = new GiftConfigKey("KEY_GIFT_TAB_TEXT_COLOR", 44, "礼物tab文字颜色");
        KEY_GIFT_TAB_TEXT_COLOR = giftConfigKey45;
        GiftConfigKey giftConfigKey46 = new GiftConfigKey("KEY_GIFT_BOTTOM_RECHARGE_COLOR", 45, "底部充值文字颜色");
        KEY_GIFT_BOTTOM_RECHARGE_COLOR = giftConfigKey46;
        GiftConfigKey giftConfigKey47 = new GiftConfigKey("KEY_GIFT_EMPTY_SEND_VIEW_ICON", 46, "无金币时发送按钮时背景");
        KEY_GIFT_EMPTY_SEND_VIEW_ICON = giftConfigKey47;
        GiftConfigKey giftConfigKey48 = new GiftConfigKey("KEY_GIFT_SEND_VIEW_ICON", 47, "发送按钮的背景");
        KEY_GIFT_SEND_VIEW_ICON = giftConfigKey48;
        GiftConfigKey giftConfigKey49 = new GiftConfigKey("KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN", 48, "成组送礼数量按钮背景");
        KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN = giftConfigKey49;
        GiftConfigKey giftConfigKey50 = new GiftConfigKey("KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN_RTL", 49, "成组送礼数量按钮背景RTL");
        KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN_RTL = giftConfigKey50;
        GiftConfigKey giftConfigKey51 = new GiftConfigKey("KEY_GROUP_SELECTOR_BACKGROUND_ICON", 50, "成组选择数量背景图片");
        KEY_GROUP_SELECTOR_BACKGROUND_ICON = giftConfigKey51;
        GiftConfigKey giftConfigKey52 = new GiftConfigKey("KEY_GROUP_SELECTOR_SIZE", 51, "成组选择数量背景高度");
        KEY_GROUP_SELECTOR_SIZE = giftConfigKey52;
        GiftConfigKey giftConfigKey53 = new GiftConfigKey("KEY_SHOW_SPECIAL_RECHARGE_GUIDE", 52, "展示特殊首充引导逻辑");
        KEY_SHOW_SPECIAL_RECHARGE_GUIDE = giftConfigKey53;
        GiftConfigKey giftConfigKey54 = new GiftConfigKey("KEY_NEED_INIT_RECHARGE_GUIDE", 53, "展示特殊首充引导逻辑");
        KEY_NEED_INIT_RECHARGE_GUIDE = giftConfigKey54;
        GiftConfigKey giftConfigKey55 = new GiftConfigKey("KET_GIFT_GUIDE_SHOW_BLANK_HINT", 54, "引导dialog展示提示文案");
        KET_GIFT_GUIDE_SHOW_BLANK_HINT = giftConfigKey55;
        GiftConfigKey giftConfigKey56 = new GiftConfigKey("KEY_GIFT_GUIDE_SEND_GIFT_TIP_STR", 55, "引导dialog的文案资源");
        KEY_GIFT_GUIDE_SEND_GIFT_TIP_STR = giftConfigKey56;
        GiftConfigKey giftConfigKey57 = new GiftConfigKey("KEY_GIFT_GUIDE_PROTECT_UNDERAGE_STR", 56, "未成年人模式保护文案资源");
        KEY_GIFT_GUIDE_PROTECT_UNDERAGE_STR = giftConfigKey57;
        GiftConfigKey giftConfigKey58 = new GiftConfigKey("KEY_GIFT_GUIDE_SHOW_SPECIAL_NICK", 57, "是否展示特殊的昵称");
        KEY_GIFT_GUIDE_SHOW_SPECIAL_NICK = giftConfigKey58;
        GiftConfigKey giftConfigKey59 = new GiftConfigKey("KEY_GIFT_GUIDE_SHOW_FIRST_CHARGE_GUIDE", 58, "是否展示首充引导");
        KEY_GIFT_GUIDE_SHOW_FIRST_CHARGE_GUIDE = giftConfigKey59;
        GiftConfigKey giftConfigKey60 = new GiftConfigKey("KEY_GIFT_GUIDE_SHOW", 59, "是否允许展示");
        KEY_GIFT_GUIDE_SHOW = giftConfigKey60;
        GiftConfigKey giftConfigKey61 = new GiftConfigKey("KEY_GIFT_GUIDE_SHOW_AUTO_DISMISS", 60, "是否自动消失");
        KEY_GIFT_GUIDE_SHOW_AUTO_DISMISS = giftConfigKey61;
        GiftConfigKey[] giftConfigKeyArr = {giftConfigKey, giftConfigKey2, giftConfigKey3, giftConfigKey4, giftConfigKey5, giftConfigKey6, giftConfigKey7, giftConfigKey8, giftConfigKey9, giftConfigKey10, giftConfigKey11, giftConfigKey12, giftConfigKey13, giftConfigKey14, giftConfigKey15, giftConfigKey16, giftConfigKey17, giftConfigKey18, giftConfigKey19, giftConfigKey20, giftConfigKey21, giftConfigKey22, giftConfigKey23, giftConfigKey24, giftConfigKey25, giftConfigKey26, giftConfigKey27, giftConfigKey28, giftConfigKey29, giftConfigKey30, giftConfigKey31, giftConfigKey32, giftConfigKey33, giftConfigKey34, giftConfigKey35, giftConfigKey36, giftConfigKey37, giftConfigKey38, giftConfigKey39, giftConfigKey40, giftConfigKey41, giftConfigKey42, giftConfigKey43, giftConfigKey44, giftConfigKey45, giftConfigKey46, giftConfigKey47, giftConfigKey48, giftConfigKey49, giftConfigKey50, giftConfigKey51, giftConfigKey52, giftConfigKey53, giftConfigKey54, giftConfigKey55, giftConfigKey56, giftConfigKey57, giftConfigKey58, giftConfigKey59, giftConfigKey60, giftConfigKey61};
        $VALUES = giftConfigKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftConfigKeyArr);
    }

    public static GiftConfigKey valueOf(String str) {
        return (GiftConfigKey) Enum.valueOf(GiftConfigKey.class, str);
    }

    public GiftConfigKey(String str, int i, String str2) {
        this.des = str2;
    }
}
