package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C1673706aC;
import X.C1701906ek;
import X.C1826206yn;
import X.C18525077g;
import X.InterfaceC1792606tN;
import com.bytedance.android.live.core.setting.SettingKey;
import com.ss.android.ugc.aweme.R;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes34.dex */
public final class ToolbarButton implements InterfaceC1792606tN {
    public static final /* synthetic */ ToolbarButton[] $VALUES;
    public static final ToolbarButton ACTIVITY_ZONE;
    public static final ToolbarButton ADVANCE_ANNOUNCEMENT;
    public static final ToolbarButton AIRDROP_GIFT;
    public static final ToolbarButton ANCHOR_BACKTRACK;
    public static final ToolbarButton ANCHOR_CHAT_CHANNEL;
    public static final ToolbarButton ANCHOR_SHOW;
    public static final ToolbarButton ASSEMBLED_SETTING;
    public static final ToolbarButton AUDIENCE_LANDSCAPE;
    public static final ToolbarButton AUDIENCE_PUBLIC_SCREEN_CONFIG;
    public static final ToolbarButton AUDIENCE_RECORD;
    public static final ToolbarButton AUDIENCE_RESOLUTION;
    public static final ToolbarButton AUDIO;
    public static final ToolbarButton AUDIO_COMMENT;
    public static final ToolbarButton AUDIO_SUBTITLE_SETTING;
    public static final ToolbarButton AUDIO_TOGGLE;
    public static final ToolbarButton AUTO_CAR;
    public static final ToolbarButton AUTO_REPLY;
    public static final ToolbarButton AV_ADJUST;
    public static final ToolbarButton BARRAGE;
    public static final ToolbarButton BARRAGE_SETTING;
    public static final ToolbarButton BEAUTY;
    public static final ToolbarButton BGM;
    public static final ToolbarButton BLOCK;
    public static final ToolbarButton BLOCK_MEDIA;
    public static final ToolbarButton BROADCAST_ADMIN;
    public static final ToolbarButton BROADCAST_BARRAGE;
    public static final ToolbarButton BROADCAST_EFFECT;
    public static final ToolbarButton BROADCAST_GIFT;
    public static final ToolbarButton BROADCAST_INFO;
    public static final ToolbarButton BROADCAST_PAUSE;
    public static final ToolbarButton BROADCAST_RESTART;
    public static final ToolbarButton BROADCAST_SHARE;
    public static final ToolbarButton BROADCAST_TASK;
    public static final ToolbarButton CAMERA_MOVEMENT;
    public static final ToolbarButton CASH_EXCHANGE;
    public static final ToolbarButton CAST_FEED_BACK;
    public static final ToolbarButton CAST_REFRESH;
    public static final ToolbarButton CAST_SCREEN;
    public static final ToolbarButton CAST_SCREEN_FEED_BACK;
    public static final ToolbarButton CAST_SCREEN_MORE_PANEL;
    public static final ToolbarButton CAST_SCREEN_REFRESH;
    public static final ToolbarButton CHANNEL_COMMENT;
    public static final ToolbarButton CHAT_CHANNEL_LANDSCAPE;
    public static final ToolbarButton CLEAR_SCREEN;
    public static final ToolbarButton CLEAR_SCREEN_OPTIMIZE_OFF;
    public static final ToolbarButton CLEAR_SCREEN_OPTIMIZE_ON;
    public static final ToolbarButton CLOSE_ROOM;
    public static final ToolbarButton COLLECT;
    public static final ToolbarButton COMMENT;
    public static final ToolbarButton COMMERCE;
    public static final ToolbarButton COMMERCE_LIVE_AD;
    public static final ToolbarButton COMMERCE_MORE;
    public static final ToolbarButton COPY_LINK;
    public static final ToolbarButton COUPON_EXCHANGE;
    public static final ToolbarButton DECORATION;
    public static final ToolbarButton DESKTOP_WIDGET_PIN_ANCHOR;
    public static final ToolbarButton DESKTOP_WIDGET_UNPIN_ANCHOR;
    public static final ToolbarButton DISLIKE;
    public static final ToolbarButton DIVIDER;
    public static final ToolbarButton DOUYIN_CLOSE;
    public static final ToolbarButton DOUYIN_GAME;
    public static final ToolbarButton DOUYIN_OFFICIAL_EFFECT;
    public static final ToolbarButton DOUYIN_OFFICIAL_IMMERSE;
    public static final ToolbarButton DOUYIN_OFFICIAL_QUALITY;
    public static final ToolbarButton DOU_PLUS_PROMOTE;
    public static final ToolbarButton DOU_PLUS_PROMOTE_AUDIENCE;
    public static final ToolbarButton DRIVE;
    public static final ToolbarButton DUTY_GIFT;
    public static final ToolbarButton EASTER_EGG;
    public static final ToolbarButton FAN_GROUP_MANAGE;
    public static final ToolbarButton FAST_GIFT;
    public static final ToolbarButton FILTER;
    public static final ToolbarButton FLOW_FEEDBACK;
    public static final ToolbarButton FNA_GROUP;
    public static final ToolbarButton FollowerShare;
    public static final ToolbarButton GAME_CAST_SCREEN;
    public static final ToolbarButton GAME_EXIT;
    public static final ToolbarButton GAME_GUESS;
    public static final ToolbarButton GAME_PROMOTE;
    public static final ToolbarButton GAME_PROMOTE_AUDIENCE;
    public static final ToolbarButton GAME_PROMOTE_AUDIENCE_MORE;
    public static final ToolbarButton GAME_PROMOTE_MORE;
    public static final ToolbarButton GAME_QUIZ;
    public static final ToolbarButton GESTURE_MAGIC;
    public static final ToolbarButton GIFT;
    public static final ToolbarButton GIFT_ANIMATION;
    public static final ToolbarButton GIFT_CONSUMER_TOAST;
    public static final ToolbarButton GIFT_EFFECT;
    public static final ToolbarButton GROUP_PURCHASE;
    public static final ToolbarButton GROUP_PURCHASE_AUDIENCE;
    public static final ToolbarButton GROUP_PURCHASE_MORE;
    public static final ToolbarButton GUARD_BOX;
    public static final ToolbarButton GUEST_BATTLE_ADMIN;
    public static final ToolbarButton HASH_TAG;
    public static final ToolbarButton HOTSOON_PROMOTION;
    public static final ToolbarButton HOUR_RANK;
    public static final ToolbarButton IM_LIST_VIRTUAL;
    public static final ToolbarButton INCOME_MORE;
    public static final ToolbarButton INNER_SMALL_WINDOW_ACTION_BUTTON;
    public static final ToolbarButton INTERACTION;
    public static final ToolbarButton INTERACTION_AUDIENCE;
    public static final ToolbarButton INTERACTION_MORE;
    public static final ToolbarButton INTERACTION_ROOM;
    public static final ToolbarButton INTERACTION_ROOM_BATTLE;
    public static final ToolbarButton INTERACTION_SCENE;
    public static final ToolbarButton INTERACT_GAME;
    public static final ToolbarButton INTERACT_GAME_EXIT;
    public static final ToolbarButton INTERACT_GIFT;
    public static final ToolbarButton INTERACT_PLAY;
    public static final ToolbarButton IN_ROOM_RESOLUTION;
    public static final ToolbarButton KEY_ROOM_INFO;
    public static final ToolbarButton KTV;
    public static final ToolbarButton KTV_GROUP;
    public static final ToolbarButton LANDSCAPE_MULTI_TAB;
    public static final ToolbarButton LICENSE_INFO;
    public static final ToolbarButton LIKE_FEEDBACK;
    public static final ToolbarButton LINKMIC_ANNOUNCE;
    public static final ToolbarButton LINKMIC_GAME;
    public static final ToolbarButton LINKMIC_SETTING;
    public static final ToolbarButton LITTLE_GAME;
    public static final ToolbarButton LITTLE_PLUGIN;
    public static final ToolbarButton LIVE_CONTENT;
    public static final ToolbarButton LIVE_FLOAT_WINDOW_PLAY;
    public static final ToolbarButton LIVE_IM_ENTRANCE;
    public static final ToolbarButton LIVE_IM_ENTRANCE_MORE;
    public static final ToolbarButton LIVE_LISTEN;
    public static final ToolbarButton LIVE_MATRIX;
    public static final ToolbarButton LIVE_MULTI_CAMERA;
    public static final ToolbarButton LIVE_PICTURE_TYPE;
    public static final ToolbarButton LIVE_WIDGET;
    public static final ToolbarButton LOTTERY;
    public static final ToolbarButton MANAGE;
    public static final ToolbarButton MANAGE_UNFOLD;
    public static final ToolbarButton MARKETING_WIDGET_PIN_BUTTON;
    public static final ToolbarButton MATCH_ROOM_MOMENT;
    public static final ToolbarButton MATCH_ROOM_MULTI_CAMERA;
    public static final ToolbarButton MERCHANT_QUALIFICATIONS;
    public static final ToolbarButton MESSAGE_BOX;
    public static final ToolbarButton MESSAGE_PUSH;
    public static final ToolbarButton MINI_APP;
    public static final ToolbarButton MINI_APP_MORE;
    public static final ToolbarButton MINOR_REFUND;
    public static final ToolbarButton MORE;
    public static final ToolbarButton MULTI_CAMERA;
    public static final ToolbarButton MULTI_CAMERA_LINKED_ROOM;
    public static final ToolbarButton MULTI_SCENE_GAME_PLAY;
    public static final ToolbarButton OPEN_PLATFORM_GAME;
    public static final ToolbarButton OPEN_PLATFORM_LYNX_GAME;
    public static final ToolbarButton OPEN_PLATFORM_MINI_APP;
    public static final ToolbarButton OPEN_PLATFORM_MINI_APP_MORE;
    public static final ToolbarButton OPEN_PLATFORM_MINI_GAME;
    public static final ToolbarButton PAD_AND_PC_PLAY;
    public static final ToolbarButton PAD_AND_PC_PLAY_LANDSCAPE;
    public static final ToolbarButton PERMANENT_CHAT_GUEST;
    public static final ToolbarButton PERMANENT_CHAT_ROOM;
    public static final ToolbarButton PK;
    public static final ToolbarButton PLAY_QUALITY_OPT;
    public static final ToolbarButton PLAY_SETTING;
    public static final ToolbarButton POI;
    public static final ToolbarButton PREDICTOR_GUESS;
    public static final ToolbarButton PROMOTION_CARD;
    public static final ToolbarButton PROMOTION_VIDEO;
    public static final ToolbarButton PROMPT;
    public static final ToolbarButton PUBLIC_SCREEN_AI_HELPER;
    public static final ToolbarButton PUBLIC_SCREEN_CONFIG;
    public static final ToolbarButton PUBLIC_SCREEN_SELECTED_MESSAGE;
    public static final ToolbarButton PUSH_URL;
    public static final ToolbarButton QR_CODE;
    public static final ToolbarButton QUESTION_AND_ANSWER;
    public static final ToolbarButton QUICK_SCREEN_SHOT;
    public static final ToolbarButton RADIO_COVER;
    public static final ToolbarButton RADIO_INTERACTION_AUDIENCE;
    public static final ToolbarButton RECHARGE_RECORD;
    public static final ToolbarButton RECORD;
    public static final ToolbarButton RECORD_COMBINE;
    public static final ToolbarButton RECORD_LANDSCAPE;
    public static final ToolbarButton RED_ENVELOPE;
    public static final ToolbarButton REN_QI_BAO;
    public static final ToolbarButton REPLAY_CAST_SCREEN;
    public static final ToolbarButton REPLAY_CAST_SCREEN_FEED_BACK;
    public static final ToolbarButton REPLAY_TICKET_SALE;
    public static final ToolbarButton REPORT;
    public static final ToolbarButton REVERSE_CAMERA;
    public static final ToolbarButton REVERSE_MIRROR;
    public static final ToolbarButton REVOKE_AUTH;
    public static final ToolbarButton ROOM_CHANNEL;
    public static final ToolbarButton ROOM_CHANNEL_LANDSCAPE;
    public static final ToolbarButton ROOM_FIGHT_ADMIN;
    public static final ToolbarButton ROOM_INTRO;
    public static final ToolbarButton ROOM_NOTICE;
    public static final ToolbarButton SCHEDULE_CLOSE;
    public static final ToolbarButton SHAKE_MATCH_SETTING;
    public static final ToolbarButton SHARE;
    public static final ToolbarButton SHARE_TO_DAILY;
    public static final ToolbarButton SMALL_WINDOW_ACTION_BUTTON;
    public static final ToolbarButton SOUND_EFFECT;
    public static final ToolbarButton STABLE_MODE;
    public static final ToolbarButton STAR_GRAPH;
    public static final ToolbarButton STICKER;
    public static final ToolbarButton STICKER_NEW;
    public static final ToolbarButton SWITCH_ACCOUNT;
    public static final ToolbarButton SWITCH_SCREEN_ORIENTATION;
    public static final ToolbarButton SWITCH_VIDEO_QUALITY;
    public static final ToolbarButton SWITCH_VIDEO_QUALITY_MATCH;
    public static final ToolbarButton TASK_CENTER;
    public static final ToolbarButton TEAM_FIGHT;
    public static final ToolbarButton TEAM_FIGHT_ADMIN;
    public static final ToolbarButton TICKET_SALE;
    public static final ToolbarButton TICKET_SALE_ANCHOR;
    public static final ToolbarButton TICKET_SALE_ANCHOR_MORE;
    public static final ToolbarButton TOUTIAO_FLOAT_WINDOW;
    public static final ToolbarButton TRANSFORM_WIDGET;
    public static final ToolbarButton TRANSFORM_WIDGET_AUDIENCE_MORE;
    public static final ToolbarButton TRANSFORM_WIDGET_MORE;
    public static final ToolbarButton TREASURE_BOX;
    public static final ToolbarButton TURNTABLE_V2;
    public static final ToolbarButton UNION_LIVE;
    public static final ToolbarButton VIDEO_PLAY;
    public static final ToolbarButton VIP_IM;
    public static final ToolbarButton VOICE_LIVE_THEME;
    public static final ToolbarButton VOTE;
    public static final ToolbarButton VR_MODE;
    public static final ToolbarButton VS_ACTIVITY_ONE;
    public static final ToolbarButton VS_ACTIVITY_THREE;
    public static final ToolbarButton VS_ACTIVITY_TWO;
    public static final ToolbarButton VS_BARRAGE_KEY_FILTER;
    public static final ToolbarButton VS_BARRAGE_SETTING;
    public static final ToolbarButton VS_CACHE;
    public static final ToolbarButton VS_CART;
    public static final ToolbarButton VS_CAST_SCREEN;
    public static final ToolbarButton VS_COLLECT;
    public static final ToolbarButton VS_DELETE;
    public static final ToolbarButton VS_GIFT_CONSUMER_TOAST;
    public static final ToolbarButton VS_INTERACTIVE;
    public static final ToolbarButton VS_LANDSCAPE_OPERATION;
    public static final ToolbarButton VS_MESSAGE_BOARD;
    public static final ToolbarButton VS_MORE_LIVE_ENTRY;
    public static final ToolbarButton VS_PORTRAIT_OPERATION;
    public static final ToolbarButton VS_RECORD_PORTAIT_DAMAKU_ENABLE;
    public static final ToolbarButton VS_REPORT;
    public static final ToolbarButton VS_SHARE;
    public static final ToolbarButton VS_SHARE_UNFOLD;
    public static final ToolbarButton VS_TOPIC_OPERATION;
    public static final ToolbarButton VS_VERTICAL_RESOLUTION;
    public static final ToolbarButton VS_VISIBILITY_SETTING;
    public static final ToolbarButton WATCH_LATER;
    public static final ToolbarButton WELFARE;
    public static final ToolbarButton WELFARE_FOLD;
    public static final ToolbarButton WISH_LIST;
    public static final ToolbarButton XT_GAMELIVE_INTERACTION;
    public static final ToolbarButton XT_LANDSCAPE_SHARE;
    public static Map<String, ToolbarButton> nameEnumMap;
    public int broadcastDrawableFolded;
    public int broadcastDrawableUnfolded;
    public int broadcastLayoutId;
    public int broadcastTitleId;
    public int drawableFolded;
    public int drawableUnfolded;
    public int layoutId;
    public boolean pureText;
    public long serverId;
    public int titleId;
    public String titleStr;
    public boolean useStandardLayout;
    public C1701906ek vsToolbarExtendProperty;
    public static final ToolbarButton VS_LANDSCAPE_MORE = new ToolbarButton("VS_LANDSCAPE_MORE", 0, R.layout.__res_0x7f0d436f, R.layout.__res_0x7f0d436f);
    public static final ToolbarButton VS_PORTRAIT_TOP_MORE = new ToolbarButton("VS_PORTRAIT_TOP_MORE", 1, R.layout.__res_0x7f0d436f, R.layout.__res_0x7f0d436f);
    public static final ToolbarButton VS_PORTRAIT_MORE = new ToolbarButton("VS_PORTRAIT_MORE", 2, R.drawable.__res_0x7f087314, R.drawable.__res_0x7f087314, R.string.__res_0x7f118dda);
    public static final ToolbarButton VS_SELECT_EPISODE = new ToolbarButton("VS_SELECT_EPISODE", 3, 0, 0, R.string.__res_0x7f11b331);
    public static final ToolbarButton VS_VIDEO_QUALITY = new ToolbarButton("VS_VIDEO_QUALITY", 4, 0, 0, R.string.__res_0x7f11b311);
    public static final ToolbarButton REPLAY_CHOOSE = new ToolbarButton("REPLAY_CHOOSE", 5, 0, 0, R.string.__res_0x7f11addc);
    public static final ToolbarButton VS_FAST_PLAY = new ToolbarButton("VS_FAST_PLAY", 6, R.drawable.__res_0x7f0872e0, R.drawable.__res_0x7f0872e0, R.string.__res_0x7f11b2f1);
    public static final ToolbarButton VS_ONLY_TA = new ToolbarButton("VS_ONLY_TA", 7, R.drawable.__res_0x7f08730f, R.drawable.__res_0x7f08730f, R.string.__res_0x7f11b30e);
    public static final ToolbarButton VS_ONLY_TA_LANDSCAPE = new ToolbarButton("VS_ONLY_TA_LANDSCAPE", 8, R.layout.__res_0x7f0d436b, R.layout.__res_0x7f0d436b);
    public static final ToolbarButton VS_PORTRAIT_LOCK = new ToolbarButton("VS_PORTRAIT_LOCK", 9, R.drawable.__res_0x7f087313, R.drawable.__res_0x7f087313, R.string.__res_0x7f11b304);
    public static final ToolbarButton VS_HIGHLIGHT = new ToolbarButton("VS_HIGHLIGHT", 10, 0, 0, R.string.__res_0x7f11b2fd);
    public static final ToolbarButton VS_TEDIOUS = new ToolbarButton("VS_TEDIOUS", 11, R.drawable.__res_0x7f087326, R.drawable.__res_0x7f087326, R.string.__res_0x7f11954b, new C1701906ek(null, null, Integer.valueOf(R.drawable.__res_0x7f087327), null));
    public static final ToolbarButton VS_SCHEDULE_CLOSE = new ToolbarButton("VS_SCHEDULE_CLOSE", 12, R.drawable.__res_0x7f08731f, R.drawable.__res_0x7f08731f, R.string.__res_0x7f11b327, new C1701906ek(null, null, Integer.valueOf(R.drawable.__res_0x7f08731f), null));
    public static final ToolbarButton VS_FLOAT_WINDOW = new ToolbarButton("VS_FLOAT_WINDOW", 13, R.drawable.__res_0x7f0872ed, R.drawable.__res_0x7f0872ed, R.string.__res_0x7f11b2f3, new C1701906ek(Integer.valueOf(R.drawable.__res_0x7f0872eb), Integer.valueOf(R.string.__res_0x7f11b2f3), Integer.valueOf(R.drawable.__res_0x7f0872ec), null));

    public int getDrawableFolded() {
        return this.drawableFolded;
    }

    public int getDrawableUnfolded() {
        return this.drawableUnfolded;
    }

    public long getId() {
        return this.serverId;
    }

    public int getLayoutId() {
        return this.layoutId;
    }

    public int getTitleId() {
        return this.titleId;
    }

    public String getTitleStr() {
        return this.titleStr;
    }

    public int getTrueBroadcastLayoutId() {
        return this.broadcastLayoutId;
    }

    public C1701906ek getVsToolbarExtendProperty() {
        return this.vsToolbarExtendProperty;
    }

    public boolean isPureText() {
        return this.pureText;
    }

    public boolean useStandardLayout() {
        return this.useStandardLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0dcf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0dd8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0de4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0ded  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x11cd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x1b17 A[LOOP:0: B:56:0x1b15->B:57:0x1b17, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x1b25  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x1b2a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x1b2f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x1b34  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x1b39  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x1b45 A[PHI: r12
      0x1b45: PHI (r12v63 int) = (r12v62 int), (r12v213 int) binds: [B:64:0x1b41, B:38:0x0962] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        /*
            Method dump skipped, instructions count: 7037
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton.<clinit>():void");
    }

    public ToolbarButton(String str, int i, int i2) {
        this.serverId = -1L;
        this.broadcastLayoutId = R.layout.__res_0x7f0d42ef;
        this.layoutId = i2;
    }

    public ToolbarButton(String str, int i, long j, int i2) {
        this.serverId = -1L;
        this.broadcastLayoutId = R.layout.__res_0x7f0d42ef;
        this.layoutId = i2;
        setServerId(j);
    }

    public ToolbarButton(String str, int i, int i2, int i3, int i4, String str2) {
        this.serverId = -1L;
        this.layoutId = R.layout.__res_0x7f0d42ef;
        this.broadcastLayoutId = R.layout.__res_0x7f0d42ef;
        this.drawableUnfolded = i2;
        this.drawableFolded = i3;
        this.titleId = i4;
        this.titleStr = str2;
    }

    public ToolbarButton(String str, int i, int i2, int i3, C1701906ek c1701906ek) {
        this.serverId = -1L;
        this.broadcastLayoutId = R.layout.__res_0x7f0d42ef;
        this.layoutId = i2;
        this.titleId = i3;
        this.vsToolbarExtendProperty = c1701906ek;
    }

    public ToolbarButton(String str, int i, long j, int i2, int i3, int i4, int i5) {
        this.serverId = -1L;
        this.layoutId = i2;
        this.broadcastLayoutId = i3;
        this.titleId = i4;
        this.broadcastTitleId = i5;
        setServerId(j);
    }

    public ToolbarButton(String str, int i, boolean z, long j, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.serverId = -1L;
        this.layoutId = R.layout.__res_0x7f0d42ef;
        this.broadcastLayoutId = R.layout.__res_0x7f0d42ef;
        setServerId(j);
        this.useStandardLayout = z;
        this.drawableUnfolded = i2;
        this.drawableFolded = i3;
        this.titleId = i4;
        this.broadcastDrawableUnfolded = i5;
        this.broadcastDrawableFolded = i6;
        this.broadcastTitleId = i7;
    }

    @Override // X.InterfaceC1792606tN
    public String debugName() {
        return name();
    }

    public int getBroadcastDrawableFolded() {
        int i = this.broadcastDrawableFolded;
        if (i == 0) {
            return this.drawableFolded;
        }
        return i;
    }

    public int getBroadcastDrawableUnfolded() {
        int i = this.broadcastDrawableUnfolded;
        if (i == 0) {
            return this.drawableUnfolded;
        }
        return i;
    }

    public int getBroadcastLayoutId() {
        int i = this.broadcastLayoutId;
        if (i == 0) {
            return this.layoutId;
        }
        return i;
    }

    public int getBroadcastTitleId() {
        int i = this.broadcastTitleId;
        if (i == 0) {
            return this.titleId;
        }
        return i;
    }

    public String getTag() {
        return ToolbarButton.class.getName();
    }

    public static ToolbarButton[] values() {
        return (ToolbarButton[]) $VALUES.clone();
    }

    public ExtendedToolbarButton extended() {
        ExtendedToolbarButton.g.getClass();
        return C1673706aC.LIZ(this);
    }

    public static int getInteractSceneDrawable() {
        if (new SettingKey<Boolean>() { // from class: X.077a
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return R.drawable.__res_0x7f0869db;
        }
        return R.drawable.__res_0x7f0869e7;
    }

    public static int getTicketSaleIcon() {
        if (C1826206yn.LIZ.getValue().booleanValue()) {
            return R.drawable.__res_0x7f0843a8;
        }
        return R.drawable.__res_0x7f086bd4;
    }

    public void setBroadcastDrawableUnfolded(int i) {
        this.broadcastDrawableUnfolded = i;
    }

    public void setBroadcastLayoutId(int i) {
        this.broadcastLayoutId = i;
    }

    public void setDrawableFolded(int i) {
        this.drawableFolded = i;
    }

    public ToolbarButton setPureText(boolean z) {
        this.pureText = z;
        return this;
    }

    public void setTitleId(int i) {
        this.titleId = i;
    }

    public static ToolbarButton fromName(String str) {
        return nameEnumMap.get(str);
    }

    public static ToolbarButton valueOf(String str) {
        return (ToolbarButton) Enum.valueOf(ToolbarButton.class, str);
    }

    public void setServerId(long j) {
        this.serverId = j;
        C18525077g.LIZ.put((int) j, this);
    }

    public static ExtendedToolbarButton mappingFold(ExtendedToolbarButton extendedToolbarButton) {
        ToolbarButton toolbarButtonFromName = fromName(extendedToolbarButton.LJFF());
        if (toolbarButtonFromName != INTERACTION && toolbarButtonFromName != INTERACTION_AUDIENCE) {
            if (toolbarButtonFromName == COMMERCE) {
                return COMMERCE_MORE.extended();
            }
            if (toolbarButtonFromName == TRANSFORM_WIDGET) {
                return TRANSFORM_WIDGET_MORE.extended();
            }
            if (toolbarButtonFromName == GAME_PROMOTE_AUDIENCE) {
                return GAME_PROMOTE_AUDIENCE_MORE.extended();
            }
            ToolbarButton toolbarButton = LIVE_IM_ENTRANCE;
            if (toolbarButtonFromName == toolbarButton) {
                return toolbarButton.extended();
            }
            ToolbarButton toolbarButton2 = VS_ACTIVITY_ONE;
            if (toolbarButtonFromName == toolbarButton2) {
                return toolbarButton2.extended();
            }
            ToolbarButton toolbarButton3 = ROOM_CHANNEL;
            if (toolbarButtonFromName == toolbarButton3) {
                return toolbarButton3.extended();
            }
            ToolbarButton toolbarButton4 = VS_MESSAGE_BOARD;
            if (toolbarButtonFromName == toolbarButton4) {
                return toolbarButton4.extended();
            }
            return null;
        }
        return INTERACTION_MORE.extended();
    }

    public ToolbarButton originalToolbarButton(ToolbarButton toolbarButton) {
        if (toolbarButton.name().equals(DOU_PLUS_PROMOTE.name())) {
            toolbarButton.titleId = R.string.__res_0x7f11956c;
            toolbarButton.drawableFolded = R.drawable.__res_0x7f0866eb;
            toolbarButton.drawableUnfolded = R.drawable.__res_0x7f0866eb;
            toolbarButton.broadcastDrawableUnfolded = R.drawable.__res_0x7f086948;
            toolbarButton.broadcastDrawableFolded = R.drawable.__res_0x7f086948;
        } else if (toolbarButton.name().equals(DOU_PLUS_PROMOTE_AUDIENCE.name())) {
            toolbarButton.titleId = R.string.__res_0x7f11956d;
            toolbarButton.drawableFolded = R.drawable.__res_0x7f086948;
            toolbarButton.drawableUnfolded = R.drawable.__res_0x7f086948;
            toolbarButton.broadcastDrawableUnfolded = R.drawable.__res_0x7f086948;
            toolbarButton.broadcastDrawableFolded = R.drawable.__res_0x7f086948;
            return toolbarButton;
        }
        return toolbarButton;
    }

    public ToolbarButton dynamicWrapToolbarButton(ToolbarButton toolbarButton, int i, int i2, int i3) {
        toolbarButton.titleId = i;
        if (toolbarButton.name().equals(DOU_PLUS_PROMOTE.name())) {
            toolbarButton.drawableFolded = R.drawable.__res_0x7f0866eb;
            toolbarButton.drawableUnfolded = R.drawable.__res_0x7f0866eb;
        } else if (toolbarButton.name().equals(DOU_PLUS_PROMOTE_AUDIENCE.name())) {
            toolbarButton.drawableFolded = i2;
            toolbarButton.drawableUnfolded = i2;
        }
        toolbarButton.broadcastDrawableUnfolded = i2;
        toolbarButton.broadcastDrawableFolded = i3;
        return toolbarButton;
    }

    public ToolbarButton(String str, int i, int i2, int i3) {
        this.serverId = -1L;
        this.layoutId = i2;
        this.broadcastLayoutId = i3;
    }

    public ToolbarButton(String str, int i, int i2, int i3, int i4) {
        this(str, i, i2, i3, i4, 0, 0, 0);
    }

    public ToolbarButton(String str, int i, int i2, int i3, int i4, int i5) {
        this(str, i, -1L, i2, i3, i4, i5);
    }

    public ToolbarButton(String str, int i, int i2, int i3, int i4, C1701906ek c1701906ek) {
        this(str, i, -1L, i2, i3, i4, 0, 0, 0);
        this.vsToolbarExtendProperty = c1701906ek;
    }

    public ToolbarButton(String str, int i, boolean z, long j, int i2, int i3, int i4) {
        this(str, i, i2, i3, i4, 0, 0, 0);
        this.useStandardLayout = z;
    }

    public ToolbarButton(String str, int i, long j, int i2, int i3, int i4, C1701906ek c1701906ek) {
        this(str, i, j, i2, i3, i4, 0, 0, 0);
        this.vsToolbarExtendProperty = c1701906ek;
    }

    public ToolbarButton(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this(str, i, -1L, i2, i3, i4, i5, i6, i7);
    }

    public ToolbarButton(String str, int i, long j, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.serverId = -1L;
        this.layoutId = R.layout.__res_0x7f0d42ef;
        this.broadcastLayoutId = R.layout.__res_0x7f0d42ef;
        setServerId(j);
        this.drawableUnfolded = i2;
        this.drawableFolded = i3;
        this.titleId = i4;
        this.broadcastDrawableUnfolded = i5;
        this.broadcastDrawableFolded = i6;
        this.broadcastTitleId = i7;
    }
}
