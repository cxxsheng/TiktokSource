package com.bd.im.model.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class ShareFunctionKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareFunctionKey[] $VALUES;
    public static final ShareFunctionKey ADD_CHAPTER;
    public static final ShareFunctionKey AD_DISLIKE;
    public static final ShareFunctionKey AD_LIKE;
    public static final ShareFunctionKey AI_NOTE;
    public static final ShareFunctionKey ANALYSIS;
    public static final ShareFunctionKey AWEME_DESKTOP;
    public static final ShareFunctionKey CHAT_MERGE;
    public static final ShareFunctionKey COPY_LINK;
    public static final ShareFunctionKey CREATE_GROUP;
    public static final ShareFunctionKey DELETE;
    public static final ShareFunctionKey DISLIKE;
    public static final ShareFunctionKey DOU_PLUS;
    public static final ShareFunctionKey DOU_SHOP;
    public static final ShareFunctionKey DOWNLOAD;
    public static final ShareFunctionKey DUET;
    public static final ShareFunctionKey EDIT_MUSIC;
    public static final ShareFunctionKey F2F;
    public static final ShareFunctionKey FACEBOOK;
    public static final ShareFunctionKey GROUP_QR_CODE;
    public static final ShareFunctionKey IM_SHARE_GROUP_NUMBER;
    public static final ShareFunctionKey INSTAGRAM;
    public static final ShareFunctionKey INSTAGRAM_DIRECT;
    public static final ShareFunctionKey LARK;
    public static final ShareFunctionKey LIVE_PHOTO;
    public static final ShareFunctionKey LOCAL_PROMOTION;
    public static final ShareFunctionKey MAKE_GROUP_PUBLIC;
    public static final ShareFunctionKey MIX_MANAGE_SUPPORT;
    public static final ShareFunctionKey MORE;
    public static final ShareFunctionKey PERMISSION;
    public static final ShareFunctionKey PLAY_REMOTE;
    public static final ShareFunctionKey QQ;
    public static final ShareFunctionKey QQ_ZONE;
    public static final ShareFunctionKey QR_CODE;
    public static final ShareFunctionKey RECOMMEND_FRIEND;
    public static final ShareFunctionKey REEDIT;
    public static final ShareFunctionKey REPORT;
    public static final ShareFunctionKey REUSE_MV_TEMPLATE;
    public static final ShareFunctionKey REUSE_STICKER;
    public static final ShareFunctionKey REWARD;
    public static final ShareFunctionKey SAVE_LOCAL;
    public static final ShareFunctionKey SHARE_COPY_TOKEN;
    public static final ShareFunctionKey SHARE_TO_STORY;
    public static final ShareFunctionKey TEMPLATE_REPORT;
    public static final ShareFunctionKey TOP;
    public static final ShareFunctionKey TOUTIAO;
    public static final ShareFunctionKey VIDEO_FEEDBACK;
    public static final ShareFunctionKey WEIBO;
    public static final ShareFunctionKey WEXIN;
    public static final ShareFunctionKey WEXIN_MOMENTS;
    public static final ShareFunctionKey WEXIN_OVERSEA;
    public static final ShareFunctionKey WHATSAPP;
    public final String functionKey;

    public static EnumEntries<ShareFunctionKey> getEntries() {
        return $ENTRIES;
    }

    public final String getFunctionKey() {
        return this.functionKey;
    }

    public static ShareFunctionKey[] values() {
        return (ShareFunctionKey[]) $VALUES.clone();
    }

    static {
        ShareFunctionKey shareFunctionKey = new ShareFunctionKey("DOWNLOAD", 0, "download");
        DOWNLOAD = shareFunctionKey;
        ShareFunctionKey shareFunctionKey2 = new ShareFunctionKey("RECOMMEND_FRIEND", 1, "familiar_recommend");
        RECOMMEND_FRIEND = shareFunctionKey2;
        ShareFunctionKey shareFunctionKey3 = new ShareFunctionKey("COPY_LINK", 2, "copy");
        COPY_LINK = shareFunctionKey3;
        ShareFunctionKey shareFunctionKey4 = new ShareFunctionKey("CREATE_GROUP", 3, "create_group_share");
        CREATE_GROUP = shareFunctionKey4;
        ShareFunctionKey shareFunctionKey5 = new ShareFunctionKey("DUET", 4, "duet");
        DUET = shareFunctionKey5;
        ShareFunctionKey shareFunctionKey6 = new ShareFunctionKey("CHAT_MERGE", 5, "chat_merge");
        CHAT_MERGE = shareFunctionKey6;
        ShareFunctionKey shareFunctionKey7 = new ShareFunctionKey("SHARE_TO_STORY", 6, "share_to_story");
        SHARE_TO_STORY = shareFunctionKey7;
        ShareFunctionKey shareFunctionKey8 = new ShareFunctionKey("DISLIKE", 7, "dislike");
        DISLIKE = shareFunctionKey8;
        ShareFunctionKey shareFunctionKey9 = new ShareFunctionKey("F2F", 8, "f2f");
        F2F = shareFunctionKey9;
        ShareFunctionKey shareFunctionKey10 = new ShareFunctionKey("QR_CODE", 9, "qr_code");
        QR_CODE = shareFunctionKey10;
        ShareFunctionKey shareFunctionKey11 = new ShareFunctionKey("GROUP_QR_CODE", 10, "group_qr_code");
        GROUP_QR_CODE = shareFunctionKey11;
        ShareFunctionKey shareFunctionKey12 = new ShareFunctionKey("PLAY_REMOTE", 11, "play_remote");
        PLAY_REMOTE = shareFunctionKey12;
        ShareFunctionKey shareFunctionKey13 = new ShareFunctionKey("DOU_PLUS", 12, "dou_plus");
        DOU_PLUS = shareFunctionKey13;
        ShareFunctionKey shareFunctionKey14 = new ShareFunctionKey("DOU_SHOP", 13, "dou_shop");
        DOU_SHOP = shareFunctionKey14;
        ShareFunctionKey shareFunctionKey15 = new ShareFunctionKey("LOCAL_PROMOTION", 14, "local_promotion");
        LOCAL_PROMOTION = shareFunctionKey15;
        ShareFunctionKey shareFunctionKey16 = new ShareFunctionKey("MORE", 15, "more");
        MORE = shareFunctionKey16;
        ShareFunctionKey shareFunctionKey17 = new ShareFunctionKey("PERMISSION", 16, "permission");
        PERMISSION = shareFunctionKey17;
        ShareFunctionKey shareFunctionKey18 = new ShareFunctionKey("REEDIT", 17, "reedit");
        REEDIT = shareFunctionKey18;
        ShareFunctionKey shareFunctionKey19 = new ShareFunctionKey("DELETE", 18, "delete");
        DELETE = shareFunctionKey19;
        ShareFunctionKey shareFunctionKey20 = new ShareFunctionKey("TOP", 19, "top");
        TOP = shareFunctionKey20;
        ShareFunctionKey shareFunctionKey21 = new ShareFunctionKey("MIX_MANAGE_SUPPORT", 20, "mix_manage_support");
        MIX_MANAGE_SUPPORT = shareFunctionKey21;
        ShareFunctionKey shareFunctionKey22 = new ShareFunctionKey("ANALYSIS", 21, "analytics");
        ANALYSIS = shareFunctionKey22;
        ShareFunctionKey shareFunctionKey23 = new ShareFunctionKey("SHARE_COPY_TOKEN", 22, "share_copy_token");
        SHARE_COPY_TOKEN = shareFunctionKey23;
        ShareFunctionKey shareFunctionKey24 = new ShareFunctionKey("IM_SHARE_GROUP_NUMBER", 23, "im_share_group_number");
        IM_SHARE_GROUP_NUMBER = shareFunctionKey24;
        ShareFunctionKey shareFunctionKey25 = new ShareFunctionKey("MAKE_GROUP_PUBLIC", 24, "make_group_public");
        MAKE_GROUP_PUBLIC = shareFunctionKey25;
        ShareFunctionKey shareFunctionKey26 = new ShareFunctionKey("SAVE_LOCAL", 25, "save_local");
        SAVE_LOCAL = shareFunctionKey26;
        ShareFunctionKey shareFunctionKey27 = new ShareFunctionKey("QQ", 26, "qq");
        QQ = shareFunctionKey27;
        ShareFunctionKey shareFunctionKey28 = new ShareFunctionKey("QQ_ZONE", 27, "qzone");
        QQ_ZONE = shareFunctionKey28;
        ShareFunctionKey shareFunctionKey29 = new ShareFunctionKey("WEXIN", 28, "weixin");
        WEXIN = shareFunctionKey29;
        ShareFunctionKey shareFunctionKey30 = new ShareFunctionKey("WEXIN_OVERSEA", 29, "weixin_oversea");
        WEXIN_OVERSEA = shareFunctionKey30;
        ShareFunctionKey shareFunctionKey31 = new ShareFunctionKey("WEXIN_MOMENTS", 30, "weixin_moments");
        WEXIN_MOMENTS = shareFunctionKey31;
        ShareFunctionKey shareFunctionKey32 = new ShareFunctionKey("WEIBO", 31, "weibo");
        WEIBO = shareFunctionKey32;
        ShareFunctionKey shareFunctionKey33 = new ShareFunctionKey("LARK", 32, "lark");
        LARK = shareFunctionKey33;
        ShareFunctionKey shareFunctionKey34 = new ShareFunctionKey("TOUTIAO", 33, "toutiao");
        TOUTIAO = shareFunctionKey34;
        ShareFunctionKey shareFunctionKey35 = new ShareFunctionKey("AD_LIKE", 34, "ad_like");
        AD_LIKE = shareFunctionKey35;
        ShareFunctionKey shareFunctionKey36 = new ShareFunctionKey("AD_DISLIKE", 35, "ad_dislike");
        AD_DISLIKE = shareFunctionKey36;
        ShareFunctionKey shareFunctionKey37 = new ShareFunctionKey("LIVE_PHOTO", 36, "live_photo");
        LIVE_PHOTO = shareFunctionKey37;
        ShareFunctionKey shareFunctionKey38 = new ShareFunctionKey("AWEME_DESKTOP", 37, "aweme_desktop");
        AWEME_DESKTOP = shareFunctionKey38;
        ShareFunctionKey shareFunctionKey39 = new ShareFunctionKey("REUSE_STICKER", 38, "reuse_sticker");
        REUSE_STICKER = shareFunctionKey39;
        ShareFunctionKey shareFunctionKey40 = new ShareFunctionKey("REUSE_MV_TEMPLATE", 39, "reuse_mv_template");
        REUSE_MV_TEMPLATE = shareFunctionKey40;
        ShareFunctionKey shareFunctionKey41 = new ShareFunctionKey("ADD_CHAPTER", 40, "add_chapter");
        ADD_CHAPTER = shareFunctionKey41;
        ShareFunctionKey shareFunctionKey42 = new ShareFunctionKey("REPORT", 41, "report");
        REPORT = shareFunctionKey42;
        ShareFunctionKey shareFunctionKey43 = new ShareFunctionKey("REWARD", 42, "reward");
        REWARD = shareFunctionKey43;
        ShareFunctionKey shareFunctionKey44 = new ShareFunctionKey("VIDEO_FEEDBACK", 43, "feedback");
        VIDEO_FEEDBACK = shareFunctionKey44;
        ShareFunctionKey shareFunctionKey45 = new ShareFunctionKey("INSTAGRAM_DIRECT", 44, "instagram_direct");
        INSTAGRAM_DIRECT = shareFunctionKey45;
        ShareFunctionKey shareFunctionKey46 = new ShareFunctionKey("INSTAGRAM", 45, "instagram");
        INSTAGRAM = shareFunctionKey46;
        ShareFunctionKey shareFunctionKey47 = new ShareFunctionKey("WHATSAPP", 46, "whatsapp");
        WHATSAPP = shareFunctionKey47;
        ShareFunctionKey shareFunctionKey48 = new ShareFunctionKey("FACEBOOK", 47, "facebook");
        FACEBOOK = shareFunctionKey48;
        ShareFunctionKey shareFunctionKey49 = new ShareFunctionKey("EDIT_MUSIC", 48, "edit_music");
        EDIT_MUSIC = shareFunctionKey49;
        ShareFunctionKey shareFunctionKey50 = new ShareFunctionKey("AI_NOTE", 49, "ai_note");
        AI_NOTE = shareFunctionKey50;
        ShareFunctionKey shareFunctionKey51 = new ShareFunctionKey("TEMPLATE_REPORT", 50, "report_template");
        TEMPLATE_REPORT = shareFunctionKey51;
        ShareFunctionKey[] shareFunctionKeyArr = {shareFunctionKey, shareFunctionKey2, shareFunctionKey3, shareFunctionKey4, shareFunctionKey5, shareFunctionKey6, shareFunctionKey7, shareFunctionKey8, shareFunctionKey9, shareFunctionKey10, shareFunctionKey11, shareFunctionKey12, shareFunctionKey13, shareFunctionKey14, shareFunctionKey15, shareFunctionKey16, shareFunctionKey17, shareFunctionKey18, shareFunctionKey19, shareFunctionKey20, shareFunctionKey21, shareFunctionKey22, shareFunctionKey23, shareFunctionKey24, shareFunctionKey25, shareFunctionKey26, shareFunctionKey27, shareFunctionKey28, shareFunctionKey29, shareFunctionKey30, shareFunctionKey31, shareFunctionKey32, shareFunctionKey33, shareFunctionKey34, shareFunctionKey35, shareFunctionKey36, shareFunctionKey37, shareFunctionKey38, shareFunctionKey39, shareFunctionKey40, shareFunctionKey41, shareFunctionKey42, shareFunctionKey43, shareFunctionKey44, shareFunctionKey45, shareFunctionKey46, shareFunctionKey47, shareFunctionKey48, shareFunctionKey49, shareFunctionKey50, shareFunctionKey51};
        $VALUES = shareFunctionKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareFunctionKeyArr);
    }

    public static ShareFunctionKey valueOf(String str) {
        return (ShareFunctionKey) Enum.valueOf(ShareFunctionKey.class, str);
    }

    public ShareFunctionKey(String str, int i, String str2) {
        this.functionKey = str2;
    }
}
