package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.LiveEventMonitorUtils;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.eclipse.mat.hprof.IHprofParserHandler;
import org.json.JSONException;

/* renamed from: X.0CB7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CB7 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LJJJJ() {
        LJLJJL("start_capture_audio_when_pause", new LinkedHashMap());
    }

    @JvmStatic
    public static final void LJJJJIZL() {
        LJLJJL("check_link_permission_success", new LinkedHashMap());
    }

    @JvmStatic
    public static final void LJJJJJ() {
        LJLJJL("silence_by_anchor_on_background", new LinkedHashMap());
    }

    @JvmStatic
    public static final void LJJLL() {
        LJLJJL("rtc_not_release", new HashMap());
    }

    @JvmStatic
    public static final void LJI(boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("engine_on", Boolean.valueOf(z));
        LJLJJL("cancel_apply_when_join_channel", linkedHashMap);
    }

    @JvmStatic
    public static final void LJII(boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("engine_on", Boolean.valueOf(z));
        LJLJJL("cancel_apply_when_start_rtc", linkedHashMap);
    }

    public static void LJIIIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, reason);
        LJLJJL("digit_avatar_recognition_fail", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJIII(String targetId) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        LJLJJL("kickout_when_rtc_user_lost", linkedHashMap);
    }

    public static void LJJJ(String activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("activity", activity);
        LJLJJL("dialog_exception", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJJJL(boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("use_single_view", Boolean.valueOf(z));
        LJLJJL("live_core_single_view", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJJJZI(int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("list_status", Integer.valueOf(i));
        LJLJJL("on_pause_mute_error", linkedHashMap);
    }

    public static void LJJLJLI(C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put(MiPushCommandMessage.KEY_REASON, "");
        LJLJJLL("rtc_mute_local_video", map, dataHolder);
    }

    public static void LJLIIL(C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put(MiPushCommandMessage.KEY_REASON, "");
        LJLJJLL("rtc_unmute_local_video", map, dataHolder);
    }

    @JvmStatic
    public static final void LJLLILLLL(long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(j));
        LJLJJL("start_link_mic_success", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJIJL(String setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(linkedHashMap);
        linkedHashMap.put("setting_notify", setting);
        linkedHashMap.put("event_name", "audience_link_setting_msg");
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJZZIII(C0C9E dataHolder) {
        int i;
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        if (dataHolder instanceof C0C58) {
            C0C7H c0c7hLJIIJ = C0C7H.LJIIJ();
            if (c0c7hLJIIJ != null) {
                i = c0c7hLJIIJ.LJI;
            } else {
                i = 0;
            }
            map.put("link_mode", Integer.valueOf(i));
        }
        LJLJJLL("rtc_turn_on", map, dataHolder);
    }

    @JvmStatic
    public static final void LJJJJI(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("operate_type", exception.getOperateType());
        linkedHashMap.put("check_type", exception.getCheckType().name());
        String message = exception.getMessage();
        String str = "";
        if (message == null) {
            message = "";
        }
        linkedHashMap.put("error_msg", message);
        Throwable cause = exception.getCause();
        if (cause != null) {
            if (cause instanceof CustomApiServerException) {
                CustomApiServerException customApiServerException = (CustomApiServerException) cause;
                linkedHashMap.put("url", customApiServerException.getUrl());
                linkedHashMap.put("xTtLogId", customApiServerException.getXTtLogId());
            }
            if (cause instanceof ApiServerException) {
                String message2 = ((ApiServerException) cause).getMessage();
                if (message2 != null) {
                    str = message2;
                }
                linkedHashMap.put("cause_msg", str);
            }
            if (cause instanceof ApiException) {
                linkedHashMap.put("error_code", Integer.valueOf(((ApiException) cause).getErrorCode()));
            }
        }
        LJLJJL("check_link_permission_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJLLLL(TalkRoomOperate operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("operation", operation.getOperate());
        linkedHashMap.put("talk_room_admin_enable", Boolean.valueOf(C0Q6W.LJLLI()));
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LINK_MIC_SUPPORT_ADMIN_OPERATE;
        linkedHashMap.put("video_talk_admin_support", pluginProperty.LIZ());
        linkedHashMap.put("audio_talk_admin_support", pluginProperty.LIZ());
        linkedHashMap.put("intimate_chat_admin_support", pluginProperty.LIZ());
        LJLJJL("talk_room_admin_operate_exception", linkedHashMap);
    }

    @JvmStatic
    public static final void LIZ(Map<String, Object> map) {
        String ownerUserIdString;
        String str;
        IRoom value;
        String strRelease;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            int linkMode = iInteractService.getLinkMode();
            if (linkMode != 0) {
                if (linkMode != 2) {
                    if (linkMode != 4) {
                        if (linkMode != 8) {
                            if (linkMode != 32) {
                                if (linkMode != 64) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("other:");
                                    sb.append(iInteractService.getLinkMode());
                                    strRelease = StringBuilderCache.release(sb);
                                } else {
                                    strRelease = "multi_anchor";
                                }
                            } else {
                                C294900BaP c294900BaPLJII = iInteractService.getVideoTalkService().LJII();
                                if (c294900BaPLJII.LIZJ) {
                                    map.put("paid_count", Integer.valueOf(c294900BaPLJII.LIZ));
                                    map.put("limit_time", Integer.valueOf(c294900BaPLJII.LIZIZ));
                                }
                                strRelease = "video_talk";
                            }
                        } else {
                            strRelease = "audio_talk";
                        }
                    } else {
                        strRelease = "cross_room";
                    }
                } else {
                    iInteractService.getInteractAudienceService().getClass();
                    C294900BaP c294900BaPLJII2 = C294920BaR.LJII();
                    if (c294900BaPLJII2.LIZJ) {
                        map.put("paid_count", Integer.valueOf(c294900BaPLJII2.LIZ));
                        map.put("limit_time", Integer.valueOf(c294900BaPLJII2.LIZIZ));
                    }
                    strRelease = "video_audience";
                }
            } else {
                strRelease = "none";
            }
            map.put("link_type", strRelease);
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        boolean zIsTalkRoomAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
        if (Intrinsics.areEqual(currentUserIdStr, ownerUserIdString)) {
            str = "anchor";
        } else if (zIsTalkRoomAdmin) {
            str = "talkRoomAdmin";
        } else if (zIsAdmin) {
            str = "admin";
        } else {
            str = "guest";
        }
        map.put("role", str);
        map.put("self_id", currentUserIdStr);
        map.put(Scene.SCENE_SERVICE, Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()));
        Object currentPlayModes = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentPlayModes();
        if (currentPlayModes == null) {
            currentPlayModes = "null";
        }
        map.put("play_modes", currentPlayModes);
    }

    @JvmStatic
    public static final void LIZIZ(int i, long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", Long.valueOf(j));
        linkedHashMap.put("reply_type", Integer.valueOf(i));
        LJLJJL("anchor_receive_reply_msg", linkedHashMap);
    }

    @JvmStatic
    public static final void LIZJ(long j, String fromUserId) {
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", Long.valueOf(j));
        linkedHashMap.put("from_user_id", fromUserId);
        LJLJJL("anchor_receive_auto_join_msg", linkedHashMap);
    }

    @JvmStatic
    public static final void LJFF(long j, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(j));
        if (str != null) {
            linkedHashMap.put("req_from", str);
        }
        LJLJJL("cancel_apply_success", linkedHashMap);
    }

    public static void LJIIIIZZ(String scene, String stickerType) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Scene.SCENE_SERVICE, scene);
        linkedHashMap.put("stickerType", stickerType);
        LJLJJL("digit_avatar_receive_sticker_ready_msg", linkedHashMap);
    }

    @JvmStatic
    public static final void LJIILIIL(Throwable th, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJLI(th, linkedHashMap);
        if (z) {
            LJLJL("fetch_interact_emoji_list_failed", linkedHashMap);
        } else {
            LJLJL("fetch_emoji_list_failed", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJIILL(long j, String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(j));
        linkedHashMap.put("req_from", reqFrom);
        LJLJJL("finish_link_mic_success", linkedHashMap);
    }

    @JvmStatic
    public static final void LJIIZILJ(long j, String fromUserId) {
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", Long.valueOf(j));
        linkedHashMap.put("from_user_id", fromUserId);
        LJLJJL("guest_receive_invite_msg", linkedHashMap);
    }

    @JvmStatic
    public static final void LJIJ(int i, long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", Long.valueOf(j));
        linkedHashMap.put("control_type", Integer.valueOf(i));
        LJLJJL("guest_receive_kickout_msg", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJIFFI(long j, Throwable th) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJLI(th, linkedHashMap);
        linkedHashMap.put("duration", Long.valueOf(j));
        LJLJJL("join_channel_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJIIJ(String singerId, boolean z) {
        Intrinsics.checkNotNullParameter(singerId, "singerId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("singerId", singerId);
        if (z) {
            LJLJJL("ktv_stop_capture_on_start", linkedHashMap);
        } else {
            LJLJJL("ktv_stop_capture_on_start_failed", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJJIIZ(long j, String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(j));
        linkedHashMap.put("req_from", reqFrom);
        LJLJJL("leave_channel_success", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJIIZI(C0C58 dataHolder, String reason) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashMap map = new HashMap();
        map.put(MiPushCommandMessage.KEY_REASON, reason);
        LJLJJLL("livecore_stop", map, dataHolder);
    }

    @JvmStatic
    public static final void LJJIJ(int i, long j) throws JSONException {
        int i2 = i + 10;
        if (C0Q6Z.LIZ()) {
            i2 += 100;
        }
        if (!LiveEventMonitorUtils.LIZ("ttlive_audience_link_first_frame_status")) {
            C936910aNa.LJIIJJI("ttlive_audience_link_first_frame_status", i2, C936910aNa.LIZ(j), null);
        }
    }

    @JvmStatic
    public static final void LJJIJIIJI(long j, long j2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(j));
        linkedHashMap.put("total_count", Long.valueOf(j2));
        LJLJJL("apply_panel_show_paid_link_guide", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJJIL(int i, long j) throws JSONException {
        if (!LiveEventMonitorUtils.LIZ("ttlive_audience_link_first_frame_status")) {
            C936910aNa.LJIIJJI("ttlive_audience_link_first_frame_status", i, C936910aNa.LIZ(j), null);
        }
    }

    @JvmStatic
    public static final void LJJJJLL(int i, String platformActivityId) {
        Intrinsics.checkNotNullParameter(platformActivityId, "platformActivityId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("open_panel_type", Integer.valueOf(i));
        linkedHashMap.put("platform_activity_id", platformActivityId);
        LJLJJL("receive_open_panel_for_schema_event", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJLIIIIJ(long j, String targetId) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        linkedHashMap.put("duration", Long.valueOf(j));
        LJLJJL("permit_audience_success", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJLIIIJILLIZJL(String operation, String traceStr) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(traceStr, "traceStr");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("operation", operation);
        linkedHashMap.put("trace", traceStr);
        LJLJL("other_thread_invocation", linkedHashMap);
    }

    @JvmStatic
    public static final void LJLIL(C0C9E dataHolder, String linkmicId) {
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put("guest_linkmic_id", linkmicId);
        LIZ(map);
        C0CF8.LJIJJ("rtc_user_join", map, dataHolder, false);
    }

    @JvmStatic
    public static final void LJLILLLLZI(C0C9E dataHolder, String linkmicId) {
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put("guest_linkmic_id", linkmicId);
        LIZ(map);
        C0CF8.LJIJJLI("rtc_user_leave", map, dataHolder);
    }

    @JvmStatic
    public static final void LJLJI(Throwable th, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJLI(th, linkedHashMap);
        if (z) {
            LJLJL("send_interact_emoji_failed", linkedHashMap);
        } else {
            LJLJL("send_emoji_failed", linkedHashMap);
        }
    }

    public static void LJLJJL(String eventName, Map extra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LIZ(extra);
        C0CF8.LJIJJ(eventName, extra, C0C58.LJIIL(), false);
    }

    @JvmStatic
    public static final void LJLLI(long j, Throwable th) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(j));
        LJJLI(th, linkedHashMap);
        LJLJJL("start_link_mic_failed", linkedHashMap);
    }

    public static void LJIIJJI(Exception e, String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(e, "e");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mode", mode);
        linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
        LJLJJL("digit_avatar_video_show_mode_switch_fail", linkedHashMap);
    }

    @JvmStatic
    public static final void LJIJI(long j, boolean z) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg_id", Long.valueOf(j)));
        if (z) {
            LJLJJL("guest_receive_sys_kickout_when_turn_off", mapMutableMapOf);
        } else {
            LJLJJL("guest_receive_kickout_when_turn_off", mapMutableMapOf);
        }
    }

    @JvmStatic
    public static final void LJIJJ(long j, String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", Long.valueOf(j));
        if (str == null) {
            str2 = "null";
        } else {
            str2 = str;
        }
        linkedHashMap.put("rtc_ext_info", str2);
        if (str != null && str.length() != 0) {
            LJLJJL("guest_receive_permit_msg", linkedHashMap);
        } else {
            LJLJJL("guest_receive_permit_msg_error", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJJIJIIJIL(String setting, boolean z) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(linkedHashMap);
        linkedHashMap.put("setting", setting);
        if (z) {
            LJLJJL("audience_link_settings", linkedHashMap);
        } else {
            linkedHashMap.put("event_name", "audience_link_settings");
            LiveTraceLogger.inst().LJIIJJI("ttlive_link", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJJIJIL(Throwable th, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(linkedHashMap);
        LJJLI(th, linkedHashMap);
        if (z) {
            LJLJJL("audience_link_settings_error", linkedHashMap);
        } else {
            linkedHashMap.put("event_name", "audience_link_settings_error");
            LiveTraceLogger.inst().LJIIJJI("ttlive_link", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJJJJLI(Integer num, String str) {
        int iIntValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        linkedHashMap.put("open_panel_type", Integer.valueOf(iIntValue));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("platform_activity_id", str);
        LJLJJL("open_panel_for_schema", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJLIIIJLJLI(C0C9E dataHolder, long j) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        LIZ(map);
        if (j > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            map.put("duration", Long.valueOf(jCurrentTimeMillis));
            C0CF8.LJIJI("rtc_turn_off_success", map, dataHolder, jCurrentTimeMillis);
            return;
        }
        C0CF8.LJIJJ("rtc_turn_off_success", map, dataHolder, false);
    }

    public static void LJLI(C0C9E dataHolder, long j) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put("is_background", true);
        LIZ(map);
        if (j > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            map.put("duration", Long.valueOf(jCurrentTimeMillis));
            C0CF8.LJIJI("rtc_turn_on_success", map, dataHolder, jCurrentTimeMillis);
            return;
        }
        C0CF8.LJIJJ("rtc_turn_on_success", map, dataHolder, false);
    }

    @JvmStatic
    public static final void LJLJJI(long j, ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex) {
        if (iTalkRoomDynamicEmojiFlex == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", Long.valueOf(j));
        linkedHashMap.put("emoji_id", Long.valueOf(iTalkRoomDynamicEmojiFlex.getEmojiId()));
        linkedHashMap.put("is_random_emoji", Boolean.valueOf(iTalkRoomDynamicEmojiFlex.isRandomEmoji()));
        if (iTalkRoomDynamicEmojiFlex.isInteractEmoji()) {
            LJLJL("send_interact_emoji_success", linkedHashMap);
        } else {
            LJLJL("send_emoji_success", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJZI(Throwable th, boolean z) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "agree";
        } else {
            str = "rejcet";
        }
        linkedHashMap.put("reply_type", str);
        if (th != null) {
            LJJLI(th, linkedHashMap);
            LJLJJL("update_link_type_reply_failed", linkedHashMap);
        } else {
            LJLJJL("update_link_type_reply_success", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJLJL(String str, Map<String, Object> map) {
        LIZ(map);
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        String str2 = C0CF8.LIZ;
        map.put("event", str);
        map.put("channel_id", Long.valueOf(c0c58LJIIL.getChannelId()));
        map.put("interact_id", c0c58LJIIL.LJFF);
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null && iMiddlewareUserCenterUser != null) {
            map.put("room_id", currentRoom.getIdStr());
            map.put("anchor_id", currentRoom.getOwnerUserIdString());
        }
        C936910aNa.LJII("ttlive_interact_other_event_api_all", 0, map);
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", map);
    }

    @JvmStatic
    public static final void LJJLI(Throwable th, Map<String, Object> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (th != null) {
            if (th instanceof CustomApiServerException) {
                CustomApiServerException customApiServerException = (CustomApiServerException) th;
                extra.put("url", customApiServerException.getUrl());
                extra.put("xTtLogId", customApiServerException.getXTtLogId());
            }
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                if (!TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                    extra.put("error_code", Integer.valueOf(apiServerException.getErrorCode()));
                    String errorMsg = apiServerException.getErrorMsg();
                    if (errorMsg == null) {
                        errorMsg = "";
                    }
                    extra.put("error_msg", errorMsg);
                    return;
                }
            }
            if (th instanceof ApiException) {
                ApiException apiException = (ApiException) th;
                extra.put("error_code", Integer.valueOf(apiException.getErrorCode()));
                String message = apiException.getMessage();
                if (message == null) {
                    return;
                }
                extra.put("error_msg", message);
                return;
            }
            if (th instanceof Exception) {
                extra.put("error_code", -1);
                String message2 = th.getMessage();
                if (message2 == null) {
                    return;
                }
                extra.put("error_msg", message2);
                return;
            }
            extra.put("error_code", -1);
            extra.put("error_msg", th.toString());
        }
    }

    public static void LJLJJLL(String str, Map map, C0C9E c0c9e) {
        LIZ(map);
        C0CF8.LJIJJ(str, map, c0c9e, true);
    }

    @JvmStatic
    public static final void LJ(long j, String str, Throwable th) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(j));
        if (str != null) {
            linkedHashMap.put("req_from", str);
        }
        LJJLI(th, linkedHashMap);
        LJLJJL("cancel_apply_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJLL(String targetId, String reason, Throwable th) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, reason);
        LJJLI(th, linkedHashMap);
        LJLJJL("silence_audience_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJLZ(String targetId, String reason, Throwable th) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, reason);
        LJJLI(th, linkedHashMap);
        LJLJJL("unsilence_audience_failed", linkedHashMap);
    }

    public static void LJIIJ(String extraInfo, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("support", Boolean.valueOf(z));
        linkedHashMap.put("is_anchor", Boolean.valueOf(z2));
        linkedHashMap.put("extra_info", extraInfo);
        LJLJJL("digit_avatar_support_video_avatar", linkedHashMap);
    }

    public static void LJIIL(String reason, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashMap map = new HashMap();
        map.put(MiPushCommandMessage.KEY_REASON, reason);
        map.put("old_enable", Boolean.valueOf(z2));
        if (z) {
            LJLJJL("resume_local_layer_render_frame", map);
        } else {
            LJLJJL("pause_local_layer_render_frame", map);
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(long j, String reqFrom, Throwable th) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJLI(th, linkedHashMap);
        linkedHashMap.put("duration", Long.valueOf(j));
        linkedHashMap.put("req_from", reqFrom);
        LJLJJL("finish_link_mic_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJIJJLI(int i, long j, String invitorUserId) {
        String str;
        Intrinsics.checkNotNullParameter(invitorUserId, "invitorUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("invitor_user_id", invitorUserId);
        if (i == ReplyType.Agree.ordinal()) {
            str = "agree";
        } else if (i == ReplyType.Reject.ordinal()) {
            str = "reject";
        } else {
            str = "none";
        }
        linkedHashMap.put("reply_type", str);
        linkedHashMap.put("duration", Long.valueOf(j));
        LJLJJL("guest_reply_success", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJ(long j, String targetId, String str) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        linkedHashMap.put("duration", Long.valueOf(j));
        if (str != null) {
            linkedHashMap.put("request_params", str);
        }
        LJLJJL("invite_audience_success", linkedHashMap);
    }

    public static void LJJI(String targetId, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        linkedHashMap.put("duration", Long.valueOf(j));
        LJJLI(th, linkedHashMap);
        LJLJJL("invite_audience_failed", linkedHashMap);
    }

    public static void LJJIJLIJ(String toUid, Throwable th, boolean z) {
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        toUid.toString();
        linkedHashMap.put("toUid", toUid);
        linkedHashMap.put("isEnlarge", String.valueOf(z));
        if (th != null) {
            LJJLI(th, linkedHashMap);
            LJLJJL("c_position_invite_error", linkedHashMap);
        } else {
            LJLJJL("c_position_invite_success", linkedHashMap);
        }
    }

    public static void LJJIL(String str, Throwable th, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("toUid", String.valueOf(str));
        linkedHashMap.put("agree", String.valueOf(z));
        if (th != null) {
            LJJLI(th, linkedHashMap);
            LJLJJL("c_position_reply_error", linkedHashMap);
        } else {
            LJLJJL("c_position_reply_success", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJJIZ(long j, String anchorId, Throwable th) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(j));
        linkedHashMap.put("anchor_id", anchorId);
        LJJLI(th, linkedHashMap);
        LJLJJL("check_apply_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJJI(long j, String anchorId, Throwable th) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(j));
        linkedHashMap.put("anchor_id", anchorId);
        LJJLI(th, linkedHashMap);
        LJLJJL("fetch_list_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJJJZ(long j, boolean z, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ(linkedHashMap);
        linkedHashMap.put("is_attach", Boolean.valueOf(z));
        linkedHashMap.put("is_panel_fetch", Boolean.valueOf(z2));
        linkedHashMap.put("list_size", Long.valueOf(j));
        linkedHashMap.put("event_name", "waiting_list_request");
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJLIIIJ(long j, String targetId, Throwable th) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        linkedHashMap.put("duration", Long.valueOf(j));
        LJJLI(th, linkedHashMap);
        LJLJJL("permit_audience_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJLIIIJJIZ(String targetId, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        if (str != null) {
            linkedHashMap.put("list_data", str);
        }
        if (z) {
            str2 = "resume_last_silence_success_but_unSilence";
        } else {
            str2 = "resume_last_silence_success";
        }
        LJLJJL(str2, linkedHashMap);
    }

    @JvmStatic
    public static final void LJJLIIIJL(long j, C0C9E dataHolder, String str) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put("error_code", Long.valueOf(j));
        if (str != null) {
            map.put("error_msg", str);
        }
        LIZ(map);
        C0CF8.LJIJJ("rtc_turn_off_failed", map, dataHolder, true);
    }

    @JvmStatic
    public static final void LJJLIIIJLLLLLLLZ(long j, C0C9E dataHolder, String str) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put("error_code", Long.valueOf(j));
        if (str != null) {
            map.put("error_msg", str);
        }
        LIZ(map);
        C0CF8.LJIJJ("rtc_on_error", map, dataHolder, true);
    }

    @JvmStatic
    public static final void LJJLIIJ(long j, C0C9E dataHolder, String linkmicId) {
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put("guest_linkmic_id", linkmicId);
        if (j > 0) {
            C0CF8.LJIJI("rtc_first_audio_frame", map, dataHolder, System.currentTimeMillis() - j);
        } else {
            C0CF8.LJIJJ("rtc_first_audio_frame", map, dataHolder, false);
        }
    }

    @JvmStatic
    public static final void LJJLJ(C0C9E dataHolder, boolean z, String reason) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashMap map = new HashMap();
        map.put(MiPushCommandMessage.KEY_REASON, reason);
        LIZ(map);
        if (z) {
            LIZ(map);
            C0CF8.LJIJJ("rtc_mute_allremote_audio", map, dataHolder, false);
        } else {
            LIZ(map);
            C0CF8.LJIJJ("rtc_unmute_allremote_audio", map, dataHolder, false);
        }
    }

    @JvmStatic
    public static final void LJJZ(String linkmicId, C0C9E dataHolder, Boolean bool) {
        String string;
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put("guest_linkmic_id", linkmicId);
        if (bool == null || (string = bool.toString()) == null) {
            string = "";
        }
        map.put("mute", string);
        LIZ(map);
        C0CF8.LJIJJ("rtc_remote_mute_audio", map, dataHolder, true);
    }

    @JvmStatic
    public static final void LJJZZI(String linkmicId, C0C9E dataHolder, Boolean bool) {
        String string;
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put("guest_linkmic_id", linkmicId);
        if (bool == null || (string = bool.toString()) == null) {
            string = "";
        }
        map.put("mute", string);
        LIZ(map);
        C0CF8.LJIJJ("rtc_remote_mute_video", map, dataHolder, true);
    }

    @JvmStatic
    public static final void LJL(long j, C0C9E dataHolder, String str) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        HashMap map = new HashMap();
        map.put("error_code", Long.valueOf(j));
        if (str != null) {
            map.put("error_msg", str);
        }
        LIZ(map);
        C0CF8.LJIJJ("rtc_turn_on_failed", map, dataHolder, true);
    }

    @JvmStatic
    public static final void LJLIIIL(C0C9E dataHolder, boolean z, String reason) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashMap map = new HashMap();
        map.put(MiPushCommandMessage.KEY_REASON, reason);
        if (z) {
            LIZ(map);
            C0CF8.LJIJJ("rtc_switch_audio_unmute", map, dataHolder, false);
        } else {
            LIZ(map);
            C0CF8.LJIJJ("rtc_switch_audio_mute", map, dataHolder, false);
        }
    }

    @JvmStatic
    public static final void LJZ(int i, String targetId, Throwable th) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        targetId.toString();
        linkedHashMap.put("target_user_id", targetId);
        linkedHashMap.put("target_link_type", Integer.valueOf(i));
        if (th != null) {
            LJJLI(th, linkedHashMap);
            LJLJJL("update_link_type_apply_failed", linkedHashMap);
        } else {
            LJLJJL("update_link_type_apply_success", linkedHashMap);
        }
    }

    public static void LJZL(String serverState, String uiState, String switchInfo) {
        Intrinsics.checkNotNullParameter(serverState, "serverState");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(switchInfo, "switchInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("current_server_state", serverState);
        linkedHashMap.put("current_ui_state", uiState);
        linkedHashMap.put("switch_info", switchInfo);
        LJLJJL("video_talk_layout_switch_error", linkedHashMap);
    }

    @JvmStatic
    public static final void LJIL(long j, int i, String invitorUserId, Throwable th) {
        String str;
        Intrinsics.checkNotNullParameter(invitorUserId, "invitorUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("invitor_user_id", invitorUserId);
        if (i == ReplyType.Agree.ordinal()) {
            str = "agree";
        } else if (i == ReplyType.Reject.ordinal()) {
            str = "reject";
        } else {
            str = "none";
        }
        linkedHashMap.put("reply_type", str);
        linkedHashMap.put("duration", Long.valueOf(j));
        LJJLI(th, linkedHashMap);
        LJLJJL("guest_reply_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJIIJZLJL(Throwable th, long j, String reqFrom, Boolean bool) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJLI(th, linkedHashMap);
        linkedHashMap.put("duration", Long.valueOf(j));
        linkedHashMap.put("req_from", reqFrom);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            linkedHashMap.put("is_rtc_error", bool);
        }
        LJLJJL("leave_channel_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJJJJL(long j, long j2, Throwable th, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("success", Boolean.valueOf(z));
        linkedHashMap.put("to_position", Long.valueOf(j));
        linkedHashMap.put("duration", Long.valueOf(j2));
        if (th != null) {
            LJJLI(th, linkedHashMap);
        }
        LJLJJL("update_linker_position", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJLIL(String linkmicId, C0C9E dataHolder, long j, String viewInfo) {
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        HashMap map = new HashMap();
        map.put("guest_linkmic_id", linkmicId);
        map.put("viewInfo", viewInfo);
        LIZ(map);
        if (j > 0) {
            C0CF8.LJIJI("rtc_first_frame", map, dataHolder, System.currentTimeMillis() - j);
        } else {
            C0CF8.LJIJJ("rtc_first_frame", map, dataHolder, false);
        }
    }

    @JvmStatic
    public static final void LJLJLJ(String reason, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, reason);
        Boolean bool = Boolean.TRUE;
        linkedHashMap.put("stop_audio_capture", bool);
        linkedHashMap.put("enable_rtc_mute", bool);
        if (z2) {
            linkedHashMap.put("is_singer", bool);
        }
        if (z3) {
            linkedHashMap.put("has_bgm", bool);
        }
        if (z) {
            LJLJJL("rtc_mute_audio", linkedHashMap);
        } else {
            LJLJJL("rtc_unmute_audio", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJLJLLL(String targetId, String reason, String str, String str2) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("target_user_id", targetId);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, reason);
        if (str != null) {
            linkedHashMap.put("list_data", str);
        }
        if (str2 != null) {
            linkedHashMap.put("list_data_link_room_fight", str2);
        }
        LJLJJL("silence_audience_success", linkedHashMap);
    }

    @JvmStatic
    public static final void LJLLJ(int i, int i2, Throwable th, Integer num) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJLI(th, linkedHashMap);
        linkedHashMap.put("from_scene", Integer.valueOf(i));
        linkedHashMap.put("to_scene", Integer.valueOf(i2));
        if (num != null) {
            linkedHashMap.put("to_play_mode", Integer.valueOf(num.intValue()));
        }
        LJLJJL("switch_scene_failed", linkedHashMap);
    }

    @JvmStatic
    public static final void LJLLL(int i, int i2, Integer num, List<Integer> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("from_scene", Integer.valueOf(i));
        linkedHashMap.put("to_scene", Integer.valueOf(i2));
        if (num != null) {
            linkedHashMap.put("to_play_mode", Integer.valueOf(num.intValue()));
        }
        if (list != null) {
            linkedHashMap.put("new_play_modes", list.toString());
        }
        LJLJJL("switch_scene_success", linkedHashMap);
    }

    @JvmStatic
    public static final void LJLLLLLL(String targetId, String reason, String str, String str2) {
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        targetId.toString();
        linkedHashMap.put("target_user_id", targetId);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, reason);
        if (str != null) {
            linkedHashMap.put("list_data", str);
        }
        if (str2 != null) {
            linkedHashMap.put("list_data_link_room_fight", str2);
        }
        LJLJJL("unsilence_audience_success", linkedHashMap);
    }

    @JvmStatic
    public static final void LJJII(long j, String str, Long l, String str2) {
        long jLongValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(j));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("token", str);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        linkedHashMap.put(IHprofParserHandler.VERSION, Long.valueOf(jLongValue));
        if (str2 != null) {
            linkedHashMap.put("list_data", str2);
        }
        LJLJJL("join_channel_success", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("interact_emoji_enable", Boolean.valueOf(!((Boolean) C0Q6W.LJJ.getValue(null, C0Q6W.LIZ[21])).booleanValue()));
        linkedHashMap2.put("video_talk_support", C0C07.LJIJI.LIZ());
        linkedHashMap2.put("audio_talk_support", C0C07.LJIJJ.LIZ());
        LJLJL("update_dynamic_emoji_switch", linkedHashMap2);
    }

    @JvmStatic
    public static final void LJJJZ(Integer num, Long l, String userId, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_name", "linker_update_msg");
        linkedHashMap.put("msg_id", String.valueOf(l));
        linkedHashMap.put("target_user_id", userId);
        if (str != null) {
            linkedHashMap.put("msg_content", str);
        }
        if (num != null) {
            linkedHashMap.put("list_size", Integer.valueOf(num.intValue()));
        }
        LIZ(linkedHashMap);
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    public static void LJJJLIIL(Integer num, Long l, String str, String subffix, boolean z) {
        StringBuilder sb;
        String str2;
        Intrinsics.checkNotNullParameter(subffix, "subffix");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            sb = StringBuilderCache.get();
            str2 = "timer_push_msg";
        } else {
            sb = StringBuilderCache.get();
            str2 = "linked_list_change_msg";
        }
        sb.append(str2);
        sb.append(subffix);
        linkedHashMap.put("event_name", StringBuilderCache.release(sb));
        linkedHashMap.put("msg_id", String.valueOf(l));
        if (str == null) {
            str = "null";
        }
        linkedHashMap.put("msg_content", str);
        Integer num2 = num;
        if (num == null) {
            num2 = "0";
        }
        linkedHashMap.put("list_size", num2);
        LIZ(linkedHashMap);
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", linkedHashMap);
    }

    public static void LIZLLL(long j, long j2, long j3, long j4, String refreshInfo, boolean z) {
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("refresh_info", refreshInfo);
        linkedHashMap.put("msg_elapse", Long.valueOf(j));
        linkedHashMap.put("request_elapse", Long.valueOf(j2));
        linkedHashMap.put("mute_elapse", Long.valueOf(j3));
        linkedHashMap.put("background_elapse", Long.valueOf(j4));
        if (z) {
            LJLJJL("auto_silence_when_mute", linkedHashMap);
        } else {
            LJLJJL("auto_silence_when_mute_failed", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJJJLL(Integer num, Long l, String userId, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", String.valueOf(l));
        linkedHashMap.put("target_user_id", userId);
        if (str != null) {
            linkedHashMap.put("msg_content", str);
        }
        if (num != null) {
            linkedHashMap.put("list_size", Integer.valueOf(num.intValue()));
        }
        if (str2 != null) {
            linkedHashMap.put("error_msg", str2);
            LJLJJL("linker_enter_msg_error", linkedHashMap);
        } else {
            if (z) {
                LJLJJL("linker_enter_msg", linkedHashMap);
                return;
            }
            linkedHashMap.put("event_name", "linker_enter_msg");
            LIZ(linkedHashMap);
            LiveTraceLogger.inst().LJIIJJI("ttlive_link", linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJIILLIIL(int i, int i2, long j, int i3, String fromSource, int i4, int i5) {
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("silence_stats", Integer.valueOf(i));
        linkedHashMap.put("duration", Long.valueOf(j));
        linkedHashMap.put("link_type", Integer.valueOf(i2));
        linkedHashMap.put("position", Integer.valueOf(i3));
        linkedHashMap.put("apply_source", String.valueOf(i4));
        linkedHashMap.put("apply_type", Integer.valueOf(i5));
        linkedHashMap.put("apply_from_source", fromSource);
        LJLJJL("guest_apply_success", linkedHashMap);
    }

    public static void LJJL(Long l, String userId, String errorMsg, String str, Integer num, boolean z, int i) {
        if ((i & 2) != 0) {
            userId = "";
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", String.valueOf(l));
        linkedHashMap.put("target_user_id", userId);
        if (str != null) {
            linkedHashMap.put("msg_content", str);
        }
        if (num != null) {
            linkedHashMap.put("list_size", Integer.valueOf(num.intValue()));
        }
        linkedHashMap.put("error_msg", errorMsg);
        if (z) {
            LIZ(linkedHashMap);
            linkedHashMap.put("event_name", "linker_update_msg_error");
            LiveTraceLogger.inst().LJI("ttlive_link", linkedHashMap);
            return;
        }
        LJLJJL("linker_update_msg_error", linkedHashMap);
    }

    public static void LJJLIIIJJI(boolean z, int i, long j, long j2, long j3, long j4, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("list_status", Integer.valueOf(i));
        linkedHashMap.put("msg_elapse", Long.valueOf(j));
        linkedHashMap.put("request_elapse", Long.valueOf(j2));
        linkedHashMap.put("mute_elapse", Long.valueOf(j3));
        linkedHashMap.put("background_elapse", Long.valueOf(j4));
        if (z) {
            if (z2) {
                LJLJJL("reset_mute_when_version_list_silence", linkedHashMap);
                return;
            } else {
                LJLJJL("reset_mute_when_list_silence", linkedHashMap);
                return;
            }
        }
        LJLJJL("reset_mute_when_list_silence_failed", linkedHashMap);
    }

    public static void LJJJLZIJ(Long l, String userId, String str, String str2, Integer num, boolean z, String subffix, int i) {
        long jLongValue;
        if ((i & 2) != 0) {
            userId = "";
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            num = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        if ((i & 64) != 0) {
            subffix = "";
        }
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(subffix, "subffix");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        linkedHashMap.put("msg_id", Long.valueOf(jLongValue));
        linkedHashMap.put("target_user_id", userId);
        if (str != null) {
            linkedHashMap.put("msg_content", str);
        }
        if (num != null) {
            linkedHashMap.put("list_size", Integer.valueOf(num.intValue()));
        }
        if (str2 != null) {
            linkedHashMap.put("error_msg", str2);
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("linker_leave_msg");
                sb.append(subffix);
                linkedHashMap.put("event_name", StringBuilderCache.release(sb));
                LIZ(linkedHashMap);
                LiveTraceLogger.inst().LJI("ttlive_link", linkedHashMap);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("linker_leave_msg_error");
            sb2.append(subffix);
            LJLJJL(StringBuilderCache.release(sb2), linkedHashMap);
            return;
        }
        linkedHashMap.put("event_name", "linker_leave_msg");
        LIZ(linkedHashMap);
        LiveTraceLogger.inst().LJIIJJI("ttlive_link", linkedHashMap);
    }
}
