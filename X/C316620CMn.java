package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.avframework.mixer.VideoMixer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316620CMn extends BaseMonitor {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJIJJLI() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return "2";
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            return "3";
        }
        return ProfileManager.VERSION;
    }

    public static void LJIIZILJ(JSONObject jSONObject) throws JSONException {
        String ownerUserIdString;
        BaseMonitor.LJIILJJIL(jSONObject, "channel_id", String.valueOf(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder().getChannelId()));
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (Room.isValid(currentRoom) && currentRoom != null) {
            if (Room.isValid(currentRoom)) {
                ownerUserIdString = currentRoom.getOwnerUserIdString();
            } else {
                ownerUserIdString = "0";
            }
            BaseMonitor.LJIILJJIL(jSONObject, "anchor_id", ownerUserIdString);
        }
    }

    public static boolean LJJIFFI(VideoMixer.VideoMixerDescription videoMixerDescription) {
        float f = videoMixerDescription.left;
        if ((f == 1.0f && videoMixerDescription.right == 1.1f && videoMixerDescription.top == 1.0f && videoMixerDescription.bottom == 1.1f) || f < 0.0f || videoMixerDescription.right < 0.0f) {
            return true;
        }
        return false;
    }

    public static void LJJIII(BaseCheckException exception) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(exception, "exception");
        JSONObject jSONObject = new JSONObject();
        switch (C0CLK.LIZ[exception.getOperateType().ordinal()]) {
            case 1:
                str = "apply";
                break;
            case 2:
                str = "reply";
                break;
            case 3:
                str = "pre_apply";
                break;
            case 4:
                str = "resume";
                break;
            case 5:
                str = "join";
                break;
            case 6:
                str = "pre_reply";
                break;
            case 7:
                str = "midi";
                break;
            case 8:
                str = "universal_anim_for_saas";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        BaseMonitor.LJIILJJIL(jSONObject, "operate_type", str);
        BaseMonitor.LJIILJJIL(jSONObject, "check_type", exception.getCheckType().name());
        String message = exception.getMessage();
        String str2 = "";
        if (message == null) {
            message = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", message);
        Throwable cause = exception.getCause();
        if (cause != null) {
            if (cause instanceof CustomApiServerException) {
                CustomApiServerException customApiServerException = (CustomApiServerException) cause;
                BaseMonitor.LJIILJJIL(jSONObject, "url", customApiServerException.getUrl());
                BaseMonitor.LJIILJJIL(jSONObject, "xTtLogId", customApiServerException.getXTtLogId());
            }
            if (cause instanceof ApiServerException) {
                String message2 = ((ApiServerException) cause).getMessage();
                if (message2 != null) {
                    str2 = message2;
                }
                BaseMonitor.LJIILJJIL(jSONObject, "cause_msg", str2);
            }
            if (cause instanceof ApiException) {
                BaseMonitor.LJIIL(jSONObject, "error_code", ((ApiException) cause).getErrorCode());
            }
        }
        LJJIJ("audience_check_link_permission_failed", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(org.json.JSONObject r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C316620CMn.LJIJ(org.json.JSONObject):void");
    }

    @JvmStatic
    public static final void LJIJJ(long j, String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "api_log_id", logId);
        LJJIIZI(System.currentTimeMillis() - j, "linkmic_audience/invite_list", "", jSONObject, 0);
    }

    @JvmStatic
    public static final void LJJ(long j, String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "api_log_id", logId);
        LJJIIZI(System.currentTimeMillis() - j, "linkmic_audience/waiting_list", "", jSONObject, 0);
    }

    @JvmStatic
    public static final void LJIJI(long j, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                LJJIIZI(System.currentTimeMillis() - j, "linkmic_audience/invite_list", errorMsg, jSONObject, errorCode);
                return;
            }
            LJJIIZI(System.currentTimeMillis() - j, "linkmic_audience/invite_list", th.toString(), jSONObject, 1);
        }
    }

    @JvmStatic
    public static final void LJIL(long j, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                LJJIIZI(System.currentTimeMillis() - j, "linkmic_audience/waiting_list", errorMsg, jSONObject, errorCode);
                return;
            }
            LJJIIZI(System.currentTimeMillis() - j, "linkmic_audience/waiting_list", th.toString(), jSONObject, 1);
        }
    }

    @JvmStatic
    public static final void LJJI(long j, Throwable th) {
        JSONObject jSONObject = new JSONObject();
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                LJJIIZI(j, "audience_pre_apply", errorMsg, jSONObject, errorCode);
                return;
            }
            LJJIIZI(j, "audience_pre_apply", th.toString(), jSONObject, 1);
        }
    }

    public static void LJJIJ(String str, JSONObject extra) throws JSONException {
        String str2;
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        BaseMonitor.LJIILJJIL(extra, "business_api_name", str2);
        LJIJ(extra);
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.PK;
        LiveTracingMonitor.LIZJ("ttlive_pk_business_api_call", eventModule, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, extra);
        HashMap map = new HashMap();
        map.put("business_api_name", str);
        map.put("role_type", LJIJJLI());
        map.put("android_event_key", str);
        C21058017Lz.LJ("ttlive_pk_business_api_call", eventModule, map, extra);
    }

    public static void LJJIJIIJIL(String apiName, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "extra_msg", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pk_audience_");
        sb.append(apiName);
        LJJIJ(StringBuilderCache.release(sb), jSONObject);
    }

    @JvmStatic
    public static final void LJJII(long j, String reqFrom, Throwable th) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "request_source", reqFrom);
        if (th != null) {
            if (th instanceof ApiServerException) {
                ApiServerException apiServerException = (ApiServerException) th;
                int errorCode = apiServerException.getErrorCode();
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg == null) {
                    errorMsg = "";
                }
                LJJIIZI(j, "audience_leave", errorMsg, jSONObject, errorCode);
                return;
            }
            LJJIIZI(j, "audience_leave", th.toString(), jSONObject, 1);
        }
    }

    public static void LJJIJIL(int i, String str, String remoteViewIds, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(remoteViewIds, "remoteViewIds");
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "business_api_name", "update_first_video_frame");
        if (str == null) {
            str = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "self_linkmic_id", str);
        BaseMonitor.LJIIL(jSONObject, "remote_view_size", i);
        BaseMonitor.LJIILJJIL(jSONObject, "remote_view_ids", remoteViewIds);
        BaseMonitor.LJIIL(jSONObject, "is_anchor", z ? 1 : 0);
        LJIIZILJ(jSONObject);
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.PK;
        LiveTracingMonitor.LIZJ("ttlive_pk_business_api_call", eventModule, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObject);
        HashMap map = new HashMap();
        map.put("business_api_name", "update_first_video_frame");
        map.put("role_type", LJIJJLI());
        map.put("android_event_key", "update_first_video_frame");
        C21058017Lz.LJ("ttlive_pk_business_api_call", eventModule, map, jSONObject);
    }

    @JvmStatic
    public static final void LJJIIJ(int i, long j, String str, String str2) throws JSONException {
        int i2 = 1;
        if (str != null && str.length() > 0) {
            if (!Intrinsics.areEqual(str, "apply")) {
                i2 = 2;
            }
            i += i2 * 1000;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("join_channel_type", str);
        linkedHashMap.put("stats", Integer.valueOf(i));
        linkedHashMap.put("duration", Long.valueOf(j));
        linkedHashMap.put("first_video_frame_type", "guest_self");
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.PK;
        if (str2 == null) {
            str2 = "";
        }
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        if (!C21058017Lz.LIZJ("first_remote_video_decoded_of_uid")) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "rtc_callback_name", "first_remote_video_decoded_of_uid");
            BaseMonitor.LJIILJJIL(jSONObject, "linkmic_id", str2);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                jSONObject.putOpt((String) entry.getKey(), entry.getValue());
            }
            HashMap map = new HashMap();
            map.put("sdk_callback_name", "first_remote_video_decoded_of_uid");
            map.put("role_type", LJIJJLI());
            C21058017Lz c21058017Lz = C21058017Lz.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callback_");
            sb.append("first_remote_video_decoded_of_uid");
            map.put("android_event_key", StringBuilderCache.release(sb));
            c21058017Lz.LIZLLL("ttlive_interact_sdk_callback", eventModule, 0, "", map, jSONObject);
        }
    }

    public static void LJJIIZI(long j, String str, String str2, JSONObject jSONObject, int i) {
        C21058017Lz c21058017Lz = C21058017Lz.LIZ;
        if (C21058017Lz.LIZJ(str)) {
            return;
        }
        LJIJ(jSONObject);
        BaseMonitor.LJIILIIL(jSONObject, "duration", j);
        BaseMonitor.LJIILJJIL(jSONObject, "server_api_name", str);
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.PK;
        LiveTracingMonitor.LIZIZ("ttlive_pk_server_api_call", eventModule, LiveTracingMonitor.EventType.SERVER_API_CALL, i, str2, null, null, jSONObject);
        HashMap map = new HashMap();
        map.put("server_api_name", str);
        map.put("android_event_key", str);
        map.put("role_type", LJIJJLI());
        c21058017Lz.LIZLLL("ttlive_pk_server_api_call", eventModule, i, str2, map, jSONObject);
    }

    @JvmStatic
    public static final void LJJIIJZLJL(AbstractC1602990rhu baseMessage, long j, int i, long j2, JSONObject extra) {
        long j3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Integer numValueOf;
        String str8;
        String str9;
        Intrinsics.checkNotNullParameter(baseMessage, "baseMessage");
        Intrinsics.checkNotNullParameter(extra, "extra");
        CommonMessageData commonMessageData = baseMessage.baseMessage;
        if ((commonMessageData != null && (str9 = commonMessageData.method) != null && C21058017Lz.LIZJ(str9)) || baseMessage.baseMessage == null) {
            return;
        }
        BaseMonitor.LJIILIIL(extra, "server_message_type", i);
        CommonMessageData baseMessage2 = baseMessage.getBaseMessage();
        long j4 = 0;
        if (baseMessage2 != null) {
            j3 = baseMessage2.messageId;
        } else {
            j3 = 0;
        }
        BaseMonitor.LJIILIIL(extra, "server_message_id", j3);
        CommonMessageData baseMessage3 = baseMessage.getBaseMessage();
        if (baseMessage3 != null) {
            j4 = baseMessage3.createTime;
        }
        BaseMonitor.LJIILIIL(extra, "server_message_fetch_time", j4);
        BaseMonitor.LJIILIIL(extra, "server_message_process_time", j2);
        CommonMessageData baseMessage4 = baseMessage.getBaseMessage();
        String str10 = "";
        if (baseMessage4 == null || (str = baseMessage4.logId) == null) {
            str = "";
        }
        BaseMonitor.LJIILJJIL(extra, "server_message_log_id", str);
        BaseMonitor.LJIILIIL(extra, "server_message_channel_id", j);
        CommonMessageData baseMessage5 = baseMessage.getBaseMessage();
        if (baseMessage5 == null || (str2 = baseMessage5.method) == null) {
            str2 = "";
        }
        BaseMonitor.LJIILJJIL(extra, "server_message_name", str2);
        BaseMonitor.LJIILJJIL(extra, "message_data", GsonProtectorUtils.toJson(GsonHelper.get(), baseMessage));
        if (baseMessage instanceof LinkMicMessage) {
            LinkMicMessage linkMicMessage = (LinkMicMessage) baseMessage;
            BaseMonitor.LJIIL(extra, "server_link_mic_scene", linkMicMessage.scene);
            String str11 = linkMicMessage.rtcExtInfo;
            if (str11 == null) {
                str11 = "";
            }
            BaseMonitor.LJIILJJIL(extra, "server_rtc_extra_info", str11);
        }
        LJIJ(extra);
        LiveTracingMonitor.EventModule module = LiveTracingMonitor.EventModule.PK;
        LiveTracingMonitor.LIZJ("ttlive_pk_server_message_receive", module, LiveTracingMonitor.EventType.MESSAGE_RECEIVED, extra);
        HashMap map = new HashMap();
        CommonMessageData baseMessage6 = baseMessage.getBaseMessage();
        if (baseMessage6 != null) {
            str3 = baseMessage6.method;
        } else {
            str3 = null;
        }
        map.put("server_message_name", str3);
        if (baseMessage instanceof LinkerMessage) {
            LinkerMessage linkerMessage = (LinkerMessage) baseMessage;
            if (linkerMessage.mType == 101) {
                StringBuilder sb = StringBuilderCache.get();
                CommonMessageData baseMessage7 = linkerMessage.getBaseMessage();
                if (baseMessage7 != null) {
                    str7 = baseMessage7.method;
                } else {
                    str7 = null;
                }
                sb.append(str7);
                sb.append('_');
                sb.append(linkerMessage.mType);
                sb.append('_');
                LinkerSysKickOutContent linkerSysKickOutContent = linkerMessage.mLinkerSysKickOutContent;
                if (linkerSysKickOutContent != null) {
                    numValueOf = Integer.valueOf(linkerSysKickOutContent.kickOutSource);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                Comparable comparableRelease = StringBuilderCache.release(sb);
                int i2 = 0;
                if (comparableRelease == null) {
                    comparableRelease = 0;
                }
                map.put("android_event_key", comparableRelease);
                LinkerSysKickOutContent linkerSysKickOutContent2 = linkerMessage.mLinkerSysKickOutContent;
                if (linkerSysKickOutContent2 != null) {
                    i2 = linkerSysKickOutContent2.kickOutSource;
                }
                BaseMonitor.LJIIL(extra, "sys_kick_out_source", i2);
                LinkerSysKickOutContent linkerSysKickOutContent3 = linkerMessage.mLinkerSysKickOutContent;
                if (linkerSysKickOutContent3 != null && (str8 = linkerSysKickOutContent3.LJ) != null) {
                    str10 = str8;
                }
                BaseMonitor.LJIILJJIL(extra, "sys_kick_out_reason", str10);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                CommonMessageData baseMessage8 = linkerMessage.getBaseMessage();
                if (baseMessage8 != null) {
                    str6 = baseMessage8.method;
                } else {
                    str6 = null;
                }
                sb2.append(str6);
                sb2.append('_');
                sb2.append(linkerMessage.mType);
                map.put("android_event_key", StringBuilderCache.release(sb2));
            }
        } else {
            CommonMessageData baseMessage9 = baseMessage.getBaseMessage();
            if (baseMessage9 != null) {
                str4 = baseMessage9.method;
            } else {
                str4 = null;
            }
            map.put("android_event_key", str4);
        }
        map.put("role_type", LJIJJLI());
        C21058017Lz c21058017Lz = C21058017Lz.LIZ;
        CommonMessageData baseMessage10 = baseMessage.getBaseMessage();
        if (baseMessage10 != null) {
            str5 = baseMessage10.logId;
        } else {
            str5 = null;
        }
        Intrinsics.checkNotNullParameter(module, "module");
        if (C0Q76.LIZ.getValue().booleanValue() && !C21058017Lz.LIZJ("ttlive_pk_server_message_receive")) {
            C21058017Lz.LIZ(extra);
            C914880Zo3.LIZIZ(C21058017Lz.LIZIZ(c21058017Lz, "ttlive_pk_server_message_receive", module, map, 0, null, str5, 0L, 24), extra);
        }
    }
}
