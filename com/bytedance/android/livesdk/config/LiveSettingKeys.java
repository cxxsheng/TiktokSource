package com.bytedance.android.livesdk.config;

import X.C037X;
import X.C04O8;
import X.C060G;
import X.C060K;
import X.C07YF;
import X.C09W9;
import X.C1005430cA6;
import X.C1436030nMc;
import X.C1470440oG7;
import X.C1535505t0;
import X.C1535605t1;
import X.C1587270rIY;
import X.C1609760rsp;
import X.C1613760rzH;
import X.C1626840sKN;
import X.C1640420sgH;
import X.C1646520sq7;
import X.C1646570sqC;
import X.C1646730sqS;
import X.C1646830sqc;
import X.C1646840sqd;
import X.C1646850sqe;
import X.C1646860sqf;
import X.C1646870sqg;
import X.C1646880sqh;
import X.C1646920sql;
import X.C1646930sqm;
import X.C1646940sqn;
import X.C1646990sqs;
import X.C1647000sqt;
import X.C1647010squ;
import X.C1647020sqv;
import X.C1647030sqw;
import X.C1647040sqx;
import X.C1647050sqy;
import X.C1785706sG;
import X.C17SP;
import X.C1948007dL;
import X.C19611211hL;
import X.C21102217bF;
import X.C21245217yJ;
import X.C2273001DrD;
import X.C371801Pt;
import X.C8158030n;
import X.C937360aOJ;
import X.C944900aaT;
import X.C958650awe;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.model.LiveBackgroundOptConfig;
import com.bytedance.android.livesdk.model.LiveCertificationModel;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes27.dex */
public interface LiveSettingKeys extends LiveSimplifySettingKeys {
    public static final SettingKey<Integer> COMMENT_PROMOTION_DELAY;
    public static final SettingKey<Boolean> DYNAMIC1v6_HORIZONTAL_LINKMIC_ENABLE;
    public static final SettingKey<Boolean> EC_LIVE_ENTER_ROOM_METHOD_OPT;
    public static final SettingKey<Boolean> ENABLE_COMMENT_BIND_PHONE;
    public static final SettingKey<Boolean> ENABLE_FLOW_CARD_TIP_NEW_STYLE;
    public static final SettingKey<Integer> ENABLE_LINK_PLUGIN_PRE_LOAD;
    public static final SettingKey<Boolean> ENABLE_LIVE_EMOJI_COMMENT;
    public static final SettingKey<Boolean> ENABLE_LIVE_HTTPK_DEGRADE;
    public static final SettingKey<Boolean> ENABLE_LIVE_TEXT_SCROLL_OPTIMIZE;
    public static final SettingKey<Boolean> ENABLE_MULTI_PLAYER;
    public static final SettingKey<Boolean> ENABLE_NEW_PROFILE_PANEL_V3;
    public static final SettingKey<Integer> ENABLE_PREVIEW_RECOMMEND_DRAW;
    public static final SettingKey<Boolean> ENABLE_PROHIBIT_HOT_ROOM_COMMENT;
    public static final SettingKey<Integer> ENABLE_UPDATE_VS_COLLECT_ENTRANCE;
    public static final SettingKey<Boolean> ENABLE_VIDEO_LIVE_BIGPARTY_LINKMIC;
    public static final SettingKey<Boolean> ENABLE_VIDEO_LIVE_INTIMATE_LINKMIC;
    public static final SettingKey<Boolean> FANS_CLUB_PANEL_FILTER_ENABLE;
    public static final SettingKey<String> FANS_GROUP_RANK_LIST_URL;
    public static final SettingKey<C1626840sKN> GIFT_ACTIVITY_ANIMATION_CONFIG;
    public static final SettingKey<Boolean> GIFT_PANEL_VERTICAL_SCROLL;
    public static final SettingKey<Boolean> GIFT_TRAY_HAS_UNIFORM_BACKGROUND_COLOR;
    public static final SettingKey<C1613760rzH> HW_LAYER_CONFIG;
    public static final SettingKey<String[]> INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT;
    public static final SettingKey<String[]> INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT_COMMON;
    public static final SettingKey<Integer> INTERACT_ANCHOR_OPT_GROUP;
    public static final SettingKey<Integer> INTERACT_AUDIENCE_OPT_GROUP;
    public static final SettingKey<String[]> INTERACT_FRAGMENT_PERMISSION_GUARANTOR_CHECK_CONTENT;
    public static final SettingKey<Boolean> IS_LOAD_GIFT_RESOURCE_AFTER_FIRST_FRAME;
    public static final SettingKey<C1646850sqe> LAZY_MATCH_LOAD_BEHAVIOR;
    public static final SettingKey<Boolean> LIVE_ADMIN_BARRAGE_WEAKEN;
    public static final SettingKey<Boolean> LIVE_ADMIN_PAY_HINT_SIMPLIFY;
    public static final SettingKey<C19611211hL> LIVE_AI_GAME_CONFIG_FOR_BUSINESS;
    public static final SettingKey<Boolean> LIVE_ALOG_OPT_SWITCH;
    public static final SettingKey<String> LIVE_ANCHOR_CARD_LIST;
    public static final SettingKey<Boolean> LIVE_ANCHOR_CLARITY_1080_OPEN;
    public static final SettingKey<Boolean> LIVE_ANCHOR_CONTOUR_ENABLE;
    public static final SettingKey<Integer> LIVE_ANCHOR_DNS_OPT_METHOD;
    public static final SettingKey<Boolean> LIVE_ANCHOR_ENABLE_ANNOUNCEMENT_HIGHLIGHT;
    public static final SettingKey<String> LIVE_ANCHOR_FAKE_WELCOME_TITLE;
    public static final SettingKey<Boolean> LIVE_ANCHOR_LINK_ENABLE;
    public static final SettingKey<Long> LIVE_ANCHOR_MAX_DELAY_CLOSE_ROOM;
    public static final SettingKey<String> LIVE_ANCHOR_REPORT_URL;
    public static final SettingKey<Integer> LIVE_ANIMATED_GIFT_BUTTON_CONFIG;
    public static final SettingKey<Boolean> LIVE_AUDIENCE_CONTOUR_ENABLE;
    public static final SettingKey<Boolean> LIVE_AUDIENCE_ENABLE_ANNOUNCEMENT_HIGHLIGHT;
    public static final SettingKey<Integer> LIVE_AUDIENCE_INCOME_DISMISS;
    public static final SettingKey<Boolean> LIVE_AUDIENCE_KICK_OUT_FILTER;
    public static final SettingKey<C958650awe> LIVE_AUDIENCE_LIST_NEW_RIGHTS_CONFIG;
    public static final SettingKey<C1948007dL> LIVE_AUDIENCE_RESOLUTION_STALLMONITOR;
    public static final SettingKey<String> LIVE_AUDIO_INTERACT_AVATAR_EFFECT;
    public static final SettingKey<LiveAudioBgConfig> LIVE_AUDIO_LIVE_BG;
    public static final SettingKey<Boolean> LIVE_AUDIO_LIVE_ENABLE;
    public static final SettingKey<Integer> LIVE_AUDIO_SCENE_KTV_ENABLED;
    public static final SettingKey<C1647030sqw> LIVE_AUDIO_SUPPORT_PK;
    public static final SettingKey<Boolean> LIVE_AVATAR_BORDER_DRESS_ENABLE;
    public static final SettingKey<LiveBackgroundOptConfig> LIVE_BACKGROUND_SWITCH;
    public static final SettingKey<Boolean> LIVE_BIG_PARTY_ENABLE;
    public static final SettingKey<Boolean> LIVE_BROADCAST_AUDIO_FLOAT_WINDOW;
    public static final SettingKey<Boolean> LIVE_BROADCAST_PAUSE_ENABLE;
    public static final SettingKey<Boolean> LIVE_BUNDLE_OPT_SWITCH;
    public static final SettingKey<C1785706sG> LIVE_BYTE_CAST_CONFIG;
    public static final SettingKey<Boolean> LIVE_BYTE_CAST_XSG_DANMAKU;
    public static final SettingKey<Integer> LIVE_CARD_AND_SHOPPING_CART;
    public static final SettingKey<Boolean> LIVE_CARNIVAL_ENABLE;
    public static final SettingKey<LiveCertificationModel> LIVE_CERTIFICATION_SETTING_DIC;
    public static final SettingKey<Integer> LIVE_CHALLENGE_DETAIL_OPTIMIZE;
    public static final SettingKey<Integer> LIVE_CHECK_PLAYER_STATUS_COUNT;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_ENABLE_FLING_EXIT;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_ENABLE_INTRO_CARD;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_ENABLE_TOOLBAR_ICON;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_ENABLE_ZOOM;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_FULL_DIALOG;
    public static final SettingKey<Integer> LIVE_CLEAR_SCREEN_FUNCTION_OPTIMIZE;
    public static final SettingKey<Boolean> LIVE_CLOUD_GAME_INDIVIDUAL_CONTROL_AUDIO;
    public static final SettingKey<Boolean> LIVE_COLLECT_PB_REQUEST_PATH;
    public static final SettingKey<Boolean> LIVE_COMBINE_RECORD_ENTRANCE_ANCHOR;
    public static final SettingKey<Boolean> LIVE_COMBINE_RECORD_ENTRANCE_AUDIENCE;
    public static final SettingKey<Boolean> LIVE_COMMENT_KTV_AND_TALK_ROOM_OPTIMIZE;
    public static final SettingKey<Integer> LIVE_COMMENT_NEW_STYLE_ANCHOR;
    public static final SettingKey<Integer> LIVE_COMMENT_NEW_STYLE_USER;
    public static final SettingKey<Integer> LIVE_COMMENT_OPERATE_COPY_ACTION;
    public static final SettingKey<Boolean> LIVE_COMMENT_PIN_ENTRANCE_POPUP;
    public static final SettingKey<String> LIVE_COMMENT_REPORT_URL;
    public static final SettingKey<Integer> LIVE_COMMENT_SCROLL_INTERACTION;
    public static final SettingKey<Boolean> LIVE_COMMERCE_COUPON_LIST_LYNX;
    public static final SettingKey<Boolean> LIVE_COMMERCE_COUPON_USE_LYNX;
    public static final SettingKey<Integer> LIVE_COMMERCE_D_LIVE_ROOM_SHOPPING_CART;
    public static final SettingKey<Long> LIVE_COMMERCE_D_LIVE_ROOM_SHOP_VIEW_SHOW_TIME;
    public static final SettingKey<Boolean> LIVE_COMMERCE_PROMOTION_STYLE;
    public static final SettingKey<Integer> LIVE_COMMERCE_ROOM_GIFT;
    public static final SettingKey<Integer> LIVE_COMMERCE_SAAS_ANCHOR_ENTRY_SHOULD_HIDE;
    public static final SettingKey<Boolean> LIVE_COMMERCE_SKU_SHOW_SECKILL;
    public static final SettingKey<Boolean> LIVE_COMMERCE_WINDOW_INSIDE_ENABLE;
    public static final SettingKey<C1436030nMc> LIVE_COMMODITY_NO_FILTER_CONFIG;
    public static final SettingKey<Boolean> LIVE_COMMON_MINOR_INTERCEPT;
    public static final SettingKey<Boolean> LIVE_CONTOUR_CAN_DRAW_EDGE;
    public static final SettingKey<Boolean> LIVE_CONTOUR_EDGE_GRADIENT_ENABLE;
    public static final SettingKey<Boolean> LIVE_COOPERATION_PARTNER_DOWNLOAD_PROGRESS;
    public static final SettingKey<C1647000sqt> LIVE_COOPERATION_PARTNER_ENTRANCE_EFFECT_CONFIG;
    public static final SettingKey<Boolean> LIVE_COOPERATION_PARTNER_ENTRANCE_OPTIMIZE;
    public static final SettingKey<Boolean> LIVE_COOPERATION_PARTNER_XINGTU_MERGE_HANDLE_IM;
    public static final SettingKey<Long> LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_FPS;
    public static final SettingKey<Boolean> LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_TASK_ENABLE;
    public static final SettingKey<Boolean> LIVE_CUSTOM_RECHARGE_ENABLE;
    public static final SettingKey<Integer> LIVE_DEGRADE_CAPTURE_FRAME;
    public static final SettingKey<String> LIVE_DIAMOND_EXCHANGE_URL;
    public static final SettingKey<Integer> LIVE_DIGG_ANIM_WEAKEN_STYLE;
    public static final SettingKey<Boolean> LIVE_DISABLE_HOST_STATUS_BAR_CONTROL;
    public static final SettingKey<Boolean> LIVE_DISABLE_WEBVIEW_FILE_URI;
    public static final SettingKey<Integer> LIVE_DOODLE_TEMPLATE_ENABLE;
    public static final SettingKey<Boolean> LIVE_DOUYIN_ENABLE_FIRST_CHARGE_V2;
    public static final SettingKey<Boolean> LIVE_DOUYIN_NEW_SHOPPING_CART_ICON;
    public static final SettingKey<Map<String, String>> LIVE_DYNAMIC_DETAIL_LYNX_CONFIG;
    public static final SettingKey<Integer> LIVE_EC_PROMOTIONS_OPT;
    public static final SettingKey<Long> LIVE_EC_SHOP_CART_LOOP_TIME;
    public static final SettingKey<Long> LIVE_EC_SHOP_VIEW_DELAY_TIME;
    public static final SettingKey<Long> LIVE_EC_SHOP_VIEW_SHOW_TIME;
    public static final SettingKey<Boolean> LIVE_ENABLE_ANCHOR_RECORD;
    public static final SettingKey<Boolean> LIVE_ENABLE_APPEND_COMMON_FOR_LOGV3;
    public static final SettingKey<Boolean> LIVE_ENABLE_ASYNC_PRE_LAYOUT;
    public static final SettingKey<Boolean> LIVE_ENABLE_AUDIO_COMMENT;
    public static final SettingKey<Boolean> LIVE_ENABLE_BACK_SAME_ROOM_ID;
    public static final SettingKey<Integer> LIVE_ENABLE_DISLIKE;
    public static final SettingKey<Boolean> LIVE_ENABLE_DRAW_BACK_TO_PRE_ROOM;
    public static final SettingKey<Boolean> LIVE_ENABLE_FILTER_CNY_MESSAGE;
    public static final SettingKey<Boolean> LIVE_ENABLE_FORCE_CLEAR_AUTH;
    public static final SettingKey<C937360aOJ> LIVE_ENABLE_GC_INHIBITION;
    public static final SettingKey<Boolean> LIVE_ENABLE_INCREASE_DYNAMIC_SPACE;
    public static final SettingKey<Boolean> LIVE_ENABLE_INFRASTRUCTURE_MODULE_SDK_SWITCH;
    public static final SettingKey<Boolean> LIVE_ENABLE_INTERRES_DOWNLOAD;
    public static final SettingKey<Boolean> LIVE_ENABLE_LOAD_HISTORY_V2;
    public static final SettingKey<Boolean> LIVE_ENABLE_MATCH_CUSTOM_MORE_LIVE_PANEL;
    public static final SettingKey<Boolean> LIVE_ENABLE_MATCH_MSG;
    public static final SettingKey<Boolean> LIVE_ENABLE_MERGE_DRAWER_VIEW_VISIABLE;
    public static final SettingKey<Boolean> LIVE_ENABLE_MULTI_PK_AUDIENCE_ENHANCEMENT;
    public static final SettingKey<Boolean> LIVE_ENABLE_MULTI_TAB_SELECTION_VIEW;
    public static final SettingKey<Boolean> LIVE_ENABLE_NEW_TYPE_IMG_DOWNLOAD;
    public static final SettingKey<Boolean> LIVE_ENABLE_OPTIMIZE_GIFT_PANEL;
    public static final SettingKey<Boolean> LIVE_ENABLE_PK_ANCHOR_PANEL;
    public static final SettingKey<Boolean> LIVE_ENABLE_PORTRAIT_SCREENSHOT;
    public static final SettingKey<Boolean> LIVE_ENABLE_PRE_LIVE_SHARE;
    public static final SettingKey<Boolean> LIVE_ENABLE_PROFILE_HEIGHT;
    public static final SettingKey<Boolean> LIVE_ENABLE_PROFILE_OWNER_CENTER;
    public static final SettingKey<Boolean> LIVE_ENABLE_PROFILE_SETTING;
    public static final SettingKey<Boolean> LIVE_ENABLE_PROFILE_SHOP;
    public static final SettingKey<Boolean> LIVE_ENABLE_PROFILE_TOP_BG_HEIGHT;
    public static final SettingKey<Boolean> LIVE_ENABLE_REPLACE_LOTTIE_WITH_WEBP;
    public static final SettingKey<Boolean> LIVE_ENABLE_SAVE_RECORD_MEDIA_STORE;
    public static final SettingKey<Boolean> LIVE_ENABLE_SCOPE_MODULES;
    public static final SettingKey<Boolean> LIVE_ENABLE_SERVER_CONTROL_MESSAGE;
    public static final SettingKey<Boolean> LIVE_ENABLE_SERVER_CONTROL_MESSAGE_VS;
    public static final SettingKey<Boolean> LIVE_ENABLE_SERVER_CONTROL_MSEQ_USERS;
    public static final SettingKey<Boolean> LIVE_ENABLE_STOP_PLAYER_AFTER_LOSS_AUDIO_FOCUS;
    public static final SettingKey<Boolean> LIVE_ENABLE_STRATEGY_SDK;
    public static final SettingKey<Boolean> LIVE_ENABLE_SURFACEVIEW_ATTACH_FIX;
    public static final SettingKey<Boolean> LIVE_ENABLE_THREE_USER_SEQ_LIST;
    public static final SettingKey<Integer> LIVE_ENABLE_TIMOR_NEW_EXPLAIN_CARD;
    public static final SettingKey<Integer> LIVE_ENABLE_TT_CAPTURE;
    public static final SettingKey<Boolean> LIVE_ENABLE_VIDEO_TALK_INTEGRATION_ICON_LOW_PRIORITY;
    public static final SettingKey<Boolean> LIVE_ENABLE_VOICE_TO_TEXT;
    public static final SettingKey<Boolean> LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_ANCHOR;
    public static final SettingKey<Boolean> LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_BANNER;
    public static final SettingKey<Boolean> LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_PCU;
    public static final SettingKey<Boolean> LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_SHORTTOUCH;
    public static final SettingKey<Boolean> LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_TOPIC;
    public static final SettingKey<C1005430cA6> LIVE_ENTERTAINMENT_CENTER_CONFIG;
    public static final SettingKey<Integer> LIVE_ENTER_HIGH_LEVEL_REFACT_SWITCHER;
    public static final SettingKey<Boolean> LIVE_FANSCLUB_GIFTPANEL_INCENTIVE_GUIDE;
    public static final SettingKey<Boolean> LIVE_FANS_COUNT_FORMAT_ENABLE;
    public static final SettingKey<String> LIVE_FANS_GROUP_ANCHOR_URL;
    public static final SettingKey<String> LIVE_FANS_GROUP_URL;
    public static final SettingKey<String> LIVE_FANS_LIGHT_PAGE_URL;
    public static final SettingKey<Boolean> LIVE_FEATURE_CONFIG_ENABLE;
    public static final SettingKey<List<C371801Pt>> LIVE_FEED_PANGLE_ARG_CONFIGS;
    public static final SettingKey<Integer> LIVE_FEED_STREAM_SURFACE_RENDER;
    public static final SettingKey<Boolean> LIVE_FEED_STREAM_SURFACE_RENDER_SUPPORT_RTS;
    public static final SettingKey<Boolean> LIVE_FIT_BIG_FONT_ENABLE;
    public static final SettingKey<Boolean> LIVE_FLOAT_WINDOW_GRANTED_STYLE;
    public static final SettingKey<Integer> LIVE_FLOAT_WINDOW_GUIDE_TYPE;
    public static final SettingKey<Boolean> LIVE_FLOAT_WINDOW_INSIDE_ENABLE;
    public static final SettingKey<Boolean> LIVE_FLOAT_WINDOW_OUTSIDE_ENABLE;
    public static final SettingKey<Integer> LIVE_FOLLOW_ANIMATOR_MOCK;
    public static final SettingKey<Boolean> LIVE_FOLLOW_APPEND_RECO;
    public static final SettingKey<C1646830sqc> LIVE_FOLLOW_APPEND_RECO_NEW_CONFIG;
    public static final SettingKey<Integer> LIVE_FOLLOW_MOVE_DOWN;
    public static final SettingKey<Boolean> LIVE_FORCE_STOP_IN_BACKGROUND;
    public static final SettingKey<Boolean> LIVE_GAMECP_DOWNLOAD_DISGUISED_PROGRESS_ENABLE;
    public static final SettingKey<String> LIVE_GAME_ANCHOR_PROMOTE_DATA_INFO_SCHEMA;
    public static final SettingKey<String> LIVE_GAME_CENTER_DOWNLOAD_SETTING_CONFIG;
    public static final SettingKey<Boolean> LIVE_GAME_COMMENT_INSTALL_CHECK_CONFIG;
    public static final SettingKey<Integer> LIVE_GAME_DOWNLOADED_ANIMATION_ENABLE;
    public static final SettingKey<C060K> LIVE_GAME_DOWNLOAD_MSG_CONFIG;
    public static final SettingKey<Boolean> LIVE_GAME_ORDER_WIFI_AUTO_DOWNLOAD;
    public static final SettingKey<Integer> LIVE_GAME_PAD_CARD_ANIMATION_V2;
    public static final SettingKey<Boolean> LIVE_GAME_PROMOTE_ADD_PLAYER_LIST_ENABLE;
    public static final SettingKey<C1646940sqn> LIVE_GAME_PROMOTE_CARD_ANIMATION_V2_CONFIG;
    public static final SettingKey<Integer> LIVE_GAME_PROMOTE_CARD_TIMER_CONFIG;
    public static final SettingKey<C09W9> LIVE_GAME_PROMOTE_CARD_TIMER_DEBUG_CONFIG;
    public static final SettingKey<Boolean> LIVE_GAME_PROMOTE_CENTER_AD_ID_CONFIG;
    public static final SettingKey<C060G> LIVE_GAME_PROMOTE_CONFIG;
    public static final SettingKey<Integer> LIVE_GAME_PROMOTE_DETAIL_STYLE_CONFIG;
    public static final SettingKey<Boolean> LIVE_GAME_PROMOTE_DOWNLOAD_INFO_CONFIG;
    public static final SettingKey<String> LIVE_GAME_PROMOTE_DOWNLOAD_SETTING_CONFIG;
    public static final SettingKey<Boolean> LIVE_GAME_PROMOTE_DOWNLOAD_TRACE_ID_CONFIG;
    public static final SettingKey<Boolean> LIVE_GAME_PROMOTE_GAME_DETAIL_MERGE;
    public static final SettingKey<C037X> LIVE_GAME_PROMOTE_GECKO_ACTIVATE_CONFIG;
    public static final SettingKey<Integer> LIVE_GAME_PROMOTE_INTRODUCE_CARD_DURATION;
    public static final SettingKey<Boolean> LIVE_GAME_PROMOTE_MONITOR_LINK_CONFIG;
    public static final SettingKey<C1535505t0> LIVE_GAME_PROMOTE_PROP_CONFIG;
    public static final SettingKey<Integer> LIVE_GAME_PROMOTE_PROP_EXP_ENABLE;
    public static final SettingKey<Integer> LIVE_GAME_PROMOTE_RANKLIST_SETTING_ENTRANCE;
    public static final SettingKey<C1535605t1> LIVE_GAME_PROMOTE_RESERVATION_CONFIG;
    public static final SettingKey<Boolean> LIVE_GCP_DETAIL_CLEAN_SCREEN_ENABLE;
    public static final SettingKey<Integer> LIVE_GIFTPANEL_PROPERTY_EXPIRE_REMIND_II;
    public static final SettingKey<C8158030n> LIVE_GIFT_CHAIN_LENTH;
    public static final SettingKey<LiveGiftConsumerRemindConfig> LIVE_GIFT_CONSUME_REMIND_CONFIG;
    public static final SettingKey<Integer> LIVE_GIFT_DIALOG_STYLE;
    public static final SettingKey<Boolean> LIVE_GIFT_DOWNLOAD_BY_PCDN;
    public static final SettingKey<Boolean> LIVE_GIFT_DOWN_COFLICT_OPT;
    public static final SettingKey<Integer> LIVE_GIFT_EFFECT_CONTROL;
    public static final SettingKey<Integer> LIVE_GIFT_EFFECT_PLAY_INTERVAL;
    public static final SettingKey<Boolean> LIVE_GIFT_ENABLE_TRAY_CLICK_LOCATE;
    public static final SettingKey<Boolean> LIVE_GIFT_GIFT_PANE_HEIGHT_FIX;
    public static final SettingKey<Integer> LIVE_GIFT_HOTROOM_OPTIMIZE_SWITCH;
    public static final SettingKey<Boolean> LIVE_GIFT_LABEL_AND_TAB_SCROLL_OPTIMIZE;
    public static final SettingKey<Boolean> LIVE_GIFT_NEW_TRAY_STYLE_ENABLE;
    public static final SettingKey<Boolean> LIVE_GIFT_PANEL_FOLLOW_PAN_ENABLE;
    public static final SettingKey<Integer> LIVE_GIFT_PANEL_SORT_STRATEGY;
    public static final SettingKey<C1640420sgH> LIVE_GIFT_PLAYER_AUTO_RELEASE_SWITCH;
    public static final SettingKey<Integer> LIVE_GIFT_PLAYER_USE_TYPE;
    public static final SettingKey<Boolean> LIVE_GIFT_SAAS_GIFT_PANEL_OPT;
    public static final SettingKey<Integer> LIVE_GIFT_SELECT_AND_DOODLE_SETTING;
    public static final SettingKey<Long> LIVE_GIFT_SHOW_SKIN_ANIMATION_INTERVAL;
    public static final SettingKey<Boolean> LIVE_GIFT_TRAY_DURATION_OPT;
    public static final SettingKey<Integer> LIVE_GIFT_TRAY_QUEUE_LENGTH;
    public static final SettingKey<Integer> LIVE_GIFT_TTPLAYER_USE_HARDCORE;
    public static final SettingKey<Map<String, Object>> LIVE_GM_NEW_TRACK_CONFIG;
    public static final SettingKey<String> LIVE_GROUP_TOOLBAR_ADMIN_SECOND_REDDOT;
    public static final SettingKey<String> LIVE_GROUP_TOOLBAR_RED_DOT_SETTING;
    public static final SettingKey<Boolean> LIVE_GUESS_DRAW_SEI_OPEN;
    public static final SettingKey<Integer> LIVE_HARDWARD_DECODE_BYTEVC1_ENABLE;
    public static final SettingKey<Integer> LIVE_HARDWARD_DECODE_H264_ENABLE;
    public static final SettingKey<Boolean> LIVE_HISTORY_FIRST_FETCH_SWAP_ENABLE;
    public static final SettingKey<Boolean> LIVE_HISTORY_LOAD_MORE_FROM_SERVER;
    public static final SettingKey<Boolean> LIVE_HONOR_LEVEL_LYNX_ENABLE;
    public static final SettingKey<Boolean> LIVE_HOTMSG_ENABLE_DUPLICATE;
    public static final SettingKey<Boolean> LIVE_HOTSOON_FOLLOW_GUIDE_NEW_STYLE;
    public static final SettingKey<C1647020sqv> LIVE_HOT_MESSAGE_QUICK_COMMENT_CONFIG;
    public static final SettingKey<Boolean> LIVE_INTERACT_DOUBLE_BALL_GAME_SHOW_ENABLE;
    public static final SettingKey<Boolean> LIVE_INTERACT_EMOJI_DISABLE;
    public static final SettingKey<Boolean> LIVE_IS_LOAD_GIFT_AFTER_FEED_END;
    public static final SettingKey<Boolean> LIVE_JUST_AUDIO_NOTIFICATION_ENABLE;
    public static final SettingKey<Boolean> LIVE_KTV_LINK_CONTRADICTION_DISABLE;
    public static final SettingKey<Boolean> LIVE_LANDSCAPE_OFFICIAL_BARRAGE_ENABLE;
    public static final SettingKey<Integer> LIVE_LANDSCAPE_PUBLIC_SCREEN_STYLE;
    public static final SettingKey<Integer> LIVE_LANDSCAPE_SHOW_NEW_LAYOUT;
    public static final SettingKey<Integer> LIVE_LANDSCAPE_USE_ZDANMAKU;
    public static final SettingKey<String> LIVE_LAST_PK_RESULT_DETAILS_LYNX_URL;
    public static final SettingKey<Boolean> LIVE_LINKMIC_AUDIENCE_EXCLUSIVELOGIC_OPT_ENABLED;
    public static final SettingKey<Integer> LIVE_LINKMIC_VOICE_WAVE_ENHANCE_STYLE;
    public static final SettingKey<Boolean> LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE;
    public static final SettingKey<C1646730sqS> LIVE_MATCH_ATMOSPHERE_DEGRADE_CONFIG;
    public static final SettingKey<C1609760rsp> LIVE_MATCH_MESSAGE_CONFIG;
    public static final SettingKey<Integer> LIVE_MATCH_VIDEO_LAYOUT_OPTIMIZE_VALUE;
    public static final SettingKey<Integer> LIVE_MESSAGELIST_HEIGHT_MULTI_LINKER_OPT_NEW_ANCHOR_STYLE;
    public static final SettingKey<Integer> LIVE_MESSAGELIST_HEIGHT_MULTI_LINKER_OPT_NEW_AUDIENCE_STYLE;
    public static final SettingKey<Integer> LIVE_MESSAGELIST_HEIGHT_MULTI_PK_OPT_NEW_ANCHOR_STYLE;
    public static final SettingKey<Integer> LIVE_MESSAGELIST_HEIGHT_MULTI_PK_OPT_NEW_AUDIENCE_SYTLE;
    public static final SettingKey<Boolean> LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS;
    public static final SettingKey<Integer> LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION;
    public static final SettingKey<Boolean> LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT;
    public static final SettingKey<Integer> LIVE_MESSAGE_QUEUE_MAX_LENGTH;
    public static final SettingKey<Boolean> LIVE_MESSAGE_STREAM_ENABLE;
    public static final SettingKey<C21102217bF> LIVE_MINORS_NOTICE_CONFIG;
    public static final SettingKey<Boolean> LIVE_MORE_DIALOG_ANCHOR_202107;
    public static final SettingKey<Boolean> LIVE_MORE_PANEL_CORNER_MARK_ENABLE;
    public static final SettingKey<C07YF> LIVE_MSG_WINDOW_CARD_CONFIG;
    public static final SettingKey<Long> LIVE_MULTITAB_LYNX_LOAD_DELAY;
    public static final SettingKey<C1646990sqs> LIVE_MULTI_ANCHOR_ICON_OPTIMIZE;
    public static final SettingKey<Boolean> LIVE_MULTI_KTV_NEW_ENTRANCE_STYLE;
    public static final SettingKey<Boolean> LIVE_MULTI_LINKER_AUTO_MATCH_ENABLE;
    public static final SettingKey<Boolean> LIVE_MULTI_LINK_GUEST_PLAYER_VIEW_SEI_UPDATE_TIMEOUT_SWITCH;
    public static final SettingKey<Boolean> LIVE_NET_ADAPTIVE_ENABLE;
    public static final SettingKey<Float> LIVE_NET_ADAPTIVE_HURRY_SPEED;
    public static final SettingKey<Integer> LIVE_NET_ADAPTIVE_HURRY_TIME;
    public static final SettingKey<Float> LIVE_NET_ADAPTIVE_SLOW_SPEED;
    public static final SettingKey<Integer> LIVE_NET_ADAPTIVE_SLOW_TIME;
    public static final SettingKey<Boolean> LIVE_NEW_GIFT_GROUP;
    public static final SettingKey<C17SP> LIVE_OPEN_AUTHORIZE_CONFIG;
    public static final SettingKey<C1470440oG7> LIVE_OPEN_PLATFORM_MICROAPP_SETTINGS;
    public static final SettingKey<Boolean> LIVE_OPTIMIZE_STYLE_SURFACEVIEW;
    public static final SettingKey<Boolean> LIVE_PAGE_SHOW_BANNER;
    public static final SettingKey<Boolean> LIVE_PC_ANCHOR_INTERACT_ADAPT_ENABLE;
    public static final SettingKey<Boolean> LIVE_PC_AUDIENCE_INTERACT_ADAPT_ENABLE;
    public static final SettingKey<Boolean> LIVE_PC_LINK_LANDSCAPE_AUDIENCE_ADAPT_ENABLE;
    public static final SettingKey<Boolean> LIVE_PERFORMANCE_CLOSE_ALL_FPS_TRACER;
    public static final SettingKey<Boolean> LIVE_PERFORMANCE_RELEASE_FPS_TRACER_OPT;
    public static final SettingKey<C21245217yJ> LIVE_PK_ATMOSPHERE_ANIMATION_URLS;
    public static final SettingKey<Boolean> LIVE_PK_ATTRACTION_LABEL_UNIFIED;
    public static final SettingKey<String> LIVE_PK_BG_URL;
    public static final SettingKey<Boolean> LIVE_PK_BO3_ONCEMORE_ENABLE;
    public static final SettingKey<String> LIVE_PK_BOTTOM_BG_URL;
    public static final SettingKey<Integer> LIVE_PK_BRAND_OPT_AUDIENCE;
    public static final SettingKey<Boolean> LIVE_PK_CHECKPERMISSION_BACK;
    public static final SettingKey<String> LIVE_PK_DENOISE_BOTTOM_BG_URL;
    public static final SettingKey<String> LIVE_PK_DENOISE_TOP_BG_URL;
    public static final SettingKey<Boolean> LIVE_PK_ENABLE_FOLLOWED_ONLINE_POPUP;
    public static final SettingKey<Boolean> LIVE_PK_ENABLE_PRECISION_MATCH;
    public static final SettingKey<Boolean> LIVE_PK_INVITE_LIST_PREVIEW_STREAM_ENABLE;
    public static final SettingKey<Boolean> LIVE_PK_MESSAGE_UPDATE_OPT;
    public static final SettingKey<Boolean> LIVE_PK_MODE_CONTOUR_ENABLE;
    public static final SettingKey<Boolean> LIVE_PK_PANEL_PRELOAD_ENABLE;
    public static final SettingKey<Integer> LIVE_PK_PANEL_RECOMMEND_TYPE;
    public static final SettingKey<Integer> LIVE_PK_RANDOM_ENABLE_HIGH_SPEED_MATCH;
    public static final SettingKey<Boolean> LIVE_PK_RECEIVE_PANEL_PREVIEW_STREAM_ENABLE;
    public static final SettingKey<Boolean> LIVE_PK_RIVALS_RECOMMEND_OPT;
    public static final SettingKey<Integer> LIVE_PK_RIVALS_RECOMMEND_OPT_INTERVAL;
    public static final SettingKey<String> LIVE_PK_RULE_URL;
    public static final SettingKey<Integer> LIVE_PK_SCORE_ANIMATION_TIME_THRESHOLD;
    public static final SettingKey<Integer> LIVE_PK_SCORE_REFRESH_INTERVAL;
    public static final SettingKey<Integer> LIVE_PK_STREAM_MIN_TOPMARGIN;
    public static final SettingKey<Boolean> LIVE_PK_STREAM_SIZE_OPT_ENABLE;
    public static final SettingKey<C944900aaT> LIVE_PK_SUPPORT_ATMOSPHERE;
    public static final SettingKey<Integer> LIVE_PK_TOOLBAR_RED_DOT_SETTING;
    public static final SettingKey<String> LIVE_PK_TOP_BG_URL;
    public static final SettingKey<Integer> LIVE_PORTRAIT_USE_ZDANMAKU;
    public static final SettingKey<Boolean> LIVE_PREVIEW_ADD_STICKER_PANEL;
    public static final SettingKey<Boolean> LIVE_PREVIEW_ENABLE_SR;
    public static final SettingKey<Boolean> LIVE_PREVIEW_SURFACE_RENDER;
    public static final SettingKey<Boolean> LIVE_PRIVILEGE_BARRAGE;
    public static final SettingKey<Integer> LIVE_PRIVILEGE_DANMAKU_EMOJI_LIMIT;
    public static final SettingKey<Integer> LIVE_PROFILE_MANAGE_DIALOG_STYLE;
    public static final SettingKey<C1587270rIY> LIVE_PUBLIC_SCREEN_AND_GESTURE_CONFLICT;
    public static final SettingKey<C1646520sq7> LIVE_PUBLIC_SCREEN_AUDIENCE_DYNAMIC_SPEED_CONFIG;
    public static final SettingKey<String> LIVE_PUBLIC_SCREEN_AUDIENCE_DYNAMIC_SPEED_STRATEGY;
    public static final SettingKey<Boolean> LIVE_PUBLIC_SCREEN_HISTORY_MSG_OPT;
    public static final SettingKey<C1647050sqy> LIVE_PUBLIC_SCREEN_LOAD_MORE_CONFIG;
    public static final SettingKey<Boolean> LIVE_PUBLIC_SCREEN_RENDER_ENGINE_NINE_PATCH_OPT;
    public static final SettingKey<Integer> LIVE_PUSH_PERMISSION_GUIDE_FREQ_SECONDS;
    public static final SettingKey<Integer> LIVE_QUICK_COMMENT_DELAY;
    public static final SettingKey<Boolean> LIVE_QUICK_COMMENT_ENABLE;
    public static final SettingKey<Boolean> LIVE_RADIO_INTERACT_ENABLE;
    public static final SettingKey<C1646880sqh> LIVE_RANK_ANCHOR_CONFIG;
    public static final SettingKey<C1646870sqg> LIVE_RANK_CONFIG;
    public static final SettingKey<Integer> LIVE_RECHARGE_DIALOG_TYPE;
    public static final SettingKey<Boolean> LIVE_REPLAY_SHARE_VIEW_ENABLE;
    public static final SettingKey<Boolean> LIVE_REPLAY_VS_DYNAMIC_GIFT_ICON_ENABLE;
    public static final SettingKey<Boolean> LIVE_REVENUE_AUTO_OPEN_PROFILE_CARD;
    public static final SettingKey<Integer> LIVE_ROOM_CHARGE_TYPE;
    public static final SettingKey<List<Object>> LIVE_ROOM_GUIDE_CONFIG;
    public static final SettingKey<Integer> LIVE_ROOM_INTRO_MESSAGE_STYLE;
    public static final SettingKey<Boolean> LIVE_SAAS_CELLULAR_OPT_ENABLE;
    public static final SettingKey<Boolean> LIVE_SAAS_DIAMOND_EXCHANGE_ENABLE;
    public static final SettingKey<Boolean> LIVE_SAAS_FIX_ACTIVITY_ORIENTATION;
    public static final SettingKey<String> LIVE_SAAS_MINOR_REFUND_URL;
    public static final SettingKey<Boolean> LIVE_SAME_CITY_TEXT_BADGE_STATE;
    public static final SettingKey<String> LIVE_SCHEMA_ANCHOR_CENTER;
    public static final SettingKey<Boolean> LIVE_SCHEMA_ENTER_ROOM_PRE_PULL_SWITCH;
    public static final SettingKey<Boolean> LIVE_SCREEN_SHOT_RECORD_ENABLE;
    public static final SettingKey<Integer> LIVE_SDK_FAST_OPEN_DISABLE;
    public static final SettingKey<Boolean> LIVE_SDK_NEW_EFFECT_PLAYER;
    public static final SettingKey<Integer> LIVE_SDK_NTP_ENABLE;
    public static final SettingKey<Integer> LIVE_SEI_LOG_FREQUENCY;
    public static final SettingKey<Boolean> LIVE_SELF_MESSGAGE_IDENTITY_LABLE_ENABLE;
    public static final SettingKey<Boolean> LIVE_SHORT_TOUCH_ACCESSIBILITY;
    public static final SettingKey<Long> LIVE_SHORT_TOUCH_BIGCARD_TIME_OUT;
    public static final SettingKey<Map<Integer, String>> LIVE_SHORT_TOUCH_CONTENT_DESC;
    public static final SettingKey<Boolean> LIVE_SHORT_TOUCH_LYNX_NEW_INIT_STYLE;
    public static final SettingKey<Boolean> LIVE_SHORT_TOUCH_QUEUE_EXPAND_ANIMATION;
    public static final SettingKey<Boolean> LIVE_SHOW_COMMERCE_BULLET_SCREEN;
    public static final SettingKey<Boolean> LIVE_SMALL_GIFT_VIEW_MOVE_DOWN;
    public static final SettingKey<C1646920sql> LIVE_SMALL_GIFT_VIEW_SINGLE_CHANNRL;
    public static final SettingKey<Boolean> LIVE_STATUS_BAR_FIX_CONFIG;
    public static final SettingKey<Integer> LIVE_STICKER_GIFT_EFFECT_PLAY_INTERVAL;
    public static final SettingKey<C1646930sqm> LIVE_STOCK_OF_FOLLOW_FREQ;
    public static final SettingKey<Boolean> LIVE_STOCK_OF_FOLLOW_SHOW;
    public static final SettingKey<Boolean> LIVE_STREAM_OPT_ENABLE;
    public static final SettingKey<C04O8> LIVE_STREAM_SURFACE_RENDER_CONFIG;
    public static final SettingKey<C2273001DrD> LIVE_SUMMER_CONFIG;
    public static final SettingKey<Boolean> LIVE_SUPPORT_BROADCAST_SHARE_OPERATION;
    public static final SettingKey<Boolean> LIVE_SUPPORT_SHARE_OPERATION;
    public static final SettingKey<Boolean> LIVE_TAB_TEXT_COLOR_BUGFIX;
    public static final SettingKey<Boolean> LIVE_TELEPROMPTER_ENABLED;
    public static final SettingKey<Integer> LIVE_TEXT_MESSAGE_INVALIDATE_VALUE;
    public static final SettingKey<Integer> LIVE_TEXT_MSG_AREA_ADAPTER_ADAPTER;
    public static final SettingKey<List<String>> LIVE_THEME_LIGHT_ALLOW_LIST;
    public static final SettingKey<Boolean> LIVE_TOOLBAR_ANIMATION_NEW_CONTROL;
    public static final SettingKey<Boolean> LIVE_TOOLBAR_COMMERCE_CONSTRAINT_ENABLE;
    public static final SettingKey<Boolean> LIVE_TOOLBAR_FAKE_CART_ENABLE;
    public static final SettingKey<Boolean> LIVE_TOOLBAR_PRELOAD_CARD_ENABLE;
    public static final SettingKey<String> LIVE_TOOLBAR_RECHARGE_RECORD_URL;
    public static final SettingKey<Boolean> LIVE_TOOLBAR_VS_HIDE_FAST_GIFT;
    public static final SettingKey<C1647040sqx> LIVE_TOOL_BAR_MORE_OPT;
    public static final SettingKey<Boolean> LIVE_TRIAL_BROADCAST_ENABLE;
    public static final SettingKey<String> LIVE_TRIAL_MOCK_LIST;
    public static final SettingKey<String> LIVE_TRIAL_VERIFY_SCHEMA;
    public static final SettingKey<Boolean> LIVE_USE_DISMISS_ANIMATION;
    public static final SettingKey<Integer> LIVE_USE_NEW_AUDIO_CODEC;
    public static final SettingKey<Boolean> LIVE_VIDEO_TALK_FLOAT_LAYOUT_MIC_ALIGNMENT_OPT;
    public static final SettingKey<Boolean> LIVE_VIDEO_TALK_TOOLBAR_FOLD;
    public static final SettingKey<Boolean> LIVE_VS_EPISODE_DANMU_USE_SURFACEVIEW;
    public static final SettingKey<C1647010squ> LIVE_VS_HYBRIDMORE_LOAD_EXPERIMENT;
    public static final SettingKey<Boolean> LIVE_VS_VIDEO_PAD_PLAYER;
    public static final SettingKey<Boolean> LIVE_VS_VIDEO_PLAYER_USE_SURFACEVIEW;
    public static final SettingKey<Boolean> LIVE_WGAMEX_ENABLE;
    public static final SettingKey<Boolean> LIVE_WIDGET_ASYNC_PRELOAD_ENABLE;
    public static final SettingKey<Boolean> LIVE_WIDGET_SYNC_PRELOAD_ENABLE;
    public static final SettingKey<Boolean> LIVE_WINDOW_PIP_MODE_ENABLE;
    public static final SettingKey<Boolean> LIVE_WINDOW_RESUME_SOUND;
    public static final SettingKey<Boolean> LIVE_WISH_ENTRANCE_ENABLE;
    public static final SettingKey<String> LIVE_WISH_LIST_URL;
    public static final SettingKey<Boolean> LIVE_YU_E_JIAO_YAN;
    public static final SettingKey<Boolean> Live_VS_RESET_VIDEO_BOTTOM_FOR_VERTICAL;
    public static final SettingKey<Boolean> MATCH_ROOM_DIGG_A11Y_ENABLE;
    public static final SettingKey<String> MATCH_ROOM_FOLLOW_EFFECT;
    public static final SettingKey<Boolean> MATCH_ROOM_INTERCEPT_CHAT_TAB;
    public static final SettingKey<Boolean> MATCH_ROOM_PARENT_NOT_INTERCEPT_VERTICAL_EVENT;
    public static final SettingKey<Boolean> MATCH_ROOM_TAB_ENABLE_CLEAR_SCREEN;
    public static final SettingKey<Boolean> MATCH_ROOM_TITLE_IMAGE_OPT;
    public static final SettingKey<C1646570sqC> MATCH_ROOM_TOOLBAR_CONFIG;
    public static final SettingKey<C1646840sqd> MIC_ROOM_OFFICIAL_INFO;
    public static final SettingKey<Boolean> MULTI_ANCHOR_PK_ENABLE_V2;
    public static final SettingKey<List<String>> MULTI_LINK_BASE_COMMON_WINDOW_SUPPORT_VIDEO_POSITION_EXT_INFO;
    public static final SettingKey<String> OFFICIAL_TASK_PACKET_URL;
    public static final SettingKey<Integer> OPEN_SDK_LITE_AUTH_MODE;
    public static final SettingKey<Integer> OPEN_SDK_LITE_AUTH_SHOW_TIME;
    public static final SettingKey<Boolean> PK_FEEDBACK_ANABLE;
    public static final SettingKey<Boolean> PK_FEEDBACK_ENABLE;
    public static final SettingKey<Boolean> PK_SWITCH_ENABLE;
    public static final SettingKey<PlayerConfig> PLAYER_CONFIG;
    public static final SettingKey<PlayerModularizationConfig> PLAYER_MODULARIZATION_CONFIG;
    public static final SettingKey<PlayerSpmLoggerConfig> PLAYER_SPM_LOGGER;
    public static final SettingKey<Boolean> PRELOAD_COMMERCE_FLOAT_WINDOW_VIEW;
    public static final SettingKey<Integer> REPORT_ANCHOR_TYPE;
    public static final SettingKey<Integer> REPORT_COMMENT_TYPE;
    public static final SettingKey<ReportConfig> REPORT_CONFIG;
    public static final SettingKey<String> ROOM_INFO_BANNER_URL;
    public static final SettingKey<Boolean> ROOM_TITLE_AND_ANCHOR_NAME_MARQUEE;
    public static final SettingKey<Boolean> SEND_GIFT_NOTFANS_DIALOG_ISOPEN;
    public static final SettingKey<Integer> SHOP_RANK_ENTRY_TYPE;
    public static final SettingKey<Integer> SHOP_RANK_LIST_SHOW;
    public static final SettingKey<Boolean> SHOP_USE_FAST_WAY;
    public static final SettingKey<Boolean> SHOW_OFFICIAL_CHANNEL;
    public static final SettingKey<Integer> START_LIVE_STYLE;
    public static final SettingKey<Integer> STREAM_HARDWARE_ENCODE;
    public static final SettingKey<String> SUPPORT_GIFT_GROUP_TIPS;
    public static final SettingKey<Boolean> SUPPORT_SURFACE_SMOOTH_ENTER;
    public static final SettingKey<Integer> TRAY_QUEUE_OPTIMIZE_AND_ANIMATION;
    public static final SettingKey<Integer> TRAY_QUEUE_OPTIMIZE_AND_ANIMATION_NEW;
    public static final SettingKey<Boolean> TTLIVE_CHOOSE_GIFT_AREA;
    public static final SettingKey<Boolean> TTLIVE_OPEN_HOOK_LOADER;
    public static final SettingKey<Boolean> TTLIVE_RECHARGE_SHOW_BANNER;
    public static final SettingKey<Boolean> TTLIVE_SHOW_NEWS_GIFT;
    public static final SettingKey<Boolean> TTLIVE_USE_DIRECT_PAY;
    public static final SettingKey<Boolean> USE_MIDDLE_LOGGER;
    public static final SettingKey<Boolean> VCD_ENABLE_ANCHOR_REPORT;
    public static final SettingKey<Integer> VS_DRAWER_STYLE;
    public static final SettingKey<C1646860sqf> VS_SWIPE_UP_AND_DOWN_EXPERIMENT;
    public static final SettingKey<Integer> WATER_MARK_TYPE;
    public static final SettingKey<Boolean> WEBVIEW_LONG_CLICK_SAVE_IMAGE_ENABLE;

    static {
        Object obj;
        Boolean bool = Boolean.TRUE;
        LIVE_ENABLE_STRATEGY_SDK = new SettingKey<>("live_enable_strategy_sdk", "是否开启策略sdk", bool, bool);
        LIVE_GIFT_DOWN_COFLICT_OPT = new SettingKey<>("live_gift_down_coflict_opt", "横屏直播间小托盘下移冲突优化", bool, bool);
        LIVE_MULTI_LINK_GUEST_PLAYER_VIEW_SEI_UPDATE_TIMEOUT_SWITCH = new SettingKey<>("live_multi_link_guest_player_view_sei_update_timeout_switch", "多人场景观众seiVersion更新过期开关", bool, bool);
        LIVE_SHORT_TOUCH_CONTENT_DESC = new SettingKey<>("live_short_touch_content_desc", "native短触无障碍朗读文本", new HashMap(), new HashMap());
        LIVE_ENABLE_PROFILE_HEIGHT = new SettingKey<>("live_enable_profile_height", "是否增高个人资料卡高度", bool, bool, true);
        LIVE_ENABLE_PROFILE_TOP_BG_HEIGHT = new SettingKey<>("live_enable_profile_top_bg_height", "资料卡边框是否可调？", bool, bool, true);
        LIVE_ENABLE_PROFILE_OWNER_CENTER = new SettingKey<>("live_enable_profile_owner_center", "资料卡中是否可展示个人中心", bool, bool, true);
        LIVE_ENABLE_INCREASE_DYNAMIC_SPACE = new SettingKey<>("live_enable_increase_dynamic_space", "兜底开关：资料卡中的动态区是否可以跟随边框高度而变化", bool, bool, true);
        Boolean bool2 = Boolean.FALSE;
        LIVE_FANS_COUNT_FORMAT_ENABLE = new SettingKey<>("live_fans_count_format_enable", "粉丝数格式化开关", bool2, bool2);
        LIVE_AVATAR_BORDER_DRESS_ENABLE = new SettingKey<>("live_avatar_border_dress_enable", "头像框业务使用装扮服务框架", bool, bool);
        LIVE_ENABLE_PROFILE_SETTING = new SettingKey<>("live_enable_profile_setting", "主播自见是否允许展示右上角设置按钮", bool, bool, true);
        LIVE_ENABLE_PROFILE_SHOP = new SettingKey<>("live_enable_profile_shop_component", "是否展示新的shopComponent", bool, bool, true);
        ENABLE_NEW_PROFILE_PANEL_V3 = new SettingKey<>("enable_user_card_v3", "新版个人v3卡片开关", bool, bool, "false:旧个人卡", "true:新个人卡");
        LIVE_COMMENT_OPERATE_COPY_ACTION = new SettingKey<>("live_comment_operate_copy_action", 0, "评论基础copy操作，1：直接复制，2：复制并带入输入栏");
        LIVE_TOOLBAR_COMMERCE_CONSTRAINT_ENABLE = new SettingKey<>("live_toolbar_commerce_constraint_enable", "LiveToolbar电商约束优化开关", bool2, bool2);
        LIVE_TOOLBAR_FAKE_CART_ENABLE = new SettingKey<>("live_toolbar_fake_cart_enable", "小黄车直出开关", bool2, bool2);
        LIVE_TOOLBAR_PRELOAD_CARD_ENABLE = new SettingKey<>("live_toolbar_preload_card_enable", "讲解卡预加载开关", bool2, bool2);
        LIVE_TOOL_BAR_MORE_OPT = new SettingKey<>("live_tool_bar_more_opt", "toolbar更多按钮加载优化", new Object() { // from class: X.0sqx

            @SerializedName("load_high_priority")
            public boolean LIZ;

            @SerializedName("show_time_advance")
            public boolean LIZIZ;
        }, new Object() { // from class: X.0sqx

            @SerializedName("load_high_priority")
            public boolean LIZ;

            @SerializedName("show_time_advance")
            public boolean LIZIZ;
        });
        LIVE_ENABLE_THREE_USER_SEQ_LIST = new SettingKey<>("live_enable_three_user_seq_list", "麦序榜人数减少为3个，本场榜人数处小于10人时不出小人icon", bool, bool);
        LIVE_ENABLE_MATCH_MSG = new SettingKey<>("live_enable_match_msg", "赛事直播间接收赛事消息的端上兜底开关", bool, bool);
        LIVE_ENABLE_INTERRES_DOWNLOAD = new SettingKey<>("live_enable_interres_download", "赛事直播间中通过互动接口下发资源的端上兜底开关", bool, bool);
        LIVE_DIGG_ANIM_WEAKEN_STYLE = new SettingKey<>("live_digg_weakify_style", "点赞动画弱化开关", 13, 13);
        String str = "https://webcast.amemv.com/falcon/webcast_douyin/page/report_live/main/index.html";
        if (LiveFlavorUtils.isDouyin) {
            obj = "https://webcast.amemv.com/falcon/webcast_douyin/page/report_live/main/index.html";
        } else {
            obj = "";
            str = "";
        }
        LIVE_ANCHOR_REPORT_URL = new SettingKey<>("live_anchor_report_url", "中台主播举报页的url", (String) obj, str);
        REPORT_CONFIG = new SettingKey<>("report_config", "客户端举报配置", new ReportConfig(), new ReportConfig());
        LIVE_AUDIENCE_LIST_NEW_RIGHTS_CONFIG = new SettingKey<>("live_audience_list_new_rights_config", "观众列表音浪排名优化（在线观众右上角出问号）", new Object() { // from class: X.0awe

            @SerializedName("enable")
            public boolean LIZ = true;

            @SerializedName("audience_guide_text")
            public String LIZIZ = "送礼达到在线观众音浪TOP10可获得新权益，查看新玩法";

            @SerializedName("anchor_guide_text")
            public String LIZJ = "成为在线观众音浪TOP10可获得新权益，查看新玩法";

            @SerializedName("guide_schema")
            public String LIZLLL = "";
        }, new Object() { // from class: X.0awe

            @SerializedName("enable")
            public boolean LIZ = true;

            @SerializedName("audience_guide_text")
            public String LIZIZ = "送礼达到在线观众音浪TOP10可获得新权益，查看新玩法";

            @SerializedName("anchor_guide_text")
            public String LIZJ = "成为在线观众音浪TOP10可获得新权益，查看新玩法";

            @SerializedName("guide_schema")
            public String LIZLLL = "";
        });
        LIVE_PC_AUDIENCE_INTERACT_ADAPT_ENABLE = new SettingKey<>("live_pc_audience_interact_adapt_enable", "PC伴侣观众连线适配", bool, bool);
        LIVE_PC_LINK_LANDSCAPE_AUDIENCE_ADAPT_ENABLE = new SettingKey<>("live_pc_link_landscape_audience_adapt_enable", "新PC伴侣横屏观众连线支持", bool, bool);
        LIVE_GIFT_EFFECT_CONTROL = new SettingKey<>("live_gift_effect_switch", "直播间礼物特效开关控制 ", 2, 2);
        Live_VS_RESET_VIDEO_BOTTOM_FOR_VERTICAL = new SettingKey<>("live_vs_reset_video_bottom_for_vertical", "节目直播竖版重置video_bottom", bool, bool);
        LIVE_GIFT_ENABLE_TRAY_CLICK_LOCATE = new SettingKey<>("live_gift_enable_tray_click_locate", "是否开启托盘点击定位到礼物", bool, bool);
        LIVE_SAAS_MINOR_REFUND_URL = new SettingKey<>("live_saas_minor_refund_url", "未成年退款url", "sslocal://webcast_webview?type=fullscreen&hide_nav_bar=1&url=https://lf1-cdn-tos.bytescm.com/obj/static/ies/live/webcast_openapi_offline/pages/teen_refund/main/index.html", "sslocal://webcast_webview?type=fullscreen&hide_nav_bar=1&url=https://lf1-cdn-tos.bytescm.com/obj/static/ies/live/webcast_openapi_offline/pages/teen_refund/main/index.html");
        LIVE_NET_ADAPTIVE_ENABLE = new SettingKey<>("live_net_adaptive_enable", bool2, "是否开启网络自适应", "true:开启", "false:不开启");
        LIVE_HARDWARD_DECODE_H264_ENABLE = new SettingKey<>("live_hardware_decode_h264_enable", 0, "264硬解开关", "1:打开", "0:关闭");
        LIVE_PREVIEW_ENABLE_SR = new SettingKey<>("live_sdk_preview_sr_support", "预览流是否支持超分", bool2, bool2);
        LIVE_RANK_CONFIG = new SettingKey<>("live_rank_config", (Class<Object>) C1646870sqg.class, "小时榜相关配置", new C1646870sqg(true), (Object) null);
        LIVE_ENABLE_NEW_TYPE_IMG_DOWNLOAD = new SettingKey<>("live_enable_new_type_img_download", bool, "通过fresco完成重试");
        MATCH_ROOM_FOLLOW_EFFECT = new SettingKey<>("live_match_room_follow_effect", "https://lf9-webcastcdn-tos.douyinstatic.com/obj/live-android/021658129840639fdbddc01002000390000000000000136d6a243.webp", "赛事直播间关注动画");
        GIFT_PANEL_VERTICAL_SCROLL = new SettingKey<>("live_gift_panel_direction", bool2, "礼物面板上下滑动AB");
        LIVE_PREVIEW_SURFACE_RENDER = new SettingKey<>("live_preview_surface_render", "预览流SurfaceView", bool2, bool2);
        SUPPORT_SURFACE_SMOOTH_ENTER = new SettingKey<>("support_surface_smooth_enter", "支持预览流SurfaceView平滑进房", bool2, bool2);
        LIVE_ANIMATED_GIFT_BUTTON_CONFIG = new SettingKey<>("live_animated_gift_button_config", "工具栏礼物按钮动效AB", 2, 2, "0:对照组", "1:静态", "2:动态");
        LIVE_ROOM_CHARGE_TYPE = new SettingKey<>("live_room_charge_type", 1, "充值弹窗 or 跳转页面");
        LIVE_MESSAGE_QUEUE_MAX_LENGTH = new SettingKey<>("live_message_queue_max_length", Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT), "直播间礼物消息队列最大长度", "5:测试长度");
        LIVE_DOUYIN_ENABLE_FIRST_CHARGE_V2 = new SettingKey<>("douyin_first_charge_v2_enable", "抖音首充引导是否用新版", bool, bool);
        LIVE_GIFT_DIALOG_STYLE = new SettingKey<>("live_gift_dialog_style", "礼物面板送礼交互AB", 1, 1, "0:火山样式", "1:抖音样式");
        LIVE_GIFT_PANEL_FOLLOW_PAN_ENABLE = new SettingKey<>("live_gift_panel_follow_pan_enable", "礼物面板支持下拉关闭", bool2, bool2);
        LIVE_RECHARGE_DIALOG_TYPE = new SettingKey<>("live_douyin_recharge_dialog_type", 0, "直播间RechargeDialog弹出方式", "0:native dialog", "1:h5");
        LIVE_CUSTOM_RECHARGE_ENABLE = new SettingKey<>("live_custom_recharge_enable", "是否允许自定义充值", bool, bool);
        LIVE_TOOLBAR_RECHARGE_RECORD_URL = new SettingKey<>("live_toolbar_recharge_record", "充值记录", "sslocal://webcast_webview?hide_nav_bar=1&status_bar_color=white&url=https%3A%2F%2Flf1-cdn-tos.bytescm.com%2Fobj%2Fstatic%2Fies%2Flive%2Fwebcast_openapi_offline%2Fpages%2Fwallet%2Fbill%2Findex.html", "sslocal://webcast_webview?hide_nav_bar=1&status_bar_color=white&url=https%3A%2F%2Flf1-cdn-tos.bytescm.com%2Fobj%2Fstatic%2Fies%2Flive%2Fwebcast_openapi_offline%2Fpages%2Fwallet%2Fbill%2Findex.html");
        LIVE_DOODLE_TEMPLATE_ENABLE = new SettingKey<>("live_doodle_template_enable", "是否支持涂鸦模板, 0线上,1新涂鸦面板,2新面板+涂鸦模板", 2, 2);
        LIVE_GIFT_CHAIN_LENTH = new SettingKey<>("live_gift_chain_length", (Class<Object>) C8158030n.class, (String) null, (Object) null, (Object) null);
        LIVE_HONOR_LEVEL_LYNX_ENABLE = new SettingKey<>("live_honor_level_lynx_enable", "荣誉等级进度条是否迁移lynx", bool, bool);
        LIVE_GIFT_TTPLAYER_USE_HARDCORE = new SettingKey<>("live_gift_ttplayer_use_hardcore", "视频礼物TTPlayer是否开启硬解", 0, 0, "0:不开启", "1:开启");
        IS_LOAD_GIFT_RESOURCE_AFTER_FIRST_FRAME = new SettingKey<>("is_load_gift_resource_after_first_frame", "是否在首帧后再加载礼物资源", bool2, bool2);
        LIVE_GIFT_PLAYER_USE_TYPE = new SettingKey<>("live_gift_player_user_type", "视频礼物播放器降级策略", 0, 0, "0:强制使用TTPlayer", "1:优先使用MediaPlayer,异常自动回退使用TTPlayer", "2:优先使用ExoPlayer,异常自动回退使用TTPlayer", "3:强制优先使用ExoPlayer", "4: 强制使用TTEngine");
        LIVE_GIFT_PLAYER_AUTO_RELEASE_SWITCH = new SettingKey<>("gift_player_auto_release_switch", "礼物播放器自动release开关", new C1640420sgH(), new C1640420sgH());
        SEND_GIFT_NOTFANS_DIALOG_ISOPEN = new SettingKey<>("send_gift_notfans_dialog_isopen", "送粉丝团礼物时非粉丝团成员是否弹起引导加团弹窗", bool, bool);
        LIVE_FANS_GROUP_URL = new SettingKey<>("live_fans_group_url", "抖音火山粉丝团url", "https://lf1-cdn-tos.bytescm.com/obj/static/ies/live/webcast_openapi_offline/pages/fansclub/user_new/full/index.html?height=5000&web_bg_color=%2300000000", "https://lf1-cdn-tos.bytescm.com/obj/static/ies/live/webcast_openapi_offline/pages/fansclub/user_new/full/index.html?height=5000&web_bg_color=%2300000000");
        LIVE_FANS_GROUP_ANCHOR_URL = new SettingKey<>("live_fans_group_anchor_url", "抖音火山主播粉丝团url", "https://webcast.amemv.com/falcon/webcast_douyin/page/fansclub_2020/fansclub_anchor/index.html", "https://webcast.amemv.com/falcon/webcast_douyin/page/fansclub_2020/fansclub_anchor/index.html");
        FANS_CLUB_PANEL_FILTER_ENABLE = new SettingKey<>("fans_club_panel_filter_enable", "粉丝团面板是否需要端上设置宽高等属性", bool2, bool2);
        LIVE_FANS_LIGHT_PAGE_URL = new SettingKey<>("live_fans_light_page_url", "粉丝团自动点亮入口url", "https://webcast.amemv.com/falcon/webcast_douyin/page/fansclub_2020/fansclub_lightup_page/index.html?height=5000&web_bg_color=%2300000000", "https://webcast.amemv.com/falcon/webcast_douyin/page/fansclub_2020/fansclub_lightup_page/index.html?height=5000&web_bg_color=%2300000000");
        LIVE_FANSCLUB_GIFTPANEL_INCENTIVE_GUIDE = new SettingKey<>("enable_fansclub_giftpanel_incentive_guide", "粉丝团tab是否展示新的文案", bool, bool);
        LIVE_TAB_TEXT_COLOR_BUGFIX = new SettingKey<>("live_tab_text_color_bugfix", "解决赛事直播间多tab上文字颜色闪动的兜底开关", bool, bool, true);
        LIVE_GIFT_SELECT_AND_DOODLE_SETTING = new SettingKey<>("live_gift_select_and_doodle_setting", "是否开启礼物默认选中和新版涂鸦, 0:原方案 1:开启默认选中 2:开启新版涂鸦 3:都开启", 3, 3);
        SUPPORT_GIFT_GROUP_TIPS = new SettingKey<>("live_support_gift_group_tips", "不支持成组送礼的礼物tips", "该礼物不支持成组", "该礼物不支持成组");
        LIVE_NEW_GIFT_GROUP = new SettingKey<>("live_new_gift_group", "抖音成组送礼需求AB", bool, bool);
        LIVE_ENTERTAINMENT_CENTER_CONFIG = new SettingKey<>("live_entertainment_center_config", (Class<Object>) C1005430cA6.class, "娱乐中心入口相关配置", (Object) null, (Object) null);
        LIVE_TOOLBAR_VS_HIDE_FAST_GIFT = new SettingKey<>("live_toolbar_vs_hide_fast_gift", "节目直播间隐藏快捷送礼", bool, bool);
        FANS_GROUP_RANK_LIST_URL = new SettingKey<>("fans_group_rank_list_url", "抖音火山粉丝团主榜单页url", "https://s3.bytecdn.cn/ies/live/webcast_lynx_douyin/h5/pages/fansclub/popular_list/now_rank/index.html?isClient=1", "https://s3.bytecdn.cn/ies/live/webcast_lynx_douyin/h5/pages/fansclub/popular_list/now_rank/index.html?isClient=1");
        TTLIVE_USE_DIRECT_PAY = new SettingKey<>("ttlive_use_direct_pay", "是否使用一键支付sdk", bool2, bool2);
        TTLIVE_SHOW_NEWS_GIFT = new SettingKey<>("ttlive_show_news_gift", "是否展示新人礼包icon", bool2, bool2);
        TTLIVE_OPEN_HOOK_LOADER = new SettingKey<>("ttlive_open_hook_loader", "是否调用西瓜宿主代码hook classlaoder", bool2, bool2);
        TTLIVE_RECHARGE_SHOW_BANNER = new SettingKey<>("ttlive_recharge_show_banner", "充值面板是否展示顶部banner", bool2, bool2);
        LIVE_THEME_LIGHT_ALLOW_LIST = new SettingKey<>("live_theme_light_allow_list", new ArrayList(), "直播浅色模式url白名单");
        LIVE_ROOM_INTRO_MESSAGE_STYLE = new SettingKey<>("live_room_intro_message_style", "直播间介绍消息样式", 2, 2);
        LIVE_SDK_NEW_EFFECT_PLAYER = new SettingKey<>("live_sdk_new_effect_player", "特效消息是否采用新优先级队列", bool, bool);
        ENABLE_LIVE_TEXT_SCROLL_OPTIMIZE = new SettingKey<>("enable_live_text_scroll_optimize", "是否开启评论区滑动速度优化", bool, bool);
        ENABLE_LIVE_EMOJI_COMMENT = new SettingKey<>("enable_live_emoji_comment", "是否开启表情评论", bool, bool);
        LIVE_ENABLE_ASYNC_PRE_LAYOUT = new SettingKey<>("live_enable_async_pre_layout", "是否开启富文本异步预测量", bool2, bool2);
        LIVE_TEXT_MSG_AREA_ADAPTER_ADAPTER = new SettingKey<>("live_text_message_area_adapter", "竖屏公屏区高度适配", 1, 1);
        LIVE_COMMENT_NEW_STYLE_USER = new SettingKey<>("live_messagelist_style_v2_audience_type", "公屏消息样式新规范(看播)", 0, 0);
        LIVE_COMMENT_NEW_STYLE_ANCHOR = new SettingKey<>("live_messagelist_style_v2_anchor_type", "公屏消息样式新规范(主播)", 0, 0);
        LIVE_LANDSCAPE_PUBLIC_SCREEN_STYLE = new SettingKey<>("live_landscape_public_screen_style", "横屏公屏区样式", 3, 3);
        LIVE_COMMENT_SCROLL_INTERACTION = new SettingKey<>("audience_message_list_new_interaction", "观众端直播间公屏交互实验，0 是对照 1 是公屏幕不可滑动  2是公平末尾可滑动， 3 是公屏透传事件 ", 2, 2);
        LIVE_ENABLE_FILTER_CNY_MESSAGE = new SettingKey<>("live_enable_filter_cny_message", "CNY直播间观众端是否屏蔽他人的关注、分享、粉丝团、送礼等消息", bool2, bool2);
        LIVE_SEI_LOG_FREQUENCY = new SettingKey<>("live_sei_log_frequency", "sei打点频率", 10, 10);
        LIVE_PK_ATTRACTION_LABEL_UNIFIED = new SettingKey<>("live_pk_attraction_label_unified", "pk相关列表标签后端下发", bool, bool);
        LIVE_PK_BG_URL = new SettingKey<>("live_pk_bg_url", "pk背景图", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_all_bg.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_all_bg.png");
        LIVE_PK_TOP_BG_URL = new SettingKey<>("live_pk_top_bg_url", "pk观众端顶部背景图", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_top_bg.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_top_bg.png");
        LIVE_PK_BOTTOM_BG_URL = new SettingKey<>("live_pk_bottom_bg_url", "pk观众端底部背景图", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_bottom_bg.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_bottom_bg.png");
        LIVE_VIDEO_TALK_TOOLBAR_FOLD = new SettingKey<>("live_video_talk_toolbar_fold", "抖音：电商直接间的情况下，聊天室icon是否收入更多", bool2, bool2);
        LIVE_PK_MESSAGE_UPDATE_OPT = new SettingKey<>("live_pk_message_update_opt", "PK血条更新优化", bool, bool);
        LIVE_PC_ANCHOR_INTERACT_ADAPT_ENABLE = new SettingKey<>("live_pc_anchor_interact_audience_adapt_enable", "PC主播连麦观众端适配", bool, bool);
        LIVE_KTV_LINK_CONTRADICTION_DISABLE = new SettingKey<>("live_ktv_link_contradiction_disable", "是否关闭K歌和连线pk互斥", bool, bool);
        LIVE_LINKMIC_AUDIENCE_EXCLUSIVELOGIC_OPT_ENABLED = new SettingKey<>("live_linkmic_audience_exclusivelogic_opt_enabled", "观众连线和其他玩法兼容", bool, bool);
        LIVE_BIG_PARTY_ENABLE = new SettingKey<>("live_big_party_enable", "是否开启视频直播间聊天室", bool2, bool);
        LIVE_INTERACT_EMOJI_DISABLE = new SettingKey<>("live_interact_emoji_disable", "聊天室是否禁止使用麦上表情", bool2, bool2);
        PK_FEEDBACK_ANABLE = new SettingKey<>("live_pk_feedback_enable", "是否开启PK反馈", bool, bool);
        LIVE_AUDIO_SUPPORT_PK = new SettingKey<>("live_audio_support_pk", new Object() { // from class: X.0sqw

            @SerializedName("is_turn_on")
            public boolean LIZ;

            @SerializedName("enable_automatch")
            public boolean LIZIZ = true;

            @SerializedName("enable_recommend")
            public boolean LIZJ = true;
        }, "语音直播间是否开启PK");
        VCD_ENABLE_ANCHOR_REPORT = new SettingKey<>("vcd_enable_anchor_report", "是否开启VCD主播举报统一化", bool, bool);
        LIVE_COMMENT_REPORT_URL = new SettingKey<>("live_comment_report_url", "中台弹幕评论举报页的url", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/static/ies/live/webcast_openapi_offline/pages/comment_report/index.html", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/static/ies/live/webcast_openapi_offline/pages/comment_report/index.html");
        REPORT_ANCHOR_TYPE = new SettingKey<>("anchor_ab_type", "举报主播AB", 0, 0);
        REPORT_COMMENT_TYPE = new SettingKey<>("comment_ab_type", "举报评论AB", 0, 0);
        LAZY_MATCH_LOAD_BEHAVIOR = new SettingKey<>("live_lazy_load_behavior", "赛事直播间延迟加载", C1646850sqe.LIZ(), C1646850sqe.LIZ());
        LIVE_NET_ADAPTIVE_HURRY_SPEED = new SettingKey<>("live_net_adaptive_hurry_speed", Float.valueOf(1.0f), "网络自适应追帧速度");
        LIVE_NET_ADAPTIVE_HURRY_TIME = new SettingKey<>("live_net_adaptive_hurry_time", Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), "开始追帧缓存阈值");
        LIVE_NET_ADAPTIVE_SLOW_SPEED = new SettingKey<>("live_net_adaptive_slow_speed", Float.valueOf(1.0f), "慢放速度");
        LIVE_NET_ADAPTIVE_SLOW_TIME = new SettingKey<>("live_net_adaptive_slow_time", 0, "慢放阈值");
        ROOM_TITLE_AND_ANCHOR_NAME_MARQUEE = new SettingKey<>("live_user_profile_enable_carousel", "房间标题和主播名字轮播", bool2, bool2);
        LIVE_ENABLE_REPLACE_LOTTIE_WITH_WEBP = new SettingKey<>("live_enable_replace_lottie_with_webp", "lottie动画切换webp", bool2, bool2);
        WEBVIEW_LONG_CLICK_SAVE_IMAGE_ENABLE = new SettingKey<>("webview_long_click_save_image_enable", "h5是否支持长按图片保存到相册，默认开", bool, bool);
        LIVE_DISABLE_WEBVIEW_FILE_URI = new SettingKey<>("live_disable_webview_file_uri", "webview关闭file协议", bool, bool);
        LIVE_SCREEN_SHOT_RECORD_ENABLE = new SettingKey<>("live_screen_record_enable", "直播间截屏监控", bool, bool);
        LIVE_ENABLE_BACK_SAME_ROOM_ID = new SettingKey<>("live_enable_back_same_room_id", "同城处理返回相同直播间开关", bool2, bool2);
        LIVE_IS_LOAD_GIFT_AFTER_FEED_END = new SettingKey<>("live_is_load_gift_after_feed_end", "是否在直播Feed首刷后再加载资源", bool2, bool2);
        LIVE_PROFILE_MANAGE_DIALOG_STYLE = new SettingKey<>("live_profile_manage_dialog_style", "直播间管理面板样式", 1, 1, "0:旧样式", "1:新样式");
        LIVE_AUDIO_LIVE_BG = new SettingKey<>("live_audio_live_bg", new LiveAudioBgConfig(), "语音直播间背景图配置");
        LIVE_AUDIO_INTERACT_AVATAR_EFFECT = new SettingKey<>("live_audio_interact_avatar_effect", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/ttfe/ttlive/webp/calling__1582181149601.webp", "语音聊天室头像动效");
        LIVE_PUSH_PERMISSION_GUIDE_FREQ_SECONDS = new SettingKey<>("live_saas_outside_push_ask_time", "站外Push引导频控时长（秒）", 3888000, 3888000);
        LIVE_MATCH_VIDEO_LAYOUT_OPTIMIZE_VALUE = new SettingKey<>("live_match_video_layout_optimize_value", "赛事直播视频容器位置固定值", 92, 92);
        LIVE_VIDEO_TALK_FLOAT_LAYOUT_MIC_ALIGNMENT_OPT = new SettingKey<>("live_video_talk_float_layout_mic_alignment_opt", "视频聊天室1v6浮窗布局麦位对齐机型兼容问题优化", bool, bool);
        LIVE_SDK_FAST_OPEN_DISABLE = new SettingKey<>("live_sdk_fast_open_disable", "是否关闭拉流首帧优化", 0, 0);
        LIVE_HARDWARD_DECODE_BYTEVC1_ENABLE = new SettingKey<>("live_hardware_decode_bytevc1_enable", 0, "bytevc1硬解开关", "1:打开", "0:关闭");
        ENABLE_LIVE_HTTPK_DEGRADE = new SettingKey<>("live_httpk_degrade_enabled", "是否打开httpk降级开关", bool2, bool2);
        LIVE_SDK_NTP_ENABLE = new SettingKey<>("live_sdk_ntp_enable", "是否开启拉流NTP", 0, 0);
        LIVE_ENABLE_STOP_PLAYER_AFTER_LOSS_AUDIO_FOCUS = new SettingKey<>("live_enable_stop_player_after_loss_audio_focus", "是否开启失去音频焦点10秒后关闭播放器的功能，默认开启", bool, bool);
        LIVE_CHECK_PLAYER_STATUS_COUNT = new SettingKey<>("live_check_player_status_count", "首帧回调后检查player的状态，0次时表示关闭此功能", 2, 2);
        LIVE_ENABLE_ANCHOR_RECORD = new SettingKey<>("live_enable_anchor_record", bool, "是否开启主播录屏功能");
        LIVE_PREVIEW_ADD_STICKER_PANEL = new SettingKey<>("live_preview_add_sticker_panel", bool, "开播预览页是否添加道具面板");
        START_LIVE_STYLE = new SettingKey<>("start_live_style_v2", 1, "开播页样式", "0:旧样式", "1:新样式");
        LIVE_USE_NEW_AUDIO_CODEC = new SettingKey<>("live_use_new_audio_codec", "推流音频是否使用high profile", 0, 1, "0:关闭", "1:开启");
        LIVE_GROUP_TOOLBAR_RED_DOT_SETTING = new SettingKey<>("live_group_toolbar_reddot", "主播ToolBar红点展示动态配置", "", "");
        LIVE_GROUP_TOOLBAR_ADMIN_SECOND_REDDOT = new SettingKey<>("live_group_toolbar_admin_second_reddot", "主播侧管理员adminItem的二级面板红点展示动态配置", "", "");
        LIVE_PK_TOOLBAR_RED_DOT_SETTING = new SettingKey<>("live_pk_show_reddot", "主播ToolBar PK红点展示配置", 0, 0);
        LIVE_PAGE_SHOW_BANNER = new SettingKey<>("live_page_show_banner", bool2, "开播页是否展示banner", "true:显示", "false:不显示");
        LIVE_PRIVILEGE_BARRAGE = new SettingKey<>("live_use_privilege_danmaku", bool, "特权弹幕开关");
        LIVE_PRIVILEGE_DANMAKU_EMOJI_LIMIT = new SettingKey<>("live_privilege_danmaku_emoji_limit", "特权弹幕emoji数量限制", 3, 3);
        LIVE_AUDIO_LIVE_ENABLE = new SettingKey<>("live_enable_audio_live", "抖音是否允许开启语音直播", bool2, bool);
        LIVE_GUESS_DRAW_SEI_OPEN = new SettingKey<>("live_guess_draw_sei_open", "你画我猜是否屏蔽onsei，解决西瓜oom激增问题", bool2, bool2);
        LIVE_ENABLE_AUDIO_COMMENT = new SettingKey<>("live_saas_support_audio_chat", "抖音是否允许语音评论和转文字", bool2, bool);
        STREAM_HARDWARE_ENCODE = new SettingKey<>("stream_hardware_encode", 0, "推流启动硬编码 0线上 1关闭 2开启");
        LIVE_ENABLE_TT_CAPTURE = new SettingKey<>("enable_tt_capture", 1, "开启自研录屏推流", "0:不开启", "1:开启");
        LIVE_RANK_ANCHOR_CONFIG = new SettingKey<>("live_rank_anchor_config", C1646880sqh.class, "主播小时榜相关配置");
        LIVE_ANCHOR_DNS_OPT_METHOD = new SettingKey<>("live_anchor_dns_opt_method", 1, "主播推流是否使用节点优选", "0:不使用", "1:使用");
        LIVE_ENABLE_PRE_LIVE_SHARE = new SettingKey<>("live_enable_pre_live_share", "是否支持开播前分享", bool2, bool2);
        LIVE_TRIAL_MOCK_LIST = new SettingKey<>("live_trial_mock_list", "试播mock接口列表", "", "");
        LIVE_TRIAL_BROADCAST_ENABLE = new SettingKey<>("live_trial_broadcast_enable", "试播客户端开关", bool, bool);
        LIVE_TRIAL_VERIFY_SCHEMA = new SettingKey<>("live_trial_verify_schema", "试播认证schema", "", "");
        LIVE_ANCHOR_CLARITY_1080_OPEN = new SettingKey<>("live_anchor_clarity_1080_open", "主播清晰度启用1080功能开关", bool, bool);
        LIVE_BROADCAST_PAUSE_ENABLE = new SettingKey<>("live_broadcast_pause_enable", "主播主动暂停功能开关", bool2, bool2);
        LIVE_BROADCAST_AUDIO_FLOAT_WINDOW = new SettingKey<>("live_broadcast_audio_float_window", "主播端语音直播小窗", bool2, bool2);
        LIVE_ALOG_OPT_SWITCH = new SettingKey<>("live_alog_opt_switch", "alog上报tag优化开关", bool, bool);
        LIVE_ANCHOR_FAKE_WELCOME_TITLE = new SettingKey<>("live_anchor_fake_welcome_title", " 试播房间欢迎语", "", "");
        LIVE_DEGRADE_CAPTURE_FRAME = new SettingKey<>("live_degrade_capture_frame", "采集帧率降低", -1, -1);
        LIVE_ENABLE_PK_ANCHOR_PANEL = new SettingKey<>("live_pk_anchor_panel_enable", "PK和主播连线新面板", bool, bool);
        LIVE_FLOAT_WINDOW_GRANTED_STYLE = new SettingKey<>("live_float_window_granted_style", "悬浮窗授权方式:true表示每次都要求悬浮窗授权，false只有开播前三次要求悬浮窗授权", bool2, bool2);
        LIVE_AUDIO_SCENE_KTV_ENABLED = new SettingKey<>("live_audio_scene_ktv_enabled", "是否开启主播语音直播K歌入口", 0, 1);
        LIVE_ANCHOR_CARD_LIST = new SettingKey<>("live_anchor_card_list", "直播卡片列表url", "https://aweme.snssdk.com/insights/lite/add-component?hide_nav_bar=1&replace_url=1", "https://aweme.snssdk.com/insights/lite/add-component?hide_nav_bar=1&replace_url=1");
        LIVE_ENABLE_DRAW_BACK_TO_PRE_ROOM = new SettingKey<>("live_enable_draw_back_to_pre_room", "是否支持左滑返回上一个直播间", bool, bool);
        LIVE_ENABLE_MATCH_CUSTOM_MORE_LIVE_PANEL = new SettingKey<>("live_enable_match_room_more_live_panel", "赛事直播间更多直播抽屉异化开关", bool, bool);
        LIVE_ANCHOR_LINK_ENABLE = new SettingKey<>("live_anchor_link_enable", "是否开启主播连线功能", bool, bool);
        LIVE_RADIO_INTERACT_ENABLE = new SettingKey<>("live_radio_interact_enable", bool, "语音直播间是否显示连麦开关", "true:显示", "false:不显示");
        LIVE_CERTIFICATION_SETTING_DIC = new SettingKey<>("live_certification_setting_dic", "人脸类型", new LiveCertificationModel(), new LiveCertificationModel());
        OFFICIAL_TASK_PACKET_URL = new SettingKey<>("d_task_red_packet_url", "任务红包的面板URL", "https://s3.bytecdn.cn/ies/venus/webcast_activity/douyin/task_gift/main/index.html?web_bg_color=%2300FFFFFF", "https://s3.bytecdn.cn/ies/venus/webcast_activity/douyin/task_gift/main/index.html?web_bg_color=%2300FFFFFF");
        LIVE_WGAMEX_ENABLE = new SettingKey<>("live_wgamex_enable", "WGameX开关", bool, bool);
        LIVE_INTERACT_DOUBLE_BALL_GAME_SHOW_ENABLE = new SettingKey<>("live_enable_sendinvitation_double_ball_game", "是否可以发起双人弹球游戏邀请/是否展示双人弹球游戏入口", bool2, bool2);
        LIVE_COMMERCE_PROMOTION_STYLE = new SettingKey<>("live_commerce_card_new_type", "电商直播间商品列表展示新样式", bool2, bool2);
        LIVE_COMMERCE_SAAS_ANCHOR_ENTRY_SHOULD_HIDE = new SettingKey<>("saas_anchor_ecom_entry_should_hide", "SaaS主播隐藏电商入口", 1, 1);
        LIVE_COMMERCE_COUPON_USE_LYNX = new SettingKey<>("live_commerce_coupon_use_lynx", "电商直播间使用lynx优惠券", bool2, bool2);
        LIVE_DOUYIN_NEW_SHOPPING_CART_ICON = new SettingKey<>("live_new_shopping_cart_icon", "抖音电商直播间内统一购物入口图标为购物", bool2, bool2);
        LIVE_COMMERCE_D_LIVE_ROOM_SHOP_VIEW_SHOW_TIME = new SettingKey<>("live_ec_D_shop_view_show_time", "promotion card show time in D live room", 10L, 10L);
        LIVE_COMMERCE_D_LIVE_ROOM_SHOPPING_CART = new SettingKey<>("live_ec_D_shop_cart_shop_view_group", "cart icon shift and promotion card test in D live room", 0, 0);
        LIVE_CARD_AND_SHOPPING_CART = new SettingKey<>("live_ec_shop_cart_shop_view_combination", "抖音电商直播间讲解卡&购物车实验", 0, 0);
        LIVE_EC_SHOP_CART_LOOP_TIME = new SettingKey<>("live_ec_shop_cart_loop_time", "工具栏动效间隔时间（调试用）", 60L, 60L);
        LIVE_EC_SHOP_VIEW_DELAY_TIME = new SettingKey<>("live_ec_shop_view_delay_time", "讲解卡延迟展示时长", 4L, 4L);
        LIVE_EC_SHOP_VIEW_SHOW_TIME = new SettingKey<>("live_ec_shop_view_show_time", "讲解卡展示时长", 10L, 10L);
        LIVE_SHOW_COMMERCE_BULLET_SCREEN = new SettingKey<>("live_show_commerce_bullet_screen", "直播间展示电商行为弹幕实验", bool, bool);
        SHOP_USE_FAST_WAY = new SettingKey<>("ec_cart_show_logic", "use fast way to determine whether or not to show the entry，0：old，1：use fast way", bool2, bool);
        LIVE_EC_PROMOTIONS_OPT = new SettingKey<>("live_ec_promotions_opt", "opt promotions", 0, 1);
        LIVE_COMMERCE_SKU_SHOW_SECKILL = new SettingKey<>("live_commerce_sku_show_second_kill_tag", "直播间sku是否展示秒杀", bool2, bool2);
        LIVE_COMMERCE_COUPON_LIST_LYNX = new SettingKey<>("live_commerce_coupon_list_lynx", "直播电商优惠券列表弹窗切换为Lynx", bool2, bool2);
        LIVE_COMMERCE_WINDOW_INSIDE_ENABLE = new SettingKey<>("live_commerce_small_window_new", "直播电商新版小窗", bool2, bool2);
        SHOP_RANK_ENTRY_TYPE = new SettingKey<>("live_shop_rank_entry_type", "直播间电商榜单入口ab，0：线上，1：带货榜入口跟随购物车显隐，2：所有直播间都出带货榜入口", 0, 0);
        SHOP_RANK_LIST_SHOW = new SettingKey<>("live_shop_rank_list_show", "直播间电商榜单ab，0：线上，1：显示带货榜tab", 0, 0);
        LIVE_ENABLE_DISLIKE = new SettingKey<>("live_dislike_type", "直播长按是否出dislike", 0, 0);
        SHOW_OFFICIAL_CHANNEL = new SettingKey<>("show_official_channel", "麦序房消息AB开关", bool2, bool2);
        MIC_ROOM_OFFICIAL_INFO = new SettingKey<>("live_official_channel_info", "麦序房官方配置", new Object() { // from class: X.0sqd

            @SerializedName("live_official_channel_anchor_forbid_before_end")
            public int LIZ = 5;

            @SerializedName("live_official_channel_anchor_alert_before_end")
            public int LIZIZ = 1;

            @SerializedName("live_enterfrom_control_info")
            public List<Object> LIZJ;
        }, new Object() { // from class: X.0sqd

            @SerializedName("live_official_channel_anchor_forbid_before_end")
            public int LIZ = 5;

            @SerializedName("live_official_channel_anchor_alert_before_end")
            public int LIZIZ = 1;

            @SerializedName("live_enterfrom_control_info")
            public List<Object> LIZJ;
        });
        LIVE_FLOAT_WINDOW_GUIDE_TYPE = new SettingKey<>("live_float_window_guide_type", "浮窗引导样式", 0, 0);
        LIVE_FLOAT_WINDOW_OUTSIDE_ENABLE = new SettingKey<>("live_float_window_outside_enable", "站外小窗", bool2, bool2);
        LIVE_FLOAT_WINDOW_INSIDE_ENABLE = new SettingKey<>("enable_live_small_window", "站内小窗", bool2, bool2);
        LIVE_WINDOW_RESUME_SOUND = new SettingKey<>("live_window_resume_sound", "站外小窗看播串音开关", bool2, bool2);
        LIVE_JUST_AUDIO_NOTIFICATION_ENABLE = new SettingKey<>("live_just_audio_notification_enable", "仅在语音直播后台展示通知", bool2, bool2);
        LIVE_FOLLOW_MOVE_DOWN = new SettingKey<>("live_room_profile_style", "关注下移 交互层样式更改", 0, 0, true);
        LIVE_FOLLOW_ANIMATOR_MOCK = new SettingKey<>("live_follow_animator_mock", "模拟动效", 0, 0);
        LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_SHORTTOUCH = new SettingKey<>("live_enable_widget_load_optimize_shorttouch", "左上角Banner（短触区）的透明度变化 ", bool2, bool2);
        LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_BANNER = new SettingKey<>("live_enable_widget_load_optimize_banner", "右上角Banner的透明度变化", bool2, bool2);
        LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_TOPIC = new SettingKey<>("live_enable_widget_load_optimize_topic", "热点、话题、小时榜渐变效果", bool2, bool2);
        LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_ANCHOR = new SettingKey<>("live_enable_widget_load_optimize_anchor", "主播头像区域整体添加渐变出现效果", bool2, bool2);
        LIVE_ENABLE_WIDGET_LOAD_OPTIMIZE_PCU = new SettingKey<>("live_enable_widget_load_optimize_pcu", "PCU人数渐变", bool2, bool2);
        LIVE_LANDSCAPE_SHOW_NEW_LAYOUT = new SettingKey<>("live_landscape_show_new_layout", "横屏新样式规范", 0, 1);
        WATER_MARK_TYPE = new SettingKey<>("screen_water_mark_type", "直播间水印类型", 0, 0);
        LIVE_WISH_ENTRANCE_ENABLE = new SettingKey<>("live_wish_entrance_enable", "主播心愿单入口", bool2, bool2);
        LIVE_SUPPORT_SHARE_OPERATION = new SettingKey<>("live_support_share_operation", "直播间展示分享入口", bool2, bool2);
        LIVE_SUPPORT_BROADCAST_SHARE_OPERATION = new SettingKey<>("live_support_broadcast_share_operation", "主播直播间展示分享入口", bool2, bool2);
        LIVE_BUNDLE_OPT_SWITCH = new SettingKey<>("live_bundle_opt_switch", "直播间bundle优化开关", bool, bool, false);
        ENABLE_MULTI_PLAYER = new SettingKey<>("enable_multi_player", "是否开启多播放器", bool2, bool2);
        LIVE_OPEN_AUTHORIZE_CONFIG = new SettingKey<>("live_open_authorize_config", "抖火授权放开的开关", new Object() { // from class: X.17SP

            @SerializedName("lucky_box_open_auth")
            public boolean LIZ;

            @SerializedName("lottery_open_auth")
            public boolean LIZJ;

            @SerializedName("lucky_box_toast")
            public String LIZIZ = "本直播在抖音和火山分发红包记录火山可见";

            @SerializedName("lottery_toast")
            public String LIZLLL = "本直播在抖音和火山分发福袋记录火山可见";

            @SerializedName("userpreview_toast")
            public String LJ = "可前往抖音火山版查看";
        }, new Object() { // from class: X.17SP

            @SerializedName("lucky_box_open_auth")
            public boolean LIZ;

            @SerializedName("lottery_open_auth")
            public boolean LIZJ;

            @SerializedName("lucky_box_toast")
            public String LIZIZ = "本直播在抖音和火山分发红包记录火山可见";

            @SerializedName("lottery_toast")
            public String LIZLLL = "本直播在抖音和火山分发福袋记录火山可见";

            @SerializedName("userpreview_toast")
            public String LJ = "可前往抖音火山版查看";
        });
        OPEN_SDK_LITE_AUTH_MODE = new SettingKey<>("ttlite_auth_mode", "账号授权展示类型", 0, 0);
        OPEN_SDK_LITE_AUTH_SHOW_TIME = new SettingKey<>("ttlite_top_auth_show_time", "账号授权引导展示次数", 1, 1);
        LIVE_PK_STREAM_SIZE_OPT_ENABLE = new SettingKey<>("live_pk_stream_size_opt_enable", "主播端PK流大小优化为9：16", bool2, bool2);
        LIVE_STREAM_OPT_ENABLE = new SettingKey<>("live_stream_opt_enable", "观众端是否根据场景处理流", bool, bool);
        LIVE_PK_STREAM_MIN_TOPMARGIN = new SettingKey<>("live_pk_stream_min_topmargin", "优化为9：16后的PK流的上边距,避免跟短触区重叠", 131, 131);
        LIVE_GIFT_GIFT_PANE_HEIGHT_FIX = new SettingKey<>("live_gift_gift_panel_height_fix", "礼物面板高度fix", bool, bool);
        LIVE_PK_CHECKPERMISSION_BACK = new SettingKey<>("live_pk_checkpermission_back", "PK checkpermission 后置", bool, bool);
        LIVE_PK_ENABLE_PRECISION_MATCH = new SettingKey<>("live_pk_enable_precision_match", "PK高准触达匹配铃", bool2, bool2);
        LIVE_MULTI_LINKER_AUTO_MATCH_ENABLE = new SettingKey<>("live_multi_linker_auto_match_enable", "主播连线是否支持随机匹配", bool2, bool2);
        LIVE_LAST_PK_RESULT_DETAILS_LYNX_URL = new SettingKey<>("live_last_pk_result_details_lynx_url", "pk上局结果lynx url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Frevenue_pk_hybrid_saas%2Fpages%2Fpk_result_details%2Ftemplate.js&gravity=bottom&type=popup&rate_height=382&radius=8&pull_down_close=1&pull_down_indicator_not_show=1", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Frevenue_pk_hybrid_saas%2Fpages%2Fpk_result_details%2Ftemplate.js&gravity=bottom&type=popup&rate_height=382&radius=8&pull_down_close=1&pull_down_indicator_not_show=1");
        LIVE_TOOLBAR_ANIMATION_NEW_CONTROL = new SettingKey<>("live_toolbar_animation_new_control", "saas底部功能栏礼物按钮在下发动态图时静态采用动图首帧", bool2, bool2);
        LIVE_GIFT_SHOW_SKIN_ANIMATION_INTERVAL = new SettingKey<>("live_gift_show_skin_animation_interval", "礼物皮肤动画展示间隔", 10L, 10L);
        INTERACT_AUDIENCE_OPT_GROUP = new SettingKey<>("live_enable_audience_chat_opt_group", "双人聊观众端优化", 3, 3);
        INTERACT_ANCHOR_OPT_GROUP = new SettingKey<>("live_enable_anchor_chat_opt_group", "双人聊主播端优化", 3, 3);
        LIVE_MULTI_ANCHOR_ICON_OPTIMIZE = new SettingKey<>("live_multi_anchor_icon_optimize", "主播连线动画资源配置", new Object() { // from class: X.0sqs

            @SerializedName("toolbar_waiting_icon")
            public String LIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/link_toolbar_icon_waiting.webp";

            @SerializedName("toolbar_calling_icon")
            public String LIZIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/link_toolbar_icon_matching.webp";
        }, new Object() { // from class: X.0sqs

            @SerializedName("toolbar_waiting_icon")
            public String LIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/link_toolbar_icon_waiting.webp";

            @SerializedName("toolbar_calling_icon")
            public String LIZIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/link_toolbar_icon_matching.webp";
        });
        LIVE_ENABLE_INFRASTRUCTURE_MODULE_SDK_SWITCH = new SettingKey<>("live_enable_infrastructure_module_sdk_switch", "直播基建层收拢", bool, bool);
        LIVE_SAAS_DIAMOND_EXCHANGE_ENABLE = new SettingKey<>("live_saas_diamond_exchange_enable", "钻石换抖音钻石功能开关", bool2, bool2);
        LIVE_ADMIN_BARRAGE_WEAKEN = new SettingKey<>("use_new_admin_danmaku", bool2, "管理员弹幕效果弱化开关");
        LIVE_LANDSCAPE_OFFICIAL_BARRAGE_ENABLE = new SettingKey<>("live_landscape_official_barrage_enable", bool, "横屏官方弹幕是否开启");
        LIVE_TELEPROMPTER_ENABLED = new SettingKey<>("enable_teleprompter", "管理员&主播 提词功能", bool2, bool);
        LIVE_FEED_PANGLE_ARG_CONFIGS = new SettingKey<>("live_feed_pangle_arg_configs", new TypeToken<List<C371801Pt>>() { // from class: X.0sq9
        }.getType(), (Object) null);
        LIVE_MINORS_NOTICE_CONFIG = new SettingKey<>("live_gift_minors_notice_config", "礼物面板未成年人消费提示", new Object() { // from class: X.17bF

            @SerializedName("enable")
            public boolean LIZ = true;

            @SerializedName("max_show_times")
            public int LIZIZ = 10;

            @SerializedName("default_gap_times")
            public int LIZJ = 2;

            @SerializedName("gap_days")
            public int LIZLLL = 1;

            @SerializedName("notice_text")
            public String LJ = "平台严禁未成年人打赏消费";
        }, new Object() { // from class: X.17bF

            @SerializedName("enable")
            public boolean LIZ = true;

            @SerializedName("max_show_times")
            public int LIZIZ = 10;

            @SerializedName("default_gap_times")
            public int LIZJ = 2;

            @SerializedName("gap_days")
            public int LIZLLL = 1;

            @SerializedName("notice_text")
            public String LJ = "平台严禁未成年人打赏消费";
        });
        LIVE_ANCHOR_MAX_DELAY_CLOSE_ROOM = new SettingKey<>("live_anchor_max_delay_close_room", "主播关播最大超时时长", 1000L, 1000L);
        ENABLE_VIDEO_LIVE_INTIMATE_LINKMIC = new SettingKey<>("enable_video_live_intimate_linkmic", "双人聊功能开关", bool, bool);
        ENABLE_VIDEO_LIVE_BIGPARTY_LINKMIC = new SettingKey<>("enable_video_live_bigparty_linkmic", "视频聊天室功能开关", bool, bool);
        LIVE_ENABLE_APPEND_COMMON_FOR_LOGV3 = new SettingKey<>("live_enable_append_common_for_logv3", "sendLogV3是否自动加公参", bool, bool);
        LIVE_ANCHOR_ENABLE_ANNOUNCEMENT_HIGHLIGHT = new SettingKey<>("live_anchor_enable_announcement_highlight", "主播开启直播预告推送能力", bool2, bool);
        LIVE_AUDIENCE_ENABLE_ANNOUNCEMENT_HIGHLIGHT = new SettingKey<>("live_audience_enable_announcement_highlight", "观众显示直播预告贴片", bool, bool);
        LIVE_WISH_LIST_URL = new SettingKey<>("live_wishList_schema", "心愿单schema", "sslocal://webcast_webview?url=https%3A%2F%2Fwebcast-test.bytedance.net%2Fgoofy%2Frevenue_wish_list%2Fsaas%2Findex.html%3Fengine_type%3Dold%26enter_from%3Dinterface%26height%3D484%26type%3Dpopup%26gravity%3Dbottom%26radius%3D8%26show_back%3D1%26pull_down_close%3D1%26web_bg_color%3D%2523000000&height=484&type=popup&gravity=bottom&radius=8&show_back=1&pull_down_close=1", "");
        LIVE_PK_BRAND_OPT_AUDIENCE = new SettingKey<>("live_pk_brand_opt_audience", "PK品牌适配规范观众端", 0, 0);
        LIVE_PK_ATMOSPHERE_ANIMATION_URLS = new SettingKey<>("live_pk_atmosphere_animation_urls", "pk运营氛围的一大堆动画url", new Object() { // from class: X.17yJ

            @SerializedName("middle_url")
            public String LIZ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_middle.webp";

            @SerializedName("weak_to_right_url")
            public String LIZIZ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_anim_weak_to_right.webp";

            @SerializedName("strong_to_right_url")
            public String LIZJ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_anim_strong_to_right.webp";

            @SerializedName("big_win_emoji_url")
            public String LIZLLL = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_big_win_emoji.webp";

            @SerializedName("small_win_emoji_url")
            public String LJ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_small_win_emoji.webp";

            @SerializedName("big_lose_emoji_url")
            public String LJFF = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_big_lose_emoji.webp";

            @SerializedName("small_lose_emoji_url")
            public String LJI = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_small_lose_emoji.webp";

            @SerializedName("left_star_anim")
            public String LJII = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_atmosphere_left_anim_douyin.webp";

            @SerializedName("right_star_anim")
            public String LJIIIIZZ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_atmosphere_right_anim.webp";

            @SerializedName("multi_anchor_pk_steal_tower_emoji_url")
            public String LJIIIZ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_atmosphere_steal_tower_rush_emoji.webp";
        }, new Object() { // from class: X.17yJ

            @SerializedName("middle_url")
            public String LIZ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_middle.webp";

            @SerializedName("weak_to_right_url")
            public String LIZIZ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_anim_weak_to_right.webp";

            @SerializedName("strong_to_right_url")
            public String LIZJ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_progressbar_anim_strong_to_right.webp";

            @SerializedName("big_win_emoji_url")
            public String LIZLLL = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_big_win_emoji.webp";

            @SerializedName("small_win_emoji_url")
            public String LJ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_small_win_emoji.webp";

            @SerializedName("big_lose_emoji_url")
            public String LJFF = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_big_lose_emoji.webp";

            @SerializedName("small_lose_emoji_url")
            public String LJI = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_small_lose_emoji.webp";

            @SerializedName("left_star_anim")
            public String LJII = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_atmosphere_left_anim_douyin.webp";

            @SerializedName("right_star_anim")
            public String LJIIIIZZ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_atmosphere_right_anim.webp";

            @SerializedName("multi_anchor_pk_steal_tower_emoji_url")
            public String LJIIIZ = "http://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_atmosphere_steal_tower_rush_emoji.webp";
        });
        LIVE_PK_SCORE_REFRESH_INTERVAL = new SettingKey<>("live_pk_score_refresh_interval", "pk血条更新时间", 1000, 1000);
        LIVE_PK_INVITE_LIST_PREVIEW_STREAM_ENABLE = new SettingKey<>("live_pk_invite_list_preview_stream_enable", "PK列表预览流开关", bool2, bool);
        LIVE_PK_SUPPORT_ATMOSPHERE = new SettingKey<>("live_pk_support_atmosphere", "pk运营氛围优化是否开启", new Object() { // from class: X.0aaT

            @SerializedName("audience_enable")
            public boolean LIZ = true;

            @SerializedName("anchor_enable")
            public boolean LIZIZ = true;
        }, new Object() { // from class: X.0aaT

            @SerializedName("audience_enable")
            public boolean LIZ = true;

            @SerializedName("anchor_enable")
            public boolean LIZIZ = true;
        });
        LIVE_PK_SCORE_ANIMATION_TIME_THRESHOLD = new SettingKey<>("live_pk_score_animation_time_threshold", "pk运营氛围表情动画出现的时间，默认pk结束前10秒", 10, 10);
        LIVE_PK_RIVALS_RECOMMEND_OPT = new SettingKey<>("live_pk_rivals_recommend_opt", "是否开启pk和连线列表刷新机制", bool2, bool);
        LIVE_PK_RIVALS_RECOMMEND_OPT_INTERVAL = new SettingKey<>("live_pk_rivals_recommend_opt_interval", "刷新机制里的时间配置", 300, 300);
        LIVE_PK_RECEIVE_PANEL_PREVIEW_STREAM_ENABLE = new SettingKey<>("live_pk_receive_panel_preview_stream_enable", "收到邀请弹窗流预览开关", bool2, bool);
        LIVE_PK_RULE_URL = new SettingKey<>("live_pk_rule_url_android", "直播匹配使用须知", "", "");
        LIVE_PK_BO3_ONCEMORE_ENABLE = new SettingKey<>("live_pk_multiple_matches_oncemore_enable", "是否支持三局两胜阶段发起再来一局", bool, bool);
        PK_FEEDBACK_ENABLE = new SettingKey<>("live_pk_feedback_enable", "是否开启PK反馈", bool, bool);
        LIVE_PK_PANEL_PRELOAD_ENABLE = new SettingKey<>("live_pk_panel_preload_enable", "PK列表预加载开关", bool2, bool2);
        MULTI_ANCHOR_PK_ENABLE_V2 = new SettingKey<>("multi_anchor_pk_enable_v2", "多人PK开关", bool, bool);
        LIVE_PK_PANEL_RECOMMEND_TYPE = new SettingKey<>("live_pk_panel_recommend_type", "PK列表筛选 0 线上 1 筛选功能 新标签+新推////荐理由邀请PK弹窗样式 2 老标签+无推////荐理由邀请PK弹窗样式 3 新标签+新推////荐理由邀请PK弹窗样式", 0, 0);
        LIVE_STATUS_BAR_FIX_CONFIG = new SettingKey<>("live_status_bar_fix_config", "pk 直播间状态栏适配", bool, bool);
        LIVE_PK_RANDOM_ENABLE_HIGH_SPEED_MATCH = new SettingKey<>("enable_high_speed_match", "随机PK面板样式 0 线上 1 个性化时长 2 个性化+极速弹窗", 0, 0);
        LIVE_PK_ENABLE_FOLLOWED_ONLINE_POPUP = new SettingKey<>("live_pk_enable_followed_online_popup", "PK互关好友上线气泡提醒", bool2, bool2);
        LIVE_FIT_BIG_FONT_ENABLE = new SettingKey<>("live_fit_big_font_enable", "直播间适配大字体模式", bool, bool);
        LIVE_BACKGROUND_SWITCH = new SettingKey<>("live_background_switch", "直播间退后台优化", new LiveBackgroundOptConfig(), new LiveBackgroundOptConfig(), false);
        LIVE_FORCE_STOP_IN_BACKGROUND = new SettingKey<>("live_force_stop_in_background", "直播间退后台强制停止播放，强制关闭退后台播放功能，true 时无论啥时候都后台不播，false 则保持线上 WIFI 等场景播", bool2, bool2);
        ENABLE_LINK_PLUGIN_PRE_LOAD = new SettingKey<>("enable_link_plugin_pre_load", "是否开启插件预加载", 0, 0, "0:默认关", "1:开启", "2:关闭");
        LIVE_SCHEMA_ANCHOR_CENTER = new SettingKey<>("schema_anchor_center", "主播中心schema", "", "");
        INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT_COMMON = new SettingKey<>("interact_permission_guarantor_check_content_common", "跳转目标activity，释放音频权限的名单[common]", new String[]{"OpenLiveWebViewActivity"}, new String[]{"OpenLiveWebViewActivity"});
        INTERACT_ACTIVITY_PERMISSION_GUARANTOR_CHECK_CONTENT = new SettingKey<>("interact_permission_guarantor_check_content", "跳转目标activity，释放音频权限的名单", new String[]{"OpenLiveWebViewActivity"}, new String[]{"OpenLiveWebViewActivity"});
        INTERACT_FRAGMENT_PERMISSION_GUARANTOR_CHECK_CONTENT = new SettingKey<>("interact_fragment_permission_guarantor_check_content", "跳转目标fragment，释放音频权限的名单", new String[0], new String[0]);
        PLAYER_CONFIG = new SettingKey<>("live_player_config", "播放器配置", new PlayerConfig(), new PlayerConfig());
        PLAYER_MODULARIZATION_CONFIG = new SettingKey<>("live_player_modularization_config", "播放器组件化配置", new PlayerModularizationConfig(true, true), new PlayerModularizationConfig(true, true));
        PLAYER_SPM_LOGGER = new SettingKey<>("live_spm_player_logger_config", "播放器spm日志配置", new PlayerSpmLoggerConfig(), new PlayerSpmLoggerConfig());
        LIVE_GIFT_PANEL_SORT_STRATEGY = new SettingKey<>("live_gift_panel_sort_strategy", "礼物面板支持价格排序", 2, 2, "0:不支持", "1:首先从小到大", "2:首先从大到小");
        LIVE_STREAM_SURFACE_RENDER_CONFIG = new SettingKey<>("live_stream_surface_render_config", "直播surface渲染配置", new C04O8(), new C04O8());
        LIVE_FEED_STREAM_SURFACE_RENDER = new SettingKey<>("live_feed_stream_surface_render", "surfaceView流渲染", 0, 0);
        LIVE_FEED_STREAM_SURFACE_RENDER_SUPPORT_RTS = new SettingKey<>("live_feed_stream_surface_render_support_rts", "surfaceView流渲染是否支持rts", bool2, bool2);
        LIVE_GIFT_LABEL_AND_TAB_SCROLL_OPTIMIZE = new SettingKey<>("live_gift_label_and_tab_scroll_optimize", "礼物标签和tab优化", bool2, bool2);
        TTLIVE_CHOOSE_GIFT_AREA = new SettingKey<>("ttlive_choose_gift_area", "直播间送礼热区修改", bool2, bool2);
        LIVE_GIFTPANEL_PROPERTY_EXPIRE_REMIND_II = new SettingKey<>("live_giftpanel_property_expire_remind_II", "礼物道具过期提醒开关", 0, 0);
        LIVE_DIAMOND_EXCHANGE_URL = new SettingKey<>("diamond_exchange_url", "钻石转抖音钻石schema", "sslocal://webcast_lynxview?url=https%3A%2F%2Ftosv-boe.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Frevenue_revenue_wallet_saas%2Fpages%2Fdiamond_exchange%2Ftemplate.js", "");
        LIVE_ENABLE_OPTIMIZE_GIFT_PANEL = new SettingKey<>("live_enable_optimize_gift_panel", "是否开启礼物面板优化（SaaS礼物面板对齐抖音）", bool2, bool2);
        LIVE_SHORT_TOUCH_BIGCARD_TIME_OUT = new SettingKey<>("live_short_touch_bigcard_time_out", "短触大卡的超时时长", 1000L, 1000L);
        LIVE_SHORT_TOUCH_LYNX_NEW_INIT_STYLE = new SettingKey<>("live_short_touch_lynx_new_init_style", "短触区lynx使用新的初始化方式", bool, bool);
        LIVE_SHORT_TOUCH_QUEUE_EXPAND_ANIMATION = new SettingKey<>("live_short_touch_queue_expand_animation", "短触区排队放大动画", bool2, bool2);
        LIVE_USE_DISMISS_ANIMATION = new SettingKey<>("live_use_short_touch_dismiss_animation", "使用短触区退出动画", bool2, bool2);
        LIVE_VS_VIDEO_PLAYER_USE_SURFACEVIEW = new SettingKey<>("live_vs_video_player_use_surfaceview", "vs录播是否启用SurfaceView", bool2, bool2, true);
        LIVE_VS_VIDEO_PAD_PLAYER = new SettingKey<>("vs_pad_style", "Pad播放器", bool2, bool2);
        LIVE_SCHEMA_ENTER_ROOM_PRE_PULL_SWITCH = new SettingKey<>("live_h5_enter_room_pre_pull_stream_switch", "schema进房是否开启预拉流的开关", bool, bool);
        VS_SWIPE_UP_AND_DOWN_EXPERIMENT = new SettingKey<>("vs_swipe_up_and_down_experiment", "vs录播上下滑体验提升实验", new Object() { // from class: X.0sqf

            @SerializedName("vs_swipe_up_and_down_preload")
            public boolean LIZ;

            @SerializedName("vs_load_grading")
            public boolean LIZIZ;
        }, new Object() { // from class: X.0sqf

            @SerializedName("vs_swipe_up_and_down_preload")
            public boolean LIZ;

            @SerializedName("vs_load_grading")
            public boolean LIZIZ;
        });
        LIVE_CHALLENGE_DETAIL_OPTIMIZE = new SettingKey<>("live_challenge_detail_optimize_webcast", "直播间内话题细节优化", 1, 1);
        ENABLE_COMMENT_BIND_PHONE = new SettingKey<>("chat_need_bind_phone", bool, "发评论是否需要绑定手机号", "false:不需要绑定", "true:需要绑定");
        ENABLE_UPDATE_VS_COLLECT_ENTRANCE = new SettingKey<>("live_show_collection", "vs收藏入口外漏控制开关", 0, 0);
        VS_DRAWER_STYLE = new SettingKey<>("vs_drawer_style", "vs直播间抽屉样式(仅录播和首播), 0 对照，1 抽屉+引导， 2 抽屉无引导", 0, 0);
        LIVE_ENABLE_VIDEO_TALK_INTEGRATION_ICON_LOW_PRIORITY = new SettingKey<>("live_enable_video_talk_integration_icon_low_priority", "是否降低连线按钮优先级在Toolbar上", bool, bool);
        LIVE_VS_EPISODE_DANMU_USE_SURFACEVIEW = new SettingKey<>("live_vs_episode_danmu_use_surfaceview", "vs录播弹幕使用surfaceview", bool2, bool2, true);
        LIVE_MORE_PANEL_CORNER_MARK_ENABLE = new SettingKey<>("live_more_panel_corner_mark_enable", "观众端更多面板是否使用新样式+角标触达", bool, bool);
        LIVE_COMBINE_RECORD_ENTRANCE_ANCHOR = new SettingKey<>("live_combine_record_entrance_anchor", "主播直播录屏入口合并", bool2, bool2);
        LIVE_MORE_DIALOG_ANCHOR_202107 = new SettingKey<>("live_more_dialog_anchor_202107", "主播更多面板结构重构", bool2, bool2);
        LIVE_COMBINE_RECORD_ENTRANCE_AUDIENCE = new SettingKey<>("live_combine_record_entrance_audience", "观众直播录屏入口合并", bool2, bool2);
        LIVE_AUDIENCE_KICK_OUT_FILTER = new SettingKey<>("live_audience_kick_out_filter", "feed 预拉流踢出过滤", bool, bool);
        LIVE_CLEAR_SCREEN_FUNCTION_OPTIMIZE = new SettingKey<>("live_clear_screen_style", "清屏体验优化第一期实验", 0, 0);
        LIVE_CLEAR_SCREEN_ENABLE_INTRO_CARD = new SettingKey<>("live_clear_screen_enable_intro_card", "清屏体验优化第一期实验，单独控制讲解卡是否展示", bool, bool);
        LIVE_CLEAR_SCREEN_ENABLE_TOOLBAR_ICON = new SettingKey<>("LIVE_CLEAR_SCREEN_ENABLE_TOOLBAR_ICON", "清屏体验优化第一期实验，控制是否可以透传toolbar icon", bool2, bool2);
        LIVE_GIFT_SAAS_GIFT_PANEL_OPT = new SettingKey<>("live_gift_saas_gift_panel_opt", "saas礼物面板优化", bool, bool);
        LIVE_CLEAR_SCREEN_FULL_DIALOG = new SettingKey<>("live_clear_screen_full_dialog", "电商详情页全屏模式清屏优化", bool2, bool2);
        LIVE_CLEAR_SCREEN_ENABLE_ZOOM = new SettingKey<>("live_clear_screen_enable_zoom", "是否支持手势放大的兜底开关", bool, bool);
        LIVE_CLEAR_SCREEN_ENABLE_FLING_EXIT = new SettingKey<>("live_clear_screen_fling_exit", "是否支持在清屏状态下右滑退出直播间的兜底开关", bool, bool);
        LIVE_COMMODITY_NO_FILTER_CONFIG = new SettingKey<>("live_commodity_no_filter_config", "无美颜支持电商局部美颜功能", new C1436030nMc(), new C1436030nMc());
        LIVE_OPTIMIZE_STYLE_SURFACEVIEW = new SettingKey<>("live_optimize_style_surfaceview", "直播间播放容器", bool2, bool2);
        LIVE_MESSAGE_STREAM_ENABLE = new SettingKey<>("live_message_stream_enable", "是否开启流延迟", bool2, bool2);
        LIVE_ENABLE_SAVE_RECORD_MEDIA_STORE = new SettingKey<>("live_enable_save_record_media_store", bool, "保存录屏是否使用Media Store");
        LIVE_VS_HYBRIDMORE_LOAD_EXPERIMENT = new SettingKey<>("live_vs_hybridmore_load_experiment", "节目录播延展区优化", new Object() { // from class: X.0squ

            @SerializedName("vs_hybridmore_load_prefetch")
            public boolean LIZ;

            @SerializedName("vs_hybridmore_preload_next")
            public boolean LIZIZ = true;

            @SerializedName("vs_hybridmore_load_stage")
            public int LIZJ;
        }, new Object() { // from class: X.0squ

            @SerializedName("vs_hybridmore_load_prefetch")
            public boolean LIZ;

            @SerializedName("vs_hybridmore_preload_next")
            public boolean LIZIZ = true;

            @SerializedName("vs_hybridmore_load_stage")
            public int LIZJ;
        });
        LIVE_AUDIENCE_INCOME_DISMISS = new SettingKey<>("live_audience_income_dismiss", "看播侧主播收入显示下线", 1, 1);
        ENABLE_FLOW_CARD_TIP_NEW_STYLE = new SettingKey<>("enable_flow_card_tip_new_style", "抖音免流卡提示新策略", bool, bool);
        LIVE_ENABLE_MULTI_PK_AUDIENCE_ENHANCEMENT = new SettingKey<>("live_enable_multi_pk_audience_enhancement", "多人 PK 氛围强化开关", bool, bool);
        LIVE_PK_DENOISE_TOP_BG_URL = new SettingKey<>("live_pk_denoise_top_bg_url", "降噪后的pk观众端顶部背景图", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_top_bg_denoise2.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_top_bg_denoise2.png");
        LIVE_PK_DENOISE_BOTTOM_BG_URL = new SettingKey<>("live_pk_denoise_bottom_bg_url", "降噪后的pk观众端底部背景图", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_bottom_bg_denoise2.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_bottom_bg_denoise2.png");
        PK_SWITCH_ENABLE = new SettingKey<>("live_pk_playmode_convert_panel_optimize", "PK玩法切换开关", bool, bool);
        ENABLE_PREVIEW_RECOMMEND_DRAW = new SettingKey<>("enable_preview_recommend_draw", "预览流进入结束页跳转之后是否支持内流", 0, 0);
        LIVE_MESSAGE_MANAGER_DISPATCH_PRIORITY_CHAT = new SettingKey<>("live_message_manager_dispatch_priority_chat", "MessageManager支持优先分发Chat消息", bool2, bool2);
        LIVE_MESSAGE_CUSTOM_DISPATCH_LIMIT_DURATION = new SettingKey<>("live_message_custom_dispatch_limit_duration", "直播间消息分发限制执行时长(<=0视为不限制)", -1, 16);
        LIVE_MESSAGEV2_AUTO_REMOVE_LISTENERS = new SettingKey<>("live_messagev2_auto_remove_listeners", "是否自动remove listeners", bool, bool);
        LIVE_GIFT_DOWNLOAD_BY_PCDN = new SettingKey<>("live_gift_download_by_pcdn", "是否使用pcdn下载礼物资源", bool2, bool);
        MATCH_ROOM_TAB_ENABLE_CLEAR_SCREEN = new SettingKey<>("live_match_room_tab_enable_clear_screen", bool, "竖屏聊天Tab开启清屏手势");
        MATCH_ROOM_INTERCEPT_CHAT_TAB = new SettingKey<>("live_match_room_intercept_chat_tab", bool, "赛事直播间竖屏Tab拦截聊天的横向手势");
        MATCH_ROOM_TITLE_IMAGE_OPT = new SettingKey<>("live_match_room_title_image_opt", bool, "赛事直播间标题图片优化");
        MATCH_ROOM_PARENT_NOT_INTERCEPT_VERTICAL_EVENT = new SettingKey<>("live_match_room_parent_not_intercept_vertical_event", bool, "赛事竖屏tab hybrid item 请求parent不要拦截上下滑");
        MATCH_ROOM_DIGG_A11Y_ENABLE = new SettingKey<>("live_match_room_digg_a11y_enable", bool, "赛事点赞入口无障碍适配");
        LIVE_MATCHROOM_MULITITAB_FOLDSCREEN_ENABLE = new SettingKey<>("live_matchroom_mulititab_foldscreen_enable", "赛事直播间多tab折叠屏适配开关", bool, bool);
        LIVE_MULTITAB_LYNX_LOAD_DELAY = new SettingKey<>("live_multitab_lynx_load_delay", "多tab切换加载delay", 300L, 300L);
        LIVE_ENABLE_MULTI_TAB_SELECTION_VIEW = new SettingKey<>("live_enable_multi_tab_selection_view", "是否在xtab上展示边看边聊入口", bool, bool, true);
        LIVE_SAME_CITY_TEXT_BADGE_STATE = new SettingKey<>("live_anchor_local_badge_enable", bool2, "公屏是否有同城勋章 ");
        LIVE_COMMERCE_ROOM_GIFT = new SettingKey<>("live_commerce_room_gift", "电商直播间关闭礼物功能实验", 0, 0);
        LIVE_ANCHOR_CONTOUR_ENABLE = new SettingKey<>("live_anchor_contour_enable", "主播端人像算法是否开启", bool2, bool2, true);
        LIVE_QUICK_COMMENT_ENABLE = new SettingKey<>("live_audience_quick_comment_enable", "是否开启观众侧快捷评论功能", bool, bool);
        LIVE_QUICK_COMMENT_DELAY = new SettingKey<>("live_audience_quick_comment_delay", "观众侧快捷评论功能展示延迟", 10, 10);
        LIVE_AUDIENCE_CONTOUR_ENABLE = new SettingKey<>("live_audience_contour_enable", "看播端是否开启绘制人像", bool2, bool2, true);
        LIVE_CONTOUR_CAN_DRAW_EDGE = new SettingKey<>("live_contour_can_draw_edge", "人脸是否开启描边绘制(部分机型不支持描边，兜底策略)", bool, bool, true);
        LIVE_HOT_MESSAGE_QUICK_COMMENT_CONFIG = new SettingKey<>("live_hot_message_quick_comment_config", "观众侧热词外显功能配置", new Object() { // from class: X.0sqv

            @SerializedName("live_hot_message_quick_comment_enable")
            public final boolean LIZ;

            @SerializedName("live_hot_message_quick_comment_quit_interval_second")
            public final long LIZIZ = 30;

            @SerializedName("live_hot_message_quick_comment_combo_count")
            public final int LIZJ = 10;

            @SerializedName("live_hot_message_quick_comment_same_max")
            public final int LIZLLL = 1;

            @SerializedName("live_hot_message_quick_comment_diff_max")
            public final int LJ = 2;

            @SerializedName("live_hot_message_quick_comment_interval_second")
            public final int LJFF = 60;

            @SerializedName("live_hot_message_quick_comment_interval_count")
            public final int LJI = 1;

            @SerializedName("live_hot_message_quick_comment_total_count")
            public final int LJII = 5;
        }, new Object() { // from class: X.0sqv

            @SerializedName("live_hot_message_quick_comment_enable")
            public final boolean LIZ;

            @SerializedName("live_hot_message_quick_comment_quit_interval_second")
            public final long LIZIZ = 30;

            @SerializedName("live_hot_message_quick_comment_combo_count")
            public final int LIZJ = 10;

            @SerializedName("live_hot_message_quick_comment_same_max")
            public final int LIZLLL = 1;

            @SerializedName("live_hot_message_quick_comment_diff_max")
            public final int LJ = 2;

            @SerializedName("live_hot_message_quick_comment_interval_second")
            public final int LJFF = 60;

            @SerializedName("live_hot_message_quick_comment_interval_count")
            public final int LJI = 1;

            @SerializedName("live_hot_message_quick_comment_total_count")
            public final int LJII = 5;
        });
        LIVE_SELF_MESSGAGE_IDENTITY_LABLE_ENABLE = new SettingKey<>("live_self_message_identity_label_enable", "公屏自见消息标签优化", bool, bool);
        LIVE_ENTER_HIGH_LEVEL_REFACT_SWITCHER = new SettingKey<>("live_enter_high_level_refact_switcher", "高级消息重构开关 0 关 1 开 默认1", 1, 1);
        LIVE_PUBLIC_SCREEN_AUDIENCE_DYNAMIC_SPEED_STRATEGY = new SettingKey<>("live_public_screen_audience_dynamic_speed_strategy", "公屏观众侧动态速度策略", "", "");
        LIVE_PUBLIC_SCREEN_AUDIENCE_DYNAMIC_SPEED_CONFIG = new SettingKey<>("live_public_screen_audience_dynamic_speed_config", "公屏观众侧动态速度配置", C1646520sq7.LIZ(), C1646520sq7.LIZ());
        LIVE_PUBLIC_SCREEN_RENDER_ENGINE_NINE_PATCH_OPT = new SettingKey<>("live_public_screen_render_engine_nine_patch_opt", "RenderEngine优化(支持粉丝团和订阅.9图)", bool, bool);
        LIVE_PUBLIC_SCREEN_LOAD_MORE_CONFIG = new SettingKey<>("live_public_screen_load_more_config", "观众侧历史评论加载", new Object() { // from class: X.0sqy

            @SerializedName("live_public_screen_load_more_enable")
            public final boolean LIZ;

            @SerializedName("live_public_screen_load_more_min_ACU")
            public final int LJ;

            @SerializedName("live_public_screen_load_more_tip_enable")
            public final boolean LJFF;

            @SerializedName("live_public_screen_load_more_tip_min_ACU")
            public final int LJII;

            @SerializedName("live_public_screen_load_more_number")
            public final int LIZIZ = 7;

            @SerializedName("live_public_screen_load_more_times")
            public final int LIZJ = 4;

            @SerializedName("live_public_screen_load_more_max_ACU")
            public final int LIZLLL = 100;

            @SerializedName("live_public_screen_load_more_tip_max_ACU")
            public final int LJI = 100;
        }, new Object() { // from class: X.0sqy

            @SerializedName("live_public_screen_load_more_enable")
            public final boolean LIZ;

            @SerializedName("live_public_screen_load_more_min_ACU")
            public final int LJ;

            @SerializedName("live_public_screen_load_more_tip_enable")
            public final boolean LJFF;

            @SerializedName("live_public_screen_load_more_tip_min_ACU")
            public final int LJII;

            @SerializedName("live_public_screen_load_more_number")
            public final int LIZIZ = 7;

            @SerializedName("live_public_screen_load_more_times")
            public final int LIZJ = 4;

            @SerializedName("live_public_screen_load_more_max_ACU")
            public final int LIZLLL = 100;

            @SerializedName("live_public_screen_load_more_tip_max_ACU")
            public final int LJI = 100;
        });
        LIVE_PUBLIC_SCREEN_HISTORY_MSG_OPT = new SettingKey<>("live_public_screen_history_msg_opt", "观众侧历史评论加载逻辑优化", bool, bool);
        LIVE_TEXT_MESSAGE_INVALIDATE_VALUE = new SettingKey<>("live_text_message_invalidate_value", "公屏动态勋章延迟刷新值,默认50毫秒", 50, 50);
        LIVE_COMMENT_PIN_ENTRANCE_POPUP = new SettingKey<>("live_comment_pin_entrance_popup", "评论上墙优化入口样式", bool2, bool2);
        LIVE_HOTMSG_ENABLE_DUPLICATE = new SettingKey<>("live_hotmsg_enable_duplicate", "热评托盘是否允许重复出现", bool, bool);
        LIVE_CARNIVAL_ENABLE = new SettingKey<>("live_carnival_enable", "客户端是否处理狂欢消息", bool, bool, true);
        LIVE_COMMENT_KTV_AND_TALK_ROOM_OPTIMIZE = new SettingKey<>("live_messagelist_height_ktv_and_chatroom_opt_enable", "ktv&语音聊天室公屏优化", bool2, bool2);
        LIVE_MULTI_KTV_NEW_ENTRANCE_STYLE = new SettingKey<>("live_multi_ktv_new_entrance_style", "KTV一级入口优化", bool2, bool2);
        LIVE_MSG_WINDOW_CARD_CONFIG = new SettingKey<>("live_msg_window_card_config", "右下角卡片管控配置", new Object() { // from class: X.07YF

            @SerializedName("opt_enable")
            public Boolean LIZ;

            @SerializedName("control_card_visible")
            public Boolean LIZIZ;

            @SerializedName("debug_mode")
            public Boolean LIZJ;

            @SerializedName("trace_enable")
            public Boolean LIZLLL;

            @SerializedName("app_log_enable")
            public Boolean LJ;

            @SerializedName("control_interact_card")
            public Boolean LJFF;

            @SerializedName("control_banner")
            public Boolean LJI;

            {
                Boolean bool3 = Boolean.TRUE;
                this.LIZ = bool3;
                this.LIZIZ = bool3;
                Boolean bool4 = Boolean.FALSE;
                this.LIZJ = bool4;
                this.LIZLLL = bool4;
                this.LJ = bool3;
                this.LJFF = bool3;
                this.LJI = bool3;
            }
        }, new Object() { // from class: X.07YF

            @SerializedName("opt_enable")
            public Boolean LIZ;

            @SerializedName("control_card_visible")
            public Boolean LIZIZ;

            @SerializedName("debug_mode")
            public Boolean LIZJ;

            @SerializedName("trace_enable")
            public Boolean LIZLLL;

            @SerializedName("app_log_enable")
            public Boolean LJ;

            @SerializedName("control_interact_card")
            public Boolean LJFF;

            @SerializedName("control_banner")
            public Boolean LJI;

            {
                Boolean bool3 = Boolean.TRUE;
                this.LIZ = bool3;
                this.LIZIZ = bool3;
                Boolean bool4 = Boolean.FALSE;
                this.LIZJ = bool4;
                this.LIZLLL = bool4;
                this.LJ = bool3;
                this.LJFF = bool3;
                this.LJI = bool3;
            }
        }, true);
        LIVE_MESSAGELIST_HEIGHT_MULTI_PK_OPT_NEW_ANCHOR_STYLE = new SettingKey<>("live_messagelist_height_multi_pk_opt_new_anchor_style", "多人PK主播端 公屏优化方案", 4, 4);
        LIVE_MESSAGELIST_HEIGHT_MULTI_PK_OPT_NEW_AUDIENCE_SYTLE = new SettingKey<>("live_messagelist_height_multi_pk_opt_new_audience_style", "多人PK观众端 公屏优化方案", 4, 4);
        LIVE_MESSAGELIST_HEIGHT_MULTI_LINKER_OPT_NEW_ANCHOR_STYLE = new SettingKey<>("live_messagelist_height_multi_linker_opt_new_anchor_style", "多人连线主播端 公屏优化方案", 4, 4);
        LIVE_MESSAGELIST_HEIGHT_MULTI_LINKER_OPT_NEW_AUDIENCE_STYLE = new SettingKey<>("live_messagelist_height_multi_linker_opt_new_audience_style", "多人连线观众端 公屏优化方案", 4, 4);
        LIVE_PUBLIC_SCREEN_AND_GESTURE_CONFLICT = new SettingKey<>("live_messagelist_slide_mask", "直播间公屏避让手势操作", new C1587270rIY(), new C1587270rIY());
        LIVE_HISTORY_LOAD_MORE_FROM_SERVER = new SettingKey<>("live_load_more_history_message_v2", "历史评论是否分页加载", bool2, bool2, true);
        LIVE_HISTORY_FIRST_FETCH_SWAP_ENABLE = new SettingKey<>("live_first_fetch_history_message_v2", "历史评论首刷位置是否调整", bool2, bool2, true);
        LIVE_ENABLE_LOAD_HISTORY_V2 = new SettingKey<>("live_enable_load_history_v2", "历史评论V2的功能是否生效", bool, bool);
        LIVE_LANDSCAPE_USE_ZDANMAKU = new SettingKey<>("live_landscape_use_zdanmaku_v2", "横屏使用ZDanmaku", 1, 1);
        LIVE_PORTRAIT_USE_ZDANMAKU = new SettingKey<>("live_portrait_use_zdanmaku", "竖屏使用ZDanmaku", 0, 0);
        LIVE_CONTOUR_EDGE_GRADIENT_ENABLE = new SettingKey<>("live_contour_edge_gradient_enable", "边缘羽化是否生效", bool, bool, true);
        LIVE_GAME_DOWNLOAD_MSG_CONFIG = new SettingKey<>("live_cooperation_partner_download_message_config", "游戏讲解卡下载数量显示、下载数进场消息显示配置", new C060K(), new C060K());
        LIVE_PK_MODE_CONTOUR_ENABLE = new SettingKey<>("live_pk_mode_contour_enable", "PK模式下是否绘制人像", bool, bool, true);
        LIVE_ADMIN_PAY_HINT_SIMPLIFY = new SettingKey<>("live_admin_pay_hint_simplify", bool, "管理员弹幕付费提示文案简化");
        LIVE_ENABLE_VOICE_TO_TEXT = new SettingKey<>("live_use_voice_to_text", "启用语音转文字", bool, bool);
        ENABLE_PROHIBIT_HOT_ROOM_COMMENT = new SettingKey<>("enable_prohibit_hot_room_comment", "评论置灰是否开启", bool2, bool2);
        HW_LAYER_CONFIG = new SettingKey<>("hw_layer_config", "HwLayer配置", new C1613760rzH(), new C1613760rzH());
        COMMENT_PROMOTION_DELAY = new SettingKey<>("comment_promotion_delay", 0, "进直播间几秒之后出现评论引导");
        LIVE_HOTSOON_FOLLOW_GUIDE_NEW_STYLE = new SettingKey<>("live_hotsoon_follow_guide_new_style", "火山是否开启关注引导弹窗新样式", bool2, bool2);
        LIVE_ENABLE_MERGE_DRAWER_VIEW_VISIABLE = new SettingKey<>("live_enable_merge_drawer_view_visiable", "聚合直播抽屉切换房间是否隐藏某些view，以达到无感知的清屏", bool, bool);
        C1646570sqC c1646570sqC = new C1646570sqC();
        c1646570sqC.LIZ();
        C1646570sqC c1646570sqC2 = new C1646570sqC();
        c1646570sqC2.LIZ();
        MATCH_ROOM_TOOLBAR_CONFIG = new SettingKey<>("match_room_toolbar_config", "赛事直播间toolbar setting控制", c1646570sqC, c1646570sqC2);
        LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_TASK_ENABLE = new SettingKey<>("live_core_single_view_mode_trigger_task_enable", "单View模式是否开启triggerTask", bool2, bool2);
        LIVE_CORE_SINGLE_VIEW_MODE_TRIGGER_FPS = new SettingKey<>("live_core_single_view_mode_trigger_fps", "单View模式开启triggerTask下的帧率", 15L, 15L);
        MULTI_LINK_BASE_COMMON_WINDOW_SUPPORT_VIDEO_POSITION_EXT_INFO = new SettingKey<>("multi_link_base_common_window_support_video_position_ext_info", "通用布局下支持从VideoPositionExtInfo中获取livecore和rtc参数的uiLayout列表", Arrays.asList("102", "103", "104", "105", "106", "107", "108", "5", "11", "12", "3"), Arrays.asList("102", "103", "104", "105", "106", "107", "108", "5", "11", "12", "3"));
        LIVE_LINKMIC_VOICE_WAVE_ENHANCE_STYLE = new SettingKey<>("live_linkmic_voice_wave_enhance_style", 2, "连麦语音声波配置");
        DYNAMIC1v6_HORIZONTAL_LINKMIC_ENABLE = new SettingKey<>("dynamic1V6_horizontal_linkmic_enable", "伴侣横屏开播迁移浮窗布局是否支持横屏上麦", bool2, bool2);
        LIVE_AUDIENCE_RESOLUTION_STALLMONITOR = new SettingKey<>("live_audience_resolution_stall_monitor_configs", "看播端清晰度降级相关的配置", new C1948007dL(), new C1948007dL());
        LIVE_BYTE_CAST_CONFIG = new SettingKey<>("live_byte_cast_config", "自研投屏配置", new C1785706sG(), new C1785706sG());
        LIVE_BYTE_CAST_XSG_DANMAKU = new SettingKey<>("live_byte_cast_xsg_danmaku", "自研投屏直播场景投弹幕实验开关", bool, bool);
        LIVE_ENABLE_SERVER_CONTROL_MESSAGE = new SettingKey<>("live_enable_server_control_message", "右上角人数统一口径消息重构", bool, bool);
        LIVE_ENABLE_SERVER_CONTROL_MSEQ_USERS = new SettingKey<>("live_enable_server_control_mseq_users", "右上角人数统一口径重构", bool, bool);
        LIVE_ENABLE_SERVER_CONTROL_MESSAGE_VS = new SettingKey<>("live_enable_server_control_message_vs", "VS 使用右上角人数统一口径重构", bool, bool);
        LIVE_SHORT_TOUCH_ACCESSIBILITY = new SettingKey<>("live_short_touch_accessibility", "短触图标无障碍开关", bool, bool);
        LIVE_STICKER_GIFT_EFFECT_PLAY_INTERVAL = new SettingKey<>("live_sticker_gift_effect_play_interval", "人脸礼物特效播放间隔", 0, 0);
        TRAY_QUEUE_OPTIMIZE_AND_ANIMATION_NEW = new SettingKey<>("tray_queue_optimize_and_new_animation_new", "000 对照组\n001 开启队列优化+托盘固定时间\n010 开启队列优化+托盘非固定时间\n", 0, 0);
        TRAY_QUEUE_OPTIMIZE_AND_ANIMATION = new SettingKey<>("tray_queue_optimize_and_new_animation", "000 对照组\n001 开启队列优化+特效解耦\n011 开启队列优化+特效解耦+托盘阶梯时间\n010 什么都不开（托盘阶梯时间依赖队列优化）\n100 开启人脸特效新队列", 0, 0);
        LIVE_SMALL_GIFT_VIEW_SINGLE_CHANNRL = new SettingKey<>("live_small_gift_view_single_channel", "礼物托盘单通道", new Object() { // from class: X.0sql

            @SerializedName(Scene.SCENE_SERVICE)
            public int LIZ;
        }, new Object() { // from class: X.0sql

            @SerializedName(Scene.SCENE_SERVICE)
            public int LIZ;
        });
        LIVE_SMALL_GIFT_VIEW_MOVE_DOWN = new SettingKey<>("live_small_gift_view_move_down", "横屏直播间小托盘下移", bool, bool);
        LIVE_GIFT_TRAY_QUEUE_LENGTH = new SettingKey<>("live_gift_tray_queue_length", "托盘队列长度", Integer.valueOf(LivePhotoEditExperiments.DEFAULT), Integer.valueOf(LivePhotoEditExperiments.DEFAULT), true);
        LIVE_GIFT_TRAY_DURATION_OPT = new SettingKey<>("live_gift_tray_duration_opt", "礼物托盘耗时优化", bool2, bool);
        LIVE_GIFT_EFFECT_PLAY_INTERVAL = new SettingKey<>("live_gift_effect_play_interval", "礼物特效播放间隔", 0, 0);
        LIVE_GIFT_NEW_TRAY_STYLE_ENABLE = new SettingKey<>("live_gift_new_tray_style_enable", "是否开启礼物托盘改造新样式", bool2, bool2);
        LIVE_GIFT_HOTROOM_OPTIMIZE_SWITCH = new SettingKey<>("live_gift_hotroom_optimize_switch", "高热直播间客户端逻辑开关, 0b01 mp4礼物过期, 0b10 人脸礼物过期", 0, 0);
        LIVE_REPLAY_SHARE_VIEW_ENABLE = new SettingKey<>("live_replay_share_view_enable", "播放器启播时是否共享simpleMediaView", bool, bool);
        LIVE_DISABLE_HOST_STATUS_BAR_CONTROL = new SettingKey<>("live_disable_host_status_bar_control", "禁止宿主控制直播activity的沉浸式，由直播内部fragment控制", bool, bool);
        LIVE_ENABLE_FORCE_CLEAR_AUTH = new SettingKey<>("live_enable_force_clear_auth_info", "onTokenInvalid时是否允许强制清楚AuthInfo缓存", bool, bool);
        LIVE_GIFT_CONSUME_REMIND_CONFIG = new SettingKey<>("live_gift_consume_remind_config", "是否显示礼物消费提醒入口", new LiveGiftConsumerRemindConfig(), new LiveGiftConsumerRemindConfig());
        LIVE_MATCH_ATMOSPHERE_DEGRADE_CONFIG = new SettingKey<>("live_match_atmosphere_degrade_config", "赛事直播间中低端机平台氛围降级配置", new Object() { // from class: X.0sqS

            @SerializedName("min_score")
            public double LIZ;

            @SerializedName("enable")
            public boolean LIZIZ;
        }, new Object() { // from class: X.0sqS

            @SerializedName("min_score")
            public double LIZ;

            @SerializedName("enable")
            public boolean LIZIZ;
        });
        LIVE_REPLAY_VS_DYNAMIC_GIFT_ICON_ENABLE = new SettingKey<>("live_replay_vs_dynamic_gift_icon_enable", "是否允许节目直播间单独配置礼物icon", bool2, bool2);
        LIVE_ENABLE_PORTRAIT_SCREENSHOT = new SettingKey<>("live_enable_portrait_screenshot", bool2, "是否允许有竖屏截屏ToolbarButton");
        LIVE_SAAS_FIX_ACTIVITY_ORIENTATION = new SettingKey<>("live_saas_fix_activity_orientation", "修复重力感应导致的交互框架错乱", bool, bool);
        LIVE_SAAS_CELLULAR_OPT_ENABLE = new SettingKey<>("live_saas_cellular_opt_enable", "非wifi观看toast优化", bool2, bool2);
        LIVE_SUMMER_CONFIG = new SettingKey<>("live_summer_config", "预热框架summer的配置", new C2273001DrD(), new C2273001DrD());
        LIVE_WIDGET_ASYNC_PRELOAD_ENABLE = new SettingKey<>("live_widget_async_preload_enable", "直播widget异步预加载开关", bool2, bool2);
        LIVE_WIDGET_SYNC_PRELOAD_ENABLE = new SettingKey<>("live_widget_sync_preload_enable", "直播widget同步预加载开关", bool2, bool2);
        LIVE_GAME_PAD_CARD_ANIMATION_V2 = new SettingKey<>("live_cooperation_partner_animation_optimize2", "小手柄、讲解卡动画配置", 0, 0);
        LIVE_GAME_PROMOTE_CARD_ANIMATION_V2_CONFIG = new SettingKey<>("live_cooperation_partner_card_animation_v2_config", "游戏联运讲解卡动画重构开关", new Object() { // from class: X.0sqn

            @SerializedName("enable")
            public boolean LIZ;

            @SerializedName("event_timeout")
            public long LIZIZ = 2000;
        }, new Object() { // from class: X.0sqn

            @SerializedName("enable")
            public boolean LIZ;

            @SerializedName("event_timeout")
            public long LIZIZ = 2000;
        });
        LIVE_GAME_DOWNLOADED_ANIMATION_ENABLE = new SettingKey<>("live_cooperation_partner_downloaded_animation_optimize", "联运游戏下载进度条及下载完成动画开关配置", 0, 1);
        LIVE_COOPERATION_PARTNER_XINGTU_MERGE_HANDLE_IM = new SettingKey<>("live_cooperation_partner_xingtu_merge_handle_im", "星图融合讲解卡 IM 消息处理实验", bool, bool);
        LIVE_AI_GAME_CONFIG_FOR_BUSINESS = new SettingKey<>("live_ai_game_predict_for_business", "直播游戏联运端智能业务侧配置", new C19611211hL(), new C19611211hL());
        LIVE_GAME_PROMOTE_PROP_CONFIG = new SettingKey<>("live_cooperation_partner_prop_explain_card_config", "道具售卖配置", new C1535505t0(), new C1535505t0());
        LIVE_GAME_PROMOTE_RESERVATION_CONFIG = new SettingKey<>("live_cooperation_partner_reserve_explain_card_config", "预约讲解卡展示", new C1535605t1(), new C1535605t1());
        LIVE_GAME_PROMOTE_INTRODUCE_CARD_DURATION = new SettingKey<>("live_cooperation_partner_explain_duration", " 游戏推广讲解卡展示秒数, 用于观众端 AB 实验", -1, -1);
        LIVE_GAME_PROMOTE_CONFIG = new SettingKey<>("live_cooperation_partner_entrance_config", "是否允许观众端展示游戏推广入口和讲解卡，0不展示 1展示", new C060G(), new C060G());
        LIVE_GAME_PROMOTE_PROP_EXP_ENABLE = new SettingKey<>("live_cooperation_partner_prop_exp_enable", "道具显隐实验", 1, 1);
        LIVE_GAME_PROMOTE_CARD_TIMER_DEBUG_CONFIG = new SettingKey<>("live_cooperation_partner_timer_intro_debug_config", "游戏联运定时讲解测试配置", new Object() { // from class: X.09W9

            @SerializedName("debug_timer_card")
            public boolean LIZ;

            @SerializedName("introduce_duration")
            public long LIZIZ = 10;

            @SerializedName("timer_span")
            public long LIZJ = 15;

            @SerializedName("timer_loop_cnt")
            public long LIZLLL = 5;
        }, new Object() { // from class: X.09W9

            @SerializedName("debug_timer_card")
            public boolean LIZ;

            @SerializedName("introduce_duration")
            public long LIZIZ = 10;

            @SerializedName("timer_span")
            public long LIZJ = 15;

            @SerializedName("timer_loop_cnt")
            public long LIZLLL = 5;
        });
        LIVE_GAME_PROMOTE_CARD_TIMER_CONFIG = new SettingKey<>("live_cooperation_partner_timer_intro_enable", "游戏联运定时讲解开关", 0, 0);
        LIVE_COOPERATION_PARTNER_ENTRANCE_EFFECT_CONFIG = new SettingKey<>("live_cooperation_partner_entrance_effect_config", "小手柄动效加强", new Object() { // from class: X.0sqt

            @SerializedName("enable_effect_enhance")
            public int LIZ;

            @SerializedName("effect_interval")
            public int LIZIZ;

            @SerializedName("icon_enable_effect_enhance")
            public int LIZJ;

            @SerializedName("icon_effect_interval")
            public int LIZLLL;
        }, new Object() { // from class: X.0sqt

            @SerializedName("enable_effect_enhance")
            public int LIZ;

            @SerializedName("effect_interval")
            public int LIZIZ;

            @SerializedName("icon_enable_effect_enhance")
            public int LIZJ;

            @SerializedName("icon_effect_interval")
            public int LIZLLL;
        });
        LIVE_GAME_PROMOTE_MONITOR_LINK_CONFIG = new SettingKey<>("live_cooperation_partner_track_link_switch", "游戏联运监控链接开关", bool2, bool);
        LIVE_GAME_PROMOTE_DOWNLOAD_TRACE_ID_CONFIG = new SettingKey<>("live_cooperation_partner_download_trace_id_config", "游戏联运讲解卡下载按钮请求trace_id开关", bool, bool);
        LIVE_GAME_PROMOTE_DOWNLOAD_INFO_CONFIG = new SettingKey<>("live_cooperation_partner_download_info_config", "游戏联运下载按钮请求下载信息开关", bool, bool);
        LIVE_GAME_PROMOTE_CENTER_AD_ID_CONFIG = new SettingKey<>("live_cooperation_partner_center_ad_id_config", "游戏联运透传ad_id给游戏中心开关", bool, bool);
        LIVE_GAME_ORDER_WIFI_AUTO_DOWNLOAD = new SettingKey<>("live_game_order_wifi_auto_download", "新游预约成功后是否自动wifi下载", bool2, bool2);
        LIVE_GAME_ANCHOR_PROMOTE_DATA_INFO_SCHEMA = new SettingKey<>("live_anchor_promote_data_info_schema", "直播游戏主播推广数据信息", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_game_douyin%2Fpages%2Fanchor_promote%2Fpromote_data_info%2Ftemplate.js%3FinitialProps%3D%255B%2522setting%253Alive_anchor_promotion_detail_url_config%2522%255D", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_game_douyin%2Fpages%2Fanchor_promote%2Fpromote_data_info%2Ftemplate.js%3FinitialProps%3D%255B%2522setting%253Alive_anchor_promotion_detail_url_config%2522%255D");
        LIVE_DYNAMIC_DETAIL_LYNX_CONFIG = new SettingKey<>("live_dynamic_detail_lynx_config", "动态化详情页lynx资源配置", new HashMap(), new HashMap());
        LIVE_GAME_PROMOTE_DOWNLOAD_SETTING_CONFIG = new SettingKey<>("game_promote_download_settings", "联运下载settings配置", "", "");
        LIVE_GAME_CENTER_DOWNLOAD_SETTING_CONFIG = new SettingKey<>("game_center_download_config", "游戏中心下载器配置", "", "");
        LIVE_GAME_PROMOTE_DETAIL_STYLE_CONFIG = new SettingKey<>("live_cooperation_partner_detail_style", "游戏详情页改版实验配置", 4, 4);
        LIVE_GAME_COMMENT_INSTALL_CHECK_CONFIG = new SettingKey<>("live_game_comment_install_check", "游戏联运点击打分、去评价检查游戏是否安装", bool, bool2);
        LIVE_GAMECP_DOWNLOAD_DISGUISED_PROGRESS_ENABLE = new SettingKey<>("live_gamecp_download_disguised_progress_enable", "是否展示伪装进度条", bool2, bool2);
        LIVE_GAME_PROMOTE_RANKLIST_SETTING_ENTRANCE = new SettingKey<>("live_game_promote_ranklist_setting_entrance", "玩家榜上榜设置入口", 1, 1);
        LIVE_GAME_PROMOTE_ADD_PLAYER_LIST_ENABLE = new SettingKey<>("live_cooperation_partner_add_player_list_enable", "付费用户加入玩家榜开关", bool2, bool2);
        LIVE_COMMON_MINOR_INTERCEPT = new SettingKey<>("live_common_minor_intercept", "未成年拦截开关", bool, bool, true);
        LIVE_GAME_PROMOTE_GAME_DETAIL_MERGE = new SettingKey<>("live_game_promote_game_detail_merge", "游戏联运下载和预约详情页合并", bool2, bool2);
        LIVE_GM_NEW_TRACK_CONFIG = new SettingKey<>("live_gm_new_track_config", "游戏联运埋点2.0上报开关", new HashMap(), new HashMap());
        LIVE_COOPERATION_PARTNER_DOWNLOAD_PROGRESS = new SettingKey<>("live_cooperation_partner_download_progress", "上报下载进度条埋点", bool, bool);
        LIVE_COOPERATION_PARTNER_ENTRANCE_OPTIMIZE = new SettingKey<>("live_cooperation_partner_entrance_optimize", "小手柄单个带玩游戏分发链路优化配置", bool2, bool);
        LIVE_GAME_PROMOTE_GECKO_ACTIVATE_CONFIG = new SettingKey<>("live_cooperation_partner_entrance_optimize", "小手柄单个带玩游戏分发链路优化配置", new C037X(false, null), new C037X(false, null));
        GIFT_TRAY_HAS_UNIFORM_BACKGROUND_COLOR = new SettingKey<>("gift_tray_has_uniform_background_color", "礼物托盘底色回收实验", bool2, bool2);
        LIVE_FOLLOW_APPEND_RECO = new SettingKey<>("live_follow_append_reco", "从特定的入口（关注story）进来，直播内流先关注列表后feed", bool2, bool2);
        LIVE_ENABLE_TIMOR_NEW_EXPLAIN_CARD = new SettingKey<>("enable_timor_new_explain_card", "是否启用直播间小程序卡新样式", 0, 0);
        EC_LIVE_ENTER_ROOM_METHOD_OPT = new SettingKey<>("ec_live_enter_room_method_opt", "电商进房耗时优化", bool, bool);
        LIVE_YU_E_JIAO_YAN = new SettingKey<>("live_yu_e_jiao_yan", "送礼jsb余额校验", bool2, bool2);
        LIVE_ENABLE_GC_INHIBITION = new SettingKey<>("live_enable_gc_inhibition", "直播间滑动场景GC抑制开关", new Object() { // from class: X.0aOJ

            @SerializedName("timeout_enter_room")
            public int LIZ;

            @SerializedName("timeout_live_room_scroll")
            public int LIZIZ;

            @SerializedName("timeout_open_hybrid")
            public int LIZJ;
        }, new Object() { // from class: X.0aOJ

            @SerializedName("timeout_enter_room")
            public int LIZ;

            @SerializedName("timeout_live_room_scroll")
            public int LIZIZ;

            @SerializedName("timeout_open_hybrid")
            public int LIZJ;
        });
        LIVE_ROOM_GUIDE_CONFIG = new SettingKey<>("live_room_guide_transform_config", new TypeToken<List<Object>>() { // from class: X.0sqA
        }.getType(), new ArrayList());
        LIVE_OPEN_PLATFORM_MICROAPP_SETTINGS = new SettingKey<>("live_open_platform_microapp_settings", "直播开平小程序相关配置", new C1470440oG7(), new C1470440oG7());
        ROOM_INFO_BANNER_URL = new SettingKey<>("room_info_banner_url", "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/main_lynx_saas/pages/room_info_banner/template.js", "", "");
        USE_MIDDLE_LOGGER = new SettingKey<>("live_use_middle_logger", "修改logger方式", bool, bool);
        PRELOAD_COMMERCE_FLOAT_WINDOW_VIEW = new SettingKey<>("preload_commerce_float_window_view", "预加载直播小窗布局", bool2, bool2);
        LIVE_MATCH_MESSAGE_CONFIG = new SettingKey<>("live_match_message_config", "节目聚合、对抗消息降级配置", new Object() { // from class: X.0rsp

            @SerializedName("confront_degrade_config")
            public boolean LIZ;

            @SerializedName("match_hot_degrade_config")
            public boolean LIZIZ;

            @SerializedName("degrade_config")
            public C1609770rsq LIZJ;

            /* JADX WARN: Type inference failed for: r2v0, types: [X.0rsq] */
            {
                final float f = 0.0f;
                final boolean z = true;
                this.LIZJ = new Object(f, z) { // from class: X.0rsq

                    @SerializedName("low_score_degrade")
                    public float LIZ;

                    @SerializedName("dynamic_degrade")
                    public boolean LIZIZ = true;
                };
            }
        }, new Object() { // from class: X.0rsp

            @SerializedName("confront_degrade_config")
            public boolean LIZ;

            @SerializedName("match_hot_degrade_config")
            public boolean LIZIZ;

            @SerializedName("degrade_config")
            public C1609770rsq LIZJ;

            /* JADX WARN: Type inference failed for: r2v0, types: [X.0rsq] */
            {
                final float f = 0.0f;
                final boolean z = true;
                this.LIZJ = new Object(f, z) { // from class: X.0rsq

                    @SerializedName("low_score_degrade")
                    public float LIZ;

                    @SerializedName("dynamic_degrade")
                    public boolean LIZIZ = true;
                };
            }
        });
        LIVE_WINDOW_PIP_MODE_ENABLE = new SettingKey<>("live_enable_picture_in_picture_mode", "画中画模式开关", bool2, bool2);
        LIVE_STOCK_OF_FOLLOW_SHOW = new SettingKey<>("live_stock_of_follow_show", "关注关系增量弹窗开关", bool2, bool2);
        LIVE_STOCK_OF_FOLLOW_FREQ = new SettingKey<>("sync_follow_max_weekly", "关注关系增量弹窗频控", new Object() { // from class: X.0sqm

            @SerializedName("sync_follow_limit_count")
            public int LIZ = 5;

            @SerializedName("sync_follow_max_weekly")
            public int LIZIZ = 1;
        }, new Object() { // from class: X.0sqm

            @SerializedName("sync_follow_limit_count")
            public int LIZ = 5;

            @SerializedName("sync_follow_max_weekly")
            public int LIZIZ = 1;
        });
        LIVE_FOLLOW_APPEND_RECO_NEW_CONFIG = new SettingKey<>("live_follow_append_rec_new_config", "从特定的入口（关注story）进来，直播内流先关注列表后feed替换content_type & channel_id", new Object() { // from class: X.0sqc

            @SerializedName("enable")
            public boolean LIZ;

            @SerializedName("channel_id")
            public String LIZIZ = "167051";
        }, new Object() { // from class: X.0sqc

            @SerializedName("enable")
            public boolean LIZ;

            @SerializedName("channel_id")
            public String LIZIZ = "167051";
        });
        GIFT_ACTIVITY_ANIMATION_CONFIG = new SettingKey<>("live_gift_activity_animation_config", "活动特效相关配置", new C1626840sKN(), new C1626840sKN());
        LIVE_ENABLE_SCOPE_MODULES = new SettingKey<>("live_enable_scope_modules", "启用Scope模块清单代码生成", bool2, bool2);
        LIVE_GCP_DETAIL_CLEAN_SCREEN_ENABLE = new SettingKey<>("live_gcp_detail_clean_screen_enable", "游戏场景支持清屏", bool, bool);
        LIVE_CLOUD_GAME_INDIVIDUAL_CONTROL_AUDIO = new SettingKey<>("live_cloud_game_individual_control_audio", "云游戏场景是否能单独控制直播声音的开关", bool, bool);
        LIVE_ENABLE_SURFACEVIEW_ATTACH_FIX = new SettingKey<>("live_enable_surfaceview_attach_fix", "surfaceview attach", bool2, bool2);
        LIVE_FEATURE_CONFIG_ENABLE = new SettingKey<>("live_feature_config_enable", "直播特征包配置", bool, bool);
        LIVE_PERFORMANCE_CLOSE_ALL_FPS_TRACER = new SettingKey<>("live_performance_close_all_fps_tracer", "FPS采集全量关闭", bool2, bool2);
        LIVE_PERFORMANCE_RELEASE_FPS_TRACER_OPT = new SettingKey<>("live_performance_release_fps_tracer_opt", "FPS release自动stop采集", bool2, bool2);
        LIVE_REVENUE_AUTO_OPEN_PROFILE_CARD = new SettingKey<>("live_revenue_auto_open_profile_card", "营收装扮特效播放后，是否自动打开资料卡", bool2, bool2);
        LIVE_COLLECT_PB_REQUEST_PATH = new SettingKey<>("live_collect_pb_request_path", "采集请求返回体，如果是PB，上报path埋点", bool, bool);
    }
}
