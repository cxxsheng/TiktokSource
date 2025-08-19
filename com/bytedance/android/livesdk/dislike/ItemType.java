package com.bytedance.android.livesdk.dislike;

import X.C07LA;
import X.C07MM;
import X.C07MR;
import X.C1803906vC;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.bytedance.android.live.base.model.longpresspanel.LiveLongPressItemType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SHARE_LIVE_TO_DAILY' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes34.dex */
public final class ItemType implements C07MR {
    public static final /* synthetic */ ItemType[] $VALUES;
    public static final ItemType ADD_TO_DESKTOP;
    public static final ItemType AUDIO_FEEDBACK;
    public static final ItemType BLANK_SPACE;
    public static final ItemType CLEAR_SCREEN;
    public static final ItemType DISLIKE;
    public static final ItemType DISLIKE_ANCHOR;
    public static final ItemType DISLIKE_CONTENT;
    public static final ItemType DISLIKE_CURRENT_LIVE;
    public static final ItemType DISLIKE_TYPE;
    public static final ItemType DOU_PLUS;
    public static final ItemType FEED_LIVE_SHARE;
    public static final ItemType FLOAT_WINDOW;
    public static final ItemType FOLLOW;
    public static final ItemType IMAGE_RECOGNITION;
    public static final ItemType IM_MESSAGE;
    public static final ItemType LIVE_NOTIFICATION;
    public static final ItemType MORE_FRIENDS;
    public static final ItemType OPT_RECOMMEND;
    public static final ItemType PK_FEEDBACK;
    public static final ItemType RECOMMEND_TO_FRIENDS;
    public static final ItemType REPORT;
    public static final ItemType SCREEN_RECORD;
    public static final ItemType SHARE;
    public static final ItemType SHARE_FANS;
    public static final ItemType SHARE_LIVE_TO_DAILY;
    public static final ItemType UNFOLLOW;
    public static final ItemType WATCH_LATER;
    public boolean clearColorFilter;
    public final String desc;
    public final boolean hasLandingPage;
    public final ItemIdentity identity;
    public final Integer imgRes;
    public final LiveLongPressItemType itemType;
    public final int priority;
    public final int type;

    public ItemType() {
        throw null;
    }

    public C07LA entrance() {
        return this.identity.entrance();
    }

    public C1803906vC entranceBuilder() {
        return this.identity.entranceBuilder();
    }

    public final boolean getClearColorFilter() {
        return this.clearColorFilter;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final boolean getHasLandingPage() {
        return this.hasLandingPage;
    }

    public final ItemIdentity getIdentity() {
        return this.identity;
    }

    public final Integer getImgRes() {
        return this.imgRes;
    }

    public final LiveLongPressItemType getItemType() {
        return this.itemType;
    }

    public static ItemType[] values() {
        return (ItemType[]) $VALUES.clone();
    }

    static {
        String strReplaceBrand;
        ItemType itemType = new ItemType("BLANK_SPACE", 0, ItemIdentity.BLANK, 0, "占位", 0, false, null, null, false, 224, null);
        BLANK_SPACE = itemType;
        ItemType itemType2 = new ItemType("MORE_FRIENDS", 1, ItemIdentity.MORE_FRIENDS, 1, "更多朋友", 0, false, null, null, false, 224, null);
        MORE_FRIENDS = itemType2;
        ItemType itemType3 = new ItemType("CLEAR_SCREEN", 2, ItemIdentity.CLEAR_SCREEN, 1, "清屏", 0, false, null, null, false, 224, null);
        CLEAR_SCREEN = itemType3;
        ItemType itemType4 = new ItemType("SHARE", 3, ItemIdentity.SHARE, 1, "分享", 0, false, null, null, false, 224, null);
        SHARE = itemType4;
        ItemType itemType5 = new ItemType("SHARE_FANS", 4, ItemIdentity.SHARE_FANS, 1, "分享到粉丝", 0, false, null, null, false, 224, null);
        SHARE_FANS = itemType5;
        ItemType itemType6 = new ItemType("DISLIKE", 5, ItemIdentity.DISLIKE, 1, "不感兴趣", 0, false, null, null, false, 224, null);
        DISLIKE = itemType6;
        ItemType itemType7 = new ItemType("IM_MESSAGE", 6, ItemIdentity.IM_MESSAGE, 1, "私信站内好友", 0, false, null, null, false, 224, null);
        IM_MESSAGE = itemType7;
        ItemType itemType8 = new ItemType("IMAGE_RECOGNITION", 7, ItemIdentity.IMAGE_RECOGNITION, 1, "识图", 0, false, null, null, false, 224, null);
        IMAGE_RECOGNITION = itemType8;
        ItemIdentity itemIdentity = ItemIdentity.SHARE_LIVE_TO_DAILY;
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        ItemType itemType9 = new ItemType("SHARE_LIVE_TO_DAILY", 8, itemIdentity, 1, (iMiddlewareHostApp == null || (strReplaceBrand = iMiddlewareHostApp.replaceBrand("转发到{social_brand}")) == null) ? "转发到日常" : strReplaceBrand, 0, false, null, null, false, 224, null);
        SHARE_LIVE_TO_DAILY = itemType9;
        ItemType itemType10 = new ItemType("LIVE_NOTIFICATION", 9, ItemIdentity.LIVE_NOTIFICATION, 2, "开播提醒", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, false, Integer.valueOf(R.drawable.__res_0x7f086fa3), null, false, 192, null);
        LIVE_NOTIFICATION = itemType10;
        ItemType itemType11 = new ItemType("OPT_RECOMMEND", 10, ItemIdentity.OPT_RECOMMEND, 2, "优化推荐", 1900, true, Integer.valueOf(R.drawable.__res_0x7f086fca), null, false, 192, null);
        OPT_RECOMMEND = itemType11;
        ItemType itemType12 = new ItemType("DISLIKE_CURRENT_LIVE", 11, ItemIdentity.DISLIKE_CURRENT_LIVE, 2, "不感兴趣当前直播", 1700, false, Integer.valueOf(R.drawable.__res_0x7f0866df), null, false, 192, null);
        DISLIKE_CURRENT_LIVE = itemType12;
        ItemType itemType13 = new ItemType("DISLIKE_CONTENT", 12, ItemIdentity.DISLIKE_CONTENT, 2, "减少此类型直播", 1700, false, Integer.valueOf(R.drawable.__res_0x7f0866e1), null, false, 192, null);
        DISLIKE_CONTENT = itemType13;
        ItemType itemType14 = new ItemType("DISLIKE_ANCHOR", 13, ItemIdentity.DISLIKE_ANCHOR, 2, "不看该主播", 1600, false, Integer.valueOf(R.drawable.__res_0x7f0866de), null, false, 192, null);
        DISLIKE_ANCHOR = itemType14;
        ItemType itemType15 = new ItemType("DISLIKE_TYPE", 14, ItemIdentity.DISLIKE_TYPE, 2, "减少直播推荐", 1500, false, Integer.valueOf(R.drawable.__res_0x7f0866e0), null, false, 192, null);
        DISLIKE_TYPE = itemType15;
        ItemType itemType16 = new ItemType("REPORT", 15, ItemIdentity.REPORT, 2, "举报", 1400, false, Integer.valueOf(R.drawable.__res_0x7f0870f8), null, false, 192, null);
        REPORT = itemType16;
        ItemType itemType17 = new ItemType("RECOMMEND_TO_FRIENDS", 16, ItemIdentity.RECOMMEND_TO_FRIENDS, 1, "推荐给朋友", 9999, true, Integer.valueOf(R.drawable.__res_0x7f087098), null, true, 64, null);
        RECOMMEND_TO_FRIENDS = itemType17;
        ItemType itemType18 = new ItemType("WATCH_LATER", 17, ItemIdentity.WATCH_LATER, 2, "稍后再看", 1900, false, Integer.valueOf(R.drawable.__res_0x7f086c3f), null, false, 192, null);
        WATCH_LATER = itemType18;
        ItemType itemType19 = new ItemType("FOLLOW", 18, ItemIdentity.FOLLOW, 2, "关注", 1800, false, Integer.valueOf(R.drawable.__res_0x7f0867d3), null, false, 192, null);
        FOLLOW = itemType19;
        ItemType itemType20 = new ItemType("UNFOLLOW", 19, ItemIdentity.UNFOLLOW, 2, "取消关注", 1300, false, Integer.valueOf(R.drawable.__res_0x7f087235), null, false, 192, null);
        UNFOLLOW = itemType20;
        ItemType itemType21 = new ItemType("FLOAT_WINDOW", 20, ItemIdentity.FLOAT_WINDOW, 2, "小窗播放", 1200, false, Integer.valueOf(R.drawable.__res_0x7f0867c7), null, false, 192, null);
        FLOAT_WINDOW = itemType21;
        ItemType itemType22 = new ItemType("ADD_TO_DESKTOP", 21, ItemIdentity.ADD_TO_DESKTOP, 2, "添加到桌面", 1100, false, Integer.valueOf(R.drawable.__res_0x7f085f7b), null, false, 192, null);
        ADD_TO_DESKTOP = itemType22;
        ItemType itemType23 = new ItemType("FEED_LIVE_SHARE", 22, ItemIdentity.FEED_LIVE_SHARE, 2, "一起看", 1000, true, Integer.valueOf(R.drawable.__res_0x7f086e9e), null, false, 192, null);
        FEED_LIVE_SHARE = itemType23;
        ItemType itemType24 = new ItemType("SCREEN_RECORD", 23, ItemIdentity.SCREEN_RECORD, 2, "开始录屏", 900, false, Integer.valueOf(R.drawable.__res_0x7f087146), null, false, 192, null);
        SCREEN_RECORD = itemType24;
        ItemType itemType25 = new ItemType("AUDIO_FEEDBACK", 24, ItemIdentity.AUDIO_FEEDBACK, 2, "音视频反馈", 800, false, Integer.valueOf(R.drawable.__res_0x7f085fe7), null, false, 192, null);
        AUDIO_FEEDBACK = itemType25;
        ItemType itemType26 = new ItemType("PK_FEEDBACK", 25, ItemIdentity.PK_FEEDBACK, 2, "pk反馈", 700, false, Integer.valueOf(R.drawable.__res_0x7f086fec), null, false, 192, null);
        PK_FEEDBACK = itemType26;
        ItemType itemType27 = new ItemType("DOU_PLUS", 26, ItemIdentity.DOU_PLUS, 2, "上热门", 700, false, Integer.valueOf(R.drawable.__res_0x7f086f8b), null, false, 192, null);
        DOU_PLUS = itemType27;
        $VALUES = new ItemType[]{itemType, itemType2, itemType3, itemType4, itemType5, itemType6, itemType7, itemType8, itemType9, itemType10, itemType11, itemType12, itemType13, itemType14, itemType15, itemType16, itemType17, itemType18, itemType19, itemType20, itemType21, itemType22, itemType23, itemType24, itemType25, itemType26, itemType27};
    }

    public final void setClearColorFilter(boolean z) {
        this.clearColorFilter = z;
    }

    public static ItemType valueOf(String str) {
        return (ItemType) Enum.valueOf(ItemType.class, str);
    }

    @Override // X.C07MR
    public Integer getItemType(boolean z) {
        int iIntValue;
        Integer type = C07MM.LIZ(this.identity, z).getType();
        if (type != null) {
            iIntValue = type.intValue();
        } else {
            iIntValue = this.type;
        }
        return Integer.valueOf(iIntValue);
    }

    @Override // X.C07MR
    public Integer getPriority(boolean z) {
        int iIntValue;
        Integer priority = C07MM.LIZ(this.identity, z).getPriority();
        if (priority != null) {
            iIntValue = priority.intValue();
        } else {
            iIntValue = this.priority;
        }
        return Integer.valueOf(iIntValue);
    }

    public String getIdentity(boolean z) {
        String identity = C07MM.LIZ(this.identity, z).getIdentity();
        if (identity == null) {
            String strName = this.identity.name();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strName.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return identity;
    }

    public ItemType(String str, int i, ItemIdentity itemIdentity, int i2, String str2, int i3, boolean z, Integer num, LiveLongPressItemType liveLongPressItemType, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        num = (i4 & 32) != 0 ? null : num;
        liveLongPressItemType = (i4 & 64) != 0 ? LiveLongPressItemType.NORMAL : liveLongPressItemType;
        z2 = (i4 & 128) != 0 ? false : z2;
        this.identity = itemIdentity;
        this.type = i2;
        this.desc = str2;
        this.priority = i3;
        this.hasLandingPage = z;
        this.imgRes = num;
        this.itemType = liveLongPressItemType;
        this.clearColorFilter = z2;
    }
}
