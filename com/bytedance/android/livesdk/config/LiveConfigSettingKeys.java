package com.bytedance.android.livesdk.config;

import X.AnonymousClass0943;
import X.C026G;
import X.C0CUP;
import X.C0QE5;
import X.C0QEG;
import X.C0ZYY;
import X.C0ZZL;
import X.C1284504tc;
import X.C1442060nWL;
import X.C1445520nbv;
import X.C1451270nlC;
import X.C1521605ql;
import X.C15856062p;
import X.C1617030s4Y;
import X.C1638150scc;
import X.C1640930sh6;
import X.C1774506qS;
import X.C17U8;
import X.C17WZ;
import X.C19784312Mc;
import X.C21072317Rm;
import X.C21203417rZ;
import X.C21203517ra;
import X.C21203617rb;
import X.C21203717rc;
import X.C21203817rd;
import X.C21203917re;
import X.C21204017rf;
import X.C21204117rg;
import X.C21204217rh;
import X.C21204317ri;
import X.C21204417rj;
import X.C21204517rk;
import X.C21204617rl;
import X.C21204717rm;
import X.C21204817rn;
import X.C21204917ro;
import X.C21205017rp;
import X.C21205117rq;
import X.C21205217rr;
import X.C21205317rs;
import X.C21205417rt;
import X.C21205517ru;
import X.C21205917ry;
import X.C21255617zz;
import X.C2258461DLd;
import X.C2344141Gif;
import X.C2387891ISy;
import X.C2405381IzF;
import X.C274630Aio;
import X.C274710Aiw;
import X.C275860Akn;
import X.C277970AoC;
import X.C278510Ap4;
import X.C278520Ap5;
import X.C282370AvI;
import X.C319950CZi;
import X.C624850OWa;
import X.C784220Uin;
import X.C811702zY;
import X.C811802zZ;
import X.C903470ZPq;
import X.C904900ZVd;
import X.C906880Zb9;
import X.C907890Zcm;
import X.C929620aBp;
import X.C935660aLZ;
import X.C955100aqv;
import X.C957860avN;
import X.C964920b6l;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.FeedDraw;
import com.bytedance.android.livehostapi.business.depend.elder.LiveElderModeConfig;
import com.bytedance.android.livesdk.common.Constants;
import com.bytedance.android.livesdk.config.feed.LiveFeedDynamicConfig;
import com.bytedance.android.livesdk.config.feed.LiveFeedUrlDrawerConfig;
import com.bytedance.android.livesdk.config.feed.LiveFeedUrlLiveChannelClickConfig;
import com.bytedance.android.livesdk.config.feed.LiveFeedUrlLiveMergeClickConfig;
import com.bytedance.android.livesdk.config.link.SwitchCameraFrequencyConfig;
import com.bytedance.android.livesdk.config.setting.LiveWRDSConfig;
import com.bytedance.android.livesdk.live.model.Camera2AB;
import com.bytedance.android.livesdk.live.model.LiveDrawerUrl;
import com.bytedance.android.livesdk.live.model.LiveInnerUrl;
import com.bytedance.android.livesdk.performance.LiveDegradeThresholdSetting;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.model.LiveRoomAPMConfig;
import com.bytedance.android.livesdkapi.model.LiveTicketExpandSetting;
import com.bytedance.android.livesdkapi.model.PlayerApplogConfig;
import com.bytedance.android.livesdkapi.model.PlayerBlackScreenMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerFeatureConfig;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerTrafficMonitorConfig;
import com.bytedance.android.livesdkapi.model.VolumeDetectConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes39.dex */
public interface LiveConfigSettingKeys extends LiveConfigSimplifySettingKeys {
    public static final SettingKey<C21205317rs> ACCOUNT_AUTH_GUIDE;
    public static final SettingKey<Boolean> ACTIVITYK_DURATION_ENVELOPE_ENABLE;
    public static final SettingKey<Boolean> ALLOW_NO_COMMON_PARAM_FOR_DOWNLOAD;
    public static final SettingKey<List<String>> ALLOW_SCHEMA_SYSTEM_HANDLE_LIST;
    public static final SettingKey<Boolean> ANCHOR_COMMENT_LIST_NEW_STYLE;
    public static final SettingKey<Boolean> ANCHOR_SEI_DE_DUPLICATION_OPT_ENABLE;
    public static final SettingKey<Boolean> ANCHOR_SEI_UPDATE_ENABLE;
    public static final SettingKey<List<String>> ANDROID_LIVE_GECKO_CHANNEL;
    public static final SettingKey<List<String>> ANDROID_LIVE_GECKO_PATTERN;
    public static final SettingKey<Boolean> ANDROID_LIVE_GECKO_SWITCH;
    public static final SettingKey<Boolean> ASYNC_LOAD_GIFT_RESOURCE_WHEN_APP_LAUNCH;
    public static final SettingKey<Integer> AUDIENCE_PING_INTERVAL;
    public static final SettingKey<Boolean> AUDIO_TALK_STATE_SEI;
    public static final SettingKey<C907890Zcm> BACKGOUND_RESOLUTION_CONFIG;
    public static final SettingKey<C278520Ap5> BACK_TO_PRE_ROOM_SETTING;
    public static final SettingKey<C278510Ap4> BACK_TO_PRE_ROOM_SETTING_V2;
    public static final SettingKey<Integer> BLOCK_TIP_STYLE_WITHOUT_AUTH;
    public static final SettingKey<C15856062p> BROADCAST_RECORD_TIP_CONFIG;
    public static final SettingKey<Boolean> BROADCAST_TASK_ENTRY_SHOW;
    public static final SettingKey<String> BROADCAST_TASK_LIST_URL;
    public static final SettingKey<Camera2AB> CAMERA_AB_SETTING_KEY;
    public static final SettingKey<SwitchCameraFrequencyConfig> CAMERA_FREQUENCY_CONFIG;
    public static final SettingKey<Boolean> CAN_GO_BACK_ROCKET;
    public static final SettingKey<HashMap<String, String>> CHANNEL_ID_BY_SCENE;
    public static final SettingKey<String> CHARGE_PROTOCOL;
    public static final SettingKey<C1284504tc> CLOSE_GUIDE_CONFIG;
    public static final SettingKey<C1521605ql> CLOSE_REMAIN_RULE_CONFIG;
    public static final SettingKey<String> COIN_TASK_REMAIN_URL;
    public static final SettingKey<List<String>> CUSTOM_INSITE_PUSH_APPID_WHITELIST;
    public static final SettingKey<String> DAILY_RANK_HOUR_TAB_LYNX_SCHEME;
    public static final SettingKey<JsonObject> DAILY_RANK_LYNX_FILTER_RESULT;
    public static final SettingKey<String> DAILY_RANK_LYNX_SCHEME;
    public static final SettingKey<Boolean> DEBUG_INFO_IN_ROOM;
    public static final SettingKey<Boolean> DEBUG_LIVE_SLIDE_GUIDE_NO_LIMIT;
    public static final SettingKey<Boolean> DEBUG_SHOW_ENTER_KEY;
    public static final SettingKey<C964920b6l> DEEP_LINK_CONFIG;
    public static final SettingKey<Integer> DIGG_ANIM_STAGE_1_COUNT;
    public static final SettingKey<Integer> DIGG_ANIM_STAGE_2_COUNT;
    public static final SettingKey<Integer> DIGG_ANIM_STAGE_3_COUNT;
    public static final SettingKey<Boolean> DISABLE_CNY_C;
    public static final SettingKey<Boolean> DISABLE_OLD_LIVE_AD_PARAMS;
    public static final SettingKey<Boolean> DOODLE_PRE_DOWNLOAD;
    public static final SettingKey<String> DOUYIN_COMMON_CERTIFICATION_URL;
    public static final SettingKey<Boolean> DOUYIN_KTV_VOICE_VOLUME_ADJUST_ENABLE;
    public static final SettingKey<String> DOU_PLUS_INDICATOR_DATA_URL;
    public static final SettingKey<Boolean> DRAWER_MULTI_TAB_ENABLE;
    public static final SettingKey<Boolean> DUMP_WIDGET;
    public static final SettingKey<Boolean> ENABLE_ASYNC_UPDATE_SETTINGS;
    public static final SettingKey<Boolean> ENABLE_AUDIO_FOCUS_BACKGROUND;
    public static final SettingKey<Boolean> ENABLE_BACKGROUND_PULL_STREAM_STOP;
    public static final SettingKey<Boolean> ENABLE_BACK_PRE_ROOM_INTERCEPTOR;
    public static final SettingKey<Boolean> ENABLE_BARRAGE_VIEWHOLDER_RECREATED;
    public static final SettingKey<Boolean> ENABLE_BARRAGE_VIEW_REUSE;
    public static final SettingKey<Boolean> ENABLE_DCD_PROFILE_STYLE;
    public static final SettingKey<Boolean> ENABLE_DXT_HORIZONTAL_GIFT_LIST_OVERLAP;
    public static final SettingKey<Boolean> ENABLE_DYNAMIC_TOOLBAR_BUTTON;
    public static final SettingKey<Boolean> ENABLE_FULL_MULTI_ROOM_LIST_PROVIDER;
    public static final SettingKey<Boolean> ENABLE_INIT_DURATION_REPORT_OPT;
    public static final SettingKey<Boolean> ENABLE_LANDSCAPE_BARRAGE_OPT;
    public static final SettingKey<Boolean> ENABLE_LONG_PRESS_IN_ROOM;
    public static final SettingKey<Boolean> ENABLE_LYNX_OFFLINE;
    public static final SettingKey<Boolean> ENABLE_LYNX_QR_SCAN;
    public static final SettingKey<Boolean> ENABLE_LYNX_REAL_SHARE_GROUP;
    public static final SettingKey<Boolean> ENABLE_LYNX_SHARE_GROUP;
    public static final SettingKey<Boolean> ENABLE_LYNX_VERIFY_GECKO_RESOURCE;
    public static final SettingKey<Boolean> ENABLE_PB_PREFETCH;
    public static final SettingKey<Boolean> ENABLE_PB_PREFETCH_SHRINK;
    public static final SettingKey<Boolean> ENABLE_PB_REQUESTS;
    public static final SettingKey<Boolean> ENABLE_SCHEME_FORCE_HOST;
    public static final SettingKey<Boolean> ENABLE_SMOOTH_SWITCH;
    public static final SettingKey<Boolean> ENABLE_STREAM_ABNORMAL_ACTION;
    public static final SettingKey<Boolean> ENABLE_SUPPORT_ENTER_SAME_ROOM;
    public static final SettingKey<Boolean> ENABLE_SWITCH_DEFAULT_RESOLUTION;
    public static final SettingKey<Boolean> ENABLE_UPLOAD_FEED_ERROR;
    public static final SettingKey<Boolean> ENABLE_USE_BADGE_LIST;
    public static final SettingKey<Boolean> ENABLE_USE_BD_ACCOUNT_TICKET_NEW;
    public static final SettingKey<Boolean> ENABLE_WEBVIEW_HARDWARE_ACCELERATION;
    public static final SettingKey<HashMap<String, String>> ENTER_FROM_MERGE_BY_SCENE;
    public static final SettingKey<HashMap<String, String>> ENTER_METHOD_BY_SCENE;
    public static final SettingKey<C17WZ> FANS_CLUB_LYNX_URL_GROUP;
    public static final SettingKey<Boolean> FIX_SLIDE_OUT_UNMUTE;
    public static final SettingKey<Boolean> GIFT_MESSAGE_NEW_STRUCT;
    public static final SettingKey<Integer> GLIDE_TASK_GUIDE_COUNT;
    public static final SettingKey<Integer> GLIDE_TASK_GUIDE_DISAPPEAR;
    public static final SettingKey<String> GLIDE_TASK_GUIDE_SCHEMA;
    public static final SettingKey<Integer> GLIDE_TASK_GUIDE_STYLE;
    public static final SettingKey<Integer> GLIDE_TASK_GUIDE_TIME;
    public static final SettingKey<Integer> GLIDE_TASK_REMAIN_COUNT;
    public static final SettingKey<String> GLIDE_TASK_REMAIN_SCHEMA;
    public static final SettingKey<Boolean> GUIDE_DIALOG_PAUSE_ENABLE;
    public static final SettingKey<String> H5_DIALOG_EXCHANGE;
    public static final SettingKey<Float> HEIGHT_OF_SMALL_WHITE_BAR_FOR_FULL_SCREEN;
    public static final SettingKey<Boolean> HOST_NOTIFICATION_ENABLE;
    public static final SettingKey<Integer> HYBRID_DEBOUNCE_SWITCH;
    public static final SettingKey<String[]> HYBRID_FONT_SCALE_PAGE_LIST;
    public static final SettingKey<List<C319950CZi>> IES_REWRITE_SCHEMES;
    public static final SettingKey<List<C0CUP>> IES_STOP_EXCUTE_SCHEMES;
    public static final SettingKey<Integer> INTERACT_VENDOR;
    public static final SettingKey<Boolean> INTERCEPT_DISPOSED_ROOMS;
    public static final SettingKey<C21205117rq> INTERNAL_AUTH_DIALOG_CONTENT_CONFIG;
    public static final SettingKey<Boolean> INTERNAL_AUTH_USE_NEW;
    public static final SettingKey<C21205017rp> INTERNAL_FOLLOW_SYNC_CONTENT_CONFIG_SETTING_KEY;
    public static final SettingKey<C21205217rr> INTERNAL_PHONE_NUMBER_AUTH_CONTENT_CONFIG;
    public static final SettingKey<Boolean> INVITE_PANEL_ENABLE_CALLING_ICON;
    public static final SettingKey<Boolean> JSB_ENABLE_PERMISSION_CHECK;
    public static final SettingKey<Map<String, String>> LINK_AUDIO_CONFIG;
    public static final SettingKey<Boolean> LINK_ENABLE_LOCAL_UPDATE_ONLINE_LIST;
    public static final SettingKey<Boolean> LINK_INTERACT_AUDIENCE_OPT_ENABLE;
    public static final SettingKey<List<String>> LINK_MONITOR_EVENT_BLACK_LIST;
    public static final SettingKey<Boolean> LINK_SEI_SHRINK;
    public static final SettingKey<Boolean> LINK_SEI_UID_AUDIENCE_SHRINK;
    public static final SettingKey<Boolean> LINK_SEI_UID_SHRINK;
    public static final SettingKey<Boolean> LINK_STREAM_PULL_ENABLE;
    public static final SettingKey<Boolean> LITE_LIVE_TASK_CENTER_ENTRANCE;
    public static final SettingKey<String> LIVE_ACCESSIBILITY_GUIDE_RES;
    public static final SettingKey<Boolean> LIVE_ACTIVITY_LOAD_ANNIE_HYBIRD_EXCEPT_ACTIVITY_BANNER;
    public static final SettingKey<Boolean> LIVE_AIRDROP_ENTRANCE_ENABLE;
    public static final SettingKey<Boolean> LIVE_ANCHOR_AT_USER_ANONYMOUS;
    public static final SettingKey<Integer> LIVE_ANCHOR_BACKTRACK_RECORD_DURATION;
    public static final SettingKey<Integer> LIVE_ANCHOR_BACKTRACK_RECORD_OPEN;
    public static final SettingKey<LiveAnchorResolution> LIVE_ANCHOR_CLARITY_DICT;
    public static final SettingKey<Boolean> LIVE_ANCHOR_SCREENSHOT_ENABLE;
    public static final SettingKey<Integer> LIVE_ANCHOR_STYLE_DAILY_RANK;
    public static final SettingKey<Boolean> LIVE_ANCHOR_USE_NEW_STICKER_DIALOG;
    public static final SettingKey<Boolean> LIVE_ANIMATOR_DURATION_SCALE_FIX;
    public static final SettingKey<Boolean> LIVE_ANNIE_CARD_FIT_SYSTEM_WINDOW_OPT;
    public static final SettingKey<Boolean> LIVE_APPINFO_JSB_BACKUP_ENABLE;
    public static final SettingKey<String> LIVE_APPLY_PERMISSION_SCHEMA;
    public static final SettingKey<Boolean> LIVE_APP_SHARE_PANEL_LOGO;
    public static final SettingKey<Boolean> LIVE_AUDIENCE_EXTERNAL_AUDIO_CAPTURE_ENABLE;
    public static final SettingKey<C21204517rk> LIVE_AUDIENCE_LIST_COMBINE_CONFIG;
    public static final SettingKey<String> LIVE_AUDIENCE_LIST_FOLLOW_ANIM_RES;
    public static final SettingKey<Integer> LIVE_AUDIENCE_RESOLUTION_SWITCH;
    public static final SettingKey<Integer> LIVE_AUDIO_COMMENT_DURATION;
    public static final SettingKey<Integer> LIVE_AUDIO_SCENE_LINK_KTV_ENABLED;
    public static final SettingKey<C0QE5> LIVE_AUDIO_VOLUME_THRESHOLD;
    public static final SettingKey<Map<String, String>> LIVE_AUTH_ERROR_TIPS;
    public static final SettingKey<String> LIVE_AUTH_TIP_FORMAT;
    public static final SettingKey<String> LIVE_AUTH_TIP_FORMAT_V2;
    public static final SettingKey<Boolean> LIVE_AUTO_DOT_ENABLE_COUNT;
    public static final SettingKey<Integer> LIVE_AUTO_DOT_UPLOAD_COUNT;
    public static final SettingKey<Boolean> LIVE_AUTO_ENTER_ENABLE;
    public static final SettingKey<Boolean> LIVE_AU_NEW_MORE_PANEL;
    public static final SettingKey<Boolean> LIVE_AVATAR_USE_DYNAMIC_WEBP;
    public static final SettingKey<Boolean> LIVE_BACKGROUND_NETWORK_CHANGE_CUT;
    public static final SettingKey<Long> LIVE_BACK_RECORD_DELAY_SECONDS;
    public static final SettingKey<Long> LIVE_BACK_RECORD_PLAY_SECONDS;
    public static final SettingKey<String> LIVE_BAG_GIFT_CHECK_RECORD;
    public static final SettingKey<Boolean> LIVE_BAG_GIFT_TIME;
    public static final SettingKey<Boolean> LIVE_BARRAGE_ENGINE_USE_FRAME_ANIMATOR;
    public static final SettingKey<Boolean> LIVE_BLIND_BOX_SUPPORT_LONG_PRESS;
    public static final SettingKey<String> LIVE_BLOCKED_DETAIL_URL;
    public static final SettingKey<Integer> LIVE_BROADCAST_AUDIO_FLOAT_MESSAGE_MAX_SIZE;
    public static final SettingKey<Integer> LIVE_BROADCAST_AUDIO_FLOAT_WINDOW_TIME;
    public static final SettingKey<Boolean> LIVE_BROADCAST_GAME_ENABLE;
    public static final SettingKey<C1451270nlC> LIVE_BROADCAST_PAUSE_CONFIG_SETTING_KEY;
    public static final SettingKey<String> LIVE_BROADCAST_PROMPT_GAME_TIPS;
    public static final SettingKey<Integer> LIVE_BROADCAST_PROMPT_GAME_TIPS_WAIT_SECONDS;
    public static final SettingKey<Boolean> LIVE_BROADCAST_ROOM_INTRO_ENABLE;
    public static final SettingKey<Boolean> LIVE_BROADCAT_GAME_MESSAGE_USE_V2;
    public static final SettingKey<Boolean> LIVE_BYTE_SYNC_MESSAGE_ENABLE;
    public static final SettingKey<Boolean> LIVE_CANCEL_PROP_AND_MAGIC_GAME_CHECK;
    public static final SettingKey<Boolean> LIVE_CARNIVAL_DANMAKU_AREA_FIX;
    public static final SettingKey<Boolean> LIVE_CARNIVAL_DANMAKU_DEBUG;
    public static final SettingKey<AnonymousClass0943> LIVE_CAST_RESOLUTION_STRATEGY;
    public static final SettingKey<Integer> LIVE_CAST_SCREEN_BUGFIX_CONTROL_HEIGHT;
    public static final SettingKey<Integer> LIVE_CAST_SCREEN_BUGFIX_CONTROL_HEIGHT_EXTRA;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_DEBUG_DEFUALT_UI_SETTINGS;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_DEBUG_FORCE_SHOW_BTN;
    public static final SettingKey<Integer> LIVE_CAST_SCREEN_DEBUG_LOGGER;
    public static final SettingKey<Long> LIVE_CAST_SCREEN_DEBUG_NAV_BAR_FLAG;
    public static final SettingKey<Integer> LIVE_CAST_SCREEN_DEBUG_ONLY_SUPPORT_XSG;
    public static final SettingKey<Integer> LIVE_CAST_SCREEN_DEBUG_SUPPORT_CAST;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_ENABLE_SEARCH_HEIGHT;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_ENABLE_SEEK;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_ENABLE_WINDOW_PROXY;
    public static final SettingKey<String> LIVE_CAST_SCREEN_INFO_BY_SCENE_SDK_VERSION;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_LANDSCAPE_ENABLE;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_LIVE_INFO_ENABLE;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_PORTRAIT_HORIZONTAL_ENABLE;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_PORTRAIT_UPDATE_ENTRY;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_PORTRAIT_VERTICAL_ENABLE;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_SKIP_RELEASE;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_SWITCH_FLOW_ENABLE;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_USE_CONTROL_BG_LAYOUT;
    public static final SettingKey<Boolean> LIVE_CAST_SCREEN_USE_MEDIA_LIVE_LAYOUT;
    public static final SettingKey<Boolean> LIVE_CDN_DISASTER_TOLERATE_CONFIG_ENABLE;
    public static final SettingKey<Boolean> LIVE_CHECK_COMPUTER_LIVE_CAPABILITY;
    public static final SettingKey<Boolean> LIVE_CHECK_JSON_SWITCH;
    public static final SettingKey<Boolean> LIVE_CHECK_JSON_TOTAL_SWITCH;
    public static final SettingKey<C21203817rd> LIVE_CLEAR_SCREEN_CONFIG;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_ENABLE_FLING_EXIT;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_ENABLE_ZOOM;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_LEAK_OPT;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_OPTIMIZE_ENABLE;
    public static final SettingKey<Boolean> LIVE_CLEAR_SCREEN_WIDGET_OPTIMIZE;
    public static final SettingKey<Integer> LIVE_COMMENT_FOLD_ANIM_TIME_MS;
    public static final SettingKey<Boolean> LIVE_COMMENT_FOLD_OPT;
    public static final SettingKey<Boolean> LIVE_COMMENT_FOLD_OPT_ANIM_ENABLE;
    public static final SettingKey<Boolean> LIVE_COMMENT_FOLD_OPT_ANIM_REPLACE_ENABLE;
    public static final SettingKey<Integer> LIVE_COMMENT_SCROLL_DISTANCE_DEBUG;
    public static final SettingKey<Integer> LIVE_COMMENT_WORDS_COUNT_LIMIT;
    public static final SettingKey<String[]> LIVE_COMMERCE_ANIMATED_TOOLBAR_ICON_URL;
    public static final SettingKey<Boolean> LIVE_COMMERCE_ENTRANCE_SETTING;
    public static final SettingKey<String> LIVE_COMMON_NOT_SUPPORT_CONNECT_TOAST;
    public static final SettingKey<Boolean> LIVE_COMMON_SHORT_TOUCH_AREA_ENABLE;
    public static final SettingKey<C21204217rh> LIVE_COMPONENT_LOAD_PRIORITY_SAAS_CONFIG;
    public static final SettingKey<Boolean> LIVE_CONTROL_CLIENT_MIX_STREAM;
    public static final SettingKey<Integer> LIVE_COVER_CROP_TYPE;
    public static final SettingKey<Integer> LIVE_CPU_RATE_SAMPLE_OPT;
    public static final SettingKey<String> LIVE_CREATE_ROOM_TEEN_MODE_PAGE_SCHEMA;
    public static final SettingKey<C21203417rZ> LIVE_CUSTOM_FONT_CONFIG;
    public static final SettingKey<String> LIVE_DAILY_ENTER_TIP_FORMAT;
    public static final SettingKey<Integer> LIVE_DAILY_RANK_COUNT_DOWN_EDGE_MS;
    public static final SettingKey<Boolean> LIVE_DANMAKU_SETTING_ENABLE;
    public static final SettingKey<Integer> LIVE_DEBUG_ANCHOR_TAB_TYPE;
    public static final SettingKey<String> LIVE_DEBUG_BANNER_URL;
    public static final SettingKey<List<String>> LIVE_DEFAULT_AVATAR_URLS;
    public static final SettingKey<Integer> LIVE_DEFAULT_RANK_TYPE;
    public static final SettingKey<LiveDegradeThresholdSetting> LIVE_DEGRADE_THRESHOLD_SETTING;
    public static final SettingKey<Boolean> LIVE_DELETE_SELF_FACE_INIT;
    public static final SettingKey<Boolean> LIVE_DEMO_FETCH_ROOM_ENABLE;
    public static final SettingKey<Boolean> LIVE_DEMO_USE_FOLLOW_LIST;
    public static final SettingKey<Boolean> LIVE_DEMO_USE_IMMERSIVE;
    public static final SettingKey<C811702zY> LIVE_DESKTOP_WIDGET_CONFIG;
    public static final SettingKey<Float> LIVE_DIGG_ANIM_DENSITY_PERCENT;
    public static final SettingKey<Float> LIVE_DIGG_ANIM_DENSITY_PERCENT_OTHER;
    public static final SettingKey<Boolean> LIVE_DISABLE_SEI_LOAD_MINI_APP;
    public static final SettingKey<Boolean> LIVE_DISLIKE_FIRST_STYLE;
    public static final SettingKey<Boolean> LIVE_DOUBLE_PK_CONTRIBUTION_LIST_LYNX_ENABLE;
    public static final SettingKey<String> LIVE_DOUBLE_PK_CONTRIBUTION_LIST_LYNX_URL;
    public static final SettingKey<Integer> LIVE_DOUBLE_STEAM_INNER_STYLE;
    public static final SettingKey<List<String>> LIVE_DOWNLOAD_JSB_BLOCK_LIST;
    public static final SettingKey<List<LiveDrawerUrl>> LIVE_DRAWER_URL;
    public static final SettingKey<List<LiveInnerUrl>> LIVE_DRAW_URLS;
    public static final SettingKey<Boolean> LIVE_DYNAMIC_TOOLBAR_MODIFY_V1;
    public static final SettingKey<Boolean> LIVE_EFFECT_AB_SETTING_ENABLE;
    public static final SettingKey<String> LIVE_EFFECT_SDK_CONFIG;
    public static final SettingKey<LiveElderModeConfig> LIVE_ELDER_MODE_CONFIG;
    public static final SettingKey<Boolean> LIVE_ENABLE_ABORT_BROADCAST_USER_INFO_WIDGET_PRELOAD_RESULT;
    public static final SettingKey<Boolean> LIVE_ENABLE_ALL_EVENT_FILTER;
    public static final SettingKey<Boolean> LIVE_ENABLE_ANCHOR_LONG_PRESS_RECORD;
    public static final SettingKey<Boolean> LIVE_ENABLE_ANCHOR_SAVE_DRAFT;
    public static final SettingKey<Integer> LIVE_ENABLE_BACKTRACE_RECORD;
    public static final SettingKey<Boolean> LIVE_ENABLE_BACK_HOST_ACTIVITY;
    public static final SettingKey<Boolean> LIVE_ENABLE_BACK_RECORD_APPEND;
    public static final SettingKey<Integer> LIVE_ENABLE_CLIENT_INTERACT_VENDOR;
    public static final SettingKey<Boolean> LIVE_ENABLE_COMMON_TEST_PANEL;
    public static final SettingKey<Boolean> LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM;
    public static final SettingKey<Boolean> LIVE_ENABLE_ENTERUNSUCCESS_EVENTTRACK;
    public static final SettingKey<Boolean> LIVE_ENABLE_EVENT_FILTER;
    public static final SettingKey<Boolean> LIVE_ENABLE_EXTERNAL_AUDIO_CAPTURE;
    public static final SettingKey<Boolean> LIVE_ENABLE_FANSCLUB_CARD_CONTROL;
    public static final SettingKey<Boolean> LIVE_ENABLE_FIX_AD_ROOM_REQUEST_ID;
    public static final SettingKey<Boolean> LIVE_ENABLE_HANDLE_SOURCE_SWITCH;
    public static final SettingKey<Boolean> LIVE_ENABLE_HOOK_RETROFIT;
    public static final SettingKey<Boolean> LIVE_ENABLE_LEVEL_CARD_CONTROL;
    public static final SettingKey<Boolean> LIVE_ENABLE_LOOP_GIFT_SCORE_ANIMATION;
    public static final SettingKey<Boolean> LIVE_ENABLE_MULTI_VIEW_IN_WTIMOR_GAME;
    public static final SettingKey<Boolean> LIVE_ENABLE_NAVIGATE_DOUYIN_SDK_PROFILE_PAGE;
    public static final SettingKey<Boolean> LIVE_ENABLE_NEW_GIFT_STATE_MACHINE;
    public static final SettingKey<Integer> LIVE_ENABLE_PACKUP_BANNER;
    public static final SettingKey<Boolean> LIVE_ENABLE_PERFORMANCE_SAMPLING;
    public static final SettingKey<Boolean> LIVE_ENABLE_PK_HYBRID_REFACTORING;
    public static final SettingKey<Boolean> LIVE_ENABLE_PROFILE_LOCAL_LIFE_GROUP_SHOP;
    public static final SettingKey<Boolean> LIVE_ENABLE_RECORD;
    public static final SettingKey<Boolean> LIVE_ENABLE_SHARE_PUBLIC_SCREEN_MESSAGE;
    public static final SettingKey<Boolean> LIVE_ENABLE_SHOW_UNUSED_EFFECT_LABEL;
    public static final SettingKey<Boolean> LIVE_ENABLE_SILENT_INSTALL_OF_WMINIGAME_PLUGIN;
    public static final SettingKey<Boolean> LIVE_ENABLE_SLIDE_OPTIMIZE;
    public static final SettingKey<Boolean> LIVE_ENABLE_START_LIVE_EXIT_TASK_LISTEN;
    public static final SettingKey<Boolean> LIVE_ENABLE_TIME_COST;
    public static final SettingKey<Boolean> LIVE_ENABLE_USE_NEW_BROADCAST_END;
    public static final SettingKey<Boolean> LIVE_ENABLE_WIDGET_MONITOR;
    public static final SettingKey<Map<String, Boolean>> LIVE_END_SLIDE_ENTRY;
    public static final SettingKey<C282370AvI> LIVE_ENTRANCE_CONFIG;
    public static final SettingKey<Boolean> LIVE_EXPLAIN_CARD_DURATION_FIX;
    public static final SettingKey<Integer> LIVE_FANS_ANIM_COUNT;
    public static final SettingKey<C21204017rf> LIVE_FANS_GROUP_CHAT_LIST;
    public static final SettingKey<FeedDraw> LIVE_FEED_DRAW;
    public static final SettingKey<LiveFeedUrlDrawerConfig> LIVE_FEED_DRAWER;
    public static final SettingKey<Boolean> LIVE_FEED_DRAW_ENABLE;
    public static final SettingKey<LiveFeedDynamicConfig> LIVE_FEED_DYNAMIC_CONFIG_V2;
    public static final SettingKey<Integer> LIVE_FEED_FILTER_DUPLICATE_NUM;
    public static final SettingKey<String> LIVE_FEED_HOMEPEGE_HOT_CLICK;
    public static final SettingKey<LiveFeedUrlLiveChannelClickConfig> LIVE_FEED_LIVE_CHANNEL_CLICK;
    public static final SettingKey<LiveFeedUrlLiveMergeClickConfig> LIVE_FEED_LIVE_MERGE_CLICK;
    public static final SettingKey<String> LIVE_FEED_TOP_PORTRAINT_CLICK;
    public static final SettingKey<String> LIVE_FEED_UNKNOWN_DRAW;
    public static final SettingKey<C21203617rb> LIVE_FEED_URL;
    public static final SettingKey<List<Object>> LIVE_FEED_URL_DYNAMIC;
    public static final SettingKey<Boolean> LIVE_FEED_URL_USE_NEW;
    public static final SettingKey<LiveFinishedAutoPageConfig> LIVE_FINISH_AUTO_PAGE_CONFIG;
    public static final SettingKey<Boolean> LIVE_FIXED_COMMENT_ENABLE;
    public static final SettingKey<Boolean> LIVE_FIX_BACK_PRE_ROOM_ENABLE;
    public static final SettingKey<Boolean> LIVE_FIX_DETAIL_ENTER_METHOD_ENABLE;
    public static final SettingKey<Boolean> LIVE_FIX_MATCH_DIGG_ENABLE;
    public static final SettingKey<FeedDraw> LIVE_FOLLOW_DRAW_URL;
    public static final SettingKey<List<String>> LIVE_FOLLOW_STORY_ENTER_PATTERNS;
    public static final SettingKey<Boolean> LIVE_GAME_STREAM_PROPORTION_ADAPT;
    public static final SettingKey<Boolean> LIVE_GECKO_ENABLE;
    public static final SettingKey<String> LIVE_GECKO_GROUP;
    public static final SettingKey<Boolean> LIVE_GECKO_GROUP_ENABLE;
    public static final SettingKey<List<String>> LIVE_GECKO_PRELOAD_CHANNEL;
    public static final SettingKey<Long> LIVE_GIFT_MP4_MESSAGE_EXPIRED_TIME_SECONDS;
    public static final SettingKey<Integer> LIVE_GIFT_MSG_CONSUME_EXIT_GAP_TM;
    public static final SettingKey<Integer> LIVE_GIFT_MSG_CONSUME_MAX_REPORT_COUNT;
    public static final SettingKey<Boolean> LIVE_GIFT_MSG_CONSUME_STAGE_TRACE_ENABLE;
    public static final SettingKey<Integer> LIVE_GIFT_MSG_CONSUME_TIMEOUT_MS;
    public static final SettingKey<Boolean> LIVE_GIFT_MSG_CONSUME_TRACE_LOG;
    public static final SettingKey<Integer> LIVE_GIFT_PANEL_FUNCTION;
    public static final SettingKey<Boolean> LIVE_GIFT_PANEL_SHOW_DISPLAY_TEXT;
    public static final SettingKey<C1638150scc> LIVE_GIFT_QUEUE_CONFIG;
    public static final SettingKey<Boolean> LIVE_GIFT_QUEUE_SWITCH_CONSUME_OPTIMIZE;
    public static final SettingKey<C21203917re> LIVE_GIFT_RELAY_CONFIG;
    public static final SettingKey<Long> LIVE_GIFT_STICKER_MESSAGE_EXPIRED_TIME_SECONDS;
    public static final SettingKey<Boolean> LIVE_GIFT_TRAY_DURATION_OPT_DEBUG;
    public static final SettingKey<String> LIVE_GOLDEN_BEAN_TASK_SCHEMA;
    public static final SettingKey<C935660aLZ> LIVE_GPU_MONITOR_OPT;
    public static final SettingKey<Boolean> LIVE_GUIDE_NEW_ANCHOR_STYLE;
    public static final SettingKey<Boolean> LIVE_HANDLE_AD_IN_NewFeedStyleEntranceUtils;
    public static final SettingKey<Long> LIVE_HANDLE_SEI_FREQUENCY_CONTROL_TIME;
    public static final SettingKey<Integer> LIVE_HAS_FACE_SDK;
    public static final SettingKey<Boolean> LIVE_HIDE_TOOLBAR_ENTRANCE;
    public static final SettingKey<String> LIVE_HOST_APP_ICON;
    public static final SettingKey<Boolean> LIVE_HOST_TEAM_ENABLE;
    public static final SettingKey<Integer> LIVE_HOST_WS_MESSAGE_PUSH_ENABLE;
    public static final SettingKey<Integer> LIVE_HOT_MSG_EXPIRATION_TIME;
    public static final SettingKey<Integer> LIVE_HOT_MSG_QUEUE_MAX_SIZE;
    public static final SettingKey<Long> LIVE_HOUR_RANK_ENTRANCE_DRAW_LOAD_DELAY;
    public static final SettingKey<Boolean> LIVE_HOUR_RANK_ENTRANCE_LYNX_ENABLE;
    public static final SettingKey<String> LIVE_HOUR_RANK_ENTRANCE_LYNX_SCHEMA;
    public static final SettingKey<Integer> LIVE_HYBRID_SEND_SUBSCRIBER_THRESHOLD;
    public static final SettingKey<C2258461DLd> LIVE_IM_STRATEGY_WS_FIRST;
    public static final SettingKey<Integer> LIVE_IM_WSS_ACK_ENABLE_HEADER;
    public static final SettingKey<Boolean> LIVE_INPUT_ADJUST_RESIZE_ENABLE;
    public static final SettingKey<Integer> LIVE_INROOM_PK_DISABLE;
    public static final SettingKey<Boolean> LIVE_INTERACT_COMMON_FEED_VIEW_ENABLE;
    public static final SettingKey<List<Integer>> LIVE_INTERACT_FEED_VIEW_BLACK_LIST;
    public static final SettingKey<C21205917ry> LIVE_INTERACT_GAME_CONFIG;
    public static final SettingKey<Integer> LIVE_INTERACT_MAX_TIMEOUT;
    public static final SettingKey<Boolean> LIVE_INTERACT_PC_LINK_DISABLE;
    public static final SettingKey<Boolean> LIVE_INTERACT_PC_STREAM_RESET;
    public static final SettingKey<Integer> LIVE_INTERACT_TIME_OUT;
    public static final SettingKey<Integer> LIVE_INVITE_GUIDE_ANIM_REPEAT_COUNT;
    public static final SettingKey<Boolean> LIVE_JSB_ENABLE_INIT_XBRIDGE;
    public static final SettingKey<Boolean> LIVE_JUMP_FROM_LIVE_PLAY_ACTIVITY_FALSE_AS_NO_TRANSPARENT;
    public static final SettingKey<Boolean> LIVE_KTV_AUDIENCE_SETTING;
    public static final SettingKey<Boolean> LIVE_KTV_AUDIENCE_SHOW_LYRICS;
    public static final SettingKey<LiveKtvConfig> LIVE_KTV_CONFIG;
    public static final SettingKey<String> LIVE_KTV_LYRICS_ANIMATION_RES;
    public static final SettingKey<Integer> LIVE_KTV_SCORE_ADD;
    public static final SettingKey<Long> LIVE_KTV_SCORE_GET_TIME;
    public static final SettingKey<Integer> LIVE_KTV_SCORE_HIT_RATE;
    public static final SettingKey<List<LiveKtvScoreLevelConfig>> LIVE_KTV_SCORE_LEVEL_CONFIG;
    public static final SettingKey<Integer> LIVE_KTV_SCORE_LINE_TIME;
    public static final SettingKey<Integer> LIVE_KTV_SCORE_POINT_RATE;
    public static final SettingKey<Integer> LIVE_KTV_SCORE_RANGE;
    public static final SettingKey<Integer> LIVE_KTV_SCORE_WRONG_COUNT;
    public static final SettingKey<List<LiveKtvScoreLevelConfig>> LIVE_KTV_SENTENCE_RATE_CONFIG;
    public static final SettingKey<LiveKtvVolumeConfig> LIVE_KTV_VOLUME_CONFIG;
    public static final SettingKey<Boolean> LIVE_LANDSCAPE_TRAY_FIX;
    public static final SettingKey<Boolean> LIVE_LAND_BOTTOM_DANMAKU_ENABLE;
    public static final SettingKey<Boolean> LIVE_LAND_MORE_DIALOG_HIDE_NAV;
    public static final SettingKey<Integer> LIVE_LIKE_AUDIENCE_DIGG_AB_TEST;
    public static final SettingKey<Boolean> LIVE_LINK_EMOJI_SOUND_FILTER_ENABLE;
    public static final SettingKey<Boolean> LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE;
    public static final SettingKey<Long> LIVE_LOAD_STALL_MONITOR_DURATION;
    public static final SettingKey<String> LIVE_LOCAL_LIFE_QUALIFICATION_URL;
    public static final SettingKey<C624850OWa> LIVE_LOW_SCORE_DEGRADE_CONFIG;
    public static final SettingKey<Boolean> LIVE_LYNX_BRIDGE_LONG_RANGE;
    public static final SettingKey<List<String>> LIVE_LYNX_FORCE_FALLBACK_CHANNEL;
    public static final SettingKey<String> LIVE_LYNX_MAPPING;
    public static final SettingKey<List<Long>> LIVE_MATCH_ATMOSPHERE_EFFECT_IDS;
    public static final SettingKey<Boolean> LIVE_MATCH_CAMERA_PANEL_BG_FIX;
    public static final SettingKey<Boolean> LIVE_MATCH_UPDATE_COLLECTION_BEFORE_SHARE;
    public static final SettingKey<Integer> LIVE_MAX_ENTER_BACKGROUND_TIME;
    public static final SettingKey<Boolean> LIVE_MESSAGE_LAYOUT_OPTIMIZE_ENABLE;
    public static final SettingKey<Boolean> LIVE_MESSAGE_LOGIN_STATUS_ENABLE;
    public static final SettingKey<Long> LIVE_MESSAGE_MAX_TOTAL_DISPATCH_TIME;
    public static final SettingKey<Long> LIVE_MESSAGE_SMOOTHLY_DISPATCH_INTERVAL;
    public static final SettingKey<Boolean> LIVE_MESSAGE_SUPPORT_FIRST_PATH_UNIQUE;
    public static final SettingKey<Boolean> LIVE_MESSAGE_SUPPORT_GLOBAL;
    public static final SettingKey<Integer> LIVE_MESSAGE_THREAD_STRATEGY;
    public static final SettingKey<Boolean> LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE;
    public static final SettingKey<Boolean> LIVE_MINI_APP_ENABLE;
    public static final SettingKey<String> LIVE_MINI_APP_TIPS;
    public static final SettingKey<Boolean> LIVE_MIUI_STORAGE_LIMIT_ENABLE;
    public static final SettingKey<Boolean> LIVE_MOBILE_ROOM_MULTI_ANCHOR_REFACT;
    public static final SettingKey<Boolean> LIVE_MOCK_BALANCE_COUPON_PARAM;
    public static final SettingKey<String> LIVE_MOCK_FULL_REFUND_COUPON_PARAM;
    public static final SettingKey<Boolean> LIVE_MOCK_LOW_MEMORY_ON_LOAD_TABS;
    public static final SettingKey<Boolean> LIVE_MT_ENABLE_CPU_RATE;
    public static final SettingKey<Boolean> LIVE_MT_ENABLE_CPU_SPEED_RATE;
    public static final SettingKey<Integer> LIVE_MT_ENABLE_INSTANT_CPU_RATE;
    public static final SettingKey<Boolean> LIVE_MT_ENABLE_USE_PROC_FILE_CPU_RATE;
    public static final SettingKey<Boolean> LIVE_MULTI_ANCHOR_BOTTOM_BG_MISS_PART_COMPACT;
    public static final SettingKey<Boolean> LIVE_MULTI_ANCHOR_SEI_LOAD_BACKUP_ENABLE;
    public static final SettingKey<Boolean> LIVE_MULTI_ANCHOR_SEI_UPDATE;
    public static final SettingKey<Boolean> LIVE_MULTI_ANCHOR_SORT_SEI_ANCHOR;
    public static final SettingKey<Boolean> LIVE_MULTI_ANCHOR_SORT_SEI_GUEST;
    public static final SettingKey<Boolean> LIVE_MULTI_ANCHOR_TEAM_PK_ONLINE;
    public static final SettingKey<Boolean> LIVE_MULTI_CAMERA_ID_ENABLE;
    public static final SettingKey<Boolean> LIVE_MULTI_LINKER_MUTE_ENABLE;
    public static final SettingKey<Boolean> LIVE_MULTI_PK_CONTRIBUTION_LIST_LYNX_ENABLE;
    public static final SettingKey<String> LIVE_MULTI_PK_CONTRIBUTION_LIST_LYNX_URL;
    public static final SettingKey<Boolean> LIVE_NEED_CHECK_PLAYER_VERSION;
    public static final SettingKey<Boolean> LIVE_NETWORK_INTERCEPTOR_OPT;
    public static final SettingKey<C21203717rc> LIVE_NEW_REMAIN_DIALOG_CONFIG;
    public static final SettingKey<String> LIVE_NOTICE_URL;
    public static final SettingKey<String> LIVE_OBS_HELPER_URL;
    public static final SettingKey<C1445520nbv> LIVE_OBS_TIP_CONFIG_SETTING_KEY;
    public static final SettingKey<C2387891ISy> LIVE_ONE_KEY_AUTH_DIALOG_TITLE;
    public static final SettingKey<Boolean> LIVE_ONLINE_COUNT_LIMIT;
    public static final SettingKey<Boolean> LIVE_OPEN_GIFT_CLOSE_WEB_ENABLE;
    public static final SettingKey<C21204417rj> LIVE_OPEN_LIVE_FANS_PROMPT_CONFIG;
    public static final SettingKey<Integer> LIVE_OPEN_LIVE_FANS_PROMPT_TYPE;
    public static final SettingKey<Integer> LIVE_OPEN_LOCATION_GUIDE_DELAY_TIME;
    public static final SettingKey<Boolean> LIVE_OPTIMIZE_TTLE;
    public static final SettingKey<Boolean> LIVE_OPT_COMMENT_BG_SKIN;
    public static final SettingKey<Boolean> LIVE_OUTER_FLOAT_WINDOW_ENABLE_FOREGROUND_SERVICE;
    public static final SettingKey<C0ZYY> LIVE_PALYER_PERFORMANCE_CONFIG;
    public static final SettingKey<String> LIVE_PARTNER_DOWNLOAD_URI;
    public static final SettingKey<C21204117rg> LIVE_PARTNER_GUIDE_TIP_CONFIG_SETTING_KEY;
    public static final SettingKey<Float> LIVE_PC_ANCHOR_INTERACT_VIDEO_MARGIN_TOP;
    public static final SettingKey<Boolean> LIVE_PERFORMANCE_ENABLE_AUTO_DEFENCE;
    public static final SettingKey<Boolean> LIVE_PERFORMANCE_HIDE_INTERACTION;
    public static final SettingKey<Boolean> LIVE_PERFORMANCE_HIDE_LIVECORE;
    public static final SettingKey<Boolean> LIVE_PERFORMANCE_HIDE_LIVE_PLAYER;
    public static final SettingKey<C929620aBp> LIVE_PERFORMANCE_LOG_CONSTRAINT_CONFIG;
    public static final SettingKey<C21205417rt> LIVE_PICKING_PROMOTION_URL;
    public static final SettingKey<String> LIVE_PK_DISABLE_TOAST;
    public static final SettingKey<Integer> LIVE_PK_DISCONNECT_TOAST_COUNT_CONTROL;
    public static final SettingKey<Boolean> LIVE_PK_ENABLE;
    public static final SettingKey<Boolean> LIVE_PK_FOLLOWED_LIST_SORT_BY_CLIENT;
    public static final SettingKey<Boolean> LIVE_PK_GUEST_SCROLL_OPT;
    public static final SettingKey<Boolean> LIVE_PK_HANDLE_BATTLE_FINISH_ENABLE;
    public static final SettingKey<String> LIVE_PK_HYBRID_URL;
    public static final SettingKey<Long> LIVE_PK_INVITE_MSG_AT_LEAST_AVAILABLE_TIME;
    public static final SettingKey<Boolean> LIVE_PK_INVITE_MSG_TIMEOUT_OPT_ENABLE;
    public static final SettingKey<Long> LIVE_PK_INVITE_TIMER_INTERVAL;
    public static final SettingKey<Boolean> LIVE_PK_LOAD_OPT_ENABLE;
    public static final SettingKey<Boolean> LIVE_PK_MVP_ENABLE;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_LOSE_SCORE_ONE;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_LOSE_SCORE_TWO;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_LOSE_SCORE_ZERO;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND1_ANIM;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND2_ANIM;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND3_ANIM;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND_LOSE_ANIM;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND_TIE_ANIM;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND_WIN_ANIM;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_START_ANIM;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_TIE_SCORE_ONE;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_TIE_SCORE_TWO;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_TIE_SCORE_ZERO;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_WIN_SCORE_ONE;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_WIN_SCORE_TWO;
    public static final SettingKey<String> LIVE_PK_OPERATIONAL_PLAY_BO3_WIN_SCORE_ZERO;
    public static final SettingKey<Boolean> LIVE_PK_OPT_ENABLE;
    public static final SettingKey<Boolean> LIVE_PK_PC_OPT_SEI;
    public static final SettingKey<Boolean> LIVE_PK_REPLY_MESSAGE_CACHE;
    public static final SettingKey<Integer> LIVE_PK_REPLY_RTC_SEI_TIMER_REPEAT_INTERVAL;
    public static final SettingKey<Long> LIVE_PK_REPLY_RTC_SEI_TIME_DURATION;
    public static final SettingKey<Boolean> LIVE_PK_SEI_OVER_BACKUP_ENABLE;
    public static final SettingKey<Integer> LIVE_PK_SEI_OVER_TIME;
    public static final SettingKey<Boolean> LIVE_PK_SEI_UPDATE;
    public static final SettingKey<Map<Long, C2405381IzF>> LIVE_PK_SKIN_PACKAGE;
    public static final SettingKey<Integer> LIVE_PK_SPEED_MATCH_WAIT_TIME;
    public static final SettingKey<HashMap<String, String>> LIVE_PK_TASK_SCORE_WEBP;
    public static final SettingKey<Boolean> LIVE_PK_TEAM_TASK_LYNX_HANDLE_VISIBLE_ENABLE;
    public static final SettingKey<Boolean> LIVE_PK_VIDEO_OPT_ENABLE;
    public static final SettingKey<PlayerApplogConfig> LIVE_PLAYER_APPLOG_CONFIG;
    public static final SettingKey<Boolean> LIVE_PLAYER_BACKGROUND_OPTIMIZE;
    public static final SettingKey<PlayerBlackScreenMonitorConfig> LIVE_PLAYER_BLACK_SCREEN_MONITOR_CONFIG;
    public static final SettingKey<C904900ZVd> LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG;
    public static final SettingKey<C903470ZPq> LIVE_PLAYER_EXTRA_RENDER_CONFIG;
    public static final SettingKey<PlayerFeatureConfig> LIVE_PLAYER_FEATURE_CONFIG;
    public static final SettingKey<PlayerOptimizeConfig> LIVE_PLAYER_OPTIMIZE_CONFIG;
    public static final SettingKey<C0ZZL> LIVE_PLAYER_TRACE_CONFIG;
    public static final SettingKey<PlayerTrafficMonitorConfig> LIVE_PLAYER_TRAFFIC_MONITOR_CONFIG;
    public static final SettingKey<C906880Zb9> LIVE_PLAYER_TRAFFIC_MONITOR_CONFIG_NEW;
    public static final SettingKey<Boolean> LIVE_PLAY_COMMENT_SECTION_TRACK_UPLOAD_SWITCH;
    public static final SettingKey<String> LIVE_POPULARITY_CARD_URL;
    public static final SettingKey<C21203517ra> LIVE_PORTAL_CONFIG;
    public static final SettingKey<Boolean> LIVE_PREFETCH_SUPPORT_ASYNC_CALLBACK;
    public static final SettingKey<Boolean> LIVE_PREVIEW_COMMON_BLOCK_DIALOG_ENABLE;
    public static final SettingKey<Boolean> LIVE_PREVIEW_DURATION_SUPPORT_PAUSE;
    public static final SettingKey<Boolean> LIVE_PREVIEW_ENABLE_COMMON_BLOCK_CHECK;
    public static final SettingKey<Boolean> LIVE_PREVIEW_ENABLE_HEALTH_SCORE_CHECK;
    public static final SettingKey<String> LIVE_PREVIEW_LIVE_UI_CONFIG;
    public static final SettingKey<Boolean> LIVE_PREVIEW_PULL_USE_STREAM_DATA;
    public static final SettingKey<Boolean> LIVE_PREVIEW_SHOULD_USE_CONFIGURABLE_GUIDE;
    public static final SettingKey<Boolean> LIVE_PREVIEW_SHOULD_USE_CONFIGURABLE_LABEL;
    public static final SettingKey<Boolean> LIVE_PRIORITY_CREATE_SCROLL_BY_LAYOUT;
    public static final SettingKey<Boolean> LIVE_PRIORITY_LAYOUT_CAN_SCROLL;
    public static final SettingKey<Boolean> LIVE_PRIVILE_MESSAGE_MOCK_BUGFIX;
    public static final SettingKey<C955100aqv> LIVE_PROFILE_DERSS_ENHANCE_CONFIG;
    public static final SettingKey<Boolean> LIVE_PROFILE_PREMISSION_ENABLE;
    public static final SettingKey<Boolean> LIVE_PROFILE_XIGUA_USER_ID_COVER_WHEN_ZERO;
    public static final SettingKey<Boolean> LIVE_PUBLIC_SCREEN_EQUAL_TALK_HEIGHT_OPTIMIZE_ENABLE;
    public static final SettingKey<Integer> LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE;
    public static final SettingKey<Boolean> LIVE_PUBLIC_SCREEN_OPTIMIZE_CLEAR_POS;
    public static final SettingKey<Boolean> LIVE_PUBLIC_SCREEN_PLATFORM_TRANSPARENT;
    public static final SettingKey<Boolean> LIVE_PUBLIC_SCREEN_RISK_TIPS;
    public static final SettingKey<Integer> LIVE_PUSH_STREAM_LOG_LEVEL;
    public static final SettingKey<Integer> LIVE_QUICK_COMMENT_DELAY;
    public static final SettingKey<Boolean> LIVE_QUICK_COMMENT_ENABLE;
    public static final SettingKey<C17U8> LIVE_RANDOM_PK_TITLE_CONFIG;
    public static final SettingKey<Boolean> LIVE_RANK_V2_SUPPORT_SHOW_GIFT;
    public static final SettingKey<String> LIVE_REALNAME_VERIFY_URL;
    public static final SettingKey<String> LIVE_REALNAME_VERIFY_URL_FOR_ANCHOR;
    public static final SettingKey<String> LIVE_REALNAME_VERIFY_URL_V2;
    public static final SettingKey<C19784312Mc> LIVE_REAL_TIME_SIGNAL_CONFIG_SETTING_KEY;
    public static final SettingKey<FeedDraw> LIVE_RECOMMEND_DRAW_URL;
    public static final SettingKey<Integer> LIVE_RECORD_MAX_DURATION;
    public static final SettingKey<Integer> LIVE_RECORD_MIN_DURATION;
    public static final SettingKey<String> LIVE_RED_ENVELOPE_LYNX_SCHEMA;
    public static final SettingKey<Boolean> LIVE_RED_PACKAGE_POP_HIDE;
    public static final SettingKey<String> LIVE_RESERVE_OPEN_CENTER;
    public static final SettingKey<String> LIVE_RESERVE_OPEN_LIVEMORE;
    public static final SettingKey<String> LIVE_RESERVE_OPEN_LIVEPAGE;
    public static final SettingKey<LiveRoomAPMConfig> LIVE_ROOM_APM_SETTING_CONFIG;
    public static final SettingKey<Boolean> LIVE_ROOM_CLOSE_JSB_ENABLE;
    public static final SettingKey<Boolean> LIVE_ROOM_FEEDBACK_NEWSTYLE_ENABLE;
    public static final SettingKey<Integer> LIVE_ROOM_INTRO_MESSAGE_PINNED_DURATION;
    public static final SettingKey<Integer> LIVE_ROOM_LOADING_DELAY_MILLIS;
    public static final SettingKey<C21204617rl> LIVE_ROOM_MANAGE_CONFIG;
    public static final SettingKey<Boolean> LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM;
    public static final SettingKey<Boolean> LIVE_ROOM_MESSAGE_FORCE_HTTP;
    public static final SettingKey<Boolean> LIVE_ROOM_MESSAGE_SHOW_OPT_ENABLE;
    public static final SettingKey<Integer> LIVE_ROOM_MK_DATA;
    public static final SettingKey<String> LIVE_ROOM_TEEN_MODE_PAGE_SCHEMA;
    public static final SettingKey<Boolean> LIVE_ROOM_TOP_RIGHT_BANNER_STYLE_SWITCH;
    public static final SettingKey<Boolean> LIVE_SAAS_BROADCAST_FUSION_ENABLE;
    public static final SettingKey<Map<String, Integer>> LIVE_SAAS_COUPON_PRIORITY;
    public static final SettingKey<Boolean> LIVE_SAAS_ONE_KEY_AUTH_NEED_PROTOCOL_CHECK;
    public static final SettingKey<Boolean> LIVE_SAAS_ONE_KEY_AUTH_PROTOCOL_DEFAULT_SELECTION;
    public static final SettingKey<Boolean> LIVE_SAAS_ONE_KEY_AUTH_SHOW_PROTOCAL_DIALOG;
    public static final SettingKey<Integer> LIVE_SAAS_SLIDE_GUIDE_TYPE;
    public static final SettingKey<Integer> LIVE_SAAS_SMALL_WINDOW_ENABLE;
    public static final SettingKey<List<String>> LIVE_SAFE_DISPATCH_MESSAGES;
    public static final SettingKey<List<String>> LIVE_SCHEME_HOST_HANDLE_LIST;
    public static final SettingKey<Boolean> LIVE_SCREEN_RECORD_DEFAULT_CLEAN;
    public static final SettingKey<String> LIVE_SCREEN_RECORD_PREVIEW_TIPS;
    public static final SettingKey<C275860Akn> LIVE_SCROLL_MONITOR_CONFIG;
    public static final SettingKey<Integer> LIVE_SDK_TEXTURE_RENDER_ENABLE;
    public static final SettingKey<Boolean> LIVE_SDK_TFO_PRECONNECT_ENABLE;
    public static final SettingKey<Boolean> LIVE_SEARCH_DRAWER_SEARCH_ENABLE;
    public static final SettingKey<Boolean> LIVE_SEARCH_DRAWER_SEARCH_SUG_ENABLE;
    public static final SettingKey<Integer> LIVE_SEARCH_ENABLE_REC_FOR_EMPTY_SEARCH;
    public static final SettingKey<String[]> LIVE_SEARCH_TEXT_HINT_LIST;
    public static final SettingKey<Boolean> LIVE_SEEK_MESSAGE_USE_V2;
    public static final SettingKey<String> LIVE_SEEK_MIN_PLAYER_VERSION;
    public static final SettingKey<Boolean> LIVE_SEI_CLOSE_LOAD_ENABLE;
    public static final SettingKey<Boolean> LIVE_SETTING_APPLOG_KEY;
    public static final SettingKey<Integer> LIVE_SHOP_RANK_INTERVAL;
    public static final SettingKey<Boolean> LIVE_SHOW_DEBUG_BANNER;
    public static final SettingKey<C1774506qS> LIVE_SHOW_SYNC_CONFIG;
    public static final SettingKey<Boolean> LIVE_SHOW_SYNC_DOUYIN_OPTION;
    public static final SettingKey<Boolean> LIVE_SMOOTH_ENTER_ENABLE;
    public static final SettingKey<List<C1442060nWL>> LIVE_START_TOOL_AREA_CONFIG;
    public static final SettingKey<Boolean> LIVE_STORAGE_CONTROL_RECORD_UPLOAD;
    public static final SettingKey<Boolean> LIVE_STREAK_STRATEGY_ENABLE;
    public static final SettingKey<String> LIVE_STREAK_STRATEGY_HOST;
    public static final SettingKey<Integer[]> LIVE_STREAM_BITRATE;
    public static final SettingKey<Integer> LIVE_STREAM_BITRATE_ADAPT;
    public static final SettingKey<Boolean> LIVE_STREAM_ENABLE_SDK_PARAMS;
    public static final SettingKey<Integer> LIVE_STREAM_PROFILE;
    public static final SettingKey<Integer[]> LIVE_STREAM_SIZE;
    public static final SettingKey<Boolean> LIVE_TASK_BANNER_DISABLE_NEW_STYLE;
    public static final SettingKey<Boolean> LIVE_TEXTMSG_DEBUG_ALOG_ENABLE;
    public static final SettingKey<Boolean> LIVE_TEXT_WIDGET_SLIDE_DRAWER;
    public static final SettingKey<Boolean> LIVE_THROW_EXCEPTION_ON_LOCAL_CHANNEL;
    public static final SettingKey<LiveTicketExpandSetting> LIVE_TICKET_EXPAND_SETTING;
    public static final SettingKey<Boolean> LIVE_TIME_SCHEDULE_PROFILE;
    public static final SettingKey<List<String>> LIVE_TOB_AD_POSITION;
    public static final SettingKey<C21205517ru> LIVE_TOB_FEATURE_SWITCH;
    public static final SettingKey<C784220Uin> LIVE_TOB_SUPER_THREAD_CONFIG;
    public static final SettingKey<Boolean> LIVE_TOC_COUPON_EXPAND;
    public static final SettingKey<Boolean> LIVE_TOOLBAR_ADD_RX_CRASH_UPLOAD;
    public static final SettingKey<Boolean> LIVE_TOOLBAR_LOADED_FIX;
    public static final SettingKey<Boolean> LIVE_TOOLBAR_MONITOR_TRACK_OPEN;
    public static final SettingKey<String> LIVE_TOOLBAR_NOTIFICATION_URL;
    public static final SettingKey<C21204717rm> LIVE_UG_COUPON_NEW_DIALOG_CONFIG;
    public static final SettingKey<Boolean> LIVE_UPDATE_USER_INFO_AFTER_ENTER_ROOM;
    public static final SettingKey<Boolean> LIVE_UPLINK_REQUEST_USE_UPLINK_GSON;
    public static final SettingKey<Boolean> LIVE_UPLINK_WITH_REQUEST_COMPRESS;
    public static final SettingKey<Integer> LIVE_UPLOAD_CUSTOM_LED_MAX_CACHE_FILE_COUNT;
    public static final SettingKey<Integer> LIVE_UPLOAD_CUSTOM_LED_SELECTED_MAX_SIZE;
    public static final SettingKey<Boolean> LIVE_USERACTION_CALL_ONCANCEL_CLICK_OUTSIDE;
    public static final SettingKey<Boolean> LIVE_USER_INFO_TIME_LOAD_ENABLE;
    public static final SettingKey<Boolean> LIVE_USE_PREVIEW_LAYOUT_ENABLE;
    public static final SettingKey<Boolean> LIVE_VALUE_ANIMATOR_SCALE_RESET_ENABLE;
    public static final SettingKey<Boolean> LIVE_VIDEO_MIC_SEAT_DISABLE_REMOTE_COLOR;
    public static final SettingKey<Boolean> LIVE_VIDEO_MIC_SEAT_TRANSPARENT;
    public static final SettingKey<Integer[]> LIVE_VIDEO_PUSH_BITRATE_LEVEL;
    public static final SettingKey<Boolean> LIVE_VOICE_INTERACT_DYNAMIC_RESOLUTION_ENABLE;
    public static final SettingKey<VolumeDetectConfig> LIVE_VOLUME_DETECT_CONFIG;
    public static final SettingKey<Boolean> LIVE_VS_H5_RADIUS;
    public static final SettingKey<Boolean> LIVE_VS_LIVE_ENABLE_PLAY_BACK;
    public static final SettingKey<Boolean> LIVE_VS_MATCH_SHARE_RELOAD_IN_SP;
    public static final SettingKey<Boolean> LIVE_VS_PANEL_HEIGHT;
    public static final SettingKey<Long> LIVE_VS_ROOM_PROGRESS_MAX_DURATION;
    public static final SettingKey<Integer> LIVE_WEBCAST_EFFECT_GAME_GUIDE_FPS;
    public static final SettingKey<Boolean> LIVE_WEBVIEW_CONSOLE_JS_INJECT;
    public static final SettingKey<String[]> LIVE_WEBVIEW_DEBUG_BOE_ALLOW_LIST;
    public static final SettingKey<Boolean> LIVE_WEBVIEW_OFFLINE_ENABLE;
    public static final SettingKey<Boolean> LIVE_WEBVIEW_RELEASE_WHEN_DESTROY;
    public static final SettingKey<Integer> LIVE_WELFARE_CARD_SHOW_DURATION;
    public static final SettingKey<WelfareConfig> LIVE_WELFARE_CONFIG;
    public static final SettingKey<Boolean> LIVE_WELFARE_ENABLE;
    public static final SettingKey<C21204817rn> LIVE_WIDGET_MIGRATE_TETRIS_CONFIG;
    public static final SettingKey<C277970AoC> LIVE_WIDGET_PRIORITY_CONFIG;
    public static final SettingKey<C026G> LIVE_WINDOW_DEGRADE_S;
    public static final SettingKey<LiveWRDSConfig> LIVE_WRDS_CONFIG;
    public static final SettingKey<Integer> LIVE_WS_MESSAGE_CONNECT_STRATEGY;
    public static final SettingKey<Boolean> LIVE_WS_MESSAGE_DECODE_UPLOAD_LARK_CLOUD;
    public static final SettingKey<Boolean> LIVE_WS_MESSAGE_PUSH_ENABLE;
    public static final SettingKey<C21072317Rm> LOTTERY_CONFIG;
    public static final SettingKey<String> LOTTERY_STI_FINISH_WEBP_URL;
    public static final SettingKey<Boolean> LYNX_BANNER_ENABLED;
    public static final SettingKey<Boolean> LYNX_DEV_TOOL_AUTO_OPEN_CARD;
    public static final SettingKey<C21204917ro> LYNX_RUNTIME_JS_CONFIG;
    public static final SettingKey<Boolean> LYNX_STR_2_MAP;
    public static final SettingKey<Integer> LiVE_SEARCH_DRAWER_SEARCH_SLIDE_ENABLE;
    public static final SettingKey<Boolean> MATCH_ROOM_PORTRAIT_BG_OPT;
    public static final SettingKey<Boolean> MIC_ROOM_FOLLOW_ENHANCE;
    public static final SettingKey<Boolean> MOCK_RIGHT_BOTTOM_BANNER_SIZE;
    public static final SettingKey<Boolean> MOCK_VCD_AUTHORIZE_CLICK;
    public static final SettingKey<Boolean> MULTI_LINK_FLOAT_WINDOW_ANCHOR_SUPPORT_SEI_POSITION;
    public static final SettingKey<List<String>> MULTI_ROOM_PROVIDER_SUPPORT_LIST;
    public static final SettingKey<String> MY_TRANSACTION_URL;
    public static final SettingKey<LiveDrawerUrl> NEARBY_ROOM_DRAWER_URL;
    public static final SettingKey<Boolean> NEW_PROFILE_PORTRAIT_WIDTH_HEIGHT_REDRESS_ENABLE;
    public static final SettingKey<Boolean> NOTIFICATION_ENABLE;
    public static final SettingKey<Boolean> PC_PK_CROP_ENABLE;
    public static final SettingKey<String> PERIOD_COIN_WEBP_URL;
    public static final SettingKey<List<String>> PIP_MODE_BRAND_LIST;
    public static final SettingKey<Boolean> PIP_MODE_HANDNAVI_ENABLE;
    public static final SettingKey<String> PKTASK_BANNER_URL;
    public static final SettingKey<Integer> PK_AUTO_MATCH_TIME;
    public static final SettingKey<String> PK_MVP_CLICK_URL;
    public static final SettingKey<Integer[]> PK_PANEL_STICKER;
    public static final SettingKey<Integer> PK_PANEL_STICKER_DURATION;
    public static final SettingKey<Integer> PK_PENALTY_TIME;
    public static final SettingKey<Boolean> PK_TEST_TIME;
    public static final SettingKey<Float> PK_TOP_MARGIN_RADIO;
    public static final SettingKey<Boolean> PLAYER_ON_BACKGROUND_OPTIMIZE;
    public static final SettingKey<Boolean> PREFETCH_DISABLE_LOCAL_STORAGE;
    public static final SettingKey<Boolean> PREFETCH_READ_ALL_LOCAL_CONFIG_FILES;
    public static final SettingKey<PreviewAutoEnterConfig> PREVIEW_AUTO_ENTER_CONFIG;
    public static final SettingKey<List<String>> PREVIEW_ENTER_SCENE;
    public static final SettingKey<Float> PREVIEW_STREAM_ROOM_TOOLBAR_DIFFERENCE_HEIGHT;
    public static final SettingKey<Float> PREVIEW_STREAM_TOOLBAR_HEIGHT;
    public static final SettingKey<C957860avN> PROFILE_DIALOG_LYNX_SCHEME;
    public static final SettingKey<Boolean> PUBLIC_METHOD_AUTH_CONTROL;
    public static final SettingKey<String> RANK_LIST_AWARD_WEBP_DI;
    public static final SettingKey<String> RANK_LIST_AWARD_WEBP_LIGHT;
    public static final SettingKey<List<String>> RECOMMEND_ENABLE_APPID_WHITELIST;
    public static final SettingKey<Boolean> RESOLUTION_PREFER_HOST;
    public static final SettingKey<Boolean> REWRITE_SCHEMA_ENABLE;
    public static final SettingKey<C2344141Gif> ROOM_CONTENT_FILTER_CONFIG;
    public static final SettingKey<Boolean> SAAS_FOLLOW_AUTH_FREQ_DISABLE;
    public static final SettingKey<String> SAAS_FOLLOW_AUTH_SCHEMA;
    public static final SettingKey<C0QEG> SAAS_LIVE_RANK_SCORE_DEGRADE_CONFIG;
    public static final SettingKey<Boolean> SAAS_MOCK_AUTH_GUIDE;
    public static final SettingKey<String> SAAS_STOCK_OF_FOLLOW_AUTH_RELATIONS_SCHEMA;
    public static final SettingKey<String> SEND_GIFT_FAIL_DIALOG_URL;
    public static final SettingKey<C21204317ri> SEND_GIFT_TO_OTHER_ANCHORS_SETTING;
    public static final SettingKey<String> SEND_RED_ENVELOPE_URL;
    public static final SettingKey<Float> SETTINGS_IM_WIDTH_WEIGHT;
    public static final SettingKey<Boolean> SHOW_COIN_TASK_POPUP;
    public static final SettingKey<Boolean> SHOW_DOUYIN_IM_ENTRANCE;
    public static final SettingKey<Boolean> SHOW_LINK_CROSS_ROOM_RESET_STACKTRACE;
    public static final SettingKey<C274710Aiw> SLIDE_UP_SHOW_AB_V2_NEW;
    public static final SettingKey<Map<String, C274630Aio>> SLIDE_UP_TIP_CONFIGS;
    public static final SettingKey<String> START_LIVE_COVER_QUALITY_PAGE_URL;
    public static final SettingKey<List<String>> START_LIVE_ENTER_SCENE;
    public static final SettingKey<Boolean> START_LIVE_MODE_UNLOCK;
    public static final SettingKey<Boolean> TEST_REPLAY_SWITCH_LAYOUT_SHOW;
    public static final SettingKey<String> TEST_TARO_RUNTIME_URL;
    public static final SettingKey<String> THIRD_PARTY_TAB_SCHEME;
    public static final SettingKey<Boolean> TOOLBAR_CHANGE_REGISTER_PLACEHOLD_TIME;
    public static final SettingKey<Boolean> TOOLBAR_FIX_ENTER_CALLBACK_ERROR;
    public static final SettingKey<Boolean> TTLIVE_TRACE_SCREEN_CAST_ENABLE;
    public static final SettingKey<List<String>> UG_COUPON_ENTRANCE;
    public static final SettingKey<Integer> UG_COUPON_WINDOW_SHOW_COUNT;
    public static final SettingKey<String> UNION_LIVE_ANCHOR_PANEL_SCHEMA;
    public static final SettingKey<Boolean> UPLOAD_JSB_SAVE_ALBUM_DEFAULT;
    public static final SettingKey<Boolean> UPLOAD_JSB_START_GALLERY_ACTIVITY_WITHOUT_PERMISSION;
    public static final SettingKey<Boolean> USE_COMMON_PARAM_FOR_EFFECT_DOWNLOAD;
    public static final SettingKey<Boolean> USE_NEW_FETCH_JSB_METHOD;
    public static final SettingKey<Integer> USE_PB_OBJECT_JSON_PASS_THROUGH;
    public static final SettingKey<Long> VIDEO_FRIEND_OPEN_PAIR_DURATION;
    public static final SettingKey<Boolean> VIDEO_PLAYER_POSITION;
    public static final SettingKey<C1617030s4Y> VS_MERGE_ABOUT_FUNC_SETTING;
    public static final SettingKey<VSRoomDrawerConfig> VS_ROOM_DRAWER_CONFIG;
    public static final SettingKey<String> VS_SEND_GIFT_FAILED_NOT_FANS_URL;
    public static final SettingKey<String> VS_SHOW_INFO_PANEL_URL;
    public static final SettingKey<Boolean> VS_SHOW_SHADOW_PLAYER_BACKGROUND;
    public static final SettingKey<C1640930sh6> VS_SUPPORT_GIFT_CONFIG;
    public static final SettingKey<Boolean> WELFARE_DURATION_ENVELOPE_DISABLE;
    public static final SettingKey<Boolean> WELFARE_OPEN_ENVELOPE_DISABLE;
    public static final SettingKey<String> XT_ANCHOR_FANS_CLUB_URL;
    public static final SettingKey<String> XT_FANS_NOTICE_URL;
    public static final SettingKey<String> XT_STAR_INTRODUCTION_SCHEMA;
    public static final SettingKey<String> XT_USER_FANS_CLUB_JOIN_URL;
    public static final SettingKey<String> XT_USER_FANS_CLUB_NOT_JOIN_URL;

    static {
        Float fValueOf = Float.valueOf(0.93f);
        SETTINGS_IM_WIDTH_WEIGHT = new SettingKey<>("im_width_weight", "个人资料卡私信按钮的宽度", fValueOf, fValueOf);
        Boolean bool = Boolean.TRUE;
        ENABLE_PB_REQUESTS = new SettingKey<>("enable_pb_requests", "PB 请求开关", bool, bool);
        USE_PB_OBJECT_JSON_PASS_THROUGH = new SettingKey<>("use_pb_object_json_pass_through", "PB 请求使用内网服务透传（0：关；1：只读；2：查看&抓包）", 0, 0);
        LITE_LIVE_TASK_CENTER_ENTRANCE = new SettingKey<>("lite_live_task_center_entrance", "新宝箱入口开关", bool, bool);
        Boolean bool2 = Boolean.FALSE;
        LIVE_STREAK_STRATEGY_ENABLE = new SettingKey<>("live_streak_strategy_enable", "策略SDK开关", bool2, bool2);
        LIVE_STREAK_STRATEGY_HOST = new SettingKey<>("live_streak_strategy_host", "策略SDK host", "https://i.snssdk.com", "https://i.snssdk.com");
        ENABLE_USE_BADGE_LIST = new SettingKey<>("enable_use_badge_list", "用user中badge_list代替v2", bool, bool);
        ENABLE_DCD_PROFILE_STYLE = new SettingKey<>("enable_dcd_profile_style", "资料卡关注按钮懂车帝风格", bool2, bool2);
        LIVE_CREATE_ROOM_TEEN_MODE_PAGE_SCHEMA = new SettingKey<>("create_room_teen_mode_page_schema", "未成年人开播提示弹窗", "sslocal://webcast_webview?type=popup&host=aweme&engine_type=new&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Fh5%2Fopen_main_h5_saas%2Ftemplate%2Fpages%2Fcreate_room_teen_mode.html&web_bg_color=%23BF3F3F3F&animation_type=present&gravity=bottom&show_close=1&radius=16&mask_click_disable=1", "sslocal://webcast_webview?type=popup&host=aweme&engine_type=new&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Fh5%2Fopen_main_h5_saas%2Ftemplate%2Fpages%2Fcreate_room_teen_mode.html&web_bg_color=%23BF3F3F3F&animation_type=present&gravity=bottom&show_close=1&radius=16&mask_click_disable=1");
        LIVE_COMMON_NOT_SUPPORT_CONNECT_TOAST = new SettingKey<>("live_common_not_support_connect_toast", "sass视频聊天室后面新增布局不支持连线提示", "该布局下暂不支持连线", "该布局下暂不支持连线");
        LIVE_LOCAL_LIFE_QUALIFICATION_URL = new SettingKey<>("live_local_life_qualification_url", "https://api.amemv.com/magic/eco/runtime/release/63e0a539dd0b880364c89b91?appType=douyin&magic_page_no=1&title=%E5%B9%B3%E5%8F%B0%E8%B5%84%E8%B4%A8&disable_auto_expose=1&font_scale=1.0", "生服资质url");
        Float fValueOf2 = Float.valueOf(58.0f);
        PREVIEW_STREAM_TOOLBAR_HEIGHT = new SettingKey<>("preview_stream_toolbar_height", "预览流工具栏高度", fValueOf2, fValueOf2);
        Float fValueOf3 = Float.valueOf(10.0f);
        PREVIEW_STREAM_ROOM_TOOLBAR_DIFFERENCE_HEIGHT = new SettingKey<>("preview_stream_room_toolbar_difference_height", "预览流和房间的工具栏高度的差值", fValueOf3, fValueOf3);
        Float fValueOf4 = Float.valueOf(11.27f);
        HEIGHT_OF_SMALL_WHITE_BAR_FOR_FULL_SCREEN = new SettingKey<>("height_of_small_white_bar_for_full_screen", "全面屏底部小白条高度", fValueOf4, fValueOf4);
        LIVE_ENABLE_PROFILE_LOCAL_LIFE_GROUP_SHOP = new SettingKey<>("live_enable_profile_local_life_group_shop", "资料卡底部业务开放区允许商达橱窗", bool2, bool2);
        LIVE_ENABLE_FANSCLUB_CARD_CONTROL = new SettingKey<>("live_enable_fansclub_card_control", "是否由server控制粉丝团卡片的展示", bool, bool);
        LIVE_ENABLE_LEVEL_CARD_CONTROL = new SettingKey<>("live_enable_level_card_control", "是否由server控制等级卡片的展示", bool, bool);
        LIVE_PROFILE_DERSS_ENHANCE_CONFIG = new SettingKey<>("live_profile_dress_enhance_config", "资料卡皮肤强化总配置", new Object() { // from class: X.0aqv

            @SerializedName("enable_follow_nine_png")
            public boolean LIZ = true;

            @SerializedName("enable_shop_paint")
            public boolean LIZIZ = true;

            @SerializedName("enable_background_webp")
            public boolean LIZJ = true;

            @SerializedName("enable_extend_top_border")
            public boolean LIZLLL = true;

            @SerializedName("enable_enter_animation")
            public boolean LJ = true;

            @SerializedName("enable_exit_animation")
            public boolean LJFF = true;

            @SerializedName("enable_webp_opt")
            public boolean LJI = true;

            @SerializedName("enable_webp_placeholder_opt")
            public boolean LJII = true;

            @SerializedName("enable_prepare_webp_opt")
            public boolean LJIIIIZZ = true;
        }, new Object() { // from class: X.0aqv

            @SerializedName("enable_follow_nine_png")
            public boolean LIZ = true;

            @SerializedName("enable_shop_paint")
            public boolean LIZIZ = true;

            @SerializedName("enable_background_webp")
            public boolean LIZJ = true;

            @SerializedName("enable_extend_top_border")
            public boolean LIZLLL = true;

            @SerializedName("enable_enter_animation")
            public boolean LJ = true;

            @SerializedName("enable_exit_animation")
            public boolean LJFF = true;

            @SerializedName("enable_webp_opt")
            public boolean LJI = true;

            @SerializedName("enable_webp_placeholder_opt")
            public boolean LJII = true;

            @SerializedName("enable_prepare_webp_opt")
            public boolean LJIIIIZZ = true;
        });
        LIVE_AVATAR_USE_DYNAMIC_WEBP = new SettingKey<>("live_avatar_use_dynamic_webp", "头像框使用webp动画", bool, bool);
        NEW_PROFILE_PORTRAIT_WIDTH_HEIGHT_REDRESS_ENABLE = new SettingKey<>("new_profile_portrait_width_height_regress_enable", "新版资料卡竖屏某些情况下宽高错乱纠正开关", bool, bool);
        LIVE_PUBLIC_SCREEN_RISK_TIPS = new SettingKey<>("live_public_screen_risk_tip", "公屏风险提示开关", bool, bool);
        LIVE_THROW_EXCEPTION_ON_LOCAL_CHANNEL = new SettingKey<>("live_throw_exception_on_local_channel", "在local 渠道抛出异常", bool, bool);
        LIVE_DYNAMIC_TOOLBAR_MODIFY_V1 = new SettingKey<>("live_dynamic_toolbar_modify_v1", bool2, "toolbar动态化改造1期");
        TOOLBAR_FIX_ENTER_CALLBACK_ERROR = new SettingKey<>("toolbar_fix_enter_callback_error", "兜底小风车加载时机异常", bool, bool);
        TOOLBAR_CHANGE_REGISTER_PLACEHOLD_TIME = new SettingKey<>("toolbar_change_register_placehold_time", "修改toolbar注册placehold时机", bool, bool);
        LIVE_TOOLBAR_ADD_RX_CRASH_UPLOAD = new SettingKey<>("live_toolbar_add_rx_crash_upload", "启用toolbar加载crash的日志上报", bool, bool);
        LIVE_DISABLE_SEI_LOAD_MINI_APP = new SettingKey<>("live_disable_sei_load_mini_app", "新版toolbar禁止小程序sei兜底", bool, bool);
        LIVE_AUTH_ERROR_TIPS = new SettingKey<>("live_auth_error_tips", new HashMap());
        LIVE_ROOM_TEEN_MODE_PAGE_SCHEMA = new SettingKey<>("live_room_teen_mode_page_schema", "");
        LIVE_APP_SHARE_PANEL_LOGO = new SettingKey<>("live_app_share_pannel_logo", "双肩包各类分享宿主logo展示开关", bool2, bool2);
        LIVE_PK_SKIN_PACKAGE = new SettingKey<>("live_pk_skin_package", new TypeToken<Map<Long, C2405381IzF>>() { // from class: X.17rK
        }.getType(), C2405381IzF.LIZ());
        BACK_TO_PRE_ROOM_SETTING_V2 = new SettingKey<>("return_back_settings_v2", "返回上一个直播间新样式", new C278510Ap4(), new C278510Ap4(), true);
        LIVE_TICKET_EXPAND_SETTING = new SettingKey<>("live_ticket_expand_settings", "穿山甲券膨胀需求频控", new LiveTicketExpandSetting(), new LiveTicketExpandSetting(), true);
        LIVE_LIKE_AUDIENCE_DIGG_AB_TEST = new SettingKey<>("live_like_audience_digg_ab_test", "点赞 AB（轮播点赞数 + 在线榜展示，共 6 组）", 0, 4);
        LIVE_RECOMMEND_DRAW_URL = new SettingKey<>("homepage_hot_feed_draw", FeedDraw.class, "推////荐流地址");
        LIVE_DRAW_URLS = new SettingKey<>("draw_urls", new TypeToken<List<LiveInnerUrl>>() { // from class: X.0Aq2
        }.getType(), (Object) null);
        LIVE_TOB_SUPER_THREAD_CONFIG = new SettingKey<>("live_tob_super_thread_config", "ToB超级线程池配置", new C784220Uin(), new C784220Uin());
        LIVE_QUICK_COMMENT_ENABLE = new SettingKey<>("live_quick_comment_enable", "观众端快捷评论开关", bool, bool);
        LIVE_FIXED_COMMENT_ENABLE = new SettingKey<>("live_fixed_comment_enable", "观众侧热词外显功能配置", bool, bool);
        LIVE_QUICK_COMMENT_DELAY = new SettingKey<>("live_audience_quick_comment_delay", "观众侧快捷评论功能展示延迟", 10, 10);
        LIVE_TOC_COUPON_EXPAND = new SettingKey<>("live_toc_coupon_expand", "toc券膨胀功能开关", bool2, bool2);
        LIVE_FEED_URL_USE_NEW = new SettingKey<>("live_feed_url_use_new", "直播广场是否使用重构的新流程", bool, bool);
        SHOW_DOUYIN_IM_ENTRANCE = new SettingKey<>("show_douyin_im_entrance", "是否支持展示抖音私信入口", bool2, bool2);
        SHOW_COIN_TASK_POPUP = new SettingKey<>("show_coin_task_popup", "头条极速版直播挽留弹窗实验", bool2, bool2);
        COIN_TASK_REMAIN_URL = new SettingKey<>("coin_task_remain_url", "", "头条极速版直播挽留弹窗");
        LIVE_FEED_LIVE_MERGE_CLICK = new SettingKey<>("live_feed_live_merge_click", "直播广场View", new LiveFeedUrlLiveMergeClickConfig("", "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=160001"), new LiveFeedUrlLiveMergeClickConfig("", "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=160001"));
        LIVE_FEED_HOMEPEGE_HOT_CLICK = new SettingKey<>("live_feed_homepege_hot_click", "外流-混排场景", "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=94349539470&hidden_banner=1", "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=94349539470&hidden_banner=1");
        LIVE_FEED_TOP_PORTRAINT_CLICK = new SettingKey<>("live_feed_top_portraint_click", "外流-关注天窗", "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=160007&hidden_banner=1&content_type=1", "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=160007&hidden_banner=1&content_type=1");
        LIVE_RESERVE_OPEN_LIVEMORE = new SettingKey<>("live_reserve_open_livemore", "", "主播开播设置预告");
        LIVE_RESERVE_OPEN_LIVEPAGE = new SettingKey<>("live_reserve_open_livepage", "", "预告准备页");
        LIVE_FEED_LIVE_CHANNEL_CLICK = new SettingKey<>("live_feed_live_channel_click", "外流-直播频道", new LiveFeedUrlLiveChannelClickConfig(), new LiveFeedUrlLiveChannelClickConfig());
        LIVE_RESERVE_OPEN_CENTER = new SettingKey<>("live_reserve_open_center", "西瓜个人主页编辑预约", (String) null);
        LIVE_FEED_URL_DYNAMIC = new SettingKey<>("live_feed_url_dynamic", new TypeToken<List<Object>>() { // from class: X.0AqG
        }.getType(), (Object) null);
        LIVE_FEED_UNKNOWN_DRAW = new SettingKey<>("live_feed_unknown_draw", "内流-未知场景", "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=999999", "https://webcast-open.douyin.com/webcast/openapi/feed/?channel_id=999999");
        LIVE_FEED_DRAWER = new SettingKey<>("live_feed_drawer", "抽屉", new LiveFeedUrlDrawerConfig(), new LiveFeedUrlDrawerConfig());
        LIVE_FEED_DYNAMIC_CONFIG_V2 = new SettingKey<>("live_feed_dynamic_config_v2", "直播 Feed 全动态化", new LiveFeedDynamicConfig(), new LiveFeedDynamicConfig());
        DRAWER_MULTI_TAB_ENABLE = new SettingKey<>("drawer_multi_tab_enable", "抽屉入口更多直播是否展示", bool2, bool2);
        LIVE_UPDATE_USER_INFO_AFTER_ENTER_ROOM = new SettingKey<>("live_update_user_info_after_enter_room", "进房结束时再刷新右侧列表信息", bool, bool);
        LIVE_ONLINE_COUNT_LIMIT = new SettingKey<>("live_online_count_limit", "直播间在线人数做展示限制开关", bool, bool);
        LIVE_PERFORMANCE_HIDE_LIVECORE = new SettingKey<>("live_performance_hide_livecore", "开播端隐藏LiveCore", bool2, bool2);
        HOST_NOTIFICATION_ENABLE = new SettingKey<>("host_notification_enable", "后台播放允许使用宿主通知栏样式", bool2, bool2);
        NOTIFICATION_ENABLE = new SettingKey<>("notification_enable", "后台播放允许使用通知栏样式", bool, bool);
        LIVE_PERFORMANCE_HIDE_LIVE_PLAYER = new SettingKey<>("live_performance_hide_live_player", "看播端隐藏播放器", bool2, bool2);
        LIVE_PERFORMANCE_HIDE_INTERACTION = new SettingKey<>("live_performance_hide_interaction", "隐藏交互层", bool2, bool2);
        LIVE_PERFORMANCE_ENABLE_AUTO_DEFENCE = new SettingKey<>("live_performance_enable_auto_defence", "开启自动防劣化开关", bool2, bool2);
        LIVE_DEGRADE_THRESHOLD_SETTING = new SettingKey<>("live_degrade_threshold_setting", "性能降级阈值配置", new LiveDegradeThresholdSetting(), new LiveDegradeThresholdSetting());
        LIVE_ROOM_MK_DATA = new SettingKey<>("live_room_mk_data", "直播间秒开数据预埋", 0, 0);
        LIVE_GPU_MONITOR_OPT = new SettingKey<>("live_gpu_monitor_opt", "Gpu使用率采集开关", new C935660aLZ(), new C935660aLZ());
        LIVE_PERFORMANCE_LOG_CONSTRAINT_CONFIG = new SettingKey<>("performance_log_constraint_config", (Class<Object>) C929620aBp.class, "性能日志上报条件的约束值配置", (Object) null, (Object) null);
        LIVE_LOAD_STALL_MONITOR_DURATION = new SettingKey<>("live_load_stall_monitor_duration", "起播卡顿采集间隔，单位ms", -1L, -1L);
        LIVE_ENABLE_SLIDE_OPTIMIZE = new SettingKey<>("live_enable_slide_optimize", "是否开启上下滑优化", bool2, bool2);
        LIVE_ENTRANCE_CONFIG = new SettingKey<>("live_entrance_config", "直播广场入口配置", new C282370AvI(), new C282370AvI());
        LIVE_DRAWER_URL = new SettingKey<>("feed_drawer_urls", new TypeToken<List<LiveDrawerUrl>>() { // from class: X.0Aq3
        }.getType(), (Object) null);
        ACCOUNT_AUTH_GUIDE = new SettingKey<>("live_account_auth_guide_content", "抖音账号授权引导", new Object() { // from class: X.17rs

            @SerializedName("ttlite_top_auth_hint")
            public String LIZ = "快授权与主播互动吧！主播在期待你的互动呢！";

            @SerializedName("ttlite_top_auth_hint_with_coin")
            public String LIZIZ = "在直播间进行互动，获得1500金币福利哦！";

            @SerializedName("ttlite_center_auth_hint")
            public String LIZJ = "授权才能让你观看直播哦！主播正期待你的加入呢！";

            @SerializedName("ttlite_center_auth_hint_with_coin")
            public String LIZLLL = "授权直播间能够获金币福利，也能观看直播啦！";

            @SerializedName("ttlite_top_auth_show_time")
            public int LJ = 1;

            @SerializedName("ttlite_center_auth_hint_enter_room_force")
            public String LJFF = "本平台内接入的抖音直播服务由抖音提供，进入本服务代表您同意抖音隐私政策和用户服务协议。在使用服务过程中，抖音将获取、展示您的身份信息，并将同步您在抖音消费及互动信息至%s，以便查询";

            @SerializedName("ttlite_center_auth_link_user_agreement")
            public String LJI = "https://aweme.snssdk.com/draft/douyin_agreement/agreements.html?rifle_mega_object_id=23410089-15e3-4f53-8977-bb1bae4105e5&font_scale=1.0&no_title=1";

            @SerializedName("ttlite_center_auth_link_privacy_policy")
            public String LJII = "https://aweme.snssdk.com/draft/douyin_agreement/privacy.html?no_title=1";
        }, new Object() { // from class: X.17rs

            @SerializedName("ttlite_top_auth_hint")
            public String LIZ = "快授权与主播互动吧！主播在期待你的互动呢！";

            @SerializedName("ttlite_top_auth_hint_with_coin")
            public String LIZIZ = "在直播间进行互动，获得1500金币福利哦！";

            @SerializedName("ttlite_center_auth_hint")
            public String LIZJ = "授权才能让你观看直播哦！主播正期待你的加入呢！";

            @SerializedName("ttlite_center_auth_hint_with_coin")
            public String LIZLLL = "授权直播间能够获金币福利，也能观看直播啦！";

            @SerializedName("ttlite_top_auth_show_time")
            public int LJ = 1;

            @SerializedName("ttlite_center_auth_hint_enter_room_force")
            public String LJFF = "本平台内接入的抖音直播服务由抖音提供，进入本服务代表您同意抖音隐私政策和用户服务协议。在使用服务过程中，抖音将获取、展示您的身份信息，并将同步您在抖音消费及互动信息至%s，以便查询";

            @SerializedName("ttlite_center_auth_link_user_agreement")
            public String LJI = "https://aweme.snssdk.com/draft/douyin_agreement/agreements.html?rifle_mega_object_id=23410089-15e3-4f53-8977-bb1bae4105e5&font_scale=1.0&no_title=1";

            @SerializedName("ttlite_center_auth_link_privacy_policy")
            public String LJII = "https://aweme.snssdk.com/draft/douyin_agreement/privacy.html?no_title=1";
        });
        SEND_GIFT_FAIL_DIALOG_URL = new SettingKey<>("send_gift_failed_not_fans_url", "非粉丝团成员送礼失败弹框url", "https://lf1-cdn-tos.bytescm.com/obj/static/ies/live/webcast_openapi_offline/pages/fansclub/popup/index.html", "https://lf1-cdn-tos.bytescm.com/obj/static/ies/live/webcast_openapi_offline/pages/fansclub/popup/index.html");
        VS_SEND_GIFT_FAILED_NOT_FANS_URL = new SettingKey<>("vs_send_gift_failed_not_fans_url", "非粉丝团成员送礼失败弹框url", "https://s3.bytecdn.cn/ies/live/webcast_lynx_douyin/h5/pages/fansclub_vs/popup/index.html", "https://s3.bytecdn.cn/ies/live/webcast_lynx_douyin/h5/pages/fansclub_vs/popup/index.html");
        BACK_TO_PRE_ROOM_SETTING = new SettingKey<>("return_back_settings", "返回上一个直播间", new C278520Ap5(), new C278520Ap5());
        ANDROID_LIVE_GECKO_PATTERN = new SettingKey<>("live_gurd_patterns", "直播Gecko pattern", new ArrayList(), new ArrayList());
        ANDROID_LIVE_GECKO_CHANNEL = new SettingKey<>("live_gurd_channels", "直播Gecko channel", new ArrayList(), new ArrayList());
        LIVE_END_SLIDE_ENTRY = new SettingKey<>("live_end_slide_entry", new HashMap());
        LIVE_TOB_FEATURE_SWITCH = new SettingKey<>("live_tob_feature_switch", "直播Tob Feature开关", new Object() { // from class: X.17ru

            @SerializedName("live_tob_enable_background_stop")
            public boolean LIZ;

            @SerializedName("live_tob_enable_float_window")
            public boolean LIZIZ = true;

            @SerializedName("live_tob_enable_close_activity_by_background")
            public boolean LIZJ;
        }, new Object() { // from class: X.17ru

            @SerializedName("live_tob_enable_background_stop")
            public boolean LIZ;

            @SerializedName("live_tob_enable_float_window")
            public boolean LIZIZ = true;

            @SerializedName("live_tob_enable_close_activity_by_background")
            public boolean LIZJ;
        });
        SLIDE_UP_TIP_CONFIGS = new SettingKey<>("live_room_slide_up_tip_configs", new TypeToken<Map<String, C274630Aio>>() { // from class: X.0Apw
        }.getType(), new HashMap());
        SLIDE_UP_SHOW_AB_V2_NEW = new SettingKey<>("live_saas_slide_guide_new_config", "进入直播间展示上下滑引导AB新样式参数配置", new Object() { // from class: X.0Aiw

            @SerializedName("live_room_guide_new_max_time")
            public int LIZ = 3;

            @SerializedName("live_room_guide_refresh_days")
            public int LIZIZ = 7;

            @SerializedName("live_room_guide_new_delay_seconds")
            public int LIZJ = 3;

            @SerializedName("live_room_guide_new_dismiss_seconds")
            public int LIZLLL = 7;

            @SerializedName("live_room_guide_enable_click_dismiss")
            public boolean LJ = true;
        }, new Object() { // from class: X.0Aiw

            @SerializedName("live_room_guide_new_max_time")
            public int LIZ = 3;

            @SerializedName("live_room_guide_refresh_days")
            public int LIZIZ = 7;

            @SerializedName("live_room_guide_new_delay_seconds")
            public int LIZJ = 3;

            @SerializedName("live_room_guide_new_dismiss_seconds")
            public int LIZLLL = 7;

            @SerializedName("live_room_guide_enable_click_dismiss")
            public boolean LJ = true;
        });
        LIVE_SAAS_SLIDE_GUIDE_TYPE = new SettingKey<>("live_saas_vertical_swipe_guide_solution_type", "进入直播间展示上下滑引导策略, 0:线上方案，1:温和方案，2:激进方案", 0, 0);
        DEBUG_LIVE_SLIDE_GUIDE_NO_LIMIT = new SettingKey<>("debug_live_slide_guide_no_limit", "上下滑引导不限制展示次数", bool2, bool2);
        LIVE_ANCHOR_STYLE_DAILY_RANK = new SettingKey<>("anchor_style_daily_rank", "v2小时榜主播侧控制开关, 2 新样式， 其他旧的V1样式", 0, 0);
        LIVE_FEED_FILTER_DUPLICATE_NUM = new SettingKey<>("live_feed_filter_duplicate_num", "去重范围在连续多少个直播间", 4, 4);
        LIVE_MINI_APP_ENABLE = new SettingKey<>("live_mini_app_enable", "小程序开关", bool2, bool2);
        LIVE_DAILY_RANK_COUNT_DOWN_EDGE_MS = new SettingKey<>("live_daily_rank_countdown_edge_ms", "v2小时榜冲刺时间", 180000, 180000);
        LIVE_TEXTMSG_DEBUG_ALOG_ENABLE = new SettingKey<>("ttlive_textmsg_alog_debug_open", "公屏异常log监控开关", bool, bool);
        LIVE_PLAY_COMMENT_SECTION_TRACK_UPLOAD_SWITCH = new SettingKey<>("live_play_comment_section_track_upload_switch", bool, "评论区每分钟消息统计埋点开关");
        LIVE_COMMENT_FOLD_OPT = new SettingKey<>("ttlive_comment_fold_opt_enable", "公屏折叠优化", bool, bool);
        LIVE_COMMENT_FOLD_OPT_ANIM_ENABLE = new SettingKey<>("ttlive_comment_fold_opt_anim_enable", "公屏折叠优化动画开关", bool2, bool2);
        LIVE_COMMENT_FOLD_OPT_ANIM_REPLACE_ENABLE = new SettingKey<>("ttlive_comment_fold_opt_anim_replace_enable", "公屏折叠优化动画针对顶掉开关", bool, bool);
        LIVE_COMMENT_FOLD_ANIM_TIME_MS = new SettingKey<>("ttlive_comment_fold_anim_time_ms", "折叠优化动画总时长", 600, 600);
        LIVE_STREAM_BITRATE_ADAPT = new SettingKey<>("live_stream_bitrate_adapt", "直播推流码率自适应", -1, 2, "-1:服务端下发值", "0:BITRATE_ADAPT_STRATEGY_NORMAL", "1:BITRATE_ADAPT_STRATEGY_SENSITIVE", "2:BITRATE_ADAPT_STRATEGY_MORE_SENSITIVE");
        LIVE_STREAM_BITRATE = new SettingKey<>("live_stream_bitrate", new Integer[0], "直播间码率设置[默认,最低,最高] 默认走服务端配置");
        LIVE_STREAM_SIZE = new SettingKey<>("live_stream_size", new Integer[0], "直播间分辨率设置[width,height] 默认走服务端设置");
        LIVE_STREAM_PROFILE = new SettingKey<>("live_stream_profile", -1, "直播推流编码算法", "-1:走服务端配置", "0:Baseline", "1:Main", "2:High");
        LIVE_GAME_STREAM_PROPORTION_ADAPT = new SettingKey<>("live_game_stream_proportion_adapt", bool2, "游戏直播推流码率根据屏幕尺寸调整", "false:不自动调整", "true:自动调整");
        LIVE_STREAM_ENABLE_SDK_PARAMS = new SettingKey<>("live_stream_enable_sdk_params", bool2, "开播配置采用服务端的sdkparams");
        CAMERA_AB_SETTING_KEY = new SettingKey<>("camera_type_setting", new Camera2AB(1, 0), "camera类型和硬件级别");
        LIVE_ENABLE_CLIENT_INTERACT_VENDOR = new SettingKey<>("live_enable_client_interact_vendor", 0, "直播是否开启客户端合流 与Vendor采用相同位控制");
        LIVE_ENABLE_USE_NEW_BROADCAST_END = new SettingKey<>("live_enable_use_new_broadcast_end", bool, "主播是否使用新的直播结束页");
        MATCH_ROOM_PORTRAIT_BG_OPT = new SettingKey<>("match_room_portrait_bg_opt", "赛事直播间竖屏背景加载使用自定义scaletype", bool, bool);
        LIVE_BROADCAST_PROMPT_GAME_TIPS = new SettingKey<>("live_broadcast_prompt_game_tips", "还没人来？玩个小游戏吧", "开播页提示用户玩游戏的文案");
        LIVE_BROADCAST_PROMPT_GAME_TIPS_WAIT_SECONDS = new SettingKey<>("live_broadcast_prompt_game_tips_wait_seconds", 5, "展示开播页提示用户玩游戏的文案要等待的秒数");
        LIVE_COMMERCE_ANIMATED_TOOLBAR_ICON_URL = new SettingKey<>("live_commerce_animated_toolbar_icon_url", new String[]{"https://p1-webcast-dycdn.byteimg.com/img/webcast/67d3b7eacd4eec4137daf6de40c7a111.webp~tplv-obj.image", "https://p6-webcast-dycdn.byteimg.com/img/webcast/67d3b7eacd4eec4137daf6de40c7a111.webp~tplv-obj.image"}, "电商工具栏动效WEBP URL");
        PK_AUTO_MATCH_TIME = new SettingKey<>("live_pk_auto_match_time", 60, "直播PK随机匹配单次时长");
        LIVE_DOUBLE_PK_CONTRIBUTION_LIST_LYNX_ENABLE = new SettingKey<>("live_double_pk_contribution_list_lynx_enable", "双人PK贡献榜支持迁移lynx", bool2, bool2);
        LIVE_DOUBLE_PK_CONTRIBUTION_LIST_LYNX_URL = new SettingKey<>("live_double_pk_contribution_list_lynx_url", "双人PK贡献榜lynx url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Frevenue_pk_hybrid_saas%2Fpages%2Fdouble_pk_contribution_list%2Ftemplate.js&gravity=bottom&type=popup&rate_height=382&radius=8&pull_down_close=1&pull_down_indicator_not_show=1", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Frevenue_pk_hybrid_saas%2Fpages%2Fdouble_pk_contribution_list%2Ftemplate.js&gravity=bottom&type=popup&rate_height=382&radius=8&pull_down_close=1&pull_down_indicator_not_show=1");
        LIVE_MULTI_PK_CONTRIBUTION_LIST_LYNX_ENABLE = new SettingKey<>("live_multi_pk_contribution_list_lynx_enble", "多人/组队PK贡献榜支持迁移lynx", bool2, bool2);
        LIVE_MULTI_PK_CONTRIBUTION_LIST_LYNX_URL = new SettingKey<>("live_multi_pk_contribution_list_lynx_url", "多人/组队PK贡献榜lynx url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Frevenue_pk_hybrid_saas%2Fpages%2Fmulti_pk_contribution_list%2Ftemplate.js&gravity=bottom&type=popup&rate_height=382&radius=8&pull_down_close=1&pull_down_indicator_not_show=1", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Frevenue_pk_hybrid_saas%2Fpages%2Fmulti_pk_contribution_list%2Ftemplate.js&gravity=bottom&type=popup&rate_height=382&radius=8&pull_down_close=1&pull_down_indicator_not_show=1");
        START_LIVE_MODE_UNLOCK = new SettingKey<>("start_live_mode_unclock", "解锁全开播模式，本地测试用", bool2, bool);
        INTERACT_VENDOR = new SettingKey<>("live_interact_vendor", 0, "连麦供应商", "0:不设置", "1:agora", "2:zego", "4:byte");
        LIVE_ENABLE_RECORD = new SettingKey<>("live_enable_record", bool2, "录屏测试开关");
        LIVE_ENABLE_ANCHOR_SAVE_DRAFT = new SettingKey<>("live_enable_anchor_save_draft", bool, "录屏主播端存草稿入口展示开关");
        LIVE_ROOM_MESSAGE_SHOW_OPT_ENABLE = new SettingKey<>("live_room_message_show_opt_enable", "直播间系统消息频控开关", bool, bool2, "true:开启", "false:关闭");
        C21203417rZ c21203417rZ = new C21203417rZ();
        c21203417rZ.LIZ = "";
        c21203417rZ.LIZIZ = null;
        LIVE_CUSTOM_FONT_CONFIG = new SettingKey<>("live_custom_font_config", c21203417rZ, "字体下载信息");
        LIVE_VIDEO_PUSH_BITRATE_LEVEL = new SettingKey<>("live_video_push_bitrate_level", new Integer[]{Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 600, 300, 1, 0}, "视频码率信号展示区间");
        AUDIENCE_PING_INTERVAL = new SettingKey<>("audience_ping_interval", 120, "观众ping间隔");
        LIVE_BLOCKED_DETAIL_URL = new SettingKey<>("live_forbbiden_detail_page", Constants.getForbiddenPageUrl(), "封禁使用的 URL, 区分国内和 Vigo");
        PK_PANEL_STICKER = new SettingKey<>("live_pk_punish_sticker", new Integer[0], "惩罚特效ID配置");
        PK_PENALTY_TIME = new SettingKey<>("pk_penalty_time", 180, "PK惩罚时间");
        PK_PANEL_STICKER_DURATION = new SettingKey<>("live_pk_punish_sticker_duration", 40000, "惩罚特效时长配置");
        LIVE_SCREEN_RECORD_DEFAULT_CLEAN = new SettingKey<>("live_screen_record_default_clean", bool, "录屏是否直接进入清屏模式");
        LIVE_INTERACT_PC_STREAM_RESET = new SettingKey<>("live_interact_pc_stream_reset", bool, "pc直播间PK结束后重置流比例");
        LIVE_OBS_HELPER_URL = new SettingKey<>("live_obs_helper_url", "https://webcast.amemv.com/falcon/webcast_douyin/page/obs_intro/index.html", "火山obs直播帮助页");
        LIVE_FEED_DRAW = new SettingKey<>("feed_draw", FeedDraw.class, "内流参数");
        DEEP_LINK_CONFIG = new SettingKey<>("deeplink_config", C964920b6l.class, new Object() { // from class: X.0b6l

            @SerializedName("enable")
            public final boolean LIZ = true;

            @SerializedName("allow_host_list")
            public final ArrayList<String> LIZIZ;

            @SerializedName("deny_host_list")
            public final ArrayList<String> LIZJ;
        });
        DEBUG_SHOW_ENTER_KEY = new SettingKey<>("debug_show_enter_key", bool2, "测试专用，进房弹出来源参数");
        LIVE_FEED_DRAW_ENABLE = new SettingKey<>("live_enable_draw", bool2, "其他内流开关");
        LIVE_DOUBLE_STEAM_INNER_STYLE = new SettingKey<>("live_feed_inner_style", 0, "直播Feed内外双流, 0: 关闭内流, 1: 内流回插; 2: 内流不回插");
        LIVE_FOLLOW_DRAW_URL = new SettingKey<>("follow_tab_feed_draw", FeedDraw.class, "关注流地址");
        LIVE_NOTICE_URL = new SettingKey<>("live_notice_url", "", "开播页弹窗url");
        LIVE_PK_SEI_UPDATE = new SettingKey<>("live_pk_sei_update", bool2, "默认是否使用SEI更新PK状态");
        LIVE_MULTI_ANCHOR_SEI_UPDATE = new SettingKey<>("live_multi_anchor_sei_update", "是否使用SEI来源卸载多人主播连线组件", bool, bool);
        LIVE_GOLDEN_BEAN_TASK_SCHEMA = new SettingKey<>("live_golden_bean_task_schema", "", "金豆任务的scheme");
        LIVE_MAX_ENTER_BACKGROUND_TIME = new SettingKey<>("live_max_enter_background_time", "开播后台停留断流超时时间ms", 180000, 180000);
        CAN_GO_BACK_ROCKET = new SettingKey<>("can_go_back_rocket", bool2, "抖火全服广播套娃返回开关");
        LIVE_ENABLE_PERFORMANCE_SAMPLING = new SettingKey<>("live_enable_performance_sampling", bool2, "中台设置性能采样，默认关闭性能采样");
        LIVE_ENABLE_TIME_COST = new SettingKey<>("live_enable_time_cost", bool2, "默认关闭耗时采样");
        START_LIVE_COVER_QUALITY_PAGE_URL = new SettingKey<>("start_live_cover_quality_page_url", "开播封面调优介绍 H5 链接", "https://webcast.huoshan.com/falcon/webcast_huoshan/page/cover_review/index.html", "https://webcast.huoshan.com/falcon/webcast_huoshan/page/cover_review/index.html");
        LIVE_PUSH_STREAM_LOG_LEVEL = new SettingKey<>("live_push_stream_log_level", "主播推流行为日志记录级别", 5, 3, "2: VERBOSE", "3: DEBUG", "4: INFO", "5: WARN", "6: ERROR", "7: ASSERT");
        LIVE_BROADCAST_AUDIO_FLOAT_WINDOW_TIME = new SettingKey<>("live_broadcast_audio_float_window_time", "主播端语音直播小窗开关有效打开时长 s", 300000, 60000);
        LIVE_BROADCAST_AUDIO_FLOAT_MESSAGE_MAX_SIZE = new SettingKey<>("live_broadcast_audio_float_message_size", "主播的语音小窗消息队列大小", 50, 50);
        PKTASK_BANNER_URL = new SettingKey<>("live_pktask_banner_url", "pk任务banner url", "https://webcast.amemv.com/falcon/webcast_douyin/page/pk_task/banner/index.html", "https://webcast.amemv.com/falcon/webcast_douyin/page/pk_task/banner/index.html");
        XT_STAR_INTRODUCTION_SCHEMA = new SettingKey<>("xt_starlight_introduction_url", "https://webcast.ixigua.com/falcon/webcast_xigua/page/star_intro/index.html", "西瓜西瓜介绍页scheme");
        LIVE_AUTO_DOT_UPLOAD_COUNT = new SettingKey<>("live_auto_dot_upload_count", 50, "自动埋点数据聚合个数，默认聚合50条数据，然后直接上传");
        LIVE_AUTO_DOT_ENABLE_COUNT = new SettingKey<>("live_auto_dot_enable_count", bool, "自动埋点开关，默认打开。出问题可配置关闭");
        CHARGE_PROTOCOL = new SettingKey<>("charge_protocol", "充值协议", "sslocal://webcast_webview?url=https%3a%2f%2fwebcast.amemv.com%2ffalcon%2fwebcast_douyin%2fpage%2fagreement%2fpay%2findex.html", "sslocal://webcast_webview?url=https%3a%2f%2fwebcast.amemv.com%2ffalcon%2fwebcast_douyin%2fpage%2fagreement%2fpay%2findex.html");
        MY_TRANSACTION_URL = new SettingKey<>("my_transaction_url", "我的账单URL", "sslocal://webcast_webview?hide_nav_bar=1&url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fwallet%2Fbill%2Findex.html", "sslocal://webcast_webview?hide_nav_bar=1&url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fwallet%2Fbill%2Findex.html");
        SEND_RED_ENVELOPE_URL = new SettingKey<>("send_red_envelope_url", "红包发送页scheme", "sslocal://webcast_webview?url=https%3A%2F%2Fwebcast-open.byted.org%2Fwebcast_saas%2Fmono%2Fh5%2Fdouyin_saas_h5_anchor%2Fresource%2Fpages%2Fred_packet_vcd%2Findex.html%3Fweb_bg_color%3D%2523undefined&type=fullscreen&gravity=center", "sslocal://webcast_webview?url=https%3A%2F%2Fwebcast-open.byted.org%2Fwebcast_saas%2Fmono%2Fh5%2Fdouyin_saas_h5_anchor%2Fresource%2Fpages%2Fred_packet_vcd%2Findex.html%3Fweb_bg_color%3D%2523undefined&type=fullscreen&gravity=center");
        LIVE_PORTAL_CONFIG = new SettingKey<>("live_portal_config", "传送门v2配置", C21203517ra.LIZ(), C21203517ra.LIZ());
        LOTTERY_CONFIG = new SettingKey<>("live_lottery_config", C21072317Rm.class, "中台抽奖配置");
        LOTTERY_STI_FINISH_WEBP_URL = new SettingKey<>("live_lottery_sti_finish_webp_url", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_lottery_sti_finish.webp", "福袋开奖WEBP动画URL");
        LIVE_RED_ENVELOPE_LYNX_SCHEMA = new SettingKey<>("live_red_envelope_lynx_schema", "Lynx红包Schema下发", "", "");
        ENABLE_DYNAMIC_TOOLBAR_BUTTON = new SettingKey<>("live_enable_dynamic_toolbar_button", "支持动态工具栏按钮（风险控制用，待删除）", bool, bool);
        ENABLE_DXT_HORIZONTAL_GIFT_LIST_OVERLAP = new SettingKey<>("live_enable_dxt_horizontal_gift_list_overlap", "抖西头旧礼物列表启用相邻行重叠（风险控制用，待删除）", bool, bool);
        SHOW_LINK_CROSS_ROOM_RESET_STACKTRACE = new SettingKey<>("show_link_cross_room_reset_stacktrace", "LinkCrossRoomDataHolder reset 时是否 alog 打印 stacktrace", bool, bool);
        LIVE_BROADCAST_GAME_ENABLE = new SettingKey<>("live_broadcast_game_enable", "眼睛眨眨开关", bool, bool);
        LIVE_ENABLE_SILENT_INSTALL_OF_WMINIGAME_PLUGIN = new SettingKey<>("live_enable_slient_install_of_wminigame_plugin", "安卓w小游戏插件静默下载开关", bool2, bool2);
        LIVE_CANCEL_PROP_AND_MAGIC_GAME_CHECK = new SettingKey<>("live_cancel_prop_and_magic_game_check", "w小游戏期间屏蔽手势魔法和道具", bool2, bool2);
        LIVE_ENABLE_PACKUP_BANNER = new SettingKey<>("live_enable_packup_banner", "是否开启右下角 banner 聚合", 1, 1);
        LIVE_VS_ROOM_PROGRESS_MAX_DURATION = new SettingKey<>("live_vs_room_progress_max_duration", "节目进度条最大拖动范围ms", 10800L, 10800L);
        LIVE_ENABLE_MULTI_VIEW_IN_WTIMOR_GAME = new SettingKey<>("live_enable_multi_view_in_wtimor_game", "是否开启w小游戏的多View模式", bool2, bool);
        LIVE_PK_SEI_OVER_TIME = new SettingKey<>("live_pk_sei_over_time", "sei 超时时间设置", 8, 8);
        LIVE_GIFT_PANEL_FUNCTION = new SettingKey<>("webcast_new_gift_panel_function_setting", "抖音礼物面板策略", 1, 1);
        LIVE_POPULARITY_CARD_URL = new SettingKey<>("live_popularity_card_url", "人气卡入口url", "https://webcast.amemv.com/falcon/webcast_douyin/page/popularity_card/popularity_card_effective/index.html", "https://webcast.amemv.com/falcon/webcast_douyin/page/popularity_card/popularity_card_effective/index.html");
        LIVE_INTERACT_MAX_TIMEOUT = new SettingKey<>("live_pk_connect_timeout_interval", "视频连线超时时间", 20, 20);
        BROADCAST_TASK_ENTRY_SHOW = new SettingKey<>("live_broadcast_task_entry_show", bool2, "更多面板中主播任务入口开关");
        BROADCAST_TASK_LIST_URL = new SettingKey<>("live_broadcast_task_list_url", "https://webcast.amemv.com/falcon/webcast_douyin/page/anchor_task_v2/panel/index.html?web_bg_color=%23ff161823", "主播任务列表地址");
        LIVE_FANS_ANIM_COUNT = new SettingKey<>("live_fans_anim_count", "粉丝团引导动画最大次数", 3, 3);
        LIVE_PK_MVP_ENABLE = new SettingKey<>("live_pk_mvp_enable", "PK MVP榜单开关", bool, bool);
        GUIDE_DIALOG_PAUSE_ENABLE = new SettingKey<>("guide_dialog_pause_enable", "引导面板在其他面板弹起时不出的开关", bool, bool);
        LIVE_PK_OPT_ENABLE = new SettingKey<>("live_pk_opt_enable", "打开PK优化", bool, bool);
        LIVE_PK_LOAD_OPT_ENABLE = new SettingKey<>("live_pk_load_opt_enable", "PK加载优化", bool, bool);
        LIVE_INROOM_PK_DISABLE = new SettingKey<>("live_disable_offscreen", "非连屏PK开关，默认打开", 1, 1);
        LIVE_PK_HYBRID_URL = new SettingKey<>("live_pk_hybrid_url", "PK任务彩蛋Lynx scheme", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/lynx/revenue_pk_hybrid_saas/pages/hybrid/template.js", "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast/mono/lynx/revenue_pk_hybrid_saas/pages/hybrid/template.js");
        LIVE_ENABLE_PK_HYBRID_REFACTORING = new SettingKey<>("live_enable_pk_hybrid_refactoring", "PK lynx区域重构(主要控制连胜逻辑解耦)", bool, bool);
        LIVE_PK_TEAM_TASK_LYNX_HANDLE_VISIBLE_ENABLE = new SettingKey<>("live_pk_team_task_lynx_handle_visible_enable", "彩蛋lynx区域和连胜规避隐藏", bool, bool);
        LIVE_PK_HANDLE_BATTLE_FINISH_ENABLE = new SettingKey<>("live_pk_handle_battle_finish_enable", "老逻辑是否处理battleFinish冲顶彩蛋", bool, bool);
        XT_ANCHOR_FANS_CLUB_URL = new SettingKey<>("xt_anchor_fans_club_url", "XT 粉丝团主播端 URL", "https://webcast.ixigua.com/falcon/webcast_xigua/page/fansclub_anchor/index.html", "https://webcast.ixigua.com/falcon/webcast_xigua/page/fansclub_anchor/index.html");
        XT_USER_FANS_CLUB_NOT_JOIN_URL = new SettingKey<>("xt_user_fans_club_not_join_url", "粉丝团主页 URL", "https://webcast.ixigua.com/falcon/webcast_xigua/page/fansclub_audience_home/index.html", "https://webcast.ixigua.com/falcon/webcast_xigua/page/fansclub_audience_home/index.html");
        XT_USER_FANS_CLUB_JOIN_URL = new SettingKey<>("xt_user_fans_club_join_url", "粉丝团榜单 URL", "https://webcast.ixigua.com/falcon/webcast_xigua/page/fansclub_audience_rank/index.html", "https://webcast.ixigua.com/falcon/webcast_xigua/page/fansclub_audience_rank/index.html");
        RANK_LIST_AWARD_WEBP_DI = new SettingKey<>("rank_list_award_webp_di", "抖火粉丝团人气榜单王奖励动画di_url", "https://p1-webcast-dycdn.byteimg.com/obj/webcast/ranklist_fans_club_di.webp", "https://p1-webcast-dycdn.byteimg.com/obj/webcast/ranklist_fans_club_di.webp");
        RANK_LIST_AWARD_WEBP_LIGHT = new SettingKey<>("rank_list_award_webp_light", "抖火粉丝团人气榜单王奖励动画guang_url", "https://p1-webcast-dycdn.byteimg.com/obj/webcast/ranklist_fans_club_guang.webp", "https://p1-webcast-dycdn.byteimg.com/obj/webcast/ranklist_fans_club_guang.webp");
        XT_FANS_NOTICE_URL = new SettingKey<>("xt_fans_notice_url", "粉丝团开团成功页 URL", "https://webcast.ixigua.com/falcon/webcast_xigua/page/fansclub_notice/index.html", "https://webcast.ixigua.com/falcon/webcast_xigua/page/fansclub_notice/index.html");
        PERIOD_COIN_WEBP_URL = new SettingKey<>("period_coin_webp_url", "周月卡吐金币webp动画_url", "https://p1-webcast-dycdn.byteimg.com/obj/webcast/f7ef69280b67297c5469bd2bd92bf543.webp", "https://p1-webcast-dycdn.byteimg.com/obj/webcast/f7ef69280b67297c5469bd2bd92bf543.webp");
        LIVE_PK_DISCONNECT_TOAST_COUNT_CONTROL = new SettingKey<>("live_pk_disconnect_toast_count_control", "高分期PK后断开连线toast提醒次数", 3, 3);
        LIVE_SHOW_SYNC_DOUYIN_OPTION = new SettingKey<>("live_show_sync_douyin_option", "是否展示将直播同步到抖音", bool, bool);
        LIVE_SHOW_SYNC_CONFIG = new SettingKey<>("live_show_sync_config", "开播是否同步到抖音选择", new C1774506qS(), new C1774506qS(), false);
        DISABLE_CNY_C = new SettingKey<>("disable_cny_c", "cny_摇钱树聚宝盆总开关", bool2, bool2);
        MOCK_RIGHT_BOTTOM_BANNER_SIZE = new SettingKey<>("mock_right_bottom_banner_size", "将右下角banner尺寸变大(调试用)", bool2, bool2);
        GIFT_MESSAGE_NEW_STRUCT = new SettingKey<>("gift_message_new_struct", "礼物消息自带礼物结构", bool, bool);
        NEARBY_ROOM_DRAWER_URL = new SettingKey<>("nearby_tv_drawer_info", LiveDrawerUrl.class, "电台抽屉相关数据");
        DEBUG_INFO_IN_ROOM = new SettingKey<>("debug_info_in_room", "直播间内调试信息(调试用)", bool2, bool2);
        JSB_ENABLE_PERMISSION_CHECK = new SettingKey<>("jsb_enable_permission_check", "启用 JSB 鉴权", bool2, bool2);
        PK_MVP_CLICK_URL = new SettingKey<>("live_pk_mvp_click_url", "MVP点击schema", "https://lf1-cdn-tos.bytescm.com/obj/static/ies/live/webcast_openapi_offline/pages/pk_mvp_rank/index.html", "https://lf1-cdn-tos.bytescm.com/obj/static/ies/live/webcast_openapi_offline/pages/pk_mvp_rank/index.html");
        PK_TOP_MARGIN_RADIO = new SettingKey<>("live_pk_top_spacing_ratio_addition", "PK合流画面离顶部距离diff", Float.valueOf(0.02f), Float.valueOf(0.02f));
        PC_PK_CROP_ENABLE = new SettingKey<>("pc_pk_crop_enable", "秀场PC直播间PK裁剪开关", bool2, bool2);
        MOCK_VCD_AUTHORIZE_CLICK = new SettingKey<>("mock_vcd_authorize_click", "假装自己是抖音", bool2, bool2);
        LIVE_PK_ENABLE = new SettingKey<>("enable_live_pk", "是否开启PK", bool, bool);
        LIVE_PK_DISABLE_TOAST = new SettingKey<>("live_pk_disable_toast", "禁止PK时toast文案", "功能升级中，敬请期待", "功能升级中，敬请期待");
        DOODLE_PRE_DOWNLOAD = new SettingKey<>("doodle_pre_download", "是否开启涂鸦资源预下载", bool, bool);
        LIVE_INTERACT_TIME_OUT = new SettingKey<>("live_interact_audience_time_out", "观众连麦超时时间", 20, 20);
        LIVE_WEBVIEW_CONSOLE_JS_INJECT = new SettingKey<>("live_webview_console_js_inject", "是否向WebView注入console脚本", bool2, bool2);
        LIVE_WEBVIEW_OFFLINE_ENABLE = new SettingKey<>("live_webview_console_js_inject", "直播开启WebView离线化", bool, bool);
        H5_DIALOG_EXCHANGE = new SettingKey<>("h5_dialog_exchange", "充值面板兑换钻石弹窗", "", "");
        LIVE_ROOM_FEEDBACK_NEWSTYLE_ENABLE = new SettingKey<>("live_room_feedback_newstyle_enable", "直播间负反馈新样式开关", bool, bool, "true:开启", "false:关闭");
        LIVE_KTV_LYRICS_ANIMATION_RES = new SettingKey<>("live_ktv_lyrics_animation_res", "k歌歌词动效资源地址", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/ttfe/live/ktv/K_icon_douyin_1582724269411.webp", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/ttfe/live/ktv/K_icon_douyin_1582724269411.webp");
        LIVE_ACCESSIBILITY_GUIDE_RES = new SettingKey<>("live_accessibility_guide_res", "无障碍设置引导图", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_accecssibility_guide_douyin_new.png", "");
        LIVE_KTV_CONFIG = new SettingKey<>("live_ktv_config", "主播端K歌控制开关", new LiveKtvConfig(), new LiveKtvConfig());
        LIVE_KTV_AUDIENCE_SETTING = new SettingKey<>("live_ktv_audience_setting", "观众端K歌控制开关", bool, bool);
        LINK_INTERACT_AUDIENCE_OPT_ENABLE = new SettingKey<>("link_interact_audience_opt_enable", "是否开启观众连线异常处理", bool, bool);
        DOU_PLUS_INDICATOR_DATA_URL = new SettingKey<>("douplusIndicator", "dou+订单详情页url", "/falcon/douyin_falcon/dou_plus/live_delivery/orderList?dp_can_gesture_close=1&dp_max_loading_interval=10&hide_status_bar=0&hide_nav_bar=1&status_bar_style_type=0&status_bar_color=00000000&loading_bgcolor=00000000&container_bgcolor=00000000&should_full_screen=true&hide_source=true", "/falcon/douyin_falcon/dou_plus/live_delivery/orderList?dp_can_gesture_close=1&dp_max_loading_interval=10&hide_status_bar=0&hide_nav_bar=1&status_bar_style_type=0&status_bar_color=00000000&loading_bgcolor=00000000&container_bgcolor=00000000&should_full_screen=true&hide_source=true");
        WELFARE_OPEN_ENVELOPE_DISABLE = new SettingKey<>("live_welfare_meet_envelope_disable", "福利社开门红包", bool, bool);
        WELFARE_DURATION_ENVELOPE_DISABLE = new SettingKey<>("live_welfare_duration_envelope_disable", "福利社计时红包", bool, bool);
        LIVE_SEARCH_DRAWER_SEARCH_SUG_ENABLE = new SettingKey<>("enable_live_drawer_search_sug", "搜索使用sug", bool, bool);
        LIVE_SEARCH_DRAWER_SEARCH_ENABLE = new SettingKey<>("live_enable_feed_drawer_search", "允许搜索", bool, bool);
        LIVE_SEARCH_TEXT_HINT_LIST = new SettingKey<>("live_search_text_hint_list", "搜索暗文", new String[0], new String[0]);
        LIVE_SEARCH_ENABLE_REC_FOR_EMPTY_SEARCH = new SettingKey<>("live_enable_rec_for_empty_search", "搜索空结果接入推////荐", 1, 1);
        LiVE_SEARCH_DRAWER_SEARCH_SLIDE_ENABLE = new SettingKey<>("live_search_result_slide_type", "搜索进直播间支持上下滑", 0, 0);
        CLOSE_REMAIN_RULE_CONFIG = new SettingKey<>("close_remain_rule_config", "退出直播间挽留弹窗优先级配置", new C1521605ql(), new C1521605ql());
        CLOSE_GUIDE_CONFIG = new SettingKey<>("close_guide_configs", "退出引导弹窗设置", new C1284504tc(), new C1284504tc());
        ANCHOR_COMMENT_LIST_NEW_STYLE = new SettingKey<>("anchor_message_list_adopt_newUI", "主播侧公屏区新样式", bool, bool);
        LIVE_OPT_COMMENT_BG_SKIN = new SettingKey<>("live_opt_comment_bg_skin", bool, "评论换肤vs使用点九图");
        LIVE_TEXT_WIDGET_SLIDE_DRAWER = new SettingKey<>("live_text_widget_slide_drawer", "消息公屏去左滑拉出抽屉", bool, bool);
        DOUYIN_COMMON_CERTIFICATION_URL = new SettingKey<>("douyin_common_certification_url", "抖音通用实名认证url", "https://webcast.amemv.com/falcon/webcast_douyin/page/certification/index.html?enter_from=recharge&hide_nav_bar=1&__live_platform__=webcast", "https://webcast.amemv.com/falcon/webcast_douyin/page/certification/index.html?enter_from=recharge&hide_nav_bar=1&__live_platform__=webcast");
        DOUYIN_KTV_VOICE_VOLUME_ADJUST_ENABLE = new SettingKey<>("douyin_ktv_voice_volume_adjust_enable", "抖音k歌主播端是否允许人声调节", bool, bool);
        LIVE_OPEN_LOCATION_GUIDE_DELAY_TIME = new SettingKey<>("live_open_location_guide_delay_time", "直播页定位引导弹窗出现时间", 120000, 120000);
        ASYNC_LOAD_GIFT_RESOURCE_WHEN_APP_LAUNCH = new SettingKey<>("async_load_gift_resource_when_app_launch", "是否开启宿主启动时异步加载礼物资源优化", bool, bool);
        LIVE_CHECK_COMPUTER_LIVE_CAPABILITY = new SettingKey<>("live_check_computer_live_capability", "抖火电脑直播白名单审核开关", bool, bool);
        LIVE_PROFILE_PREMISSION_ENABLE = new SettingKey<>("live_profile_premission_enable", "用户卡片查看权限开关", bool2, bool);
        LIVE_PARTNER_DOWNLOAD_URI = new SettingKey<>("live_partner_download_uri", "https://t.zijieimg.com/Ej32kB/", "抖火pc直播伴侣下载链接");
        LIVE_GIFT_QUEUE_CONFIG = new SettingKey<>("live_gift_queue_config", "抖音托盘优化配置", new Object() { // from class: X.0scc

            @SerializedName("live_gift_queue_enable")
            public boolean LIZ = true;

            @SerializedName("live_gift_queue_level_map")
            public Integer[] LIZIZ = {0, 0, 0, 1, 2};
        }, new Object() { // from class: X.0scc

            @SerializedName("live_gift_queue_enable")
            public boolean LIZ = true;

            @SerializedName("live_gift_queue_level_map")
            public Integer[] LIZIZ = {0, 0, 0, 1, 2};
        });
        ENABLE_LYNX_QR_SCAN = new SettingKey<>("enable_lynx_qr_scan", "直播间内 lynx 扫码入口", bool2, bool2);
        ENABLE_LYNX_OFFLINE = new SettingKey<>("enable_lynx_offline", "启用 Lynx 离线化", bool, bool);
        ENABLE_LYNX_SHARE_GROUP = new SettingKey<>("enable_lynx_share_group", "开启 Lynx 共享 Runtime", bool, bool);
        ENABLE_LYNX_REAL_SHARE_GROUP = new SettingKey<>("enable_lynx_real_share_group", "真正开启Lynx共享Runtime", bool, bool);
        LYNX_STR_2_MAP = new SettingKey<>("lynx_str_2_map", "lynx初始数据string or map", bool, bool);
        FANS_CLUB_LYNX_URL_GROUP = new SettingKey<>("fans_club_lynx_url_group", "粉丝团 lynx URL 组", new Object() { // from class: X.17WZ

            @SerializedName("enabled")
            public boolean LIZ;

            @SerializedName("before_url")
            public String LIZIZ;

            @SerializedName("after_url")
            public String LIZJ;

            @SerializedName("join_club_enabled")
            public boolean LIZLLL;

            @SerializedName("join_club_url")
            public String LJ;

            @SerializedName("anchor_enabled")
            public boolean LJFF;

            @SerializedName("anchor_url")
            public String LJI;

            @SerializedName("user_url")
            public String LJII;

            @SerializedName("user_enabled")
            public boolean LJIIIIZZ;
        }, new Object() { // from class: X.17WZ

            @SerializedName("enabled")
            public boolean LIZ;

            @SerializedName("before_url")
            public String LIZIZ;

            @SerializedName("after_url")
            public String LIZJ;

            @SerializedName("join_club_enabled")
            public boolean LIZLLL;

            @SerializedName("join_club_url")
            public String LJ;

            @SerializedName("anchor_enabled")
            public boolean LJFF;

            @SerializedName("anchor_url")
            public String LJI;

            @SerializedName("user_url")
            public String LJII;

            @SerializedName("user_enabled")
            public boolean LJIIIIZZ;
        });
        LIVE_FANS_GROUP_CHAT_LIST = new SettingKey<>("live_fans_group_chat_list", "粉丝群聊粉丝群列表schema", new Object() { // from class: X.17rf

            @SerializedName("live_fans_group_chat_list")
            public String LIZ = " sslocal://webcast_lynxview?url=https%3A%2F%2Fs3.bytecdn.cn%2Fies%2Flive%2Fwebcast_lynx_douyin%2Fpages%2Ffansclub%2Ffans_group%2Fanchor%2Ftemplate.js&type=popup&gravity=bottom&title=&business_type=fansclub&hide_loading=0&show_error=1&height=5000&web_bg_color=#00000000&fallback_url=sslocal://webcast_webview?url=https%3A%2F%2Fs3.bytecdn.cn%2Fies%2Flive%2Fwebcast_lynx_douyin%2Fh5%2Fpages%2Ffansclub%2Ffans_group%2Fanchor%2Findex.html%3Fweb_bg_color=%2300000000&height=5000&type=popup&gravity=bottom&title=&hide_loading=0&show_error=1&height=5000";
        }, new Object() { // from class: X.17rf

            @SerializedName("live_fans_group_chat_list")
            public String LIZ = " sslocal://webcast_lynxview?url=https%3A%2F%2Fs3.bytecdn.cn%2Fies%2Flive%2Fwebcast_lynx_douyin%2Fpages%2Ffansclub%2Ffans_group%2Fanchor%2Ftemplate.js&type=popup&gravity=bottom&title=&business_type=fansclub&hide_loading=0&show_error=1&height=5000&web_bg_color=#00000000&fallback_url=sslocal://webcast_webview?url=https%3A%2F%2Fs3.bytecdn.cn%2Fies%2Flive%2Fwebcast_lynx_douyin%2Fh5%2Fpages%2Ffansclub%2Ffans_group%2Fanchor%2Findex.html%3Fweb_bg_color=%2300000000&height=5000&type=popup&gravity=bottom&title=&hide_loading=0&show_error=1&height=5000";
        });
        LYNX_RUNTIME_JS_CONFIG = new SettingKey<>("lynx_runtime_js_config", "Lynx Runtime 配置", new Object() { // from class: X.17ro

            @SerializedName("runtime_file_path")
            public String LIZ;

            @SerializedName("runtime_url")
            public String LIZIZ;

            @SerializedName("runtime_version")
            public String LIZJ;
        }, new Object() { // from class: X.17ro

            @SerializedName("runtime_file_path")
            public String LIZ;

            @SerializedName("runtime_url")
            public String LIZIZ;

            @SerializedName("runtime_version")
            public String LIZJ;
        });
        LIVE_DISLIKE_FIRST_STYLE = new SettingKey<>("live_dislike_first_style", "长按弹窗item顺序配置", bool2, bool2);
        LIVE_KTV_VOLUME_CONFIG = new SettingKey<>("live_ktv_volume_config", "k歌默认音量配置", new LiveKtvVolumeConfig(), new LiveKtvVolumeConfig());
        LIVE_KTV_SCORE_LEVEL_CONFIG = new SettingKey<>("live_ktv_score_rate", new TypeToken<List<LiveKtvScoreLevelConfig>>() { // from class: X.0Bgh
        }.getType(), LiveKtvScoreLevelConfig.LIZ());
        LIVE_KTV_SENTENCE_RATE_CONFIG = new SettingKey<>("live_ktv_sentence_rate", new TypeToken<List<LiveKtvScoreLevelConfig>>() { // from class: X.0Bgi
        }.getType(), LiveKtvScoreLevelConfig.LIZIZ());
        LIVE_KTV_SCORE_RANGE = new SettingKey<>("live_ktv_score_range", "K歌命中描色", 2, 2);
        LIVE_KTV_SCORE_POINT_RATE = new SettingKey<>("live_ktv_score_point_rate", "音高球采样率", 2, 2);
        LIVE_KTV_SCORE_WRONG_COUNT = new SettingKey<>("live_ktv_score_wrong_count", "音高球容错", 5, 5);
        LIVE_KTV_SCORE_HIT_RATE = new SettingKey<>("live_ktv_score_hit_rate", "特效采样率", 3, 3);
        LIVE_KTV_SCORE_ADD = new SettingKey<>("live_ktv_score_add", "打分补偿", 20, 20);
        LIVE_KTV_SCORE_GET_TIME = new SettingKey<>("live_ktv_score_get_time", "获取打分频率", 100L, 100L);
        LIVE_KTV_SCORE_LINE_TIME = new SettingKey<>("live_ktv_score_line_time", "音高线绘制频率", 3, 3);
        LIVE_AUDIO_SCENE_LINK_KTV_ENABLED = new SettingKey<>("live_audio_scene_link_ktv_enabled", "是否支持语音直播连线K歌", 0, 1);
        LIVE_TASK_BANNER_DISABLE_NEW_STYLE = new SettingKey<>("live_task_banner_disable_new_style", "主播任务banner新样式开关", bool2, bool2);
        LIVE_ANCHOR_SCREENSHOT_ENABLE = new SettingKey<>("live_anchor_screenshot_enable", "是否展示录屏开播入口", bool, bool);
        DIGG_ANIM_STAGE_1_COUNT = new SettingKey<>("digg_anim_stage_1_count", "点赞第一段动画截止数量", 5, 5);
        DIGG_ANIM_STAGE_2_COUNT = new SettingKey<>("digg_anim_stage_2_count", "点赞第二段动画截止数量", 15, 15);
        DIGG_ANIM_STAGE_3_COUNT = new SettingKey<>("digg_anim_stage_3_count", "点赞第三段动画截止数量", 80, 80);
        LIVE_ROOM_MESSAGE_FORCE_HTTP = new SettingKey<>("live_room_message_force_http", "直播消息强制使用http", bool2, bool2);
        LIVE_WS_MESSAGE_DECODE_UPLOAD_LARK_CLOUD = new SettingKey<>("live_ws_message_decode_upload_lark_cloud", "直播长连接消息解码后上传", bool2, bool2);
        LIVE_WEBCAST_EFFECT_GAME_GUIDE_FPS = new SettingKey<>("live_webcast_effect_game_guide_fps", "Effect游戏帧率", 18, 18);
        LIVE_PK_VIDEO_OPT_ENABLE = new SettingKey<>("live_pk_video_opt", "PK流优化开关", bool, bool);
        LIVE_PICKING_PROMOTION_URL = new SettingKey<>("live_picking_promotion_url", "直播选品页h5 url", new Object() { // from class: X.17rt

            @SerializedName("live_before_manager_promotions_url")
            public String LIZ = "sslocal://webcast_webview?url=https%3A%2F%2Flm.jinritemai.com%2Fviews%2Flive%2Fmerch_picked%3Fenter_from%3Dwebcast_before_living%26forbid_right_back%3D1%26room_id%3D0%26type%3Dfullscreen%26web_bg_color%3D%2523ffffff%26hide_nav_bar%3D1&type=fullscreen&web_bg_color=%23ffffff&hide_nav_bar=1&forbid_right_back=1";

            @SerializedName("live_before_picking_promotions_url")
            public String LIZIZ = "sslocal://webcast_webview?url=https%3A%2F%2Flm.jinritemai.com%2Fviews%2Flive%2Fmerch_picking%3Fenter_from%3Dwebcast_before_living%26forbid_right_back%3D1%26room_id%3D0%26type%3Dfullscreen%26web_bg_color%3D%2523ffffff%26hide_nav_bar%3D1&type=fullscreen&web_bg_color=%23ffffff&hide_nav_bar=1&forbid_right_back=1";

            @SerializedName("live_manager_promotions_url")
            public String LIZJ = "sslocal://webcast_webview?url=https%3A%2F%2Flm.jinritemai.com%2Fviews%2Flive%2Fmerch_picked%3Fenter_from%3Dwebcast_living%26forbid_right_back%3D1%26room_id%3D__live_commerce_roomid_placeholder__%26type%3Dfullscreen%26web_bg_color%3D%2523ffffff%26hide_nav_bar%3D1&type=fullscreen&web_bg_color=%23ffffff&hide_nav_bar=1&forbid_right_back=1";

            @SerializedName("live_living_picking_promotions_url")
            public String LIZLLL = "sslocal://webcast_webview?url=https%3A%2F%2Flm.jinritemai.com%2Fviews%2Flive%2Fmerch_picking%3Fenter_from%3Dwebcast_living%26forbid_right_back%3D1%26room_id%3D__live_commerce_roomid_placeholder__%26type%3Dfullscreen%26web_bg_color%3D%2523ffffff%26hide_nav_bar%3D1&type=fullscreen&web_bg_color=%23ffffff&hide_nav_bar=1&forbid_right_back=1";
        }, new Object() { // from class: X.17rt

            @SerializedName("live_before_manager_promotions_url")
            public String LIZ = "sslocal://webcast_webview?url=https%3A%2F%2Flm.jinritemai.com%2Fviews%2Flive%2Fmerch_picked%3Fenter_from%3Dwebcast_before_living%26forbid_right_back%3D1%26room_id%3D0%26type%3Dfullscreen%26web_bg_color%3D%2523ffffff%26hide_nav_bar%3D1&type=fullscreen&web_bg_color=%23ffffff&hide_nav_bar=1&forbid_right_back=1";

            @SerializedName("live_before_picking_promotions_url")
            public String LIZIZ = "sslocal://webcast_webview?url=https%3A%2F%2Flm.jinritemai.com%2Fviews%2Flive%2Fmerch_picking%3Fenter_from%3Dwebcast_before_living%26forbid_right_back%3D1%26room_id%3D0%26type%3Dfullscreen%26web_bg_color%3D%2523ffffff%26hide_nav_bar%3D1&type=fullscreen&web_bg_color=%23ffffff&hide_nav_bar=1&forbid_right_back=1";

            @SerializedName("live_manager_promotions_url")
            public String LIZJ = "sslocal://webcast_webview?url=https%3A%2F%2Flm.jinritemai.com%2Fviews%2Flive%2Fmerch_picked%3Fenter_from%3Dwebcast_living%26forbid_right_back%3D1%26room_id%3D__live_commerce_roomid_placeholder__%26type%3Dfullscreen%26web_bg_color%3D%2523ffffff%26hide_nav_bar%3D1&type=fullscreen&web_bg_color=%23ffffff&hide_nav_bar=1&forbid_right_back=1";

            @SerializedName("live_living_picking_promotions_url")
            public String LIZLLL = "sslocal://webcast_webview?url=https%3A%2F%2Flm.jinritemai.com%2Fviews%2Flive%2Fmerch_picking%3Fenter_from%3Dwebcast_living%26forbid_right_back%3D1%26room_id%3D__live_commerce_roomid_placeholder__%26type%3Dfullscreen%26web_bg_color%3D%2523ffffff%26hide_nav_bar%3D1&type=fullscreen&web_bg_color=%23ffffff&hide_nav_bar=1&forbid_right_back=1";
        });
        LIVE_KTV_AUDIENCE_SHOW_LYRICS = new SettingKey<>("live_ktv_audience_show_lyrics", "k歌观众端默认展示歌词", bool, bool);
        LIVE_ENABLE_EXTERNAL_AUDIO_CAPTURE = new SettingKey<>("live_enable_external_audio_capture", "是否开启音频外部采集", bool, bool);
        LIVE_FINISH_AUTO_PAGE_CONFIG = new SettingKey<>("live_finished_auto_page_config", "关播页自动切换", new LiveFinishedAutoPageConfig(), new LiveFinishedAutoPageConfig());
        PROFILE_DIALOG_LYNX_SCHEME = new SettingKey<>("user_profile_lynx_url_group", "个人资料卡scheme", new Object() { // from class: X.0avN

            @SerializedName("enabled")
            public boolean LIZ;

            @SerializedName("vertical_schema")
            public String LIZIZ = "";

            @SerializedName("horizontal_schema")
            public String LIZJ = "";
        }, new Object() { // from class: X.0avN

            @SerializedName("enabled")
            public boolean LIZ;

            @SerializedName("vertical_schema")
            public String LIZIZ = "";

            @SerializedName("horizontal_schema")
            public String LIZJ = "";
        });
        DAILY_RANK_LYNX_SCHEME = new SettingKey<>("daily_rank_lynx_scheme", "小时榜LynxScheme", "", "");
        DAILY_RANK_HOUR_TAB_LYNX_SCHEME = new SettingKey<>("daily_rank_hour_tab_lynx_scheme", "小时榜TABLynxScheme", "", "");
        LIVE_HOUR_RANK_ENTRANCE_LYNX_ENABLE = new SettingKey<>("live_hour_rank_entrance_lynx_enable", "小时榜入口启用Lynx", bool2, bool2);
        LIVE_HOUR_RANK_ENTRANCE_LYNX_SCHEMA = new SettingKey<>("live_hour_rank_entrance_lynx_schema", "小时榜入口Lynx Schema", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_rank_list_saas%2Fpages%2Fhour%2Fentrance%2Ftemplate.js&initialProps=%5B%22setting%3Alive_device_model_overall_score%3Alive_rank_score_degrade_config%22%5D", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_rank_list_saas%2Fpages%2Fhour%2Fentrance%2Ftemplate.js&initialProps=%5B%22setting%3Alive_device_model_overall_score%3Alive_rank_score_degrade_config%22%5D");
        MULTI_LINK_FLOAT_WINDOW_ANCHOR_SUPPORT_SEI_POSITION = new SettingKey<>("multi_link_float_window_anchor_support_sei_position", "多人场景浮窗主播位置是否写入sei", bool, bool);
        LIVE_ENABLE_LOOP_GIFT_SCORE_ANIMATION = new SettingKey<>("live_enable_loop_gift_score_animation", "启用礼物分值循环动画", bool, bool);
        LIVE_VIDEO_MIC_SEAT_TRANSPARENT = new SettingKey<>("live_video_mic_seat_transparent", "聊天室麦位使用透明背景", bool, bool);
        LIVE_VIDEO_MIC_SEAT_DISABLE_REMOTE_COLOR = new SettingKey<>("live_video_mic_seat_disable_remote_color", "禁用服务端下发的麦位背景色", bool2, bool2);
        LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE = new SettingKey<>("ttlive_link_guest_clean_optimize", "嘉宾连线场景支持清屏优化", bool, bool);
        LIVE_LINK_EMOJI_SOUND_FILTER_ENABLE = new SettingKey<>("live_link_emoji_sound_filter_enable", "观众连麦表情声音filter逻辑", bool, bool);
        LINK_STREAM_PULL_ENABLE = new SettingKey<>("link_pull_stream_enable", "连麦期间是否允许拉流", bool2, bool2);
        LIVE_INTERACT_FEED_VIEW_BLACK_LIST = new SettingKey<>("live_interact_feed_view_black_list", "预览流兜底黑名单", new ArrayList(), new ArrayList());
        LIVE_INTERACT_COMMON_FEED_VIEW_ENABLE = new SettingKey<>("live_interact_common_feed_view_enable", "预览流通用布局开关", bool, bool);
        LIVE_INTERACT_PC_LINK_DISABLE = new SettingKey<>("live_interact_pc_link_disable", "pc老连线上麦屏蔽开关", bool, bool);
        LIVE_HOUR_RANK_ENTRANCE_DRAW_LOAD_DELAY = new SettingKey<>("live_hour_rank_entrance_draw_load_delay", "小时榜入口上下滑场景加载延迟", Long.valueOf(PageSessionHandleDelay.DEFAULT), Long.valueOf(PageSessionHandleDelay.DEFAULT));
        DAILY_RANK_LYNX_FILTER_RESULT = new SettingKey<>("daily_rank_lynx_filter_result", "小时榜TABLynx请求裁剪", C21255617zz.LIZ(), C21255617zz.LIZ());
        HYBRID_DEBOUNCE_SWITCH = new SettingKey<>("hybrid_debounce_switch", "hybrid容器防双击开关", 1, 1);
        LYNX_DEV_TOOL_AUTO_OPEN_CARD = new SettingKey<>("lynx_dev_tool_auto_open_card", "LynxDevTool是否自动打开lynx卡片", bool, bool);
        TEST_TARO_RUNTIME_URL = new SettingKey<>("test_taro_runtime_url", "Lynx runtime js 测试地址", "", "");
        LIVE_MT_ENABLE_CPU_RATE = new SettingKey<>("live_mt_enable_cpu_rate", "mt是否使用CPU利用率（proc/stat 或者 adb top）", bool, bool);
        LIVE_MT_ENABLE_CPU_SPEED_RATE = new SettingKey<>("live_mt_enable_cpu_speed_rate", "mt是否使用Jiffies计算CPU使用速率", bool2, bool2);
        LIVE_MT_ENABLE_USE_PROC_FILE_CPU_RATE = new SettingKey<>("live_mt_enable_use_proc_file_cpu_rate", "mt是否在8.0以下使用proc计算CPU使用率", bool2, bool2);
        LIVE_MT_ENABLE_INSTANT_CPU_RATE = new SettingKey<>("live_mt_enable_instant_cpu_rate", "mt是否使用采取瞬时获取cpurate的方法，1为是", 1, 1);
        LIVE_EFFECT_AB_SETTING_ENABLE = new SettingKey<>("live_effect_ab_setting_enable", "直播设置effect ab功能开关", bool2, bool, "true:开启", "false:关闭");
        LIVE_EFFECT_SDK_CONFIG = new SettingKey<>("live_effect_sdk_config", "{}", "{}", "effect ab配置");
        LIVE_COMMENT_WORDS_COUNT_LIMIT = new SettingKey<>("live_comment_words_count_limit", "评论最大字数限制", 50, 50);
        LIVE_COMMENT_SCROLL_DISTANCE_DEBUG = new SettingKey<>("live_comment_scroll_to_change_room_distance", "公屏区交互改动方案3滑动的配置dp", 100, 100);
        LIVE_AUDIENCE_LIST_COMBINE_CONFIG = new SettingKey<>("live_audience_list_combine_config", "观众列表配置", new Object() { // from class: X.17rk

            @SerializedName("live_audience_list_title")
            public String LIZ = "在线观众";

            @SerializedName("live_audience_list_header_title")
            public String LIZIZ = "观众信息";

            @SerializedName("live_audience_list_footer_title")
            public String LIZJ = "最多显示200名观众哦";
        }, new Object() { // from class: X.17rk

            @SerializedName("live_audience_list_title")
            public String LIZ = "在线观众";

            @SerializedName("live_audience_list_header_title")
            public String LIZIZ = "观众信息";

            @SerializedName("live_audience_list_footer_title")
            public String LIZJ = "最多显示200名观众哦";
        });
        LIVE_AUDIENCE_LIST_FOLLOW_ANIM_RES = new SettingKey<>("live_audience_list_follow_anim_res", "观众列表关注资源地址", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/follow_anim.webp", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/follow_anim.webp");
        LIVE_SHOP_RANK_INTERVAL = new SettingKey<>("live_shop_rank_interval", "", 5, 1);
        LIVE_INTERACT_GAME_CONFIG = new SettingKey<>("live_interact_game_config", "互动小游戏的一些动态配置(背景图等)", new C21205917ry(), new C21205917ry());
        USE_NEW_FETCH_JSB_METHOD = new SettingKey<>("use_new_fetch_jsb_method", "使用新版 Fetch JSB 实现", bool, bool);
        GLIDE_TASK_GUIDE_STYLE = new SettingKey<>("glide_task_guide_style", "引导上滑样式", 0, 0);
        GLIDE_TASK_GUIDE_COUNT = new SettingKey<>("glide_task_guide_count", "引导上滑频控次数", 0, 0);
        GLIDE_TASK_GUIDE_TIME = new SettingKey<>("glide_task_guide_time", "引导上滑延时展示时长", 0, 0);
        GLIDE_TASK_GUIDE_DISAPPEAR = new SettingKey<>("glide_task_guide_disappear", "引导上滑自动消失时间", 0, 0);
        GLIDE_TASK_GUIDE_SCHEMA = new SettingKey<>("glide_task_guide_schema", "引导上滑挽留弹窗schema", "", "");
        GLIDE_TASK_REMAIN_SCHEMA = new SettingKey<>("glide_task_remain_schema", "上滑任务进行中挽留弹窗schema", "", "");
        GLIDE_TASK_REMAIN_COUNT = new SettingKey<>("glide_task_remain_count", "上滑任务进行中挽留弹窗频控次数", 0, 0);
        LIVE_PARTNER_GUIDE_TIP_CONFIG_SETTING_KEY = new SettingKey<>("live_partner_guide_tip", "直播伴侣引导页配置文案", new Object() { // from class: X.17rg

            @SerializedName("first_tip")
            public String LIZ = "";

            @SerializedName("second_tip")
            public String LIZIZ = "";

            @SerializedName("third_tip")
            public String LIZJ = "";

            @SerializedName("allow_first_tip")
            public String LIZLLL = "";

            @SerializedName("allow_second_tip")
            public String LJ = "";

            @SerializedName("allow_third_tip")
            public String LJFF = "";

            @SerializedName("allow_fourth_tip")
            public String LJI = "";
        }, new Object() { // from class: X.17rg

            @SerializedName("first_tip")
            public String LIZ = "";

            @SerializedName("second_tip")
            public String LIZIZ = "";

            @SerializedName("third_tip")
            public String LIZJ = "";

            @SerializedName("allow_first_tip")
            public String LIZLLL = "";

            @SerializedName("allow_second_tip")
            public String LJ = "";

            @SerializedName("allow_third_tip")
            public String LJFF = "";

            @SerializedName("allow_fourth_tip")
            public String LJI = "";
        });
        LIVE_OBS_TIP_CONFIG_SETTING_KEY = new SettingKey<>("live_obs_preview_tip", "obs开播关闭提示配置文案", new C1445520nbv(), new C1445520nbv());
        ACTIVITYK_DURATION_ENVELOPE_ENABLE = new SettingKey<>("live_enable_activityk_duration_envelope", "K项目计时红包", bool2, bool2);
        LIVE_MESSAGE_LAYOUT_OPTIMIZE_ENABLE = new SettingKey<>("live_message_layout_optimize", "PK、OBS场景公屏礼物、进场位置优化", bool, bool);
        LIVE_PUBLIC_SCREEN_HEIGHT_OPTIMIZE_ENABLE = new SettingKey<>("live_enable_public_screen_height_optimize", "公屏高度一期优化", 0, 0);
        LIVE_DANMAKU_SETTING_ENABLE = new SettingKey<>("live_danmaku_setting_enable", "横屏弹幕模式是否开启弹幕设置开关", bool2, bool2);
        LIVE_ROOM_MANAGE_CONFIG = new SettingKey<>("live_room_manage_config", "直播间管理页面相关设置", new C21204617rl(), new C21204617rl());
        LIVE_START_TOOL_AREA_CONFIG = new SettingKey<>("live_start_tool_area_config", new TypeToken<List<C1442060nWL>>() { // from class: X.0oZ4
        }.getType(), (Object) null);
        ANDROID_LIVE_GECKO_SWITCH = new SettingKey<>("android_live_gecko_switch", "使用直播 Gecko 实现", bool, bool);
        LIVE_LANDSCAPE_TRAY_FIX = new SettingKey<>("live_landscape_tray_fix", "横屏分屏托盘修复", bool, bool);
        SEND_GIFT_TO_OTHER_ANCHORS_SETTING = new SettingKey<>("send_gift_to_other_anchors_setting", "是否开启对对端主播送礼", new Object() { // from class: X.17ri

            @SerializedName("allow_send_gift_to_other_anchors")
            public boolean LIZ;

            @SerializedName("pk_anchor_switch")
            public boolean LIZIZ = true;

            @SerializedName("multi_anchor_switch")
            public boolean LIZJ = true;
        }, new Object() { // from class: X.17ri

            @SerializedName("allow_send_gift_to_other_anchors")
            public boolean LIZ;

            @SerializedName("pk_anchor_switch")
            public boolean LIZIZ = true;

            @SerializedName("multi_anchor_switch")
            public boolean LIZJ = true;
        });
        LIVE_ENABLE_SHOW_UNUSED_EFFECT_LABEL = new SettingKey<>("live_enable_show_unused_effect_label", bool2, "主播是否上报无美颜字段(用于观众端展示无美颜)");
        LIVE_BROADCAST_PAUSE_CONFIG_SETTING_KEY = new SettingKey<>("live_broadcast_voluntary_pause_config", "主播主动暂停配置信息", new C1451270nlC(), new C1451270nlC());
        LIVE_COMMERCE_ENTRANCE_SETTING = new SettingKey<>("live_commerce_entrance_setting", "直播电商入口开关", bool2, bool2);
        LIVE_ROOM_LOADING_DELAY_MILLIS = new SettingKey<>("live_room_loading_delay_millis", "直播间loading动画的延时展现", 0, 0);
        LIVE_ROOM_MESSAGE_FILTER_OTHER_ROOM = new SettingKey<>("live_room_message_filter_other_room", "直播间消息过滤其他房间消息", bool, bool);
        LIVE_TIME_SCHEDULE_PROFILE = new SettingKey<>("live_time_schedule_profile", "开播预告_是否外显显示在个人主页的设置项", bool, bool);
        LIVE_AUDIO_COMMENT_DURATION = new SettingKey<>("live_message_voice_comment_duration", "直播间语音评论配置", 15, 15);
        LYNX_BANNER_ENABLED = new SettingKey<>("lynx_banner_enabled", "允许 lynx banner", bool, bool);
        LIVE_COMMON_SHORT_TOUCH_AREA_ENABLE = new SettingKey<>("live_universal_short_touch_area_enable", "通用可配短触运营位置配置", bool, bool);
        LIVE_OPEN_LIVE_FANS_PROMPT_TYPE = new SettingKey<>("live_open_live_fans_prompt_type", "开播页好友粉丝气泡样式", 0, 1);
        LIVE_OPEN_LIVE_FANS_PROMPT_CONFIG = new SettingKey<>("live_anchor_prompt_config", "开播页气泡展示策略配置", new Object() { // from class: X.17rj

            @SerializedName("max_show_count")
            public int LIZLLL;

            @SerializedName("online_friend_prompt")
            public String LIZ = "位好友正在线";

            @SerializedName("living_friend_prompt")
            public String LIZIZ = "位好友正在直播";

            @SerializedName("online_fans_prompt")
            public String LIZJ = "位粉丝正在线";

            @SerializedName("max_show_time")
            public long LJ = PageSessionHandleDelay.DEFAULT;
        }, new Object() { // from class: X.17rj

            @SerializedName("max_show_count")
            public int LIZLLL;

            @SerializedName("online_friend_prompt")
            public String LIZ = "位好友正在线";

            @SerializedName("living_friend_prompt")
            public String LIZIZ = "位好友正在直播";

            @SerializedName("online_fans_prompt")
            public String LIZJ = "位粉丝正在线";

            @SerializedName("max_show_time")
            public long LJ = PageSessionHandleDelay.DEFAULT;
        });
        LIVE_ROOM_TOP_RIGHT_BANNER_STYLE_SWITCH = new SettingKey<>("live_room_top_right_banner_style_switch", "直播间顶部右侧banner样式开关", bool2, bool);
        LIVE_RANDOM_PK_TITLE_CONFIG = new SettingKey<>("live_pk_automatch_cancel_panel_paperwriter", "随机匹配弹窗title配置", new Object() { // from class: X.17U8

            @SerializedName("except_time_title")
            public String LIZ = "预计%s匹配到对手";

            @SerializedName("except_time_subTitle")
            public String LIZIZ = "正在努力为你寻找匹配主播，再等一下吧";

            @SerializedName("unexcept_time_title")
            public String LIZJ = "已等待%s秒，放弃好可惜！";

            @SerializedName("unexcept_time_subTitle")
            public String LIZLLL = "即将匹配到合适的主播，若重新匹配可能需要等待更长时间";

            @SerializedName("plus_30_second_tips")
            public String LJ = " 寻找合适对手需要一点时间，请耐心等待 ";

            @SerializedName("less_30_second_tips")
            public String LJFF = " 寻找合适对手中请稍等... ";

            @SerializedName("zero_second_tips")
            public String LJI = "调整状态，PK马上开始";
        }, new Object() { // from class: X.17U8

            @SerializedName("except_time_title")
            public String LIZ = "预计%s匹配到对手";

            @SerializedName("except_time_subTitle")
            public String LIZIZ = "正在努力为你寻找匹配主播，再等一下吧";

            @SerializedName("unexcept_time_title")
            public String LIZJ = "已等待%s秒，放弃好可惜！";

            @SerializedName("unexcept_time_subTitle")
            public String LIZLLL = "即将匹配到合适的主播，若重新匹配可能需要等待更长时间";

            @SerializedName("plus_30_second_tips")
            public String LJ = " 寻找合适对手需要一点时间，请耐心等待 ";

            @SerializedName("less_30_second_tips")
            public String LJFF = " 寻找合适对手中请稍等... ";

            @SerializedName("zero_second_tips")
            public String LJI = "调整状态，PK马上开始";
        });
        LIVE_GIFT_PANEL_SHOW_DISPLAY_TEXT = new SettingKey<>("live_gift_panel_show_display_text", "礼物托盘展示traydisplaytext", bool, bool);
        LIVE_FIX_DETAIL_ENTER_METHOD_ENABLE = new SettingKey<>("live_fix_detail_enter_method_anable", "修复抖音混滑埋点问题开关", bool, bool);
        DUMP_WIDGET = new SettingKey<>("dump_widget", "是否展示 Dump 按钮", bool2, bool);
        LIVE_VOLUME_DETECT_CONFIG = new SettingKey<>("live_volume_detect_config", "录屏直播音量检测参数", new VolumeDetectConfig(), new VolumeDetectConfig());
        LIVE_RECORD_MIN_DURATION = new SettingKey<>("live_record_min_duration", "录屏最小时长", 3, 3);
        LIVE_RECORD_MAX_DURATION = new SettingKey<>("live_record_max_duration", "录屏最大时长", 60, 60);
        LIVE_ANCHOR_BACKTRACK_RECORD_OPEN = new SettingKey<>("live_backtrack_record_open", "是否开启主播侧回溯录制功能，0: 关闭, 1: 开启", 0, 0);
        LIVE_ANCHOR_BACKTRACK_RECORD_DURATION = new SettingKey<>("live_backtrack_record_duration", "主播侧回溯时长", 5, 5);
        LIVE_RANK_V2_SUPPORT_SHOW_GIFT = new SettingKey<>("live_rank_v2_support_show_gift", "是否支持展示小时榜的礼物消息", bool, bool);
        LIVE_SHOW_DEBUG_BANNER = new SettingKey<>("live_show_debug_banner", "是否打开debug banner", bool2, bool);
        LIVE_DEBUG_BANNER_URL = new SettingKey<>("live_debug_banner_url", "debug banner的容器url", "https://s3.bytecdn.cn/ies/webcast-activity/views/common/proxyPage/index.html", "https://s3.bytecdn.cn/ies/webcast-activity/views/common/proxyPage/index.html");
        LIVE_SDK_TFO_PRECONNECT_ENABLE = new SettingKey<>("live_sdk_tfo_preconnect_enable", "是否打开节点优选tcp fast open预连接", bool2, bool2);
        LIVE_ENABLE_ANCHOR_LONG_PRESS_RECORD = new SettingKey<>("live_enable_anchor_long_press_record", "主播侧录屏长按开关", bool2, bool2);
        BROADCAST_RECORD_TIP_CONFIG = new SettingKey<>("broadcast_record_tip_config", "主播侧录屏引导配置", new C15856062p(), new C15856062p());
        LIVE_ANCHOR_CLARITY_DICT = new SettingKey<>("live_anchor_clarity_dic", "主播卡顿引导展示前连续卡顿阈值", new LiveAnchorResolution(), new LiveAnchorResolution());
        LIVE_ENABLE_BACKTRACE_RECORD = new SettingKey<>("live_enable_audience_back_record", "回溯录屏直播间开关", 0, 0);
        LIVE_BACK_RECORD_DELAY_SECONDS = new SettingKey<>("live_back_record_delay_seconds", "回溯录屏时延", 0L, 0L);
        LIVE_BACK_RECORD_PLAY_SECONDS = new SettingKey<>("live_back_record_play_seconds", "回溯录屏录制时长", 30L, 30L);
        ENABLE_LANDSCAPE_BARRAGE_OPT = new SettingKey<>("enable_landscape_barrage_opt", "使用普通横屏直播间弹幕优化", bool, bool);
        LIVE_PK_REPLY_RTC_SEI_TIME_DURATION = new SettingKey<>("live_pk_reply_rtc_sei_timer_duration", "PK被邀请方监听邀请方的sei超时", 8L, 8L);
        ENABLE_BARRAGE_VIEW_REUSE = new SettingKey<>("enable_barrage_view_reuse", "弹幕 View 回收", bool2, bool2);
        ENABLE_BARRAGE_VIEWHOLDER_RECREATED = new SettingKey<>("enable_barrage_viewholder_recreated", "允许弹幕Viewholder每次都重新创建", bool, bool);
        LIVE_ENABLE_BACK_RECORD_APPEND = new SettingKey<>("live_enable_back_record_append", "回溯录屏增量下载开关", bool, bool);
        LIVE_ENABLE_NEW_GIFT_STATE_MACHINE = new SettingKey<>("live_enable_new_gift_state_machine", "礼物使用新状态机开关", bool, bool);
        LIVE_BLIND_BOX_SUPPORT_LONG_PRESS = new SettingKey<>("live_blind_box_support_long_press", "盲盒是否支持长按连送", bool2, bool2);
        LIVE_DEBUG_ANCHOR_TAB_TYPE = new SettingKey<>("live_debug_anchor_tab_type", "用户信息上展示的当前直播间细细", -1, 0);
        FIX_SLIDE_OUT_UNMUTE = new SettingKey<>("fix_slide_out_unmute", "修复直播间划走后unmute导致有串音的问题", bool, bool);
        INTERCEPT_DISPOSED_ROOMS = new SettingKey<>("intercept_disposed_rooms", "拦截已停止的房间的初始化过程（风险控制用）", bool, bool);
        DISABLE_OLD_LIVE_AD_PARAMS = new SettingKey<>("disable_old_live_ad_params", "禁用旧的广告传参方式", bool2, bool2);
        LIVE_GIFT_RELAY_CONFIG = new SettingKey<>("live_gift_relay_config", "接龙礼物配置信息", new Object() { // from class: X.17re

            @SerializedName("gift_relay_loading_res")
            public String LIZ = "";

            @SerializedName("gift_relay_sweep_res")
            public String LIZIZ = "";

            @SerializedName("gift_relay_double_prize_res")
            public String LIZJ = "";

            @SerializedName("gift_relay_freeze_res")
            public String LIZLLL = "";

            @SerializedName("gift_relay_star_res")
            public String LJ = "";
        }, new Object() { // from class: X.17re

            @SerializedName("gift_relay_loading_res")
            public String LIZ = "";

            @SerializedName("gift_relay_sweep_res")
            public String LIZIZ = "";

            @SerializedName("gift_relay_double_prize_res")
            public String LIZJ = "";

            @SerializedName("gift_relay_freeze_res")
            public String LIZLLL = "";

            @SerializedName("gift_relay_star_res")
            public String LJ = "";
        });
        LIVE_PC_ANCHOR_INTERACT_VIDEO_MARGIN_TOP = new SettingKey<>("live_pc_anchor_interact_video_margin_top", "PC伴侣主播连麦横屏流VideoView顶部占画幅比例", Float.valueOf(0.19f), Float.valueOf(0.19f));
        LIVE_COVER_CROP_TYPE = new SettingKey<>("live_cover_crop_type", "直播封面裁剪方式", 1, 1, "0:调用系统裁剪", "1:调用CropFragment");
        LIVE_HAS_FACE_SDK = new SettingKey<>("has_face_sdk", "是否开启人脸识别 has_face_sdk", 1, 1, "0:不开启", "1:开启");
        LIVE_AUDIENCE_RESOLUTION_SWITCH = new SettingKey<>("live_audience_resolution_switch", "看播侧清晰度功能开关", 1, 1);
        LIVE_AIRDROP_ENTRANCE_ENABLE = new SettingKey<>("live_airdrop_entrance_enable", "空投礼物入口开关", bool2, bool2);
        LIVE_SCREEN_RECORD_PREVIEW_TIPS = new SettingKey<>("live_screen_record_preview_tips", "录屏开播提示文案", "开始手游直播后，观众会实时看到你手机上的游戏画面（或其他应用）", "");
        LIVE_REALNAME_VERIFY_URL = new SettingKey<>("live_realname_verify_url", "实名url", "https://lf1-cdn-tos.bytescm.com/obj/static/ies/live/webcast_openapi_offline/pages/certification_game/index.html", "");
        LIVE_REALNAME_VERIFY_URL_FOR_ANCHOR = new SettingKey<>("live_realname_verify_url_for_anchor", "实名url", "https://aweme.snssdk.com/ucenter_web/open/certification", "");
        LIVE_REALNAME_VERIFY_URL_V2 = new SettingKey<>("live_realname_verify_url_v2", "实名url", "https://aweme.snssdk.com/ucenter_web/open/certification", "");
        LIVE_DIGG_ANIM_DENSITY_PERCENT = new SettingKey<>("live_digg_frequence", "点赞动画丢弃概率，用来控制密度，0～1.0", Float.valueOf(0.3f), Float.valueOf(0.3f));
        LIVE_DIGG_ANIM_DENSITY_PERCENT_OTHER = new SettingKey<>("live_digg_frequence_all", "点赞动画丢弃概率，用来控制密度（全局），0～1.0", Float.valueOf(0.4f), Float.valueOf(0.4f));
        LIVE_BROADCAST_ROOM_INTRO_ENABLE = new SettingKey<>("live_broadcast_room_intro_enable", "主播端是否开启直播间介绍功能", bool, bool);
        LIVE_ROOM_INTRO_MESSAGE_PINNED_DURATION = new SettingKey<>("live_room_intro_message_pinned_duration", "直播间介绍消息置顶时间", 10, 10);
        LINK_SEI_SHRINK = new SettingKey<>("live_chatroom_sei_fields_simplify", "是否开启聊天室sei精简", bool2, bool2);
        LIVE_GUIDE_NEW_ANCHOR_STYLE = new SettingKey<>("live_guide_new_anchor_style", "新主播是否展示重构引导开播页", bool, bool);
        ENABLE_BACK_PRE_ROOM_INTERCEPTOR = new SettingKey<>("enable_interceptor_back_pre_room", "返回上一个直播间拦截器是否生效", bool, bool);
        ENABLE_UPLOAD_FEED_ERROR = new SettingKey<>("enable_upload_feed_error", "是否上报feed接口错误日志", bool, bool);
        BLOCK_TIP_STYLE_WITHOUT_AUTH = new SettingKey<>("block_tip_style_without_auth", "未授权进房的block提示", 0, 0, "0:打开确认授权弹窗引导用户授权", "1:toast提示后直接进入授权页");
        ENABLE_LONG_PRESS_IN_ROOM = new SettingKey<>("enable_long_press_in_room", "是否开启直播间内长按", bool, bool);
        LIVE_FEED_URL = new SettingKey<>("live_feed_url", "直播广场配置", new Object() { // from class: X.17rb

            @SerializedName("feed_url")
            public String LIZ;

            @SerializedName("follow_feed_url")
            public String LIZIZ;

            @SerializedName("top_follow_url")
            public final String LIZJ;

            @SerializedName("multi_feed_url")
            public final String LIZLLL;
        }, new Object() { // from class: X.17rb

            @SerializedName("feed_url")
            public String LIZ;

            @SerializedName("follow_feed_url")
            public String LIZIZ;

            @SerializedName("top_follow_url")
            public final String LIZJ;

            @SerializedName("multi_feed_url")
            public final String LIZLLL;
        });
        INTERNAL_AUTH_DIALOG_CONTENT_CONFIG = new SettingKey<>("internal_auth_dialog_content_config", "内部授权使用手机号获取dy信息的弹窗文案", new Object() { // from class: X.17rq

            @SerializedName("user_agreement_name")
            public String LIZ = "《抖音用户协议》";

            @SerializedName("privacy_policy_name")
            public String LIZIZ = "《抖音隐私政策》";

            @SerializedName("link_text")
            public String LIZJ = "授权即表示已阅读并同意《抖音隐私政策》《抖音用户协议》";

            @SerializedName("dialog_content_template")
            public String LIZLLL = "1、同意向抖音同步当前账号所绑定的手机号【%s】，并为你绑定该手机号所登录的抖音号。\n2、如果该手机号未登录过抖音号，则会用该手机号创建新的抖音号。";

            @SerializedName("need_protocol_check")
            public boolean LJ = true;
        }, new Object() { // from class: X.17rq

            @SerializedName("user_agreement_name")
            public String LIZ = "《抖音用户协议》";

            @SerializedName("privacy_policy_name")
            public String LIZIZ = "《抖音隐私政策》";

            @SerializedName("link_text")
            public String LIZJ = "授权即表示已阅读并同意《抖音隐私政策》《抖音用户协议》";

            @SerializedName("dialog_content_template")
            public String LIZLLL = "1、同意向抖音同步当前账号所绑定的手机号【%s】，并为你绑定该手机号所登录的抖音号。\n2、如果该手机号未登录过抖音号，则会用该手机号创建新的抖音号。";

            @SerializedName("need_protocol_check")
            public boolean LJ = true;
        });
        LIVE_SAAS_ONE_KEY_AUTH_NEED_PROTOCOL_CHECK = new SettingKey<>("live_saas_one_key_auth_need_protocol_check", "一键授权的协议是否展示可勾选部分", bool, bool);
        LIVE_SAAS_ONE_KEY_AUTH_PROTOCOL_DEFAULT_SELECTION = new SettingKey<>("live_saas_one_key_auth_protocol_default_selection", "一键授权的可勾选协议不展示的时候，默认是勾选还是没选", bool, bool);
        INTERNAL_FOLLOW_SYNC_CONTENT_CONFIG_SETTING_KEY = new SettingKey<>("internal_follow_sync_content_config_setting_key", "同步关注关系的弹窗文案", new Object() { // from class: X.17rp

            @SerializedName("dialog_content_template")
            public String LIZ = "该主播在抖音和{host}同时活跃，你可以授权我们使用你在{host}所登录账号，在{host}关注TA，以帮助你更便利的与TA互动。";

            @SerializedName("saas_sync_follow_success")
            public String LIZIZ = "抖音账号{userName}关注主播抖音账号成功。";

            @SerializedName("saas_sync_follow_failed")
            public String LIZJ = "因未将跟{host}同步关注关系，未能为你在{host}关注该主播。";

            @SerializedName("xt_sync_follow_success_toast")
            public String LIZLLL = "已关注该主播的{host}和抖音账号";

            @SerializedName("xt_sync_unfollow_dialog_content")
            public String LJ = "确认不再关注主播的{host}和抖音账号？";
        }, new Object() { // from class: X.17rp

            @SerializedName("dialog_content_template")
            public String LIZ = "该主播在抖音和{host}同时活跃，你可以授权我们使用你在{host}所登录账号，在{host}关注TA，以帮助你更便利的与TA互动。";

            @SerializedName("saas_sync_follow_success")
            public String LIZIZ = "抖音账号{userName}关注主播抖音账号成功。";

            @SerializedName("saas_sync_follow_failed")
            public String LIZJ = "因未将跟{host}同步关注关系，未能为你在{host}关注该主播。";

            @SerializedName("xt_sync_follow_success_toast")
            public String LIZLLL = "已关注该主播的{host}和抖音账号";

            @SerializedName("xt_sync_unfollow_dialog_content")
            public String LJ = "确认不再关注主播的{host}和抖音账号？";
        });
        INTERNAL_PHONE_NUMBER_AUTH_CONTENT_CONFIG = new SettingKey<>("internal_phone_number_auth_content_config", "授权使用手机号绑定到宿主弹窗文案", new Object() { // from class: X.17rr

            @SerializedName("user_agreement_name")
            public String LIZ = "用户协议";

            @SerializedName("privacy_policy_name")
            public String LIZIZ = "隐私政策";

            @SerializedName("confirm_button_text")
            public String LIZJ = "授权本号码登陆抖音";

            @SerializedName("link_text")
            public String LIZLLL = "授权即表示已阅读并同意 用户协议 和 隐私政策，以及{##service_provider_agreement##}";

            @SerializedName("dialog_content_template")
            public String LJ = "授权说明：\n1、使用本机号码关联抖音账号，或使用本机号码创建抖音账号来使用抖音直播服务。\n2、创建新账号时，将向抖音同步你{##app_name##}账号的头像、昵称";

            @SerializedName("unicom_agreement")
            public String LJFF = "https://opencloud.wostore.cn/authz/resource/html/disclaimer.html?fromsdk=true";

            @SerializedName("mobile_agreement")
            public String LJI = "https://wap.cmpassport.com/resources/html/contract.html";

            @SerializedName("telecom_agreement")
            public String LJII = "https://e.189.cn/sdk/agreement/detail.do?hidetop=true";

            @SerializedName("unicom_agreement_name")
            public String LJIIIIZZ = "《中国联通服务条款》";

            @SerializedName("mobile_agreement_name")
            public String LJIIIZ = "《中国移动服务条款》";

            @SerializedName("telecom_agreement_name")
            public String LJIIJ = "《中国电信服务条款》";
        }, new Object() { // from class: X.17rr

            @SerializedName("user_agreement_name")
            public String LIZ = "用户协议";

            @SerializedName("privacy_policy_name")
            public String LIZIZ = "隐私政策";

            @SerializedName("confirm_button_text")
            public String LIZJ = "授权本号码登陆抖音";

            @SerializedName("link_text")
            public String LIZLLL = "授权即表示已阅读并同意 用户协议 和 隐私政策，以及{##service_provider_agreement##}";

            @SerializedName("dialog_content_template")
            public String LJ = "授权说明：\n1、使用本机号码关联抖音账号，或使用本机号码创建抖音账号来使用抖音直播服务。\n2、创建新账号时，将向抖音同步你{##app_name##}账号的头像、昵称";

            @SerializedName("unicom_agreement")
            public String LJFF = "https://opencloud.wostore.cn/authz/resource/html/disclaimer.html?fromsdk=true";

            @SerializedName("mobile_agreement")
            public String LJI = "https://wap.cmpassport.com/resources/html/contract.html";

            @SerializedName("telecom_agreement")
            public String LJII = "https://e.189.cn/sdk/agreement/detail.do?hidetop=true";

            @SerializedName("unicom_agreement_name")
            public String LJIIIIZZ = "《中国联通服务条款》";

            @SerializedName("mobile_agreement_name")
            public String LJIIIZ = "《中国移动服务条款》";

            @SerializedName("telecom_agreement_name")
            public String LJIIJ = "《中国电信服务条款》";
        });
        ROOM_CONTENT_FILTER_CONFIG = new SettingKey<>("room_content_filter_config", "分appid控制房间", new C2344141Gif(), new C2344141Gif());
        LIVE_TOOLBAR_NOTIFICATION_URL = new SettingKey<>("live_internal_message_url", "站内信", "sslocal://webcast_webview?type=fullscree&hide_nav_bar=1&hide_status_bar=0&forbid_right_back=1&web_bg_color=%23ff161823&url=https%3A%2F%2Flf1-cdn-tos.bytescm.com%2Fobj%2Fstatic%2Fies%2Flive%2Fwebcast_openapi_offline%2Fpages%2Finternal_message%2Findex.html", "sslocal://webcast_webview?type=fullscree&hide_nav_bar=1&hide_status_bar=0&forbid_right_back=1&web_bg_color=%23ff161823&url=https%3A%2F%2Flf1-cdn-tos.bytescm.com%2Fobj%2Fstatic%2Fies%2Flive%2Fwebcast_openapi_offline%2Fpages%2Finternal_message%2Findex.html");
        LIVE_OPTIMIZE_TTLE = new SettingKey<>("live_optimize_ttle", "优化TTLE问题", bool, bool);
        ENABLE_AUDIO_FOCUS_BACKGROUND = new SettingKey<>("enable_audio_focus_background", "后台状态抢占焦点是否可用", bool2, bool2);
        ENABLE_SCHEME_FORCE_HOST = new SettingKey<>("enable_force_host", "允许scheme通过添加open_with_host=1来强制宿主处理scheme", bool2, bool2);
        LIVE_INVITE_GUIDE_ANIM_REPEAT_COUNT = new SettingKey<>("live_interact_invitation_guide_anim_repeat_count", "邀请好友引导动画循环次数", 10, 10);
        LIVE_WEBVIEW_DEBUG_BOE_ALLOW_LIST = new SettingKey<>("boe_host_allowlist", "boe白名单", new String[0], new String[0]);
        LIVE_PREFETCH_SUPPORT_ASYNC_CALLBACK = new SettingKey<>("live_prefetch_support_async_callback", "prefetch支持异步回掉", bool, bool);
        PUBLIC_METHOD_AUTH_CONTROL = new SettingKey<>("public_method_auth_control", "去掉JSB public方法", bool2, bool2);
        ENABLE_LYNX_VERIFY_GECKO_RESOURCE = new SettingKey<>("enable_lynx_verify_gecko_resource", "是否校验gecko返回的Lynx资源", bool2, bool2);
        LIVE_WEBVIEW_RELEASE_WHEN_DESTROY = new SettingKey<>("live_webview_release_when_destroy", "fragment退出时销毁webview", bool2, bool2);
        LIVE_BAG_GIFT_TIME = new SettingKey<>("live_bag_gift_time", "背包礼物过期时间显示截止时间", bool2, bool2);
        LIVE_DEFAULT_RANK_TYPE = new SettingKey<>("rank_type", "默认榜单类型", -1, -1);
        LINK_MONITOR_EVENT_BLACK_LIST = new SettingKey<>("link_monitor_event_black_list", "连麦端监控上报黑名单，用于屏蔽观众端误报", new ArrayList(), new ArrayList());
        LIVE_VOICE_INTERACT_DYNAMIC_RESOLUTION_ENABLE = new SettingKey<>("voice_interact_dynamic_resolution_enable", "语音直播间是否动态切换分辨率", bool, bool);
        LIVE_CONTROL_CLIENT_MIX_STREAM = new SettingKey<>("live_client_mix_stream", "端上配置是否客户端合流", bool2, bool2);
        LIVE_ENABLE_CONTROL_CLIENT_MIX_STREAM = new SettingKey<>("live_enable_control_client_mix_stream", "是否支持配置端上选择合流方式", bool2, bool2);
        LINK_ENABLE_LOCAL_UPDATE_ONLINE_LIST = new SettingKey<>("link_enable_local_update_online_list", "支持本地更新观众连线麦上列表", bool, bool);
        LINK_AUDIO_CONFIG = new SettingKey<>("link_byte_audio_config", "ByteAudio开关", new HashMap(), new HashMap());
        LIVE_AUDIENCE_EXTERNAL_AUDIO_CAPTURE_ENABLE = new SettingKey<>("live_audience_external_audio_capture_enable", "视频+观众场景是否开启外部采集", bool2, bool2);
        CAMERA_FREQUENCY_CONFIG = new SettingKey<>("switch_camera_frequncy_config", "开启摄像头频控配置", new SwitchCameraFrequencyConfig(), new SwitchCameraFrequencyConfig());
        UG_COUPON_ENTRANCE = new SettingKey<>("ug_coupon_enter", "ug电商券合规入口", new ArrayList(), new ArrayList());
        UG_COUPON_WINDOW_SHOW_COUNT = new SettingKey<>("ug_coupon_window_show_count", "ug电商券频控次数", 1, 1);
        LINK_SEI_UID_AUDIENCE_SHRINK = new SettingKey<>("live_intimatechat_sei_fields_simplify_uid", "是否开启双人聊sei中uid精简", bool2, bool2);
        AUDIO_TALK_STATE_SEI = new SettingKey<>("live_interact_multi_speaking_type_sei", "sei中是否携带说话音量状态", bool, bool);
        LINK_SEI_UID_SHRINK = new SettingKey<>("live_chatroom_sei_fields_simplify_uid", "是否开启聊天室sei中uid精简", bool, bool);
        LIVE_AUDIO_VOLUME_THRESHOLD = new SettingKey<>("live_interact_linkmic_judge_volume_value", "声波大小阈值", new C0QE5(), new C0QE5());
        INVITE_PANEL_ENABLE_CALLING_ICON = new SettingKey<>("interaction_invite_panel_enable_calling_icon", "邀请好友列表是否展示calling动画", bool, bool);
        ANCHOR_SEI_UPDATE_ENABLE = new SettingKey<>("anchor_pk_update_enable", "PK，主播连线，双人聊的SEI更新间隔降低为1s", bool2, bool2);
        LIVE_ENABLE_HANDLE_SOURCE_SWITCH = new SettingKey<>("live_enable_handle_source_switch", "是否开启判断SEI source开关", bool, bool);
        LIVE_HANDLE_SEI_FREQUENCY_CONTROL_TIME = new SettingKey<>("live_handle_sei_frequency_control_time", "处理SEI频控时间", 100L, 100L);
        LIVE_CHECK_JSON_SWITCH = new SettingKey<>("live_check_json_switch", "直播校验json兜底开关", bool, bool);
        LIVE_CHECK_JSON_TOTAL_SWITCH = new SettingKey<>("live_check_json_total_switch", "直播校验json总开关", bool, bool);
        LIVE_PK_PC_OPT_SEI = new SettingKey<>("live_pk_pc_opt_sei", "看播pc pk直播间sei解析异常拦截", bool, bool);
        VIDEO_FRIEND_OPEN_PAIR_DURATION = new SettingKey<>("video_friend_open_pair_duration", "视频交友触发配对的冷却时间", 900000L, 900000L);
        LIVE_PK_SEI_OVER_BACKUP_ENABLE = new SettingKey<>("live_pk_sei_over_backup_enable", "收不到sei时兜底加载血条", bool2, bool2);
        LIVE_PK_INVITE_MSG_TIMEOUT_OPT_ENABLE = new SettingKey<>("live_pk_invite_msg_timeout_opt_enable", "PK建联邀请消息超时优化", bool2, bool2);
        LIVE_PK_INVITE_MSG_AT_LEAST_AVAILABLE_TIME = new SettingKey<>("live_pk_invite_msg_at_least_available_time", "PK建联消息最少剩余有效时长s", 5L, 5L);
        PK_TEST_TIME = new SettingKey<>("pk_test_time", bool2, "开启 10s PK时间");
        LIVE_PK_INVITE_TIMER_INTERVAL = new SettingKey<>("live_pk_invite_timer_interval", "PK建联消息超时时长s", 25L, 25L);
        LIVE_PK_REPLY_MESSAGE_CACHE = new SettingKey<>("live_pk_reply_message_cache", "PK reply消息缓存", bool, bool);
        LIVE_PK_TASK_SCORE_WEBP = new SettingKey<>("pk_task_score_webp", "PK任务动画类型配置", new HashMap(), new HashMap());
        LIVE_MULTI_LINKER_MUTE_ENABLE = new SettingKey<>("live_multi_linker_mute_enable", "多人主播连线是否支持静音(兜底)", bool, bool);
        LIVE_PK_FOLLOWED_LIST_SORT_BY_CLIENT = new SettingKey<>("live_pk_followed_list_sort_by_client", "PK好友列表是否端上自主排序", bool2, bool2);
        LIVE_PK_OPERATIONAL_PLAY_BO3_START_ANIM = new SettingKey<>("live_pk_operational_play_bo3_start_anim", "PK三局两胜开始动效", "https://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_operational_play_bo3_start.webp", "https://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_operational_play_bo3_start.webp");
        LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND1_ANIM = new SettingKey<>("live_pk_operational_play_bo3_round1_anim", "PK三局两胜第一局开始动效", "https://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_operational_play_bo3_round1.webp", "https://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_operational_play_bo3_round1.webp");
        LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND2_ANIM = new SettingKey<>("live_pk_operational_play_bo3_round2_anim", "PK三局两胜第二局开始动效", "https://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_operational_play_bo3_round2.webp", "https://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_operational_play_bo3_round2.webp");
        LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND3_ANIM = new SettingKey<>("live_pk_operational_play_bo3_round3_anim", "PK三局两胜第二局开始动效", "https://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_operational_play_bo3_round3.webp", "https://sf1-dycdn-tos.pstatp.com/obj/live-android/pk_operational_play_bo3_round3.webp");
        LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND_WIN_ANIM = new SettingKey<>("live_pk_operational_play_bo3_round_win_anim", "PK三局两胜每小局胜利动效", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_round_win3.webp", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_round_win3.webp");
        LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND_TIE_ANIM = new SettingKey<>("live_pk_operational_play_bo3_round_tie_anim", "PK三局两胜每小局平局动效", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_round_tie3.webp", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_round_tie3.webp");
        LIVE_PK_OPERATIONAL_PLAY_BO3_ROUND_LOSE_ANIM = new SettingKey<>("live_pk_operational_play_bo3_round_lose_anim", "PK三局两胜每小局失败动效", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_round_lose3.webp", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_round_lose3.webp");
        LIVE_PK_OPERATIONAL_PLAY_BO3_WIN_SCORE_ZERO = new SettingKey<>("live_pk_operational_play_bo3_win_score_zero", "PK三局两胜胜利小分 0", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_win_score_zero.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_win_score_zero.png");
        LIVE_PK_OPERATIONAL_PLAY_BO3_WIN_SCORE_ONE = new SettingKey<>("live_pk_operational_play_bo3_win_score_one", "PK三局两胜胜利小分 1", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_win_score_one.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_win_score_one.png");
        LIVE_PK_OPERATIONAL_PLAY_BO3_WIN_SCORE_TWO = new SettingKey<>("live_pk_operational_play_bo3_win_score_two", "PK三局两胜胜利小分 2", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_win_score_two.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_win_score_two.png");
        LIVE_PK_OPERATIONAL_PLAY_BO3_TIE_SCORE_ZERO = new SettingKey<>("live_pk_operational_play_bo3_tie_score_zero", "PK三局两胜平局小分 0", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_tie_score_zero.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_tie_score_zero.png");
        LIVE_PK_OPERATIONAL_PLAY_BO3_TIE_SCORE_ONE = new SettingKey<>("live_pk_operational_play_bo3_tie_score_one", "PK三局两胜平局小分 1", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_tie_score_one.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_tie_score_one.png");
        LIVE_PK_OPERATIONAL_PLAY_BO3_TIE_SCORE_TWO = new SettingKey<>("live_pk_operational_play_bo3_tie_score_two", "PK三局两胜平局小分 2", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_tie_score_two.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_tie_score_two.png");
        LIVE_PK_OPERATIONAL_PLAY_BO3_LOSE_SCORE_ZERO = new SettingKey<>("live_pk_operational_play_bo3_lose_score_zero", "PK三局两胜失败小分 0", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_lose_score_zero.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_lose_score_zero.png");
        LIVE_PK_OPERATIONAL_PLAY_BO3_LOSE_SCORE_ONE = new SettingKey<>("live_pk_operational_play_bo3_lose_score_one", "PK三局两胜失败小分 1", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_lose_score_one.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_lose_score_one.png");
        LIVE_PK_OPERATIONAL_PLAY_BO3_LOSE_SCORE_TWO = new SettingKey<>("live_pk_operational_play_bo3_lose_score_two", "PK三局两胜失败小分 2", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_lose_score_two.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_operational_play_bo3_lose_score_two.png");
        LIVE_PK_SPEED_MATCH_WAIT_TIME = new SettingKey<>("live_pk_speed_match_wait_time", "随机PK极速匹配等待时长", 5, 5);
        ANCHOR_SEI_DE_DUPLICATION_OPT_ENABLE = new SettingKey<>("anchor_sei_de_duplication_opt_enable", "PK、主播连线主播侧sei去重优化，sei内容不变不更新时间戳", bool, bool);
        LIVE_DEFAULT_AVATAR_URLS = new SettingKey<>("live_default_avatar_urls", "高风险用户红包界面默认头像url列表", new ArrayList(), new ArrayList());
        LIVE_SAAS_SMALL_WINDOW_ENABLE = new SettingKey<>("live_saas_small_window_enable", "头条saas小窗是否启用", 0, 0);
        LIVE_LYNX_FORCE_FALLBACK_CHANNEL = new SettingKey<>("live_lynx_force_fallback_channel", "支持lynx强制fallback的channel", new ArrayList(), new ArrayList());
        LIVE_OPEN_GIFT_CLOSE_WEB_ENABLE = new SettingKey<>("live_open_gift_close_web_enable", "默认JSB打开礼物面板关闭h5", bool, bool);
        ENABLE_WEBVIEW_HARDWARE_ACCELERATION = new SettingKey<>("enable_webview_hardware_acceleration", "是否开启Webview硬件加速", bool2, bool2);
        LIVE_HYBRID_SEND_SUBSCRIBER_THRESHOLD = new SettingKey<>("live_hybrid_send_subscriber_threshold", "Hybrid数据共享方案单位时间内发送订阅阈值", 100, 100);
        LIVE_APPINFO_JSB_BACKUP_ENABLE = new SettingKey<>("live_appinfo_jsb_backup_enbale", "app info jsb backup", bool2, bool2);
        MULTI_ROOM_PROVIDER_SUPPORT_LIST = new SettingKey<>("multi_room_provider_support_list", "多roomId进房限制入口列表", Arrays.asList("sale_rank_\\w*", "groupbuy_rank"), Arrays.asList("sale_rank_\\w*", "groupbuy_rank"));
        ENABLE_FULL_MULTI_ROOM_LIST_PROVIDER = new SettingKey<>("enable_full_multi_room_list_provider", "放开多roomId进房", bool, bool);
        LIVE_GECKO_GROUP_ENABLE = new SettingKey<>("live_gecko_grounp_enable", "开启gecko分组", bool, bool);
        LIVE_GECKO_PRELOAD_CHANNEL = new SettingKey<>("live_gurd_channels", "预下载Gecko Channel", new ArrayList(), new ArrayList());
        LIVE_GECKO_GROUP = new SettingKey<>("live_gecko_group", "gecko分组", "", "");
        PREFETCH_READ_ALL_LOCAL_CONFIG_FILES = new SettingKey<>("prefetch_read_all_local_config_files", "遍历本地所有 channel 下的 configurations", bool, bool);
        LIVE_JSB_ENABLE_INIT_XBRIDGE = new SettingKey<>("live_jsb_enable_init_xbridge", "启用 JSB 宿主方法注入", bool, bool);
        LIVE_PK_REPLY_RTC_SEI_TIMER_REPEAT_INTERVAL = new SettingKey<>("live_pk_reply_rtc_sei_timer_repeat_interval", "PK建联中邀请方发送表示收到reply消息的SEI的频率", Integer.valueOf(LivePhotoEditExperiments.DEFAULT), Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        HYBRID_FONT_SCALE_PAGE_LIST = new SettingKey<>("hybrid_font_scale_page_list", "直播容器页面适老化", new String[0], new String[0]);
        PREFETCH_DISABLE_LOCAL_STORAGE = new SettingKey<>("prefetch_disable_local_storage", "prefetch 是否禁用本地 storage", bool, bool);
        ENABLE_PB_PREFETCH = new SettingKey<>("enable_pb_prefetch", "启用 Protobuf Prefetch", bool, bool);
        ENABLE_PB_PREFETCH_SHRINK = new SettingKey<>("enable_pb_prefetch_shrink", "启用 Protobuf Prefetch", bool, bool);
        LIVE_LYNX_BRIDGE_LONG_RANGE = new SettingKey<>("live_lynx_bridge_long_rankge", "Lynx Bridge long value 判断范围", bool, bool);
        LIVE_STORAGE_CONTROL_RECORD_UPLOAD = new SettingKey<>("live_storage_control_record_upload", "存储管控 - 上传", bool, bool);
        ENABLE_STREAM_ABNORMAL_ACTION = new SettingKey<>("enable_stream_abnormal_action", "是否开启新的流屏蔽功能", bool, bool);
        LIVE_SAAS_BROADCAST_FUSION_ENABLE = new SettingKey<>("live_saas_broadcast_fusion_enable", "是否开启账号实名功能", bool2, bool2);
        LIVE_DOWNLOAD_JSB_BLOCK_LIST = new SettingKey<>("live_download_block_list", new ArrayList(), "download jsb 下载黑名单");
        LIVE_GECKO_ENABLE = new SettingKey<>("live_gecko_enable", "是否开启直播gecko功能", bool, bool);
        LIVE_PLAYER_BACKGROUND_OPTIMIZE = new SettingKey<>("live_player_background_optimize", "播放器退后台优化", bool2, bool2);
        LIVE_AUTH_TIP_FORMAT = new SettingKey<>("live_saas_auth_tip_format", "授权提示文案", "已用账号%s登录抖音直播，解除授权到抖音—我—我的客服", "已用账号%s登录抖音直播，解除授权到抖音—我—我的客服");
        LIVE_AUTH_TIP_FORMAT_V2 = new SettingKey<>("live_saas_auth_tip_format_V2", "授权提示文案", "你正使用抖音账号“%s”登录并使用抖音功能", "你正使用抖音账号“%s”登录并使用抖音功能");
        LIVE_DAILY_ENTER_TIP_FORMAT = new SettingKey<>("live_saas_auth_daily_tip_format", "每日首次进房提示文案（已授权）", "您正使用账号“%s”登录并使用抖音直播功能", "您正使用账号“%s”登录并使用抖音直播功能");
        UNION_LIVE_ANCHOR_PANEL_SCHEMA = new SettingKey<>("union_live_anchor_panel_schema", "联合直播主播嘉宾信息面板schema", "sslocal://webcast_lynxview?radius=12&type=popup&gravity=bottom&horizontal_width=375&height=306&engine_type=old&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Fdouyin_lynx_vs%2Fboe_unionlive_room%2Ftemplate%2Fpages%2Fvs_union_list%2Ftemplate.js%3Ffallback_url=sslocal%3A%2F%2Fwebcast_webview%3Fradius%3D12%26type%3Dpopup%26gravity%3Dbottom%26horizontal_width%3D375%26height%3D306%26engine_type%3Dold%26url%3Dhttps%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Fdouyin_lynx_vs%2Fboe_unionlive_room%2Ftemplate%2Fpages%2Fvs_union_list%2Findex.html", "sslocal://webcast_lynxview?radius=12&type=popup&gravity=bottom&horizontal_width=375&height=306&engine_type=old&url=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Fdouyin_lynx_vs%2Fboe_unionlive_room%2Ftemplate%2Fpages%2Fvs_union_list%2Ftemplate.js%3Ffallback_url=sslocal%3A%2F%2Fwebcast_webview%3Fradius%3D12%26type%3Dpopup%26gravity%3Dbottom%26horizontal_width%3D375%26height%3D306%26engine_type%3Dold%26url%3Dhttps%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fwebcast%2Fmono%2Flynx%2Fdouyin_lynx_vs%2Fboe_unionlive_room%2Ftemplate%2Fpages%2Fvs_union_list%2Findex.html");
        PREVIEW_AUTO_ENTER_CONFIG = new SettingKey<>("preview_auto_enter_live_tab_config", "预览流自动进房配置", new PreviewAutoEnterConfig(), new PreviewAutoEnterConfig());
        LIVE_LAND_BOTTOM_DANMAKU_ENABLE = new SettingKey<>("live_land_bottom_danmaku_enable", "横屏弹幕置于底部开关", bool, bool);
        LIVE_AUTO_ENTER_ENABLE = new SettingKey<>("live_auto_enter_enable", "预览流组件自动进房开关(本地开关-仅供测试)", bool2, bool2);
        LIVE_MULTI_ANCHOR_BOTTOM_BG_MISS_PART_COMPACT = new SettingKey<>("live_multi_anchor_bottom_bg_miss_part_compact", "多人连线在透明状态栏时，处理底部缺失一个状态栏高度的背景", bool, bool);
        LIVE_MULTI_ANCHOR_SEI_LOAD_BACKUP_ENABLE = new SettingKey<>("live_multi_anchor_sei_load_backup_enable", "多人主播连线场景sei兜底加载", bool, bool);
        LIVE_MINI_APP_TIPS = new SettingKey<>("live_mini_app_tips", "跳转第三方小程序的文案", "正在前往第三方小程序", "正在前往第三方小程序");
        LIVE_SMOOTH_ENTER_ENABLE = new SettingKey<>("live_smooth_enter_enable", "预览流组件平滑进房开关(本地开关-仅供测试)", bool2, bool2);
        LIVE_BAG_GIFT_CHECK_RECORD = new SettingKey<>("gift_backpack_details", "查看背包礼物使用、过期记录", "", "");
        LIVE_HIDE_TOOLBAR_ENTRANCE = new SettingKey<>("live_hide_toolbar_entrance", "剪映隐藏未成年退款按钮和充值记录按钮", bool2, bool2);
        LIVE_ACTIVITY_LOAD_ANNIE_HYBIRD_EXCEPT_ACTIVITY_BANNER = new SettingKey<>("live_activity_load_annie_hybird_except_activity_banner", "活动是否加载Annie新容器除了右上角banner", bool2, bool);
        LIVE_ANCHOR_USE_NEW_STICKER_DIALOG = new SettingKey<>("live_anchor_use_new_sticker_dialog", "是否做道具面板加载优化", bool, bool);
        VS_SHOW_SHADOW_PLAYER_BACKGROUND = new SettingKey<>("vs_show_shadow_player_background", "展示虚拟播放器背景", bool2, bool2);
        ENTER_FROM_MERGE_BY_SCENE = new SettingKey<>("enter_from_merge_by_scene", "进房类型int到enter_from_merge的映射", new HashMap(), new HashMap());
        ENTER_METHOD_BY_SCENE = new SettingKey<>("enter_method_by_scene", "进房类型int到enter_method的映射", new HashMap(), new HashMap());
        CHANNEL_ID_BY_SCENE = new SettingKey<>("channel_id_by_scene", "进房类型int到chanelId的映射", new HashMap(), new HashMap());
        START_LIVE_ENTER_SCENE = new SettingKey<>("start_live_enter_scene", "通过ILiveProvider.startLive()方法进房的场景", Arrays.asList("14", "15", "16"), Arrays.asList("14", "15", "16"));
        PREVIEW_ENTER_SCENE = new SettingKey<>("preview_enter_scene", "通过预览流方式进房的场景", Arrays.asList("0", "11", "12", "13", "17"), Arrays.asList("0", "11", "12", "13", "17"));
        RECOMMEND_ENABLE_APPID_WHITELIST = new SettingKey<>("recommend_enable_app_id_whitelist", "开启推////荐自渲染能力的appId", new ArrayList(), new ArrayList());
        CUSTOM_INSITE_PUSH_APPID_WHITELIST = new SettingKey<>("live_custom_insite_push_allowlist", "自定义站内push开关", Arrays.asList("203317"), Arrays.asList("203317"));
        LIVE_PREVIEW_LIVE_UI_CONFIG = new SettingKey<>("preview_live_ui_config", "预览流样式配置", "{\"douyin_label\":{\"background_color\":\"#33000000\",\"border_color\":\"\",\"border_width\":0,\"corner_radius\":4,\"height\":20,\"left_margin\":4,\"font\":12,\"is_medium_weight\":false},\"room_guide\":{\"height\":40,\"icon_margin\":12,\"button_margin\":2,\"separator_margin\":12,\"right_margin\":16,\"background_color\":\"#00FFFFFF\",\"border_color\":\"#33FFFFFF\",\"border_width\":1,\"corner_radius\":20,\"font\":17,\"icon_image\":{\"url_list\":[\"https://p3-webcast.douyinpic.com/img/webcast/l_label4_w_motion2.webp~tplv-resize:0:0.image\",\"https://p9-webcast.douyinpic.com/img/webcast/l_label4_w_motion2.webp~tplv-resize:0:0.image\",\"https://p6-webcast.douyinpic.com/img/webcast/l_label4_w_motion2.webp~tplv-resize:0:0.image\"]}},\"live_end\":{\"font\":20,\"margin\":16},\"anchor_detail\":{\"should_hide_avatar\":false,\"name_label_font\":18,\"title_font\":15,\"title_color\":\"#B3FFFFFF\",\"name_label_top_margin\":10,\"name_label_bottom_margin\":7,\"title_single_line\":true},\"left_margin\":12,\"bottom_margin\":34,\"live_label_is_medium_weight\":true}\n", "");
        LIVE_ENABLE_EVENT_FILTER = new SettingKey<>("live_enable_event_filter", "是否支持特定事件回调", bool, bool);
        LIVE_ENABLE_ALL_EVENT_FILTER = new SettingKey<>("live_enable_all_event_filter", "该AppID是否支持所有特定事件回调", bool2, bool2);
        LIVE_TOB_AD_POSITION = new SettingKey<>("live_tob_ad_position", "对外 TOB 广告入口 position 列表", Arrays.asList("21", "22", "23", "24", "25", "26", "27", "28"), Arrays.asList("21", "22", "23", "24", "25", "26", "27", "28"));
        LIVE_DEMO_USE_IMMERSIVE = new SettingKey<>("live_saas_demo_use_immersive", "SaaS Demo开启沉浸式", bool2, bool2);
        LIVE_MULTI_ANCHOR_TEAM_PK_ONLINE = new SettingKey<>("live_multi_anchor_team_pk_online", "组队PK开关", bool, bool);
        LIVE_MULTI_ANCHOR_SORT_SEI_ANCHOR = new SettingKey<>("live_multi_anchor_sort_sei_anchor", "多人连线 sei排序开关（主播）", bool, bool);
        LIVE_MULTI_ANCHOR_SORT_SEI_GUEST = new SettingKey<>("live_multi_anchor_sort_sei_guest", "多人连线 sei排序开关（观众）", bool, bool);
        LIVE_MOBILE_ROOM_MULTI_ANCHOR_REFACT = new SettingKey<>("live_mobile_room_multi_anchor_refact", "移动端直播主播连线，使用新方案", bool, bool);
        LIVE_WS_MESSAGE_PUSH_ENABLE = new SettingKey<>("live_ws_message_push_enable", "房间消息是否支持长连接", bool, bool);
        LIVE_HOST_WS_MESSAGE_PUSH_ENABLE = new SettingKey<>("live_host_ws_message_push_enable", "房间消息是否支持宿主长连接", 1, 1);
        LIVE_IM_WSS_ACK_ENABLE_HEADER = new SettingKey<>("live_im_wss_ack_enable_header", "im长连ack的header信息", 1, 1);
        LIVE_BYTE_SYNC_MESSAGE_ENABLE = new SettingKey<>("live_byte_sync_message_enable", "是否支持ByteSync消息", bool, bool);
        LIVE_MESSAGE_LOGIN_STATUS_ENABLE = new SettingKey<>("live_message_login_status_enable", "是否支持登录状态感知", bool, bool);
        LIVE_WS_MESSAGE_CONNECT_STRATEGY = new SettingKey<>("live_ws_message_connect_strategy", "直播消息长连接连接策略，1表示支持短切长", 1, 1);
        LIVE_UPLINK_WITH_REQUEST_COMPRESS = new SettingKey<>("live_uplink_with_request_compress", "直播上行请求是否支持压缩", bool, bool);
        LIVE_MESSAGE_THREAD_STRATEGY = new SettingKey<>("live_message_thread_strategy", "直播消息线程池策略，0表示使用共享线程池，1表示每个直播间一条线程", 0, 0);
        LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE = new SettingKey<>("live_message_zstd_compress_enable", "直播消息zstd压缩支持", bool, bool);
        LIVE_UPLINK_REQUEST_USE_UPLINK_GSON = new SettingKey<>("live_uplink_request_use_uplink_gson", "上行请求使用自己的Gson实例", bool, bool);
        LIVE_MESSAGE_SUPPORT_FIRST_PATH_UNIQUE = new SettingKey<>("live_message_support_first_path_unique", "消息首刷Path异化", bool, bool);
        LIVE_MESSAGE_SUPPORT_GLOBAL = new SettingKey<>("live_message_support_global", "是否支持全局消息", bool, bool);
        LIVE_SEEK_MESSAGE_USE_V2 = new SettingKey<>("live_seek_message_use_v2", "回溯消息使用MessageV2", bool, bool);
        LIVE_BROADCAT_GAME_MESSAGE_USE_V2 = new SettingKey<>("live_seek_message_use_v2", "游戏开放平台消息使用MessageV2", bool, bool);
        LIVE_MESSAGE_SMOOTHLY_DISPATCH_INTERVAL = new SettingKey<>("live_message_smoothly_dispatch_interval", "消息分发时延", 200L, 200L);
        LIVE_MESSAGE_MAX_TOTAL_DISPATCH_TIME = new SettingKey<>("live_message_max_total_dispatch_time", "消息分发最大可用时间", 1200L, 1200L);
        LIVE_SAFE_DISPATCH_MESSAGES = new SettingKey<>("live_safe_dispatch_messages", "消息分发安全开关", new ArrayList(), new ArrayList());
        LIVE_DEMO_USE_FOLLOW_LIST = new SettingKey<>("live_saas_demo_use_follow_list", "SaaS Demo在容器中开启天窗", bool2, bool2);
        LIVE_DEMO_FETCH_ROOM_ENABLE = new SettingKey<>("live_saas_demo_fetch_room_enable", "SaaS Demo预览流拉取房间信息", bool2, bool2);
        LIVE_MIUI_STORAGE_LIMIT_ENABLE = new SettingKey<>("live_miui_storage_limit_enable", "MIUI社交应用权限适配", bool, bool);
        SAAS_FOLLOW_AUTH_FREQ_DISABLE = new SettingKey<>("saas_follow_auth_freq_disable", "关闭关注授权频控", bool2, bool2);
        SAAS_MOCK_AUTH_GUIDE = new SettingKey<>("saas_mock_auth_guide", "引导授权mock", bool2, bool2);
        SAAS_FOLLOW_AUTH_SCHEMA = new SettingKey<>("saas_follow_auth_schema", "关注授权页面的schema", "sslocal://webcast_webview?engine_type=new&live_saas_container_type=new&host=aweme&type=popup&gravity=bottom&height_percent=100&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Fh5%2Fopen_basic_h5_saas%2Ftemplate%2Fpages%2Fsaas_follow_auth.html", "");
        SAAS_STOCK_OF_FOLLOW_AUTH_RELATIONS_SCHEMA = new SettingKey<>("saas_live_follow_auth_schema", "关注授权增量页面schema", "sslocal://webcast_webview?type=popup&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Fh5%2Fopen_main_h5_saas%2Ftemplate%2Fpages%2Fsaas_live_room_follow_auth.html&engine_type=new&live_saas_container_type=new&host=aweme&gravity=bottom&height_percent=100&top_level=1", "");
        TTLIVE_TRACE_SCREEN_CAST_ENABLE = new SettingKey<>("ttlive_trace_screen_cast_enable", "投屏端监控接入Trace", bool2, bool2);
        LIVE_ENABLE_ENTERUNSUCCESS_EVENTTRACK = new SettingKey<>("live_enable_enterunsuccess_eventtrack", "进入房间失败或者首帧读取失败时是否停止发送duration埋点信息", bool, bool);
        VIDEO_PLAYER_POSITION = new SettingKey<>("video_player_position", bool, "竖屏流新布局测试开关");
        VS_SHOW_INFO_PANEL_URL = new SettingKey<>("vs_show_info_panel_url", "vs综艺信息面板url", "", "");
        ALLOW_SCHEMA_SYSTEM_HANDLE_LIST = new SettingKey<>("allow_schema_system_handle_list", "允许丢给系统处理的白名单", new ArrayList(), new ArrayList());
        REWRITE_SCHEMA_ENABLE = new SettingKey<>("rewrite_schema_enable", "重写schema开关", bool, bool);
        IES_STOP_EXCUTE_SCHEMES = new SettingKey<>("ies_stop_excute_schemes", new TypeToken<List<C0CUP>>() { // from class: X.17rM
        }.getType(), (Object) null);
        IES_REWRITE_SCHEMES = new SettingKey<>("ies_rewrite_schemes", new TypeToken<List<C319950CZi>>() { // from class: X.17rL
        }.getType(), (Object) null);
        LIVE_VS_H5_RADIUS = new SettingKey<>("live_vs_h5_radius", "VS h5 圆角", bool, bool);
        LIVE_VS_PANEL_HEIGHT = new SettingKey<>("live_vs_panel_height", "VS panel 高度", bool, bool);
        LIVE_TOOLBAR_MONITOR_TRACK_OPEN = new SettingKey<>("live_toolbar_monitor_track_open", "启用toolbar监控日志", bool, bool);
        VS_MERGE_ABOUT_FUNC_SETTING = new SettingKey<>("vs_merge_about_func_setting", "vs融合toolbar相关功能开关", new C1617030s4Y(), new C1617030s4Y());
        LIVE_VALUE_ANIMATOR_SCALE_RESET_ENABLE = new SettingKey<>("live_value_animator_scale_enable", "重置ValueAnimator中的DurationScale", bool, bool);
        LIVE_BARRAGE_ENGINE_USE_FRAME_ANIMATOR = new SettingKey<>("live_barrage_engine_use_frame_animator", "部分弹幕场景使用FrameAnimator", bool2, bool2);
        LIVE_WRDS_CONFIG = new SettingKey<>("live_wrds_config", "wrds配置", new LiveWRDSConfig(), new LiveWRDSConfig());
        LIVE_INPUT_ADJUST_RESIZE_ENABLE = new SettingKey<>("ttlive_input_adjust_resize_enable", "直播评论输入栏添加ADJUST_RESIZE属性", bool2, bool2);
        VS_SUPPORT_GIFT_CONFIG = new SettingKey<>("vs_support_gift_config", "vs礼物开关配置", new Object() { // from class: X.0sh6

            @SerializedName("vs_live_support_gift")
            public boolean LIZ = true;

            @SerializedName("vs_first_show_support_gift")
            public boolean LIZIZ = true;

            @SerializedName("vs_episode_support_gift")
            public boolean LIZJ = true;
        }, new Object() { // from class: X.0sh6

            @SerializedName("vs_live_support_gift")
            public boolean LIZ = true;

            @SerializedName("vs_first_show_support_gift")
            public boolean LIZIZ = true;

            @SerializedName("vs_episode_support_gift")
            public boolean LIZJ = true;
        });
        LIVE_LAND_MORE_DIALOG_HIDE_NAV = new SettingKey<>("live_land_more_dialog_hide_nav", bool2, "隐藏横屏更多面板底部导航栏");
        LIVE_AU_NEW_MORE_PANEL = new SettingKey<>("live_au_new_more_panel", bool, "新观众端更多面板");
        LIVE_CLEAR_SCREEN_OPTIMIZE_ENABLE = new SettingKey<>("live_clear_screen_optimize", "清屏体验优化", bool2, bool2);
        LIVE_CLEAR_SCREEN_WIDGET_OPTIMIZE = new SettingKey<>("live_clear_screen_widget_optimize", "直播间清屏模式下Widget显示优化", bool2, bool2);
        LIVE_CLEAR_SCREEN_CONFIG = new SettingKey<>("live_clear_screen_config", "清屏引导配置", new Object() { // from class: X.17rd

            @SerializedName("comment_count")
            public final long LIZ = 8;

            @SerializedName("gift_count")
            public final long LIZIZ = 3;

            @SerializedName("interaction_count")
            public final long LIZJ = 5;
        }, new Object() { // from class: X.17rd

            @SerializedName("comment_count")
            public final long LIZ = 8;

            @SerializedName("gift_count")
            public final long LIZIZ = 3;

            @SerializedName("interaction_count")
            public final long LIZJ = 5;
        });
        LIVE_CLEAR_SCREEN_ENABLE_ZOOM = new SettingKey<>("live_clear_screen_enable_zoom", "是否支持手势放大的兜底开关", bool, bool);
        LIVE_CLEAR_SCREEN_ENABLE_FLING_EXIT = new SettingKey<>("live_clear_screen_fling_exit", "是否支持在清屏状态下右滑退出直播间的兜底开关", bool, bool);
        LIVE_PK_GUEST_SCROLL_OPT = new SettingKey<>("live_pk_guest_scroll_opt", "PK嘉宾画面点击和清屏出抽屉冲突解决", bool, bool);
        LIVE_SCHEME_HOST_HANDLE_LIST = new SettingKey<>("live_scheme_host_handle_list", "需要宿主处理的scheme列表", new ArrayList(), new ArrayList());
        INTERNAL_AUTH_USE_NEW = new SettingKey<>("internal_follow_auth_use_new", "是否使用新的授权引导", bool2, bool2);
        LIVE_HANDLE_AD_IN_NewFeedStyleEntranceUtils = new SettingKey<>("live_handle_ad_in_NewFeedStyleEntranceUtils", "处理NewFeedStyleEntranceUtils中的广告", bool, bool);
        LIVE_SAAS_ONE_KEY_AUTH_SHOW_PROTOCAL_DIALOG = new SettingKey<>("live_saas_one_key_auth_show_protocol_dialog", "一键授权注册抖音号白名单", bool2, bool2);
        LIVE_ONE_KEY_AUTH_DIALOG_TITLE = new SettingKey<>("live_saas_one_key_auth_dialog_config", "一键授权弹框标题文案,区分场景", new C2387891ISy(), new C2387891ISy());
        LIVE_HOST_APP_ICON = new SettingKey<>("saas_auth_optimize_app_icon", "宿主app icon", "", "");
        LIVE_USERACTION_CALL_ONCANCEL_CLICK_OUTSIDE = new SettingKey<>("live_useraction_call_oncancel_click_outside", "UserAction取关确认弹窗点击外部消失时是否回调OnCancel", bool, bool);
        LIVE_ROOM_APM_SETTING_CONFIG = new SettingKey<>("live_room_apm_setting_config", "直播间诊断APM", new LiveRoomAPMConfig(), new LiveRoomAPMConfig());
        TEST_REPLAY_SWITCH_LAYOUT_SHOW = new SettingKey<>("test_replay_switch_layout_show", bool2, "换流测试");
        ENABLE_SUPPORT_ENTER_SAME_ROOM = new SettingKey<>("enable_support_enter_same_room", "允许相同房间进房", bool, bool);
        LIVE_JUMP_FROM_LIVE_PLAY_ACTIVITY_FALSE_AS_NO_TRANSPARENT = new SettingKey<>("live_jump_from_live_play_activity_false_as_no_transparent", "认定JUMP_FROM_LIVE_PLAY_ACTIVITY是false，表示状态栏关闭沉浸式", bool, bool);
        LIVE_MATCH_CAMERA_PANEL_BG_FIX = new SettingKey<>("live_match_camera_panel_bg_fix", "赛事竖屏多机位面板修复", bool, bool);
        LIVE_HOT_MSG_QUEUE_MAX_SIZE = new SettingKey<>("ttlive_hot_msg_queue_max_size", "热评消息托盘展示消息队列大小", 10, 10);
        LIVE_PUBLIC_SCREEN_EQUAL_TALK_HEIGHT_OPTIMIZE_ENABLE = new SettingKey<>("live_messagelist_height_equal_bigparty_opt_enable", "视频平权聊天室公屏优化开关", bool, bool);
        LIVE_PUBLIC_SCREEN_OPTIMIZE_CLEAR_POS = new SettingKey<>("live_public_screen_optimize_clear_pos", "公屏优化位置清理兜底开关", bool, bool);
        LIVE_PUBLIC_SCREEN_PLATFORM_TRANSPARENT = new SettingKey<>("live_public_screen_platform_transparent", "小游戏投屏启用公屏调整优化", bool, bool);
        LIVE_WELFARE_CARD_SHOW_DURATION = new SettingKey<>("live_welfare_card_show_time", "直播公益卡片每次展示时长", 20, 20);
        LIVE_WELFARE_CONFIG = new SettingKey<>("live_welfare_opt_config", "公益组件配置", new WelfareConfig(), new WelfareConfig());
        LIVE_WELFARE_ENABLE = new SettingKey<>("live_welfare_enable", "直播公益开关", bool, bool);
        LIVE_IM_STRATEGY_WS_FIRST = new SettingKey<>("live_im_strategy_ws_first", "房间消息是否直接建立长连", new Object() { // from class: X.1DLd

            @SerializedName("room_enable")
            public boolean LIZ;

            @SerializedName("room_default_ws_url")
            public String LIZIZ;

            @SerializedName("channel_enable")
            public boolean LIZJ;

            @SerializedName("channel_default_ws_url")
            public String LIZLLL = "";

            @SerializedName("preview_enable")
            public boolean LJ = true;

            @SerializedName("preview_default_ws_url")
            public String LJFF = "";

            @SerializedName("venue_enable")
            public boolean LJI;

            @SerializedName("venue_default_ws_url")
            public String LJII;
        }, new Object() { // from class: X.1DLd

            @SerializedName("room_enable")
            public boolean LIZ;

            @SerializedName("room_default_ws_url")
            public String LIZIZ;

            @SerializedName("channel_enable")
            public boolean LIZJ;

            @SerializedName("channel_default_ws_url")
            public String LIZLLL = "";

            @SerializedName("preview_enable")
            public boolean LJ = true;

            @SerializedName("preview_default_ws_url")
            public String LJFF = "";

            @SerializedName("venue_enable")
            public boolean LJI;

            @SerializedName("venue_default_ws_url")
            public String LJII;
        });
        LIVE_CARNIVAL_DANMAKU_DEBUG = new SettingKey<>("live_carnival_danmaku_debug", "狂欢弹幕调试开关", bool2, bool2);
        LIVE_CARNIVAL_DANMAKU_AREA_FIX = new SettingKey<>("live_carnival_danmaku_area_fix", "狂欢弹幕兜底逻辑", bool, bool);
        LIVE_HOT_MSG_EXPIRATION_TIME = new SettingKey<>("ttlive_hot_msg_expiration_time", "热评消息快捷回复过期时间", 30000, 30000);
        LIVE_USER_INFO_TIME_LOAD_ENABLE = new SettingKey<>("live_user_info_time_load_enable", "左上角耗时打点", bool, bool, true);
        LIVE_ANCHOR_AT_USER_ANONYMOUS = new SettingKey<>("live_anchor_at_user_anonymous", "主播和管理员at用户时，展示星号", bool, bool);
        LIVE_CAST_SCREEN_PORTRAIT_VERTICAL_ENABLE = new SettingKey<>("live_cast_screen_portrait_portrait_more_enable", "竖屏流更多面板投屏按钮是否展现", bool, bool);
        LIVE_CAST_SCREEN_PORTRAIT_HORIZONTAL_ENABLE = new SettingKey<>("live_cast_screen_portrait_landscape_more_enable", "横屏流更多面板投屏按钮是否展现", bool, bool);
        LIVE_CAST_SCREEN_LANDSCAPE_ENABLE = new SettingKey<>("live_cast_screen_landscape_layer_enable", "横屏页面播放器右上角投屏按钮是否展现", bool, bool);
        LIVE_CAST_SCREEN_LIVE_INFO_ENABLE = new SettingKey<>("live_cast_screen_live_info_enable", "投屏后是否传递liveinfo信息", bool, bool);
        LIVE_CAST_SCREEN_USE_MEDIA_LIVE_LAYOUT = new SettingKey<>("live_cast_screen_use_media_live_layout", "是否使用媒体直播间自定义布局", bool, bool);
        LIVE_CAST_SCREEN_USE_CONTROL_BG_LAYOUT = new SettingKey<>("live_cast_screen_use_control_bg_layout", "是否使用投屏播控背景自定义布局", bool, bool);
        LIVE_CAST_SCREEN_BUGFIX_CONTROL_HEIGHT = new SettingKey<>("live_cast_screen_bugfix_control_height", "投屏播控页面高度获取方式", 0, 0);
        LIVE_CAST_SCREEN_BUGFIX_CONTROL_HEIGHT_EXTRA = new SettingKey<>("live_cast_screen_bugfix_control_height_extra", "投屏播控页面额外高度", 1, 1);
        LIVE_CAST_SCREEN_ENABLE_WINDOW_PROXY = new SettingKey<>("live_cast_screen_enable_window_proxy", "是否开启Window.Callback代理", bool, bool);
        LIVE_CAST_SCREEN_ENABLE_SEEK = new SettingKey<>("live_cast_screen_enable_seek", "投屏是否支持流时移", bool, bool);
        LIVE_CAST_SCREEN_ENABLE_SEARCH_HEIGHT = new SettingKey<>("live_cast_screen_enable_search_height", "投屏是否设置搜索面板高度", bool, bool);
        LIVE_CAST_SCREEN_SWITCH_FLOW_ENABLE = new SettingKey<>("live_cast_screen_switch_flow_enable", "投屏是否支持切换流记忆", bool2, bool2);
        LIVE_CAST_SCREEN_SKIP_RELEASE = new SettingKey<>("live_cast_screen_skip_release", "投屏中跳过屏幕旋转release判断", bool, bool);
        LIVE_CAST_SCREEN_PORTRAIT_UPDATE_ENTRY = new SettingKey<>("live_cast_screen_portrait_update_entry", "竖屏流是否采用新的逻辑CastEntry更新", bool, bool);
        LIVE_CAST_SCREEN_INFO_BY_SCENE_SDK_VERSION = new SettingKey<>("live_cast_screen_info_by_scene_sdk_version", "投屏info_by_scene接口的sdk_version参数值", "1.4.32.15-alpha.5", "1.4.32.15-alpha.5");
        LIVE_CAST_SCREEN_DEBUG_SUPPORT_CAST = new SettingKey<>("live_cast_screen_debug_support_cast", "直播间内容是否支持投屏", 0, 0);
        LIVE_CAST_SCREEN_DEBUG_DEFUALT_UI_SETTINGS = new SettingKey<>("live_cast_screen_debug_defualt_ui_settings", "使用默认UI配置", bool2, bool2);
        LIVE_CAST_SCREEN_DEBUG_ONLY_SUPPORT_XSG = new SettingKey<>("live_cast_screen_debug_only_support_xsg", "是否仅支持鲜时光", 0, 0);
        LIVE_CAST_SCREEN_DEBUG_FORCE_SHOW_BTN = new SettingKey<>("live_cast_screen_debug_force_show_btn", "强制展示投屏按钮", bool2, bool2);
        LIVE_CAST_SCREEN_DEBUG_LOGGER = new SettingKey<>("live_cast_screen_debug_logger", "展示投屏debug日志（0:关闭，1:系统，2:投屏sdk）", 2, 1);
        LIVE_CAST_SCREEN_DEBUG_NAV_BAR_FLAG = new SettingKey<>("live_cast_screen_debug_nav_bar_flag", "是否隐藏状态栏(横屏0x1、竖屏0x2)", 1L, 1L);
        LIVE_HOST_TEAM_ENABLE = new SettingKey<>("live_host_team_enable", "主队玩法功能开关", bool, bool);
        LIVE_ROOM_CLOSE_JSB_ENABLE = new SettingKey<>("live_room_close_jsb_enable", "是否支持通过JS关闭当前直播间", bool, bool);
        LIVE_SEI_CLOSE_LOAD_ENABLE = new SettingKey<>("live_sei_close_load_enable", "SEI兜底逻辑修复", bool, bool);
        UPLOAD_JSB_SAVE_ALBUM_DEFAULT = new SettingKey<>("upload_jsb_save_album_default", "upload jsb save album 默认值", bool, bool);
        LIVE_MULTI_CAMERA_ID_ENABLE = new SettingKey<>("live_saas_vs_addSubRoomID_switch", "多机位是否上传cameraId", bool, bool);
        LIVE_SDK_TEXTURE_RENDER_ENABLE = new SettingKey<>("live_sdk_texture_render_enable", "拉流SDK离屏渲染开关", 0, 0);
        LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG = new SettingKey<>("live_player_disable_texture_render_config", "拉流播放器离屏渲染降级开关配置", new C904900ZVd(), new C904900ZVd());
        LIVE_PLAYER_EXTRA_RENDER_CONFIG = new SettingKey<>("live_player_extra_render_config", "播放器副画面配置", new C903470ZPq(), new C903470ZPq());
        LIVE_PLAYER_APPLOG_CONFIG = new SettingKey<>("live_player_applog_config", "播放器applog配置", new PlayerApplogConfig(), new PlayerApplogConfig());
        LIVE_CAST_RESOLUTION_STRATEGY = new SettingKey<>("live_cast_resolution_strategy", "直播投屏清晰度策略", new Object() { // from class: X.0943

            @SerializedName("enable_resolution_strategy")
            public boolean LIZ = true;

            @SerializedName("live_resolution_limit")
            public int LIZIZ = 8294400;

            @SerializedName("replay_resolution_limit")
            public int LIZJ = 8294400;

            @SerializedName("xsg_only_label_text")
            public String LIZLLL = "";

            @SerializedName("xsg_guide_label_text")
            public String LJ = "享4K";

            @SerializedName("recommend_subtitle")
            public String LJFF = "";

            @SerializedName("other_subtitle")
            public String LJI = "";
        }, new Object() { // from class: X.0943

            @SerializedName("enable_resolution_strategy")
            public boolean LIZ = true;

            @SerializedName("live_resolution_limit")
            public int LIZIZ = 8294400;

            @SerializedName("replay_resolution_limit")
            public int LIZJ = 8294400;

            @SerializedName("xsg_only_label_text")
            public String LIZLLL = "";

            @SerializedName("xsg_guide_label_text")
            public String LJ = "享4K";

            @SerializedName("recommend_subtitle")
            public String LJFF = "";

            @SerializedName("other_subtitle")
            public String LJI = "";
        });
        LIVE_MATCH_ATMOSPHERE_EFFECT_IDS = new SettingKey<>("live_match_atmosphere_effect_ids", new TypeToken<List<Long>>() { // from class: X.0AqF
        }.getType(), Arrays.asList(2723L, 2737L));
        LIVE_MATCH_UPDATE_COLLECTION_BEFORE_SHARE = new SettingKey<>("live_match_update_collection_before_share", "赛事分享前是否需要先走个网络请求补全collection信息", bool2, bool2);
        LIVE_DELETE_SELF_FACE_INIT = new SettingKey<>("live_delete_self_face_init", "头条关掉活体识别初始化", bool2, bool2);
        LIVE_BACKGROUND_NETWORK_CHANGE_CUT = new SettingKey<>("live_background_network_change_cut", "内流直播间后台状态网络切换为移动数据时断流", bool, bool);
        LIVE_NEED_CHECK_PLAYER_VERSION = new SettingKey<>("live_seek_check_play_version", "seek是否需要判断播放器内核版本", bool2, bool2);
        LIVE_SEEK_MIN_PLAYER_VERSION = new SettingKey<>("live_seek_min_play_version", "seek需要的最小播放器内核版本(西瓜)", "2.10.98.305-xigua", "22.10.98.305-xigua");
        LIVE_RED_PACKAGE_POP_HIDE = new SettingKey<>("live_red_package_pop_hide", "横屏下红包隐藏", bool, bool);
        LIVE_FIX_MATCH_DIGG_ENABLE = new SettingKey<>("live_fix_match_digg_enable", "赛事清屏不展示digg动画", bool, bool);
        LIVE_FIX_BACK_PRE_ROOM_ENABLE = new SettingKey<>("live_fix_back_pre_room_enable", "返回上个直播间埋点修复", bool, bool);
        LIVE_USE_PREVIEW_LAYOUT_ENABLE = new SettingKey<>("live_use_preview_layout_enable", "使用新的预览流容器", bool2, bool2);
        LIVE_VS_MATCH_SHARE_RELOAD_IN_SP = new SettingKey<>("vs_match_share_reload_in_sp", "看点预览页面重建状态数据是否弃用sp存储", bool, bool);
        LIVE_GIFT_STICKER_MESSAGE_EXPIRED_TIME_SECONDS = new SettingKey<>("live_gift_sticker_message_expired_time_seconds", "礼物消息过期策略", 300L, 300L);
        LIVE_GIFT_QUEUE_SWITCH_CONSUME_OPTIMIZE = new SettingKey<>("live_gift_queue_switch_consume_optimize", "礼物特效队列消费开关位置优化", bool, bool);
        LIVE_GIFT_MSG_CONSUME_EXIT_GAP_TM = new SettingKey<>("live_gift_msg_consume_exit_gap_tm", "礼物消息退出直播间时已消费的时间,单位s", 5, 5);
        LIVE_GIFT_MSG_CONSUME_STAGE_TRACE_ENABLE = new SettingKey<>("live_gift_msg_consume_stage_trace_enable", "礼物消息消费跟踪开关", bool, bool);
        LIVE_GIFT_MSG_CONSUME_TRACE_LOG = new SettingKey<>("live_gift_msg_consume_trace_log", "礼物消息跟踪日志", bool2, bool2);
        LIVE_GIFT_MSG_CONSUME_MAX_REPORT_COUNT = new SettingKey<>("live_gift_msg_consume_max_report_count", "礼物消息跟踪日志最大上报数量", 5, 5);
        LIVE_ANIMATOR_DURATION_SCALE_FIX = new SettingKey<>("live_animator_duration_scale_fix", "属性动画缩放修复", bool, bool);
        LIVE_GIFT_TRAY_DURATION_OPT_DEBUG = new SettingKey<>("live_gift_tray_duration_opt_debug", "礼物托盘耗时优化调试开关", bool2, bool2);
        LIVE_GIFT_MSG_CONSUME_TIMEOUT_MS = new SettingKey<>("live_gift_msg_consume_timeout_ms", "礼物消息消费超时时间,单位s", 50, 50);
        LIVE_GIFT_MP4_MESSAGE_EXPIRED_TIME_SECONDS = new SettingKey<>("live_gift_mp4_message_expired_time_seconds", "礼物消息过期策略", 600L, 600L);
        LIVE_PRIVILE_MESSAGE_MOCK_BUGFIX = new SettingKey<>("live_privile_message_mock_bugfix", "特权弹幕自见没有msgid问题修复", bool2, bool2);
        LIVE_LOW_SCORE_DEGRADE_CONFIG = new SettingKey<>("live_low_score_degrade_config", "低端机业务降级配置", new Object() { // from class: X.0OWa

            @SerializedName("enable_high_score_limit")
            public double LIZ = 6.0d;

            @SerializedName("enable_low_score_limit")
            public double LIZIZ;

            @SerializedName("hide_ecom_all_animation")
            public boolean LIZJ;
        }, new Object() { // from class: X.0OWa

            @SerializedName("enable_high_score_limit")
            public double LIZ = 6.0d;

            @SerializedName("enable_low_score_limit")
            public double LIZIZ;

            @SerializedName("hide_ecom_all_animation")
            public boolean LIZJ;
        });
        ENABLE_SWITCH_DEFAULT_RESOLUTION = new SettingKey<>("enable_switch_default_resolution", "启用进房清晰度切档", bool2, bool2);
        ENABLE_SMOOTH_SWITCH = new SettingKey<>("enable_smooth_switch", "启用进房清晰度平滑切档", bool2, bool2);
        RESOLUTION_PREFER_HOST = new SettingKey<>("resolution_prefer_host", "优先使用宿主传递的清晰度", bool2, bool2);
        SAAS_LIVE_RANK_SCORE_DEGRADE_CONFIG = new SettingKey<>("saas_live_rank_score_degrade_config", "saas低端机业务降级配置", new Object() { // from class: X.0QEG

            @SerializedName("enable_high_score_limit")
            public double LIZ = 6.0d;

            @SerializedName("enable_low_score_limit")
            public double LIZIZ;

            @SerializedName("hide_other_digg_animation")
            public boolean LIZJ;

            @SerializedName("hide_rank_entrance_animation")
            public boolean LIZLLL;
        }, new Object() { // from class: X.0QEG

            @SerializedName("enable_high_score_limit")
            public double LIZ = 6.0d;

            @SerializedName("enable_low_score_limit")
            public double LIZIZ;

            @SerializedName("hide_other_digg_animation")
            public boolean LIZJ;

            @SerializedName("hide_rank_entrance_animation")
            public boolean LIZLLL;
        });
        LIVE_FOLLOW_STORY_ENTER_PATTERNS = new SettingKey<>("live_follow_story_enter_patterns", "哪些enterfrommerge_entermethod组合可以视为关注story", C811802zZ.LIZ(), C811802zZ.LIZ());
        ENABLE_BACKGROUND_PULL_STREAM_STOP = new SettingKey<>("enable_background_pull_stream_stop", "在切后台停止拉流", bool2, bool2);
        LIVE_ENABLE_FIX_AD_ROOM_REQUEST_ID = new SettingKey<>("live_enable_fix_ad_room_request_id", "修复 AD Room(feed type=3) request_id", bool, bool);
        THIRD_PARTY_TAB_SCHEME = new SettingKey<>("third_party_tab_scheme", "开播第三方推流tab页面地址", "", "");
        ENABLE_ASYNC_UPDATE_SETTINGS = new SettingKey<>("enable_async_update_settings", "异步更新线程", bool2, bool2);
        ENABLE_USE_BD_ACCOUNT_TICKET_NEW = new SettingKey<>("enable_use_bd_account_ticket_new", "新版本access_token可信托管", bool, bool);
        LIVE_APPLY_PERMISSION_SCHEMA = new SettingKey<>("live_apply_permission_page_schema", "开播权限申请schema", "sslocal://webcast_webview?type=popup&gravity=bottom&height=311&hide_nav_bar=1&hide_status_bar=1&host=aweme&engine_type=new&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Fh5%2Fopen_main_h5_saas%2Ftemplate%2Fpages%2Fapply_live_permission.html", "sslocal://webcast_webview?type=popup&gravity=bottom&height=311&hide_nav_bar=1&hide_status_bar=1&host=aweme&engine_type=new&url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Fh5%2Fopen_main_h5_saas%2Ftemplate%2Fpages%2Fapply_live_permission.html");
        ENABLE_INIT_DURATION_REPORT_OPT = new SettingKey<>("enable_init_duration_report_opt", "启动初始化时间上报优化", bool2, bool2);
        ALLOW_NO_COMMON_PARAM_FOR_DOWNLOAD = new SettingKey<>("allow_no_common_param_for_download", "允许downloadFileStreaming的第一个参数引发不添加公共参数的操作", bool, bool);
        USE_COMMON_PARAM_FOR_EFFECT_DOWNLOAD = new SettingKey<>("use_common_param_for_effect_download", "effect sdk 下载时是否使用公共参数", bool2, bool2);
        LIVE_CDN_DISASTER_TOLERATE_CONFIG_ENABLE = new SettingKey<>("live_cdn_disaster_tolerate_config_enable", "CDN容灾支持", bool2, bool2);
        LIVE_ENABLE_HOOK_RETROFIT = new SettingKey<>("live_enable_hook_retrofit", "是否允许反射调用Retrofi", bool2, bool2);
        LIVE_SETTING_APPLOG_KEY = new SettingKey<>("live_setting_applog_key", "拉流端播放器日志是否使用applog上报", bool2, bool2);
        LIVE_PLAYER_TRACE_CONFIG = new SettingKey<>("live_player_trace_monitor_config", "播放器trace监控配置", new C0ZZL(), new C0ZZL());
        LIVE_PLAYER_FEATURE_CONFIG = new SettingKey<>("live_player_feature_config", "播放器feature配置", new PlayerFeatureConfig(), new PlayerFeatureConfig());
        LIVE_PLAYER_TRAFFIC_MONITOR_CONFIG = new SettingKey<>("live_player_traffic_monitor_config", "播放器耗流检测", new PlayerTrafficMonitorConfig(), new PlayerTrafficMonitorConfig());
        LIVE_PLAYER_BLACK_SCREEN_MONITOR_CONFIG = new SettingKey<>("live_player_black_screen_monitor_config", "播放器黑屏检测", new PlayerBlackScreenMonitorConfig(), new PlayerBlackScreenMonitorConfig());
        LIVE_PLAYER_OPTIMIZE_CONFIG = new SettingKey<>("live_player_optimize_config", "播放器性能优化配置", new PlayerOptimizeConfig(), new PlayerOptimizeConfig());
        BACKGOUND_RESOLUTION_CONFIG = new SettingKey<>("backgroud_resolution_config", "直播后台降档配置", new Object() { // from class: X.0Zcm

            @SerializedName("back_sdk_key")
            public String LIZ = "default";

            @SerializedName("delay_interval")
            public long LIZIZ = 30;

            @SerializedName("enable_mini")
            public final boolean LIZJ = true;

            @SerializedName("live_modes")
            public final String LIZLLL;

            {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LiveRoomMode.Normal.getValue());
                sb.append(',');
                sb.append(LiveRoomMode.ThirdParty.getValue());
                this.LIZLLL = StringBuilderCache.release(sb);
            }
        }, new Object() { // from class: X.0Zcm

            @SerializedName("back_sdk_key")
            public String LIZ = "default";

            @SerializedName("delay_interval")
            public long LIZIZ = 30;

            @SerializedName("enable_mini")
            public final boolean LIZJ = true;

            @SerializedName("live_modes")
            public final String LIZLLL;

            {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LiveRoomMode.Normal.getValue());
                sb.append(',');
                sb.append(LiveRoomMode.ThirdParty.getValue());
                this.LIZLLL = StringBuilderCache.release(sb);
            }
        });
        LIVE_PLAYER_TRAFFIC_MONITOR_CONFIG_NEW = new SettingKey<>("live_player_traffic_monitor_config_new", "播放器耗流检测,新处理", new C906880Zb9(), new C906880Zb9());
        PLAYER_ON_BACKGROUND_OPTIMIZE = new SettingKey<>("player_on_background_optimize", "优化APP退后台的时候player拉流行为", bool, bool);
        LIVE_ENABLE_NAVIGATE_DOUYIN_SDK_PROFILE_PAGE = new SettingKey<>("live_enable_navigate_douyin_sdk_profile_page", "是否跳转到小视频sdk个人主页", bool2, bool);
        UPLOAD_JSB_START_GALLERY_ACTIVITY_WITHOUT_PERMISSION = new SettingKey<>("upload_jsb_start_gallery_activity_without_permission", "upload这个jsb是否在传图片的时候不要请求权限", bool, bool);
        LIVE_VS_LIVE_ENABLE_PLAY_BACK = new SettingKey<>("live_vs_support_seek", "节目直播是否支持实时回看进度条；直播首播是否支持高光打点、节目单回看", bool, bool);
        LIVE_UPLOAD_CUSTOM_LED_SELECTED_MAX_SIZE = new SettingKey<>("live_get_picture_max_size", "Get Picture JSB 图片最大尺寸(KB)", 8192, 8192);
        LIVE_UPLOAD_CUSTOM_LED_MAX_CACHE_FILE_COUNT = new SettingKey<>("live_upload_led_stage_max_cache_file_count", "自定LED舞台礼物裁剪完后临时图片缓存数量", 10, 10);
        LIVE_LYNX_MAPPING = new SettingKey<>("live_lynx_mapping", "lynx礼物map到本地ip", "", "");
        LIVE_MOCK_LOW_MEMORY_ON_LOAD_TABS = new SettingKey<>("live_mock_low_memory_on_load_tabs", "模拟系统触发低内存回收不可见tabs", bool2, bool2);
        LIVE_MOCK_BALANCE_COUPON_PARAM = new SettingKey<>("live_mock_balance_coupon_param", "模拟余额兑换券进房参数", bool2, bool2);
        LIVE_MOCK_FULL_REFUND_COUPON_PARAM = new SettingKey<>("live_mock_full_refund_coupon_param", "模拟全返券进房参数", "", "");
        LIVE_ENABLE_SHARE_PUBLIC_SCREEN_MESSAGE = new SettingKey<>("live_enable_share_public_screen_message", "启用分享后公屏消息", bool, bool);
        PIP_MODE_HANDNAVI_ENABLE = new SettingKey<>("pip_mode_handnavi_enable", "手势导航是否允许画中画模式", bool2, bool2);
        PIP_MODE_BRAND_LIST = new SettingKey<>("pip_mode_brand_list", "手势导航不支持画中画模式的品牌", new ArrayList(), new ArrayList());
        LIVE_REAL_TIME_SIGNAL_CONFIG_SETTING_KEY = new SettingKey<>("live_real_time_signal_config_setting", "实时信号配置", new C19784312Mc(), new C19784312Mc());
        VS_ROOM_DRAWER_CONFIG = new SettingKey<>("live_vs_room_drawer_config", "VS直播间Drawer异化能力", new VSRoomDrawerConfig(), new VSRoomDrawerConfig());
        LIVE_WINDOW_DEGRADE_S = new SettingKey<>("live_window_degrade_s", "弹出页面降级配置", new C026G(), new C026G());
        LIVE_UG_COUPON_NEW_DIALOG_CONFIG = new SettingKey<>("ug_coupon_new_window_show_frequency_config", "商业化一分购弹窗配置", new Object() { // from class: X.17rm

            @SerializedName("ug_coupon_new_window_show_range_days")
            public int LIZ = 3;

            @SerializedName("ug_coupon_new_window_show_count_in_range_days")
            public int LIZIZ = 1;
        }, new Object() { // from class: X.17rm

            @SerializedName("ug_coupon_new_window_show_range_days")
            public int LIZ = 3;

            @SerializedName("ug_coupon_new_window_show_count_in_range_days")
            public int LIZIZ = 1;
        });
        LIVE_ELDER_MODE_CONFIG = new SettingKey<>("live_elder_mode_config", "适老化", new LiveElderModeConfig(), new LiveElderModeConfig());
        LIVE_NEW_REMAIN_DIALOG_CONFIG = new SettingKey<>("live_new_remain_dialog_config", "saas挽留弹窗优化", new Object() { // from class: X.17rc

            @SerializedName("enable")
            public boolean LIZ;

            @SerializedName("popup_always")
            public boolean LJFF;

            @SerializedName("min_watch_time")
            public long LIZIZ = 60;

            @SerializedName("show_max_time_one_day")
            public int LIZJ = 3;

            @SerializedName("continuous_reject_count_one_week")
            public int LIZLLL = 3;

            @SerializedName("continuous_reject_count_never")
            public int LJ = 5;

            @SerializedName("feed_api_timeout")
            public long LJI = 1000;
        }, new Object() { // from class: X.17rc

            @SerializedName("enable")
            public boolean LIZ;

            @SerializedName("popup_always")
            public boolean LJFF;

            @SerializedName("min_watch_time")
            public long LIZIZ = 60;

            @SerializedName("show_max_time_one_day")
            public int LIZJ = 3;

            @SerializedName("continuous_reject_count_one_week")
            public int LIZLLL = 3;

            @SerializedName("continuous_reject_count_never")
            public int LJ = 5;

            @SerializedName("feed_api_timeout")
            public long LJI = 1000;
        });
        LIVE_PREVIEW_COMMON_BLOCK_DIALOG_ENABLE = new SettingKey<>("live_preview_common_block_dialog_enable", "开播页通用拦截弹窗", bool, bool);
        LIVE_PREVIEW_ENABLE_HEALTH_SCORE_CHECK = new SettingKey<>("live_preview_enable_health_score_check", "开播接口是否开启开播健康分校验", bool, bool);
        LIVE_PREVIEW_ENABLE_COMMON_BLOCK_CHECK = new SettingKey<>("live_preview_enable_common_clock_check", "开播接口是否开启通用弹窗拦截", bool, bool);
        LIVE_ENABLE_START_LIVE_EXIT_TASK_LISTEN = new SettingKey<>("live_enable_start_live_exit_task_listen", "监听exit_task jsEvent事件的端上兜底开关", bool, bool);
        LIVE_ENABLE_ABORT_BROADCAST_USER_INFO_WIDGET_PRELOAD_RESULT = new SettingKey<>("live_enable_abort_broadcast_user_info_widget_preload_result", "开播是否禁用LiveUserInfoWidget预加载结果", bool, bool);
        LIVE_OUTER_FLOAT_WINDOW_ENABLE_FOREGROUND_SERVICE = new SettingKey<>("live_outer_float_window_enable_foreground_service", "站外小窗是否使用前台服务", bool, bool);
        LIVE_PREVIEW_SHOULD_USE_CONFIGURABLE_LABEL = new SettingKey<>("live_saas_preview_should_use_configurable_label", "预览流卡片使用新版直播标签", bool2, bool2);
        LIVE_PREVIEW_SHOULD_USE_CONFIGURABLE_GUIDE = new SettingKey<>("live_saas_preview_should_use_configurable_guide", "预览流卡片使用新版进房引导样式", bool2, bool2);
        LIVE_DESKTOP_WIDGET_CONFIG = new SettingKey<>("live_desktop_widget_config", "桌面关注widget配置", new Object() { // from class: X.02zY

            @SerializedName("enable")
            public boolean LIZ;

            @SerializedName("guide_popup_watch_time_threshold")
            public long LIZIZ = 600;

            @SerializedName("guide_popup_frequency")
            public long LIZJ = 7;

            @SerializedName("desktop_widget_enter_patterns")
            public List<String> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf("click_desktop_widget+live_cover");
        }, new Object() { // from class: X.02zY

            @SerializedName("enable")
            public boolean LIZ;

            @SerializedName("guide_popup_watch_time_threshold")
            public long LIZIZ = 600;

            @SerializedName("guide_popup_frequency")
            public long LIZJ = 7;

            @SerializedName("desktop_widget_enter_patterns")
            public List<String> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf("click_desktop_widget+live_cover");
        });
        LIVE_PREVIEW_DURATION_SUPPORT_PAUSE = new SettingKey<>("live_preview_duration_support_pause", "预览流组件计时是否使用支持pause版本的数据", bool, bool);
        LIVE_PREVIEW_PULL_USE_STREAM_DATA = new SettingKey<>("live_preview_pull_use_stream_data", "预览流使用stream_data拉流", bool2, bool2);
        LIVE_NETWORK_INTERCEPTOR_OPT = new SettingKey<>("live_network_interceptor_opt", "使用SsRetrofitClient", bool2, bool2);
        LIVE_ANNIE_CARD_FIT_SYSTEM_WINDOW_OPT = new SettingKey<>("live_annie_card_fit_system_window_opt", "AnnieCard多次measure优化", bool2, bool2);
        LIVE_SAAS_COUPON_PRIORITY = new SettingKey<>("live_saas_coupon_priority", new TypeToken<Map<String, Integer>>() { // from class: X.0AqE
        }.getType(), new HashMap());
        LIVE_SCROLL_MONITOR_CONFIG = new SettingKey<>("live_scroll_monitor_config", "直播滑动场景性能采集配置", new C275860Akn(), new C275860Akn());
        LIVE_CPU_RATE_SAMPLE_OPT = new SettingKey<>("live_cpu_rate_sample_opt", "直播cpu频率采集优化(0: 关闭, 1：优化开启, 2：优化开启+分簇优化)", 0, 0);
        LIVE_WIDGET_MIGRATE_TETRIS_CONFIG = new SettingKey<>("live_widget_migrate_tetris_config", "widget迁移至tetris", new Object() { // from class: X.17rn

            @SerializedName("full_video_button_widget_load_by_tetris")
            public boolean LIZ;

            @SerializedName("common_popup_message_widget_load_by_tetris")
            public boolean LIZIZ;

            @SerializedName("live_room_notify_widget_load_by_tetris")
            public boolean LIZJ;

            @SerializedName("fans_rank_list_animation_widget_load_by_tetris")
            public boolean LIZLLL;

            @SerializedName("room_push_widget_load_by_tetris")
            public boolean LJ;

            @SerializedName("use_room_navigator_tetris")
            public boolean LJFF;

            @SerializedName("use_portrait_row_2nd_discovery_tetris")
            public boolean LJI;

            @SerializedName("load_guard_widget")
            public boolean LJII;

            @SerializedName("ceremony_prize_notice_widget_load_by_tetris")
            public boolean LJIIIIZZ;

            @SerializedName("ceremony_border_widget_load_by_tetris")
            public boolean LJIIIZ;

            @SerializedName("live_record_widget_load_by_tetris")
            public boolean LJIIJ;

            @SerializedName("live_room_top_container_widget_load_by_tetris")
            public boolean LJIIJJI;

            @SerializedName("rapid_live_task_widget_load_by_tetris")
            public boolean LJIIL;

            @SerializedName("bottom_right_retain_consult_widget_load_by_tetris")
            public boolean LJIILIIL;
        }, new Object() { // from class: X.17rn

            @SerializedName("full_video_button_widget_load_by_tetris")
            public boolean LIZ;

            @SerializedName("common_popup_message_widget_load_by_tetris")
            public boolean LIZIZ;

            @SerializedName("live_room_notify_widget_load_by_tetris")
            public boolean LIZJ;

            @SerializedName("fans_rank_list_animation_widget_load_by_tetris")
            public boolean LIZLLL;

            @SerializedName("room_push_widget_load_by_tetris")
            public boolean LJ;

            @SerializedName("use_room_navigator_tetris")
            public boolean LJFF;

            @SerializedName("use_portrait_row_2nd_discovery_tetris")
            public boolean LJI;

            @SerializedName("load_guard_widget")
            public boolean LJII;

            @SerializedName("ceremony_prize_notice_widget_load_by_tetris")
            public boolean LJIIIIZZ;

            @SerializedName("ceremony_border_widget_load_by_tetris")
            public boolean LJIIIZ;

            @SerializedName("live_record_widget_load_by_tetris")
            public boolean LJIIJ;

            @SerializedName("live_room_top_container_widget_load_by_tetris")
            public boolean LJIIJJI;

            @SerializedName("rapid_live_task_widget_load_by_tetris")
            public boolean LJIIL;

            @SerializedName("bottom_right_retain_consult_widget_load_by_tetris")
            public boolean LJIILIIL;
        });
        LIVE_PRIORITY_LAYOUT_CAN_SCROLL = new SettingKey<>("live_priority_layout_can_scroll", "优先级layout支持滑动", bool, bool);
        MIC_ROOM_FOLLOW_ENHANCE = new SettingKey<>("live_mseq_show_programme_enable", "麦序房关注增强", bool2, bool2);
        LIVE_PRIORITY_CREATE_SCROLL_BY_LAYOUT = new SettingKey<>("live_priority_create_scroll_by_layout", "scollerview通过layout创建", bool, bool);
        LIVE_PALYER_PERFORMANCE_CONFIG = new SettingKey<>("live_player_performance_config", "播放器性能配置", new C0ZYY(), new C0ZYY());
        LIVE_COMPONENT_LOAD_PRIORITY_SAAS_CONFIG = new SettingKey<>("live_component_load_priority_saas_config", "组件加载优先级功能开关", new Object() { // from class: X.17rh

            @SerializedName("enable")
            public boolean LIZ;
        }, new Object() { // from class: X.17rh

            @SerializedName("enable")
            public boolean LIZ;
        });
        LIVE_PROFILE_XIGUA_USER_ID_COVER_WHEN_ZERO = new SettingKey<>("live_profile_xigua_user_id_cover_when_zero", "下发的西瓜userid是0的时候是否覆盖，默认不覆盖", bool2, bool2);
        LIVE_ENABLE_COMMON_TEST_PANEL = new SettingKey<>("live_enable_test_panel", "直播测试面板开关", bool2, bool2);
        LIVE_WIDGET_PRIORITY_CONFIG = new SettingKey<>("live_widget_priority_config", "widget优先级配置", new C277970AoC(), new C277970AoC());
        LIVE_CLEAR_SCREEN_LEAK_OPT = new SettingKey<>("live_clear_screen_leak_opt", "清屏内存泄露优化开关", bool, bool);
        LIVE_EXPLAIN_CARD_DURATION_FIX = new SettingKey<>("live_explain_card_duration_fix", "讲解卡耗时统计修复", bool2, bool2);
        LIVE_TOOLBAR_LOADED_FIX = new SettingKey<>("live_toolbar_loaded_fix", "Toolbar加载完毕但未通知到电商fix", bool2, bool2);
        LIVE_ENABLE_WIDGET_MONITOR = new SettingKey<>("live_enable_widget_service", "widget加载监控", bool2, bool2);
        LIVE_ENABLE_BACK_HOST_ACTIVITY = new SettingKey<>("live_enable_back_host_activity", "返回宿主Activity", bool, bool);
    }
}
