package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IBcmSearchTrack;
import com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager;
import com.bytedance.android.livesdk.config.LiveEnterPerformanceOpt;
import com.bytedance.android.livesdk.live.listprovider.DouyinXTabListProvider;
import com.bytedance.android.livesdk.log.LiveLogDataHelper;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdkapi.enterparam.CommonEnterParamsData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Adg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271450Adg {
    public static void LIZ(C1161304Zk c1161304Zk, C271670Ae2 c271670Ae2, C271890AeO c271890AeO, String str, Bundle bundle) {
        Serializable serializable;
        ILiveLogFilter filter;
        Bundle bundle2;
        if (bundle != null) {
            ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            if (filter2 != null) {
                filter2.remove("is_similar");
                filter2.remove("source");
                filter2.remove("enter_from");
                filter2.remove("enter_from_merge");
                filter2.remove("enter_from_ad_type");
                filter2.remove("video_id");
                filter2.remove("first_video_id");
                filter2.remove("superior_page_from");
                filter2.remove("push_type");
                filter2.remove("push_event");
                filter2.remove("item_type");
                filter2.remove("template_id");
                filter2.remove("active_tag");
                filter2.remove("instation_push_type");
                filter2.remove("from_room_id");
                filter2.remove("enter_method");
                filter2.remove("top_message_type");
                filter2.remove("card_id");
                filter2.remove("card_position");
                filter2.remove("is_other_channel");
                filter2.remove("search_id");
                filter2.remove("search_type");
                filter2.remove("tag_image_type");
                filter2.remove("is_game_data");
                filter2.remove("is_tag");
                filter2.remove("enter_from_game");
                filter2.remove("enter_type");
                filter2.remove("anchor_type");
                filter2.remove("live_reason");
                filter2.remove("video_point_type");
                filter2.remove("enter_room_operation_label");
                filter2.remove("is_repeat");
                filter2.remove("is_first_label");
                filter2.remove("is_second_label");
                filter2.remove("label_city");
                filter2.remove("is_self_shared");
                filter2.remove("magic3_comptype");
                filter2.remove("magic3_activityId");
                filter2.remove("magic3_source");
                filter2.remove("entrance_form");
                filter2.remove("vs_from_episode_id");
                filter2.remove("from_push_room_id");
                filter2.remove("reflow_version_id");
                filter2.remove("live_video_types");
                filter2.remove("program_id");
                filter2.remove("live.intent.extra.vs.VS_RECOMMEND_TYPE");
                filter2.remove("live.intent.extra.vs.BOOST_TASK_ID");
                filter2.remove("live.intent.extra.vs.EXTRA_INSERT_TASK_ID");
                filter2.remove("is_cache_bubble");
                filter2.remove("locallife_live_params");
                filter2.remove("is_cache_minimize");
                filter2.remove("reflow_version_id");
                filter2.remove("vs_app_theme");
                filter2.remove("is_follow_group");
                filter2.remove("is_from_ad");
                filter2.remove("module_name");
                filter2.remove("page_type");
                filter2.remove("search_type");
                filter2.remove("from_bottom_bar");
                filter2.remove("pos");
                filter2.remove("recent_room_ecom");
                filter2.remove("operation_banner_order");
                filter2.remove("operation_type");
                filter2.remove("with_out_room_id");
                filter2.remove("multi_live_style");
                filter2.remove("multi_live_id");
                filter2.remove("multi_live_click_num");
                filter2.remove("is_live_streaming");
                filter2.remove("streaming_layout");
                filter2.remove("to_anchor_id");
                filter2.remove("to_room_id");
                filter2.remove("to_room_name");
                filter2.remove("is_background");
                filter2.remove("aggr_room_type");
                filter2.remove("click_room_id");
                filter2.remove("is_follow_bubble");
                filter2.remove("entrance_room_id");
                filter2.remove("previous_page");
                filter2.remove("drawtab_page");
                filter2.remove("is_drawtab");
                if (c1161304Zk.LJII().containsKey("live.intent.extra.ROOM_ID")) {
                    filter2.put("entrance_room_id", String.valueOf(c1161304Zk.LJII().getLong("live.intent.extra.ROOM_ID")));
                }
                if (c1161304Zk.LJII().containsKey("preview_stream_status")) {
                    filter2.put("preview_stream_status", c1161304Zk.LJII().getString("preview_stream_status"));
                }
                boolean z = filter2 instanceof C274770Aj2;
                if (z) {
                    C274770Aj2 c274770Aj2 = (C274770Aj2) filter2;
                    c274770Aj2.LJIILLIIL.clear();
                    c274770Aj2.clearFirstRoomMap(false);
                    c274770Aj2.LJIJI.clear();
                } else {
                    z = false;
                }
                C271460Adh.LJFF(c1161304Zk.LJII(), RoomParamsConsumeStage.PRE_INIT_LOGGER);
                if (bundle.containsKey("locallife_live_params")) {
                    filter2.put("locallife_live_params", bundle.getString("locallife_live_params"));
                }
                if (bundle.containsKey("locallife_live_env_params")) {
                    filter2.put("locallife_live_env_params", bundle.getString("locallife_live_env_params"));
                }
                if (bundle.containsKey("previous_page")) {
                    filter2.put("previous_page", bundle.getString("previous_page"));
                }
                if (bundle.containsKey("with_out_room_id")) {
                    filter2.put("with_out_room_id", bundle.getBoolean("with_out_room_id") ? ProfileManager.VERSION : "0");
                }
                if (bundle.containsKey("module_name")) {
                    filter2.put("module_name", bundle.getString("module_name"));
                }
                if (bundle.containsKey("page_type")) {
                    filter2.put("page_type", bundle.getString("page_type"));
                }
                if (bundle.containsKey("reflow_version_id")) {
                    filter2.put("reflow_version_id", bundle.getString("reflow_version_id"));
                }
                if (bundle.containsKey("from_push_room_id")) {
                    filter2.put("from_push_room_id", bundle.getString("from_push_room_id"));
                }
                if (bundle.containsKey("paid_live_entrance_form")) {
                    filter2.put("entrance_form", bundle.getString("paid_live_entrance_form"));
                }
                if (bundle.containsKey("video_point_type")) {
                    filter2.put("video_point_type", bundle.getString("video_point_type"));
                }
                if (bundle.containsKey("operation_banner_order")) {
                    filter2.put("operation_banner_order", bundle.getString("operation_banner_order"));
                }
                if (bundle.containsKey("operation_type")) {
                    filter2.put("operation_type", bundle.getString("operation_type"));
                }
                if (bundle.containsKey("program_id")) {
                    filter2.put("program_id", bundle.getString("program_id"));
                }
                Bundle bundleLJII = c1161304Zk.LJII();
                if (bundleLJII != null) {
                    if (bundleLJII.containsKey("aggr_room_type")) {
                        filter2.put("aggr_room_type", bundleLJII.getString("aggr_room_type"));
                    }
                    if (bundleLJII.containsKey("multi_live_style")) {
                        int i = bundleLJII.getInt("multi_live_style", 0);
                        filter2.put("multi_live_style", String.valueOf(i));
                        if (i == 1) {
                            filter2.put("multi_live_id", String.valueOf(bundleLJII.getLong("multi_live_id", 0L)));
                            filter2.put("multi_live_click_num", String.valueOf(bundleLJII.getInt("multi_live_click_num", 0)));
                        }
                    }
                    if (bundleLJII.containsKey("live.intent.extra.vs.VS_RECOMMEND_TYPE")) {
                        filter2.put("vs_rec_type", c1161304Zk.LJII().getString("live.intent.extra.vs.VS_RECOMMEND_TYPE"));
                    }
                    if (bundleLJII.containsKey("live.intent.extra.vs.EXTRA_INSERT_TASK_ID")) {
                        filter2.put("vs_force_task_id", c1161304Zk.LJII().getString("live.intent.extra.vs.EXTRA_INSERT_TASK_ID"));
                    }
                    if (bundleLJII.containsKey("follow_group_id")) {
                        filter2.put("is_follow_group", ProfileManager.VERSION);
                    }
                    if (bundleLJII.containsKey("live.intent.extra.vs.BOOST_TASK_ID")) {
                        filter2.put("vs_boost_task_id", c1161304Zk.LJII().getString("live.intent.extra.vs.BOOST_TASK_ID", ""));
                    }
                    if (bundleLJII.containsKey("is_from_ad")) {
                        filter2.put("is_from_ad", String.valueOf(bundleLJII.getInt("is_from_ad", 0)));
                    }
                    if (bundleLJII.containsKey("search_type")) {
                        filter2.put("search_type", bundleLJII.getString("search_type", ""));
                    }
                    if (bundleLJII.containsKey("is_live_streaming")) {
                        filter2.put("is_live_streaming", bundleLJII.getString("is_live_streaming", ""));
                    }
                    if (bundleLJII.containsKey("streaming_layout")) {
                        filter2.put("streaming_layout", bundleLJII.getString("streaming_layout", ""));
                    }
                    if (bundleLJII.containsKey("to_anchor_id")) {
                        filter2.put("to_anchor_id", bundleLJII.getString("to_anchor_id", ""));
                    }
                    if (bundleLJII.containsKey("to_room_id")) {
                        filter2.put("to_room_id", bundleLJII.getString("to_room_id", ""));
                    }
                    if (bundleLJII.containsKey("to_room_name")) {
                        filter2.put("to_room_name", bundleLJII.getString("to_room_name", ""));
                    }
                    if (bundleLJII.containsKey("live.intent.extra.drawtab_page") && c271670Ae2 != null && c271670Ae2.LJ() != null && c271670Ae2.LJ().Yk1()) {
                        filter2.put("drawtab_page", bundleLJII.getString("live.intent.extra.drawtab_page"));
                    }
                    if (bundleLJII.getBoolean("live.intent.extra.is_multi_tab_container", false)) {
                        filter2.put("is_drawtab", ProfileManager.VERSION);
                    } else {
                        filter2.put("is_drawtab", "0");
                    }
                }
                if (z && c1161304Zk.LJII() != null) {
                    C274770Aj2 c274770Aj22 = (C274770Aj2) filter2;
                    c274770Aj22.setChatAutoJoin(c1161304Zk.LJII().getString("auto_join", null));
                    if ("friend_delegate".equals(c1161304Zk.LJII().getString("user_distributxion_source", ""))) {
                        c274770Aj22.LJIIIZ("chat_guest");
                    } else {
                        c274770Aj22.LJIIIZ("");
                    }
                    serializable = null;
                    c274770Aj22.setAutoLinkMic(c1161304Zk.LJII().getString("auto_link_mic", null));
                    c274770Aj22.setAutoLinkMicFromSecUid(c1161304Zk.LJII().getString("from_sec_uid", null));
                    c274770Aj22.setAutoLinkMicReplyAction(c1161304Zk.LJII().getString("action", null));
                    c274770Aj22.LJIIIIZZ(c1161304Zk.LJII().getString("from_user_id", null));
                    c274770Aj22.LJII(c1161304Zk.LJII().getString("from_user_type", null));
                    c274770Aj22.setApplyType(c1161304Zk.LJII().getInt("apply_type", -1));
                    c274770Aj22.setApplySource(c1161304Zk.LJII().getString("apply_source", null));
                    c274770Aj22.setLinkMicFloatHint(c1161304Zk.LJII().getString("link_mic_float_hint", null));
                    c274770Aj22.LJIIL(c1161304Zk.LJII().getString("live.intent.extra.RELEVANT_LIVE_REQ_PARAMS", null));
                    c274770Aj22.setRelevantLiveEnterRoomExtraParams(c1161304Zk.LJII().getString("live.intent.extra.RELEVANT_LIVE_EXTRA_PARAMS", null));
                } else {
                    serializable = null;
                }
                if (bundle.containsKey("enter_method")) {
                    String string = bundle.getString("enter_method", "");
                    filter2.put("enter_method", string);
                    if (z) {
                        if (!TextUtils.equals(C272970Ag8.LIZ(c1161304Zk.LJII()), "jump_source_room_back")) {
                            ((C274770Aj2) filter2).LJIIJ(string);
                        } else {
                            ((C274770Aj2) filter2).LJIIJ("");
                        }
                        if ("connection_match_result".equals(string)) {
                            if (bundle.containsKey("room_tag")) {
                                ((C274770Aj2) filter2).LJIILIIL(bundle.getString("room_tag", ""));
                            } else {
                                ((C274770Aj2) filter2).LJIILIIL("");
                            }
                        }
                    }
                } else if (z) {
                    ((C274770Aj2) filter2).LJIIJ("");
                }
                if (bundle.containsKey("match_type")) {
                    String string2 = bundle.getString("match_type", "");
                    if (z) {
                        ((C274770Aj2) filter2).LJIIJJI(string2);
                    }
                } else if (z) {
                    ((C274770Aj2) filter2).LJIIJJI("");
                }
                if (bundle.containsKey("enter_from_merge")) {
                    filter2.put("enter_from_merge", bundle.getString("enter_from_merge", ""));
                }
                if (bundle.containsKey("enter_from_ad_type")) {
                    filter2.put("enter_from_ad_type", bundle.getString("enter_from_ad_type", ""));
                }
                if (bundle.containsKey("source")) {
                    String string3 = bundle.getString("source", "");
                    bundle.remove("source");
                    filter2.put("source", String.valueOf(string3));
                }
                if (bundle.containsKey("extra_live_notice_video_room_info")) {
                    String string4 = bundle.getString("extra_live_notice_video_room_info", "");
                    bundle.remove("extra_live_notice_video_room_info");
                    filter2.put("extra_live_notice_video_room_info", string4);
                }
                filter2.put("enter_from", str);
                if (bundle.containsKey("enter_from")) {
                    filter2.put("enter_from", bundle.getString("enter_from", ""));
                }
                if (bundle.containsKey("from_room_id")) {
                    long j = bundle.getLong("from_room_id", 0L);
                    bundle.remove("from_room_id");
                    filter2.put("from_room_id", String.valueOf(j));
                }
                if (bundle.containsKey("live.intent.extra.VS_FROM_EPISODE_ID")) {
                    String string5 = bundle.getString("live.intent.extra.VS_FROM_EPISODE_ID", "");
                    bundle.remove("live.intent.extra.VS_FROM_EPISODE_ID");
                    filter2.put("vs_from_episode_id", string5);
                }
                if (bundle.containsKey("video_id")) {
                    long j2 = bundle.getLong("video_id", 0L);
                    String strValueOf = String.valueOf(j2);
                    if (j2 == 0) {
                        strValueOf = bundle.getString("video_id");
                    }
                    bundle.remove("video_id");
                    filter2.put("video_id", strValueOf);
                    filter2.put("first_video_id", strValueOf);
                    Bundle bundle3 = bundle.getBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG");
                    if (bundle3 == null) {
                        bundle3 = new Bundle();
                        bundle.putBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG", bundle3);
                    }
                    if (!TextUtils.isEmpty(strValueOf) && !bundle3.containsKey("video_id")) {
                        bundle3.putString("video_id", strValueOf);
                    }
                }
                if (bundle.containsKey("enter_room_operation_label")) {
                    String string6 = bundle.getString("enter_room_operation_label", "");
                    bundle.remove("enter_room_operation_label");
                    filter2.put("sub_info", string6);
                }
                if (bundle.containsKey("superior_page_from")) {
                    String string7 = bundle.getString("superior_page_from", "");
                    bundle.remove("superior_page_from");
                    filter2.put("superior_page_from", string7);
                }
                if (bundle.containsKey("push_type")) {
                    String string8 = bundle.getString("push_type", "");
                    bundle.remove("push_type");
                    filter2.put("push_type", string8);
                }
                if (bundle.containsKey("event_type")) {
                    String string9 = bundle.getString("event_type", "");
                    bundle.remove("event_type");
                    filter2.put("push_event", string9);
                }
                if (bundle.containsKey("item_type")) {
                    String string10 = bundle.getString("item_type", "");
                    bundle.remove("item_type");
                    filter2.put("item_type", string10);
                }
                if (bundle.containsKey("template_id")) {
                    String string11 = bundle.getString("template_id", "");
                    bundle.remove("template_id");
                    filter2.put("template_id", string11);
                }
                if (bundle.containsKey("active_tag")) {
                    String string12 = bundle.getString("active_tag", "");
                    bundle.remove("active_tag");
                    filter2.put("active_tag", string12);
                }
                if (bundle.containsKey("instation_push_type")) {
                    int i2 = bundle.getInt("instation_push_type", 0);
                    bundle.remove("instation_push_type");
                    filter2.put("instation_push_type", String.valueOf(i2));
                }
                if (bundle.containsKey("top_message_type")) {
                    String string13 = bundle.getString("top_message_type", "");
                    bundle.remove("top_message_type");
                    filter2.put("top_message_type", string13);
                }
                if (bundle.containsKey("previous_enter_from_merge") && !filter2.getMap().containsKey("previous_enter_from_merge")) {
                    String string14 = bundle.getString("previous_enter_from_merge");
                    bundle.remove("previous_enter_from_merge");
                    filter2.put("previous_enter_from_merge", string14);
                }
                if (bundle.containsKey("previous_enter_method") && !filter2.getMap().containsKey("previous_enter_method")) {
                    String string15 = bundle.getString("previous_enter_method");
                    bundle.remove("previous_enter_method");
                    filter2.put("previous_enter_method", string15);
                }
                if (bundle.containsKey("gd_label")) {
                    filter2.put("gd_label", bundle.getString("gd_label", ""));
                }
                if (bundle.containsKey("card_id")) {
                    filter2.put("card_id", bundle.getString("card_id"));
                }
                if (bundle.containsKey("card_position")) {
                    filter2.put("card_position", bundle.getString("card_position"));
                }
                if (bundle.containsKey("live_reason")) {
                    filter2.put("live_reason", bundle.getString("live_reason", ""));
                }
                if (bundle.containsKey("live_recommend_info")) {
                    filter2.put("live_recommend_info", bundle.getString("live_recommend_info", ""));
                }
                if (bundle.containsKey("challenge_page")) {
                    filter2.put("challenge_page", bundle.getString("challenge_page"));
                }
                if (bundle.containsKey("tag_id")) {
                    filter2.put("tag_id", bundle.getString("tag_id"));
                }
                if (bundle.containsKey("hotspot_title")) {
                    filter2.put("hotspot_title", bundle.getString("hotspot_title"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("search_id")) {
                    filter2.put("search_id", c1161304Zk.LJII().getString("search_id"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("search_type")) {
                    filter2.put("search_type", c1161304Zk.LJII().getString("search_type"));
                }
                if (bundle.containsKey("push_title")) {
                    filter2.put("push_title", bundle.getString("push_title", ""));
                }
                if (bundle.containsKey("push_content")) {
                    filter2.put("push_content", bundle.getString("push_content", ""));
                }
                if (bundle.containsKey("create_time_to_now")) {
                    filter2.put("create_time_to_now", bundle.getString("create_time_to_now", ""));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().getBoolean("enter_from_effect_ad", false)) {
                    filter2.put("is_other_channel", "effective_ad");
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().getBoolean("enter_from_dou_plus", false)) {
                    filter2.put("is_other_channel", "dou_plus");
                }
                if (c1161304Zk.LJII() != null && !TextUtils.isEmpty(c1161304Zk.LJII().getString("search_params"))) {
                    filter2.put("search_params", c1161304Zk.LJII().getString("search_params"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("enter_type")) {
                    filter2.put("enter_type", c1161304Zk.LJII().getString("enter_type"));
                } else if (bundle.containsKey("enter_type")) {
                    filter2.put("enter_type", bundle.getString("enter_type"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("anchor_type")) {
                    filter2.put("anchor_type", c1161304Zk.LJII().getString("anchor_type"));
                } else if (bundle.containsKey("anchor_type")) {
                    filter2.put("anchor_type", bundle.getString("anchor_type"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("enter_friend_source")) {
                    filter2.put("is_repeat", String.valueOf(c1161304Zk.LJII().getInt("enter_friend_source")));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("from_user_type")) {
                    filter2.put("from_user_type", c1161304Zk.LJII().getString("from_user_type"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("is_cache_minimize")) {
                    filter2.put("is_cache_minimize", c1161304Zk.LJII().getString("is_cache_minimize"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("from_user_id")) {
                    filter2.put("from_user_id", c1161304Zk.LJII().getString("from_user_id"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("content_type")) {
                    filter2.put("content_type", c1161304Zk.LJII().getString("content_type"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("token_form")) {
                    filter2.put("token_form", c1161304Zk.LJII().getString("token_form"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("is_follow_bubble")) {
                    filter2.put("is_follow_bubble", c1161304Zk.LJII().getString("is_follow_bubble", "0"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.FIRST_LABEL", ""))) {
                    filter2.put("is_first_label", bundle.getString("live.intent.extra.FIRST_LABEL"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.SECOND_LABEL", ""))) {
                    filter2.put("is_second_label", bundle.getString("live.intent.extra.SECOND_LABEL"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.LABEL_CITY", ""))) {
                    filter2.put("label_city", bundle.getString("live.intent.extra.LABEL_CITY"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.LABEL_RECOMMEND", ""))) {
                    filter2.put("is_self_shared", bundle.getString("live.intent.extra.LABEL_RECOMMEND", ""));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.EXTRA_MAGIC3_COMPTYPE", ""))) {
                    filter2.put("magic3_comptype", bundle.getString("live.intent.extra.EXTRA_MAGIC3_COMPTYPE"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.EXTRA_MAGIC3_ACTIVITYID", ""))) {
                    filter2.put("magic3_activityId", bundle.getString("live.intent.extra.EXTRA_MAGIC3_ACTIVITYID"));
                }
                if (!StringUtils.isEmpty(bundle.getString("live.intent.extra.EXTRA_MAGIC3_SOURCE", ""))) {
                    filter2.put("magic3_source", bundle.getString("live.intent.extra.EXTRA_MAGIC3_SOURCE"));
                }
                if (!StringUtils.isEmpty(bundle.getString("is_cache_bubble", ""))) {
                    filter2.put("is_cache_bubble", bundle.getString("is_cache_bubble"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("is_background")) {
                    filter2.put("is_background", ProfileManager.VERSION);
                }
                if (c1161304Zk.LJII() != null) {
                    filter2.put("content_category", c1161304Zk.LJII().getString("extra_content_category", "0"));
                }
                if (C273480Agx.LIZ.getValue().booleanValue() && z && !StringUtils.isEmpty(bundle.getString("live.intent.extra.EXTRA_PARAMS", ""))) {
                    try {
                        JSONObject jSONObject = new JSONObject(bundle.getString("live.intent.extra.EXTRA_PARAMS"));
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String strOptString = jSONObject.optString(next);
                            if (!StringUtils.isEmpty(next) && !StringUtils.isEmpty(strOptString)) {
                                ((C274770Aj2) filter2).putCommonParams(next, strOptString);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.com.log3.h.log17", "inlog1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (bundle.containsKey("live_video_types")) {
                    filter2.put("live_video_types", String.valueOf(bundle.getInt("live_video_types", 0)));
                }
                if (bundle.containsKey("live.intent.extra.EXTRA_FIRST_ROOM_LOG")) {
                    ((C274770Aj2) filter2).LJFF(bundle.getBundle("live.intent.extra.EXTRA_FIRST_ROOM_LOG"));
                }
                if (c1161304Zk.LJII() != null && c1161304Zk.LJII().containsKey("live.intent.extra.EXTRA_COMMON_LOG") && (bundle2 = c1161304Zk.LJII().getBundle("live.intent.extra.EXTRA_COMMON_LOG")) != null) {
                    for (String str2 : bundle2.keySet()) {
                        ((C274770Aj2) filter2).putCommonParams(str2, String.valueOf(bundle2.get(str2)));
                    }
                }
                CommonEnterParamsData commonEnterParamsDataLIZ = C275890Akq.LIZ(c1161304Zk.LJII());
                if (commonEnterParamsDataLIZ != null) {
                    C274770Aj2 c274770Aj23 = (C274770Aj2) filter2;
                    c274770Aj23.putMapIntoCommonParams(commonEnterParamsDataLIZ.LIZJ());
                    c274770Aj23.putMapIntoFirstRoomMap(commonEnterParamsDataLIZ.LIZ(), false);
                }
                C271460Adh.LJFF(c1161304Zk.LJII(), RoomParamsConsumeStage.POST_INIT_LOGGER);
                if (!LiveEnterPerformanceOpt.enableLoggerOpt()) {
                    filter2.put("vs_app_theme", C0DT5.LIZ());
                }
                if (c271670Ae2 != null && c271670Ae2.LIZLLL() != null && (c271670Ae2.LIZLLL() instanceof DouyinXTabListProvider) && c271670Ae2.LIZLLL().LJIIJJI(c1161304Zk.LIZLLL()) != null) {
                    String string16 = c271670Ae2.LIZLLL().LJIIJJI(c1161304Zk.LIZLLL()).getString("is_similar");
                    if (!TextUtils.isEmpty(string16)) {
                        filter2.put("is_similar", string16);
                    }
                }
                C078C c078cLLJLIL = ((InterfaceC272660Afd) c1161304Zk.LIZ(InterfaceC272660Afd.class)).LLJLIL();
                if (c078cLLJLIL != null && c078cLLJLIL.getCommonParams() != null && c078cLLJLIL.getCommonParams().size() > 0) {
                    ((C274770Aj2) filter2).LJIJI.putAll(c078cLLJLIL.getCommonParams());
                }
                if (LiveInnerIndependentManager.LIZJ(c1161304Zk.LJ())) {
                    filter2.put("session_type", "aweme_live");
                } else {
                    filter2.put("session_type", "aweme");
                }
            } else {
                serializable = null;
            }
            ILiveLogFilter filter3 = C2359291HGy.LIZLLL().getFilter(LiveEndPageLog.class);
            if (filter3 != null) {
                filter3.remove("order");
                filter3.remove("is_auto_play");
                filter3.remove("first_request_page");
                if (bundle.containsKey("live.intent.extra.LIVE_END_ORDER")) {
                    String string17 = bundle.getString("live.intent.extra.LIVE_END_ORDER", "");
                    bundle.remove("live.intent.extra.LIVE_END_ORDER");
                    filter3.put("order", string17);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_IS_AUTO_PLAY")) {
                    String string18 = bundle.getString("live.intent.extra.LIVE_END_IS_AUTO_PLAY", "");
                    bundle.remove("live.intent.extra.LIVE_END_IS_AUTO_PLAY");
                    filter3.put("is_auto_play", string18);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE")) {
                    String string19 = bundle.getString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "");
                    bundle.remove("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE");
                    filter3.put("first_request_page", string19);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_IS_INSERTED")) {
                    String string20 = bundle.getString("live.intent.extra.LIVE_END_IS_INSERTED", "");
                    bundle.remove("live.intent.extra.LIVE_END_IS_INSERTED");
                    filter3.put("is_inserted", string20);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_ANCHOR_ID")) {
                    String string21 = bundle.getString("live.intent.extra.LIVE_END_ANCHOR_ID", "");
                    bundle.remove("live.intent.extra.LIVE_END_ANCHOR_ID");
                    filter3.put("lifve_end_anchor_id", string21);
                }
                if (bundle.containsKey("live.intent.extra.LIVE_END_ROOM_ID")) {
                    String string22 = bundle.getString("live.intent.extra.LIVE_END_ROOM_ID", "");
                    bundle.remove("live.intent.extra.LIVE_END_ROOM_ID");
                    filter3.put("live_end_room_id", string22);
                }
            }
            ILiveLogFilter filter4 = C2359291HGy.LIZLLL().getFilter(LiveDrawerLog.class);
            if (filter4 instanceof C274790Aj4) {
                long j3 = c1161304Zk.LJII() != null ? c1161304Zk.LJII().getLong("live.intent.extra.ROOM_ID") : 0L;
                if (bundle.containsKey("live.intent.extra_drawer_log_extra")) {
                    filter4.getMap().putAll((Map) bundle.getSerializable("live.intent.extra_drawer_log_extra"));
                }
                C274790Aj4 c274790Aj4 = (C274790Aj4) filter4;
                LiveDrawerLog liveDrawerLog = c274790Aj4.LIZIZ;
                if (liveDrawerLog == null || liveDrawerLog.getRoomId() != j3) {
                    c274790Aj4.LIZ.clear();
                }
            }
            ILiveLogFilter filter5 = C2359291HGy.LIZLLL().getFilter(LiveSearchLog.class);
            if (filter5 != null) {
                LiveSearchLog liveSearchLog = new LiveSearchLog();
                long[] longArray = bundle.getLongArray("live_drawer_search_room_id");
                if (longArray != null && longArray.length > 0) {
                    String[] stringArray = bundle.getStringArray("live_drawer_search_id");
                    if (bundle.containsKey("live_drawer_search_id")) {
                        bundle.remove("live_drawer_search_id");
                    }
                    String[] stringArray2 = bundle.getStringArray("live_drawer_search_result_id");
                    if (bundle.containsKey("live_drawer_search_result_id")) {
                        bundle.remove("live_drawer_search_result_id");
                    }
                    int i3 = 0;
                    while (i3 < longArray.length) {
                        String str3 = (stringArray == null || i3 >= stringArray.length) ? "" : stringArray[i3];
                        String str4 = (stringArray2 == null || i3 >= stringArray2.length) ? "" : stringArray2[i3];
                        liveSearchLog.getSearchIds().put(Long.valueOf(longArray[i3]), str3);
                        liveSearchLog.getSearchResultIds().put(Long.valueOf(longArray[i3]), str4);
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("search_id", str3);
                            jSONObject2.put("search_result_id", str4);
                            liveSearchLog.getSearchParamsMap().put(Long.valueOf(longArray[i3]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.new2.bu.com.log3.h.log17", "inlog1", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        i3++;
                    }
                } else {
                    filter5.getMap().clear();
                }
                Bundle bundleLJII2 = c1161304Zk.LJII();
                liveSearchLog.setSearchParams(bundleLJII2 != null ? bundleLJII2.getString("search_params") : serializable);
                if (c1161304Zk.LJII() != null) {
                    serializable = c1161304Zk.LJII().getSerializable("live_effect_ad_log_extra_map");
                }
                if (serializable instanceof HashMap) {
                    Object obj = ((HashMap) serializable).get("log_extra");
                    if (obj instanceof String) {
                        liveSearchLog.setLogExtra((String) obj);
                    }
                }
                InterfaceC272730Afk interfaceC272730Afk = (InterfaceC272730Afk) c1161304Zk.LIZ(InterfaceC272730Afk.class);
                filter5.setData(liveSearchLog);
                if (c271890AeO != null && c271890AeO.LIZLLL() != null) {
                    View viewO1 = interfaceC272730Afk.o1();
                    String strLIZ = c271890AeO.LIZLLL().LIZ();
                    String strLIZIZ = c271890AeO.LIZLLL().LIZIZ();
                    String searchParams = liveSearchLog.getSearchParams();
                    IBcmSearchTrack iBcmSearchTrack = (IBcmSearchTrack) ServiceManager.getService(IBcmSearchTrack.class);
                    if (iBcmSearchTrack != null) {
                        iBcmSearchTrack.appendSearchParams(viewO1, strLIZ, strLIZIZ, searchParams);
                    }
                }
            }
            if (!C273480Agx.LIZ.getValue().booleanValue() && (filter = C2359291HGy.LIZLLL().getFilter(C278280Aoh.class)) != null) {
                if (bundle.containsKey("live.intent.extra.EXTRA_PARAMS")) {
                    String string23 = bundle.getString("live.intent.extra.EXTRA_PARAMS");
                    try {
                        if (!C273500Agz.LIZ.getValue().booleanValue() || (string23 != null && !string23.isEmpty())) {
                            JSONObject jSONObject3 = new JSONObject(string23);
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String strOptString2 = jSONObject3.optString(next2);
                                if (!StringUtils.isEmpty(next2) && !StringUtils.isEmpty(strOptString2)) {
                                    if ("action_type".equals(next2)) {
                                        filter.remove("action_type");
                                        filter.put("action_type", strOptString2);
                                    }
                                    if ("game_tab".equals(next2)) {
                                        filter.remove("game_tab");
                                        filter.put("game_tab", strOptString2);
                                    }
                                    if ("first_game_live_tab".equals(next2)) {
                                        filter.remove("first_game_live_tab");
                                        filter.put("first_game_live_tab", strOptString2);
                                    }
                                    if ("second_game_live_tab".equals(next2)) {
                                        filter.remove("second_game_live_tab");
                                        filter.put("second_game_live_tab", strOptString2);
                                    }
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.new2.bu.com.log3.h.log17", "inlog1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                } else {
                    filter.getMap().clear();
                }
            }
        }
        if (c1161304Zk.LJII() == null || !c1161304Zk.LJII().containsKey("sort_type")) {
            return;
        }
        LiveLogDataHelper.inst().setKeyValueForRoom(c1161304Zk.LJII().getLong("live.intent.extra.ROOM_ID"), "sort_type", c1161304Zk.LJII().getString("sort_type"));
        c1161304Zk.LJII().remove("sort_type");
    }
}
