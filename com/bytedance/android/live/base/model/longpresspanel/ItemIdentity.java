package com.bytedance.android.live.base.model.longpresspanel;

import X.C07LA;
import X.C1803806vB;
import X.C1803906vC;
import X.C1860607Aj;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ItemIdentity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemIdentity[] $VALUES;
    public static final ItemIdentity ADD_TO_DESKTOP;
    public static final ItemIdentity AUDIO_FEEDBACK;
    public static final ItemIdentity BLANK;
    public static final ItemIdentity CLEAR_SCREEN;
    public static final ItemIdentity DANMAKU_SETTING;
    public static final ItemIdentity DISLIKE;
    public static final ItemIdentity DISLIKE_ANCHOR;
    public static final ItemIdentity DISLIKE_CONTENT;
    public static final ItemIdentity DISLIKE_CURRENT_LIVE;
    public static final ItemIdentity DISLIKE_TYPE;
    public static final ItemIdentity DOU_PLUS;
    public static final ItemIdentity FEED_LIVE_SHARE;
    public static final ItemIdentity FLOAT_WINDOW;
    public static final ItemIdentity FOLLOW;
    public static final ItemIdentity IMAGE_RECOGNITION;
    public static final ItemIdentity IM_MESSAGE;
    public static final ItemIdentity LIVE_NOTIFICATION;
    public static final ItemIdentity MORE_FRIENDS;
    public static final ItemIdentity OPT_RECOMMEND;
    public static final ItemIdentity PK_FEEDBACK;
    public static final ItemIdentity RECOMMEND_TO_FRIENDS;
    public static final ItemIdentity REPORT;
    public static final ItemIdentity SCREEN_RECORD;
    public static final ItemIdentity SHARE;
    public static final ItemIdentity SHARE_FANS;
    public static final ItemIdentity SHARE_LIVE_TO_DAILY;
    public static final ItemIdentity UNFOLLOW;
    public static final ItemIdentity WATCH_LATER;
    public final String key;

    public static EnumEntries<ItemIdentity> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public C1803906vC entranceBuilder() {
        return C1860607Aj.LIZ(this);
    }

    public static ItemIdentity[] values() {
        return (ItemIdentity[]) $VALUES.clone();
    }

    public C07LA entrance() {
        Intrinsics.checkNotNullParameter(this, "identity");
        return new C1803806vB(C1860607Aj.LIZ(this));
    }

    static {
        ItemIdentity itemIdentity = new ItemIdentity("BLANK", 0, "blank");
        BLANK = itemIdentity;
        ItemIdentity itemIdentity2 = new ItemIdentity("FLOAT_WINDOW", 1, "float_window");
        FLOAT_WINDOW = itemIdentity2;
        ItemIdentity itemIdentity3 = new ItemIdentity("FEED_LIVE_SHARE", 2, "feed_live_share");
        FEED_LIVE_SHARE = itemIdentity3;
        ItemIdentity itemIdentity4 = new ItemIdentity("ADD_TO_DESKTOP", 3, "add_to_desktop");
        ADD_TO_DESKTOP = itemIdentity4;
        ItemIdentity itemIdentity5 = new ItemIdentity("REPORT", 4, "report");
        REPORT = itemIdentity5;
        ItemIdentity itemIdentity6 = new ItemIdentity("SCREEN_RECORD", 5, "screen_record");
        SCREEN_RECORD = itemIdentity6;
        ItemIdentity itemIdentity7 = new ItemIdentity("AUDIO_FEEDBACK", 6, "audio_feedback");
        AUDIO_FEEDBACK = itemIdentity7;
        ItemIdentity itemIdentity8 = new ItemIdentity("DISLIKE", 7, "dislike");
        DISLIKE = itemIdentity8;
        ItemIdentity itemIdentity9 = new ItemIdentity("DISLIKE_CURRENT_LIVE", 8, "dislike_current_live");
        DISLIKE_CURRENT_LIVE = itemIdentity9;
        ItemIdentity itemIdentity10 = new ItemIdentity("DISLIKE_CONTENT", 9, "dislike_content");
        DISLIKE_CONTENT = itemIdentity10;
        ItemIdentity itemIdentity11 = new ItemIdentity("DISLIKE_TYPE", 10, "dislike_type");
        DISLIKE_TYPE = itemIdentity11;
        ItemIdentity itemIdentity12 = new ItemIdentity("DISLIKE_ANCHOR", 11, "dislike_anchor");
        DISLIKE_ANCHOR = itemIdentity12;
        ItemIdentity itemIdentity13 = new ItemIdentity("SHARE", 12, "share");
        SHARE = itemIdentity13;
        ItemIdentity itemIdentity14 = new ItemIdentity("OPT_RECOMMEND", 13, "opt_recommend");
        OPT_RECOMMEND = itemIdentity14;
        ItemIdentity itemIdentity15 = new ItemIdentity("LIVE_NOTIFICATION", 14, "live_notification");
        LIVE_NOTIFICATION = itemIdentity15;
        ItemIdentity itemIdentity16 = new ItemIdentity("FOLLOW", 15, "follow");
        FOLLOW = itemIdentity16;
        ItemIdentity itemIdentity17 = new ItemIdentity("UNFOLLOW", 16, "unfollow");
        UNFOLLOW = itemIdentity17;
        ItemIdentity itemIdentity18 = new ItemIdentity("IM_MESSAGE", 17, "im_message");
        IM_MESSAGE = itemIdentity18;
        ItemIdentity itemIdentity19 = new ItemIdentity("SHARE_FANS", 18, "share_fans");
        SHARE_FANS = itemIdentity19;
        ItemIdentity itemIdentity20 = new ItemIdentity("RECOMMEND_TO_FRIENDS", 19, "recommend_to_friends");
        RECOMMEND_TO_FRIENDS = itemIdentity20;
        ItemIdentity itemIdentity21 = new ItemIdentity("SHARE_LIVE_TO_DAILY", 20, "share_live_to_daily");
        SHARE_LIVE_TO_DAILY = itemIdentity21;
        ItemIdentity itemIdentity22 = new ItemIdentity("DANMAKU_SETTING", 21, "danmaku_setting");
        DANMAKU_SETTING = itemIdentity22;
        ItemIdentity itemIdentity23 = new ItemIdentity("MORE_FRIENDS", 22, "more_friends");
        MORE_FRIENDS = itemIdentity23;
        ItemIdentity itemIdentity24 = new ItemIdentity("PK_FEEDBACK", 23, "pk_feedback");
        PK_FEEDBACK = itemIdentity24;
        ItemIdentity itemIdentity25 = new ItemIdentity("CLEAR_SCREEN", 24, "clear_screen");
        CLEAR_SCREEN = itemIdentity25;
        ItemIdentity itemIdentity26 = new ItemIdentity("DOU_PLUS", 25, "dou_plus");
        DOU_PLUS = itemIdentity26;
        ItemIdentity itemIdentity27 = new ItemIdentity("IMAGE_RECOGNITION", 26, "image_recognition");
        IMAGE_RECOGNITION = itemIdentity27;
        ItemIdentity itemIdentity28 = new ItemIdentity("WATCH_LATER", 27, "watch_later");
        WATCH_LATER = itemIdentity28;
        ItemIdentity[] itemIdentityArr = {itemIdentity, itemIdentity2, itemIdentity3, itemIdentity4, itemIdentity5, itemIdentity6, itemIdentity7, itemIdentity8, itemIdentity9, itemIdentity10, itemIdentity11, itemIdentity12, itemIdentity13, itemIdentity14, itemIdentity15, itemIdentity16, itemIdentity17, itemIdentity18, itemIdentity19, itemIdentity20, itemIdentity21, itemIdentity22, itemIdentity23, itemIdentity24, itemIdentity25, itemIdentity26, itemIdentity27, itemIdentity28};
        $VALUES = itemIdentityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemIdentityArr);
    }

    public static ItemIdentity valueOf(String str) {
        return (ItemIdentity) Enum.valueOf(ItemIdentity.class, str);
    }

    public ItemIdentity(String str, int i, String str2) {
        this.key = str2;
    }
}
