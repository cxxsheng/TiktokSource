package com.bytedance.android.live.core.monitor;

import X.C1141504Ru;
import X.C1925007Zd;
import X.C2386251IMq;
import X.C2386261IMr;
import X.C2386271IMs;
import X.C442650HHg;
import X.C468020IGv;
import X.C915000ZoF;
import X.C930600aDP;
import X.C944570aZw;
import X.C944580aZx;
import X.C944600aZz;
import X.C944610aa0;
import X.C944660aa5;
import X.InterfaceC944590aZy;
import android.content.SharedPreferences;
import android.os.Debug;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.IOOMCallback;
import com.bytedance.crash.Npth;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class NewBroadcastMonitor {
    public static InterfaceC944590aZy LIZIZ;
    public static C944570aZw LJII;
    public static C944580aZx LJIIIIZZ;
    public static final Boolean LIZ = C944600aZz.LIZ.getValue();
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static String LJ = "";
    public static final Map<String, String> LJFF = new LinkedHashMap();
    public static final Map<String, String> LJI = new LinkedHashMap();
    public static final ConcurrentHashMap<String, Long> LJIIIZ = new ConcurrentHashMap<>();
    public static final Map<String, String> LJIIJ = new LinkedHashMap();

    @Target(allowedTargets = {AnnotationTarget.PROPERTY})
    @Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes49.dex */
    public @interface BUSINESSTYPE {
        public static final C2386251IMq Companion = new Object() { // from class: X.1IMq
        };

        String type();
    }

    @Target(allowedTargets = {AnnotationTarget.PROPERTY})
    @Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes49.dex */
    public @interface GROUP {
        public static final C2386261IMr Companion = new Object() { // from class: X.1IMr
        };

        String group();
    }

    /* loaded from: classes25.dex */
    public @interface SERVICE {
        public static final String ANCHOR_MULTICAMERA_SUBBROADCAST_ONCREATE = "ttlive_anchor_multicamera_subbroadcast_oncreate";
        public static final String ANCHOR_MULTICAMERA_SUBBROADCAST_RTC_CLOSE = "ttlive_anchor_multicamera_subbroadcast_rtc_close";
        public static final String ANCHOR_MULTICAMERA_SUBBROADCAST_RTC_JOIN = "ttlive_anchor_multicamera_subbroadcast_rtc_join";
        public static final String ANCHOR_SET_EXPOSURE = "ttlive_anchor_set_exposure";
        public static final C944610aa0 Companion = C944610aa0.LIZ;
        public static final String SERVICE_ANCHOR_ADJUST_STICKER_TAG_VALUE = "ttlive_anchor_adjust_sticker_tag_value";
        public static final String SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_AUDIENCE_CLOSE = "ttlive_anchor_prefix_announcement_audience_close";
        public static final String SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_AUTO_PUBLISH_STATUS = "ttlive_anchor_prefix_announcement_auto_publish";
        public static final String SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_HIDE = "ttlive_anchor_prefix_announcement_hide";
        public static final String SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_PUBLISH_STATUS = "ttlive_anchor_prefix_announcement_publish";
        public static final String SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_SHOW = "ttlive_anchor_prefix_announcement_show";
        public static final String SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_UN_PUBLISH_STATUS = "ttlive_anchor_prefix_announcement_unpublish";
        public static final String SERVICE_ANCHOR_BEAUTY_EFFECT_STATUS = "ttlive_anchor_beauty_effect_status";
        public static final String SERVICE_ANCHOR_BIZ_PANEL_DATA_EVENT = "service_anchor_biz_panel_data_event";
        public static final String SERVICE_ANCHOR_BIZ_PANEL_MERGE_EVENT = "service_anchor_biz_panel_merge_event";
        public static final String SERVICE_ANCHOR_BIZ_PANEL_OPERATE_EVENT = "service_anchor_biz_panel_operate_event";
        public static final String SERVICE_ANCHOR_BIZ_PANEL_UI_EVENT = "service_anchor_biz_panel_ui_event";
        public static final String SERVICE_ANCHOR_BLOCK_BACKPRESS_WITH_ROOM_CREATING = "ttlive_anchor_block_backpress_with_room_creating";
        public static final String SERVICE_ANCHOR_BLOCK_INFO = "ttlive_anchor_block_info";
        public static final String SERVICE_ANCHOR_BODY_BEAUTY_EFFECT_STATUS = "ttlive_anchor_body_beauty_effect_status";
        public static final String SERVICE_ANCHOR_CANCEL_EDUCATION = "ttlive_anchor_prefix_cancel_education";
        public static final String SERVICE_ANCHOR_CHANGE_BITRATE_DEGRADE_RATIO = "ttlive_anchor_prefix_change_bitrate_degrade_ratio";
        public static final String SERVICE_ANCHOR_CHANGE_VIDEO_BITRATE = "ttlive_anchor_prefix_change_video_bitrate";
        public static final String SERVICE_ANCHOR_CHANGE_VIDEO_FPS = "ttlive_anchor_prefix_change_video_fps";
        public static final String SERVICE_ANCHOR_CLARITY_CHANGE = "ttlive_anchor_clarity_change";
        public static final String SERVICE_ANCHOR_CRASH_LOG = "ttlive_anchor_crash_info";
        public static final String SERVICE_ANCHOR_CURRENT_EXISTED_DECORATIONS = "ttlive_anchor_current_existed_decorations";
        public static final String SERVICE_ANCHOR_DELETE_STICKER = "ttlive_anchor_delete_sticker";
        public static final String SERVICE_ANCHOR_EXIT_LOG = "ttlive_anchor_exit_info";
        public static final String SERVICE_ANCHOR_FETCH_STICKER_FAIL = "ttlive_anchor_prefix_fetch_sticker_fail";
        public static final String SERVICE_ANCHOR_GET_CAMPAIGN_STICKER = "ttlive_anchor_prefix_get_campaign_sticker";
        public static final String SERVICE_ANCHOR_GET_FAVORITE_STICKER = "ttlive_anchor_prefix_get_favorite_sticker";
        public static final String SERVICE_ANCHOR_GET_RECOMMEND_STICKER = "ttlive_anchor_prefix_get_recommend_sticker";
        public static final String SERVICE_ANCHOR_GIFT_EVENT_CHANNEL_STATUS_CHANGE = "ttlive_anchor_prefix_gift_event_channel_status_change";
        public static final String SERVICE_ANCHOR_GIFT_MENU_STICKER_RENDER = "ttlive_anchor_prefix_gift_menu_sticker_render";
        public static final String SERVICE_ANCHOR_GUIDE_TOOLBAR_ADD_ITEM = "ttlive_anchor_guide_toolbar_add_item";
        public static final String SERVICE_ANCHOR_GUIDE_TOOLBAR_CLICK = "ttlive_anchor_guide_toolbar_click";
        public static final String SERVICE_ANCHOR_GUIDE_TOOLBAR_CONFIG = "ttlive_anchor_guide_toolbar_config";
        public static final String SERVICE_ANCHOR_GUIDE_TOOLBAR_EXCLUDE_ITEM = "ttlive_anchor_prefix_guide_toolbar_exclude_item";
        public static final String SERVICE_ANCHOR_GUIDE_TOOLBAR_FORCE_DELETE = "ttlive_anchor_prefix_guide_toolbar_force_delete";
        public static final String SERVICE_ANCHOR_GUIDE_TOOLBAR_REMOVE_ITEM = "ttlive_anchor_guide_toolbar_remove_item";
        public static final String SERVICE_ANCHOR_GUIDE_TOOLBAR_SHOW = "ttlive_anchor_prefix_guide_toolbar_show";
        public static final String SERVICE_ANCHOR_MUTEX_EFFECT = "ttlive_anchor_mutex_effect";
        public static final String SERVICE_ANCHOR_MV_BIND_STICKER_APPLY = "ttlive_anchor_prefix_mv_bind_sticker_apply";
        public static final String SERVICE_ANCHOR_MV_BIND_STICKER_REMOVE = "ttlive_anchor_prefix_mv_bind_sticker_remove";
        public static final String SERVICE_ANCHOR_NO_BEAUTIFY_STATUS = "ttlive_anchor_no_beautify_effect_status";
        public static final String SERVICE_ANCHOR_OOM_LOG = "ttlive_anchor_oom_info";
        public static final String SERVICE_ANCHOR_OPEN_STICKER_DIALOG_JSB = "ttlive_anchor_prefix_open_sticker_dialog_by_jsb";
        public static final String SERVICE_ANCHOR_OPEN_STICKER_DIALOG_SCHEMA = "ttlive_anchor_prefix_open_sticker_dialog_by_schema";
        public static final String SERVICE_ANCHOR_PERMEATE_STICKER = "ttlive_anchor_prefix_permeate_sticker";
        public static final String SERVICE_ANCHOR_PREVIEW_BEAUTY_FAST_RESTORE = "ttlive_anchor_prefix_preview_beauty_fast_restore";
        public static final String SERVICE_ANCHOR_REAL_START_IN_ROOM = "ttlive_anchor_real_start_in_room";
        public static final String SERVICE_ANCHOR_REBUILD = "ttlive_anchor_prefix_rebuild";
        public static final String SERVICE_ANCHOR_REBUILD_RESULT = "ttlive_anchor_prefix_rebuild_result";
        public static final String SERVICE_ANCHOR_RENDER_EFFECT = "ttlive_anchor_render_effect";
        public static final String SERVICE_ANCHOR_SELECT_EFFECT = "ttlive_anchor_select_effect";
        public static final String SERVICE_ANCHOR_SELECT_STICKER = "ttlive_anchor_select_sticker";
        public static final String SERVICE_ANCHOR_SEND_EFFECT_MSG = "ttlive_anchor_prefix_send_effect_msg";
        public static final String SERVICE_ANCHOR_SHOW_BROADCAST_STREAM_FRAGMENT = "ttlive_anchor_show_broadcast_stream_fragment";
        public static final String SERVICE_ANCHOR_SHOW_SUB_BROADCAST_STREAM_FRAGMENT = "ttlive_anchor_show_sub_broadcast_stream_fragment";
        public static final String SERVICE_ANCHOR_START_LIVE_RESTORE_EFFECT = "ttlive_anchor_prefix_start_live_restore_effect";
        public static final String SERVICE_ANCHOR_STICKER_EVENT = "ttlive_anchor_sticker_event";
        public static final String SERVICE_ANCHOR_STICKER_PANEL_EVENT = "ttlive_anchor_sticker_panel_event";
        public static final String SERVICE_ANCHOR_STICKER_PREVIEW_DOWNGRADE = "ttlive_anchor_sticker_preview_downgrade";
        public static final String SERVICE_ANCHOR_STICKER_PREVIEW_START = "ttlive_anchor_sticker_preview_start";
        public static final String SERVICE_ANCHOR_STICKER_SET = "ttlive_anchor_sticker_set";
        public static final String SERVICE_ANCHOR_STICKER_TRY_OUT_PARAMS = "ttlive_anchor_prefix_sticker_try_out_params";
        public static final String SERVICE_ANCHOR_UNSELECT_EFFECT = "ttlive_anchor_unselect_effect";
        public static final String SERVICE_AUDIO_CAPTURE_CHANGE = "ttlive_audio_capture_change";
        public static final String SERVICE_AUDIT_STICKER_TEXT_CONTENT = "ttlive_audit_text_content";
        public static final String SERVICE_AUDIT_STICKER_TEXT_CONTENT_HUMAN = "ttlive_audit_sticker_text_content_human";
        public static final String SERVICE_AUDIT_STICKER_TEXT_CONTENT_MACHINE = "ttlive_audit_sticker_text_content_machine";
        public static final String SERVICE_CAMERA_CLICK_EXPOSURE = "ttlive_camera_click_exposure";
        public static final String SERVICE_CAMERA_CLOSE = "ttlive_camera_close";
        public static final String SERVICE_CAMERA_ERROR = "ttlive_camera_error";
        public static final String SERVICE_CAMERA_OPEN = "ttlive_camera_open";
        public static final String SERVICE_CAMERA_START_ZOOM = "ttlive_camera_start_zoom";
        public static final String SERVICE_CAMERA_WATCHDOG_LOG = "ttlive_anchor_camera_watchdog_log";
        public static final String SERVICE_CAST_MINIMIZE = "ttlive_anchor_prefix_cast_minimize";
        public static final String SERVICE_CAST_RESUME = "ttlive_anchor_prefix_cast_resume";
        public static final String SERVICE_CAST_START = "ttlive_anchor_prefix_cast_start";
        public static final String SERVICE_CAST_START_ERROR = "ttlive_anchor_prefix_cast_start_error";
        public static final String SERVICE_CAST_START_SUCCESS = "ttlive_anchor_prefix_cast_start_success";
        public static final String SERVICE_CAST_STOP = "ttlive_anchor_prefix_cast_stop";
        public static final String SERVICE_CDN_FETCH_SPEED_TEST_INFO = "ttlive_anchor_prefix_fetch_speed_test_info";
        public static final String SERVICE_CDN_SPEED_TEST_RESULT = "ttlive_anchor_prefix_cdn_speed_test_result";
        public static final String SERVICE_CHANGE_EFFECT_FAVORITE = "ttlive_change_effect_favorite";
        public static final String SERVICE_CHANGE_LIVE_MODE = "ttlive_anchor_profix_change_live_mode";
        public static final String SERVICE_CLICK_OPEN_LIVE_FAILED = "ttlive_click_open_live_failed";
        public static final String SERVICE_CLICK_REPLACE_COVER = "ttlive_click_replace_cover";
        public static final String SERVICE_CLOSE_ROOM_FAILED = "ttlive_anchor_real_close_room_fail";
        public static final String SERVICE_CLOSE_ROOM_REASON = "ttlive_anchor_close_room_reason";
        public static final String SERVICE_CONTINUE_DIALOG_CONFIRM = "ttlive_anchor_prefix_continue_dialog_confirm";
        public static final String SERVICE_CONTINUE_DIALOG_SHOW = "ttlive_anchor_prefix_restart_live";
        public static final String SERVICE_CREATE_ROOM_DURATION = "ttlive_live_success_total_time";
        public static final String SERVICE_DELAY_SEND_START_EVENT = "ttlive_delay_send_start_event";
        public static final String SERVICE_ENTER_BACKGROUND = "ttlive_anchor_enter_background";
        public static final String SERVICE_ENTER_FOREGROUND = "ttlive_anchor_enter_foreground";
        public static final String SERVICE_FETCH_BARRAGE_SETTING = "ttlive_fetch_barrage_setting";
        public static final String SERVICE_FETCH_CREATE_ROOM = "ttlive_fetch_create_room";
        public static final String SERVICE_FETCH_DECORATION_LIST = "ttlive_fetch_decoration_list";
        public static final String SERVICE_FETCH_EFFECT_LIST = "ttlive_fetch_effect_list_new";
        public static final String SERVICE_FETCH_EFFECT_LIST_BY_CATEGORY = "ttlive_anchor_fetch_effect_list_by_category";
        public static final String SERVICE_FETCH_EFFECT_PANEL = "ttlive_anchor_fetch_effect_panel_info";
        public static final String SERVICE_FETCH_PREVIEW_CREATE_INFO = "ttlive_fetch_preview_room_create_info";
        public static final String SERVICE_FETCH_PREVIEW_PRE_CREATE_INFO = "ttlive_fetch_preview_pre_room_create_info";
        public static final String SERVICE_FETCH_PREVIEW_USER_PERMISSION = "ttlive_fetch_preview_user_permission";
        public static final String SERVICE_FETCH_ROOM_CONTINUE = "ttlive_fetch_room_continue";
        public static final String SERVICE_FETCH_ROOM_MEMBER_COUNT_LIMIT_LIST = "ttlive_anchor_fetch_room_member_count_limit_list";
        public static final String SERVICE_FETCH_VISIBLE_LIST = "ttlive_anchor_prefix_fetch_visible_list";
        public static final String SERVICE_FRAGMENT_DESTROY = "ttlive_anchor_prefix_view_destroy";
        public static final String SERVICE_FRAGMENT_PAUSE = "ttlive_anchor_view_disappear";
        public static final String SERVICE_FRAGMENT_RESUME = "ttlive_anchor_view_appear";
        public static final String SERVICE_GET_APP_EXIT_INFO_ERROR = "ttlive_anchor_prefix_exit_info_error";
        public static final String SERVICE_GET_COVER_IMAGE = "ttlive_get_cover_image";
        public static final String SERVICE_GET_REAL_EXIT_INFO_ERROR = "ttlive_anchor_prefix_real_exit_info_error";
        public static final String SERVICE_GUIDE_LIVE_SUBTYPE = "ttlive_anchor_prefix_guide_live_subType";
        public static final String SERVICE_GUILD_LOCATION = "ttlive_guide_location";
        public static final String SERVICE_INTERACTION_CREATE = "ttlive_interaction_create";
        public static final String SERVICE_INTERACTION_PAUSE = "ttlive_interaction_fragment_pause";
        public static final String SERVICE_INTERACTION_RESUME = "ttlive_interaction_fragment_resume";
        public static final String SERVICE_LIVE_BROADCAST_ACTIVITY_CREATE = "ttlive_anchor_view_did_load";
        public static final String SERVICE_LIVE_STREAM_NETWORK_STATUS = "ttlive_on_live_stream_network_status_changed";
        public static final String SERVICE_LIVE_SUB_BROADCAST_ACTIVITY_CREATE = "ttlive_sub_anchor_view_did_load";
        public static final String SERVICE_MERGE_EFFECT = "ttlive_anchor_prefix_effect_merge";
        public static final String SERVICE_MERGE_NETWORK = "ttlive_anchor_prefix_network_merge";
        public static final String SERVICE_MERGE_SO = "ttlive_anchor_prefix_live_core_so_load_status_merge";
        public static final String SERVICE_MERGE_TOOLBAR = "ttlive_anchor_prefix_toolbar_merge";
        public static final String SERVICE_ON_HANDLE_UPDATE_ROOM_STATUS = "ttlive_on_handle_update_room_status";
        public static final String SERVICE_ON_LIVE_CORE_SO_LOAD_STATUS = "ttlive_live_core_so_load_status";
        public static final String SERVICE_ON_LIVE_MODE_CHANGE = "ttlive_on_live_mode_change";
        public static final String SERVICE_ON_LIVE_STREAM_NETWORK_LOW = "ttlive_on_live_stream_network_low";
        public static final String SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM = "ttlive_close_live_manual";
        public static final String SERVICE_ON_START_LIVE_BTN_CLICK = "ttlive_click_open_live";
        public static final String SERVICE_ON_START_LIVE_MODE_NOT_MATCH = "ttlive_anchor_prefix_live_mode_not_match";
        public static final String SERVICE_ON_START_LIVE_STREAM = "ttlive_start_live_stream";
        public static final String SERVICE_ON_STOP_LIVE_STREAM = "ttlive_stop_live_stream";
        public static final String SERVICE_PAGE_DESTROY = "ttlive_anchor_prefix_page_destroy";
        public static final String SERVICE_PAGE_DISMISS = "ttlive_anchor_prefix_page_dismiss";
        public static final String SERVICE_PAGE_SHOW = "ttlive_anchor_prefix_page_show";
        public static final String SERVICE_PAUSE_LIVE_STREAM = "ttlive_pause_live";
        public static final String SERVICE_PAUSE_LIVE_STREAM_MANAGER = "ttlive_pause_live_stream_manager";
        public static final String SERVICE_PERMISSION_CHECK = "ttlive_anchor_prefix_permission_check";
        public static final String SERVICE_PING_ANCHOR_FAILED = "ttlive_anchor_close_room_fail";
        public static final String SERVICE_PREVIEW_CHANGE_SIZE_AND_LOCATION = "ttlive_anchor_prefix_preview_change_size_and_location";
        public static final String SERVICE_PREVIEW_SET_DISPLAY = "ttlive_anchor_prefix_preview_set_display";
        public static final String SERVICE_PREVIEW_UPDATE_PIPELINE = "ttlive_anchor_prefix_preview_update_pipeline";
        public static final String SERVICE_PUSH_STREAM_FIRST_STREAM = "ttlive_push_first_frame";
        public static final String SERVICE_REALTIME_PANEL_DATA_MSG = "ttlive_anchor_prefix_status_center_handle_panel_data";
        public static final String SERVICE_REALTIME_SUGGEST_MSG = "ttlive_anchor_prefix_status_center_handle_suggest";
        public static final String SERVICE_RECEIVE_BLOCK_MSG = "ttlive_receive_block_msg";
        public static final String SERVICE_REPLACE_COVER_METHOD = "ttlive_replace_cover_method";
        public static final String SERVICE_RESTART_MULTIPROCESS_START = "ttlive_restart_multiprocess_start";
        public static final String SERVICE_RESTART_MULTIPROCESS_SUCCESS = "ttlive_restart_multiprocess_success";
        public static final String SERVICE_RESUME_LIVE_STREAM = "ttlive_resume_live";
        public static final String SERVICE_REVIEW_EDUCATION_MSG = "ttlive_anchor_prefix_education_msg";
        public static final String SERVICE_ROOM_MEMBER_COUNT_LIMIT_UPDATE = "ttlive_anchor_room_member_count_limit_update";
        public static final String SERVICE_SEND_START_EVENT = "ttlive_send_start_event";
        public static final String SERVICE_START_AUDIO_CAPTURE = "ttlive_start_audio_capture";
        public static final String SERVICE_START_LIVE_FRAGMENT_CREATE = "ttlive_anchor_guide_view_load";
        public static final String SERVICE_START_LIVE_FRAGMENT_PAUSE = "ttlive_anchor_guide_view_disappear";
        public static final String SERVICE_START_LIVE_FRAGMENT_RESUME = "ttlive_anchor_guide_view_appear";
        public static final String SERVICE_START_PUSH_STREAM_DURATION = "ttlive_push_first_success_time";
        public static final String SERVICE_START_TRACE = "ttlive_start_trace";
        public static final String SERVICE_START_VIDEO_CAPTURE = "ttlive_start_video_capture";
        public static final String SERVICE_STATUS_PANEL_BIZ_MSG = "ttlive_anchor_prefix_status_center_publish_biz_message";
        public static final String SERVICE_STATUS_PANEL_ENTRANCE_CLICK = "ttlive_anchor_prefix_status_center_entrance_click";
        public static final String SERVICE_STATUS_PANEL_REQUEST_DATA = "ttlive_anchor_prefix_status_center_request";
        public static final String SERVICE_STATUS_PANEL_SELECT = "ttlive_anchor_prefix_status_center_tab_select";
        public static final String SERVICE_STOP_AUDIO_CAPTURE = "ttlive_stop_audio_capture";
        public static final String SERVICE_STOP_VIDEO_CAPTURE = "ttlive_stop_video_capture";
        public static final String SERVICE_STREAM_ON_ERROR_CODE = "ttlive_push_stream_error";
        public static final String SERVICE_STREAM_ON_INFO_CODE = "ttlive_stream_info_code";
        public static final String SERVICE_STREAM_STATE_AFTER_INTERACTION_SHOW = "ttlive_anchor_prefix_state_after_interaction_show";
        public static final String SERVICE_STREAM_STATE_CHANGE = "ttlive_push_stream_state_change";
        public static final String SERVICE_SUB_ENTER_BACKGROUND = "ttlive_sub_anchor_enter_background";
        public static final String SERVICE_SUB_ENTER_FOREGROUND = "ttlive_sub_anchor_enter_foreground";
        public static final String SERVICE_SUB_FRAGMENT_DESTROY = "ttlive_anchor_sub_prefix_view_destroy";
        public static final String SERVICE_SUB_FRAGMENT_PAUSE = "ttlive_sub_anchor_view_disappear";
        public static final String SERVICE_SUB_FRAGMENT_RESUME = "ttlive_sub_anchor_view_appear";
        public static final String SERVICE_UPDATE_CREATE_INFO = "ttlive_anchor_prefix_update_create_info";
        public static final String SERVICE_UPLOAD_COVER_RESULT = "ttlive_upload_cover_result";
        public static final String SERVICE_VIDEO_CAPTURE_CHANGE = "ttlive_video_capture_change";
        public static final String SERVICE_VIDEO_FLOAT_WINDOW_CHANGE = "ttlive_video_float_window_change";
        public static final String SERVICE_VIDEO_FLOAT_WINDOW_ERROR = "ttlive_video_float_window_error";
        public static final String SERVICE_VIDEO_FLOAT_WINDOW_HIDE = "ttlive_video_float_window_hide";
        public static final String SERVICE_VIDEO_PROBE = "ttlive_anchor_prefix_video_probe";
        public static final String SERVICE_VISIBLE_MODIFY_SELECT_RANGE = "ttlive_anchor_prefix_visible_modify_select_range";
        public static final String TTLIVE_ANCHOR_PREFIX_FETCH_RELATIONSHIP_LIST = "ttlive_anchor_prefix_fetch_relationship_list";
        public static final String TTLIVE_ANCHOR_PREFIX_GET_LINK_OBJ_STICKERS = "ttlive_anchor_prefix_get_link_obj_stickers";
        public static final String TTLIVE_ANCHOR_PREFIX_UPDATE_LINK_OBJ_STICKERS = "ttlive_anchor_prefix_update_link_obj_stickers";
    }

    @Target(allowedTargets = {AnnotationTarget.PROPERTY})
    @Retention(AnnotationRetention.RUNTIME)
    /* loaded from: classes49.dex */
    public @interface STAGE {
        public static final C2386271IMs Companion = new Object() { // from class: X.1IMs
        };

        String stage();
    }

    public static void LJIILL() {
        C930600aDP c930600aDPM6;
        String str;
        C944570aZw c944570aZw = LJII;
        CrashType crashType = CrashType.ALL;
        Npth.unregisterCrashCallback(c944570aZw, crashType);
        Npth.unregisterOOMCallback(LJIIIIZZ, crashType);
        InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
        if (interfaceC944590aZy != null && (c930600aDPM6 = interfaceC944590aZy.m6()) != null) {
            if (c930600aDPM6.LIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            ApmAgent.removePerfTag("anchor_top_flag", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LJII() throws IllegalAccessException, IllegalArgumentException {
        String userId;
        String strRelease;
        String userId2 = null;
        if (LJI.isEmpty()) {
            Field[] declaredFields = SERVICE.class.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                BUSINESSTYPE businesstype = (BUSINESSTYPE) field.getAnnotation(BUSINESSTYPE.class);
                if (businesstype != null) {
                    Object obj = field.get(SERVICE.Companion);
                    if ((obj instanceof String) && obj != null) {
                        LJI.put(obj, businesstype.type());
                    }
                }
            }
        }
        if (LJFF.isEmpty()) {
            Field[] declaredFields2 = SERVICE.class.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
            for (Field field2 : declaredFields2) {
                STAGE stage = (STAGE) field2.getAnnotation(STAGE.class);
                if (stage != null) {
                    Object obj2 = field2.get(SERVICE.Companion);
                    if ((obj2 instanceof String) && obj2 != null) {
                        LJFF.put(obj2, stage.stage());
                    }
                }
            }
        }
        if (LJIIJ.isEmpty()) {
            Field[] declaredFields3 = SERVICE.class.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields3, "getDeclaredFields(...)");
            for (Field field3 : declaredFields3) {
                GROUP group = (GROUP) field3.getAnnotation(GROUP.class);
                if (group != null) {
                    Object obj3 = field3.get(SERVICE.Companion);
                    if ((obj3 instanceof String) && obj3 != null) {
                        LJIIJ.put(obj3, group.group());
                    }
                }
            }
        }
        String str = new SimpleDateFormat("SSSssmmHHddMMyyyy", Locale.CHINA).format(Long.valueOf(System.currentTimeMillis()));
        InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
        if (interfaceC944590aZy != null) {
            userId2 = interfaceC944590aZy.getUserId();
        }
        if (TextUtils.isEmpty(userId2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append((int) (new Random().nextDouble() * 1000000000));
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            InterfaceC944590aZy interfaceC944590aZy2 = LIZIZ;
            if (interfaceC944590aZy2 == null || (userId = interfaceC944590aZy2.getUserId()) == null) {
                userId = "";
            }
            sb2.append(userId);
            strRelease = StringBuilderCache.release(sb2);
        }
        LIZLLL = strRelease;
        LJIIIZ(SERVICE.SERVICE_START_TRACE);
    }

    @JvmStatic
    public static final C944660aa5 LIZIZ(@SERVICE String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        return LIZJ(serviceName, null, null, null);
    }

    public static boolean LJIIIIZZ(String str) {
        if (!C1925007Zd.LIZ.getValue().booleanValue()) {
            return true;
        }
        return Intrinsics.areEqual(((LinkedHashMap) LJFF).get(str), "core");
    }

    @JvmStatic
    public static final String LJ(LiveMode liveMode) {
        if (liveMode == null) {
            return "unknown";
        }
        switch (C1141504Ru.LIZ[liveMode.ordinal()]) {
            case 1:
                return UGCMonitor.TYPE_VIDEO;
            case 2:
                return "audio";
            case 3:
                return "screenshot";
            case 4:
                return "third_party";
            case 5:
                return "media";
            case 6:
                return "acquaintance";
            case 7:
                return "offical_activity";
            default:
                return "unknown";
        }
    }

    @JvmStatic
    public static final void LJIIIZ(@SERVICE String serviceName) {
        Room roomK6;
        String string;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        C944660aa5 c944660aa5 = new C944660aa5(serviceName, LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944660aa5.LJIILIIL(0);
        LIZ(c944660aa5);
        InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
        if (interfaceC944590aZy != null && (roomK6 = interfaceC944590aZy.k6()) != null && (string = Long.valueOf(roomK6.getId()).toString()) != null) {
            c944660aa5.LJIIIIZZ(string, "room_id");
        }
        c944660aa5.LJFF = false;
        c944660aa5.LIZ().LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0aZw, com.bytedance.crash.ICrashCallback] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0aZx, com.bytedance.crash.IOOMCallback] */
    public static void LJIILJJIL(final LiveMode liveMode) {
        C930600aDP c930600aDPM6;
        String str;
        LJIIIZ.clear();
        C944570aZw c944570aZw = LJII;
        CrashType crashType = CrashType.ALL;
        Npth.unregisterCrashCallback(c944570aZw, crashType);
        Npth.unregisterOOMCallback(LJIIIIZZ, crashType);
        ?? r0 = new ICrashCallback() { // from class: X.0aZw
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType type, String str2, Thread thread) throws JSONException, IOException {
                long jLongValue;
                Intrinsics.checkNotNullParameter(type, "type");
                ConcurrentHashMap<String, Long> concurrentHashMap = NewBroadcastMonitor.LJIIIZ;
                Long l = concurrentHashMap.get(type.getName());
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (Math.abs(jCurrentTimeMillis - jLongValue) < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    return;
                }
                concurrentHashMap.put(type.getName(), Long.valueOf(jCurrentTimeMillis));
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_CRASH_LOG, null, liveMode, null);
                c944660aa5LIZJ.LJIILIIL(-999);
                if (str2 != null) {
                    c944660aa5LIZJ.LIZJ(type.getName());
                    c944660aa5LIZJ.LJIIIIZZ(str2, "crash");
                    c944660aa5LIZJ.LJIIIIZZ(type.getName(), "crash_type");
                }
                c944660aa5LIZJ.LIZ().LIZ();
                if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "too much memory", false, 2, (Object) null)) {
                    NewBroadcastMonitor.LJI(liveMode);
                }
            }
        };
        LJII = r0;
        Npth.registerCrashCallback(r0, crashType);
        ?? r02 = new IOOMCallback() { // from class: X.0aZx
            @Override // com.bytedance.crash.IOOMCallback
            public final void onCrash(CrashType type, Throwable th, Thread thread, long j) throws JSONException, IOException {
                Intrinsics.checkNotNullParameter(type, "type");
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_OOM_LOG, null, liveMode, null);
                c944660aa5LIZJ.LJIILIIL(-999);
                if (th != null) {
                    c944660aa5LIZJ.LJIIIIZZ(th.getMessage(), "crash");
                    c944660aa5LIZJ.LJIIIIZZ(type.getName(), "crash_type");
                }
                c944660aa5LIZJ.LIZ().LIZ();
                NewBroadcastMonitor.LJI(liveMode);
            }
        };
        LJIIIIZZ = r02;
        Npth.registerOOMCallback(r02);
        InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
        if (interfaceC944590aZy != null && (c930600aDPM6 = interfaceC944590aZy.m6()) != null) {
            if (c930600aDPM6.LIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            ApmAgent.addPerfTag("anchor_top_flag", str);
        }
    }

    public static int LJFF(Throwable th) {
        if (th == null) {
            return -999;
        }
        if (th instanceof CustomApiServerException) {
            return ((ApiException) th).getErrorCode();
        }
        if (th instanceof ApiServerException) {
            return ((ApiException) th).getErrorCode();
        }
        if (th instanceof ApiException) {
            ApiException apiException = (ApiException) th;
            if (apiException.getErrorCode() != 0) {
                return apiException.getErrorCode();
            }
            return -998;
        }
        if (th instanceof NetworkErrorException) {
            int i = ((NetworkErrorException) th).statusCode;
            if (i != 0) {
                return i;
            }
            return -997;
        }
        if (!(th instanceof NetworkNotAvailabeException)) {
            return -999;
        }
        return ((NetworkNotAvailabeException) th).getCronetInternalErrorCode();
    }

    public static void LIZ(C944660aa5 c944660aa5) {
        boolean z;
        Boolean boolValueOf;
        float deviceScore;
        String str;
        String string;
        Integer processId;
        C930600aDP c930600aDPM6;
        String str2;
        Object obj;
        String userId;
        String string2;
        Integer updateVersionCode;
        String deviceId;
        c944660aa5.LJIIIIZZ("ttlive_sdk", "tag");
        c944660aa5.LJIIIIZZ("android", "os");
        if (LIZJ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "";
        if (z) {
            InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
            if (interfaceC944590aZy == null || (deviceId = interfaceC944590aZy.getDeviceId()) == null) {
                deviceId = "";
            }
            LIZJ = deviceId;
        }
        if (LJ.length() == 0) {
            InterfaceC944590aZy interfaceC944590aZy2 = LIZIZ;
            if (interfaceC944590aZy2 == null || (updateVersionCode = interfaceC944590aZy2.getUpdateVersionCode()) == null || (string2 = updateVersionCode.toString()) == null) {
                string2 = "";
            }
            LJ = string2;
        }
        c944660aa5.LJIIIIZZ(LIZJ, "device_id");
        InterfaceC944590aZy interfaceC944590aZy3 = LIZIZ;
        if (interfaceC944590aZy3 != null && (userId = interfaceC944590aZy3.getUserId()) != null) {
            str3 = userId;
        }
        c944660aa5.LJIIIIZZ(str3, "user_id");
        c944660aa5.LJIIIIZZ(String.valueOf(C468020IGv.LIZ), "webcast_sdk_version");
        c944660aa5.LJIIIIZZ("new broadcast monitor", "monitor_by");
        c944660aa5.LJIIIIZZ(LIZLLL, "anchor_trace_uuid");
        InterfaceC944590aZy interfaceC944590aZy4 = LIZIZ;
        String appId = null;
        if (interfaceC944590aZy4 != null) {
            boolValueOf = Boolean.valueOf(interfaceC944590aZy4.p6());
        } else {
            boolValueOf = null;
        }
        c944660aa5.LJIIIIZZ(boolValueOf, "multi_camera_status");
        InterfaceC944590aZy interfaceC944590aZy5 = LIZIZ;
        if (interfaceC944590aZy5 != null) {
            deviceScore = interfaceC944590aZy5.getDeviceScore();
        } else {
            deviceScore = 0.0f;
        }
        String str4 = "0";
        if (deviceScore >= 8.0d) {
            str = ProfileManager.VERSION;
        } else if (deviceScore >= 6.0f) {
            str = "2";
        } else if (deviceScore <= 0.0f) {
            str = "0";
        } else {
            str = "3";
        }
        c944660aa5.LJIIIIZZ(str, "device_performance");
        InterfaceC944590aZy interfaceC944590aZy6 = LIZIZ;
        if (interfaceC944590aZy6 != null && (c930600aDPM6 = interfaceC944590aZy6.m6()) != null) {
            if (!c930600aDPM6.LIZ) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c944660aa5.LJ("anchor_top_flag", str2);
            if (!c930600aDPM6.LIZ) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            c944660aa5.LJIIIIZZ(obj, "anchor_top_flag");
        }
        if (LIZ.booleanValue()) {
            InterfaceC944590aZy interfaceC944590aZy7 = LIZIZ;
            if (interfaceC944590aZy7 != null && interfaceC944590aZy7.l6()) {
                str4 = ProfileManager.VERSION;
            }
            c944660aa5.LJ("isLiveEnd", str4);
            c944660aa5.LJIIIIZZ(str4, "isLiveEnd");
            InterfaceC944590aZy interfaceC944590aZy8 = LIZIZ;
            if (interfaceC944590aZy8 != null && (processId = interfaceC944590aZy8.getProcessId()) != null) {
                string = processId.toString();
            } else {
                string = null;
            }
            c944660aa5.LJ("processId", string);
            InterfaceC944590aZy interfaceC944590aZy9 = LIZIZ;
            if (interfaceC944590aZy9 != null) {
                appId = interfaceC944590aZy9.getAppId();
            }
            c944660aa5.LJ("appId", appId);
        }
    }

    public static void LJI(LiveMode liveMode) throws JSONException, IOException {
        boolean z;
        String str;
        String userId;
        Long lValueOf;
        int i;
        String str2;
        Long lValueOf2;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutLong;
        C930600aDP c930600aDPM6;
        Room roomK6;
        Room roomK62;
        Integer value = new SSettingKey<Integer>() { // from class: X.04Uo
        }.getValue();
        int iNextInt = kotlin.random.Random.Default.nextInt(1, 10);
        if (C915000ZoF.LIZ.getValue().LIZJ == 2) {
            z = true;
            str = "oom_npth";
        } else {
            z = false;
            str = "oom_debug";
        }
        if (iNextInt < value.intValue()) {
            String module = ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).getModule();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("module", module);
            jSONObject.put("update_version_code", LJ);
            jSONObject.put("dump_type", str);
            Pair[] pairArr = new Pair[8];
            InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
            Boolean boolValueOf = null;
            if (interfaceC944590aZy != null) {
                userId = interfaceC944590aZy.getUserId();
            } else {
                userId = null;
            }
            pairArr[0] = TuplesKt.to("anchor_id", userId);
            InterfaceC944590aZy interfaceC944590aZy2 = LIZIZ;
            if (interfaceC944590aZy2 != null && (roomK62 = interfaceC944590aZy2.k6()) != null) {
                lValueOf = Long.valueOf(roomK62.getId());
            } else {
                lValueOf = null;
            }
            pairArr[1] = TuplesKt.to("room_id", lValueOf);
            if (liveMode == null) {
                i = -1;
            } else {
                i = C1141504Ru.LIZ[liveMode.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                str2 = "";
                            } else {
                                str2 = "media";
                            }
                        } else {
                            str2 = "third_party";
                        }
                    } else {
                        str2 = "game";
                    }
                } else {
                    str2 = "voice_live";
                }
            } else {
                str2 = "video_live";
            }
            pairArr[2] = TuplesKt.to("live_type", str2);
            pairArr[3] = TuplesKt.to("oom_time", Long.valueOf(System.currentTimeMillis()));
            InterfaceC944590aZy interfaceC944590aZy3 = LIZIZ;
            if (interfaceC944590aZy3 != null && (roomK6 = interfaceC944590aZy3.k6()) != null) {
                lValueOf2 = Long.valueOf(roomK6.getLiveRoomMode());
            } else {
                lValueOf2 = null;
            }
            pairArr[4] = TuplesKt.to("live_room_mode", lValueOf2);
            InterfaceC944590aZy interfaceC944590aZy4 = LIZIZ;
            if (interfaceC944590aZy4 != null && (c930600aDPM6 = interfaceC944590aZy4.m6()) != null) {
                boolValueOf = Boolean.valueOf(c930600aDPM6.LIZ);
            }
            pairArr[5] = TuplesKt.to("is_top", boolValueOf);
            pairArr[6] = TuplesKt.to("extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            pairArr[7] = TuplesKt.to("dump_type", str);
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            InterfaceC944590aZy interfaceC944590aZy5 = LIZIZ;
            if (interfaceC944590aZy5 != null) {
                interfaceC944590aZy5.n6(MapsKt__MapsKt.mapOf(TuplesKt.to("dump_type", str), TuplesKt.to("dump_status", "start")));
            }
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C442650HHg.LIZ(), "ttlive_sdk_dump_hprof_meta", 0);
            if (sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null && (editorPutLong = editorEdit2.putLong("last_dump_time", System.currentTimeMillis())) != null) {
                editorPutLong.apply();
            }
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(C442650HHg.LIZ(), "dumpLiveCrashFileDir");
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.mkdirs();
                File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "livedump.hprof");
                if (z) {
                    Npth.dumpHprof(file.getAbsolutePath());
                } else {
                    Debug.dumpHprofData(file.getAbsolutePath());
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapMapOf));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("meta_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) != null) {
                    editorPutString.apply();
                }
            }
        }
    }

    @JvmStatic
    public static final void LJIIJ(@SERVICE String serviceName, Map<String, String> map) {
        Room roomK6;
        String string;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(map, "map");
        C944660aa5 c944660aa5 = new C944660aa5(serviceName, LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944660aa5.LJIILIIL(0);
        LIZ(c944660aa5);
        InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
        if (interfaceC944590aZy != null && (roomK6 = interfaceC944590aZy.k6()) != null && (string = Long.valueOf(roomK6.getId()).toString()) != null) {
            c944660aa5.LJIIIIZZ(string, "room_id");
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            c944660aa5.LJIIIIZZ(entry.getValue(), entry.getKey());
        }
        c944660aa5.LJFF = false;
        c944660aa5.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LJIIJJI(@SERVICE String broadcastMonitor, String tag) {
        Room roomK6;
        String string;
        Intrinsics.checkNotNullParameter(broadcastMonitor, "broadcastMonitor");
        Intrinsics.checkNotNullParameter(tag, "tag");
        C944660aa5 c944660aa5 = new C944660aa5(broadcastMonitor, LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944660aa5.LJIILIIL(0);
        c944660aa5.LJ("page", "room");
        c944660aa5.LJIIIIZZ(tag, "custom_tag");
        InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
        if (interfaceC944590aZy != null && (roomK6 = interfaceC944590aZy.k6()) != null && (string = Long.valueOf(roomK6.getId()).toString()) != null) {
            c944660aa5.LJIIIIZZ(string, "room_id");
        }
        Intrinsics.checkNotNull(c944660aa5);
        LIZ(c944660aa5);
        c944660aa5.LJFF = false;
        c944660aa5.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LJIIL(@SERVICE String serviceName, String category) {
        Room roomK6;
        String string;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(category, "category");
        C944660aa5 c944660aa5 = new C944660aa5(serviceName, LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944660aa5.LJIILIIL(0);
        c944660aa5.LJ("page", "room");
        c944660aa5.LIZJ(category);
        c944660aa5.LJFF = false;
        Intrinsics.checkNotNull(c944660aa5);
        LIZ(c944660aa5);
        InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
        if (interfaceC944590aZy != null && (roomK6 = interfaceC944590aZy.k6()) != null && (string = Long.valueOf(roomK6.getId()).toString()) != null) {
            c944660aa5.LJIIIIZZ(string, "room_id");
        }
        c944660aa5.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LJIILIIL(int i, @SERVICE String serviceName, Map map) {
        Room roomK6;
        String string;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(map, "map");
        C944660aa5 c944660aa5 = new C944660aa5(serviceName, LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944660aa5.LJIILIIL(i);
        LIZ(c944660aa5);
        InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
        if (interfaceC944590aZy != null && (roomK6 = interfaceC944590aZy.k6()) != null && (string = Long.valueOf(roomK6.getId()).toString()) != null) {
            c944660aa5.LJIIIIZZ(string, "room_id");
        }
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            c944660aa5.LJIIIIZZ(entry.getValue(), (String) entry.getKey());
        }
        c944660aa5.LJFF = false;
        c944660aa5.LIZ().LIZ();
    }

    @JvmStatic
    public static final C944660aa5 LIZJ(@SERVICE String serviceName, String str, LiveMode liveMode, String str2) {
        Room roomK6;
        String string;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        C944660aa5 c944660aa5 = new C944660aa5(serviceName, LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944660aa5.LJIILIIL(0);
        if (str != null) {
            c944660aa5.LJIIIIZZ(str, "room_id");
        } else {
            InterfaceC944590aZy interfaceC944590aZy = LIZIZ;
            if (interfaceC944590aZy != null && (roomK6 = interfaceC944590aZy.k6()) != null && (string = Long.valueOf(roomK6.getId()).toString()) != null) {
                c944660aa5.LJIIIIZZ(string, "room_id");
            }
        }
        if (liveMode != null) {
            c944660aa5.LJ("live_mode", liveMode.name());
            c944660aa5.LJIIIIZZ(liveMode.name(), "live_mode");
        }
        LIZ(c944660aa5);
        if (str2 != null) {
            c944660aa5.LJ("page", str2);
            c944660aa5.LJIIIIZZ(str2, "page");
        }
        c944660aa5.LJFF = false;
        return c944660aa5;
    }
}
