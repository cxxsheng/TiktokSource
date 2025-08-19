package X;

import android.net.Uri;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketSourceType;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PetFansRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1AYN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AYN {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJFF(Message message) {
        BaseRedPacketContent baseRedPacketContent;
        Integer numValueOf;
        try {
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
            if (baseContentLJLIL instanceof BaseRedPacketContent) {
                baseRedPacketContent = (BaseRedPacketContent) baseContentLJLIL;
            } else {
                baseRedPacketContent = null;
            }
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            if (baseRedPacketContent != null) {
                numValueOf = Integer.valueOf(baseRedPacketContent.getRedPacketChannel());
            } else {
                numValueOf = null;
            }
            return RedPacketUtils.LJIIJJI(redPacketUtils, null, numValueOf, 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.ut.red2", "isapman7p", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static EventMapBuilder LIZJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("merchant_id", "1200006765");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("aid", String.valueOf(appContextManager.getAppId()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Android");
        sb.append(Build.VERSION.RELEASE);
        eventMapBuilderNewBuilder.appendParam("os_name", StringBuilderCache.release(sb));
        eventMapBuilderNewBuilder.appendParam("app_platform", "native");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
        eventMapBuilderNewBuilder.appendParam("tea_source", str);
        eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getBussinessVersionCode());
        return eventMapBuilderNewBuilder;
    }

    public static EventMapBuilder LIZLLL(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        eventMapBuilderNewBuilder.appendParam("aid", String.valueOf(appContextManager.getAppId()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Android");
        sb.append(Build.VERSION.RELEASE);
        eventMapBuilderNewBuilder.appendParam("os_name", StringBuilderCache.release(sb));
        eventMapBuilderNewBuilder.appendParam("app_platform", "native");
        eventMapBuilderNewBuilder.appendParam("params_for_special", "tppp");
        eventMapBuilderNewBuilder.appendParam("tea_source", str);
        eventMapBuilderNewBuilder.appendParam(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getBussinessVersionCode());
        return eventMapBuilderNewBuilder;
    }

    public static void LJI(Map map) throws JSONException {
        JSONObject jSONObject;
        try {
            Map<String, String> mapBuilder = LIZJ("feel_good").builder();
            Intrinsics.checkNotNull(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            jSONObject = new JSONObject(mapBuilder);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ut.red2", "lapiticos", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_request_result", jSONObject, "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logApiTimeCost", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.app.event.EventMapBuilder LJ(X.C1AYO r8) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1AYN.LJ(X.1AYO):com.ss.android.ugc.aweme.app.event.EventMapBuilder");
    }

    public static void LIZ(String str, EventMapBuilder eventMapBuilder) {
        long jLJ = C1754620veT.LJ(str);
        eventMapBuilder.appendParam("conversation_id", str);
        if (jLJ > 0) {
            eventMapBuilder.appendParam("chat_type", "private");
            eventMapBuilder.appendParam("to_user_id", jLJ);
        } else {
            eventMapBuilder.appendParam("chat_type", "group");
            eventMapBuilder.appendParam("group_type", ConversationExtKt.LJJJLZIJ(C1723450uqC.LIZ().LJII(str)));
        }
    }

    public static void LIZIZ(int i, EventMapBuilder eventMapBuilder) {
        String str;
        if (i == RedPacketType.SINGLE_FIXED.getValue()) {
            str = "private";
        } else if (i == RedPacketType.GROUP_RANDOM.getValue()) {
            str = "random";
        } else if (i == RedPacketType.GROUP_FIXED.getValue()) {
            str = "identical";
        } else if (i == RedPacketType.VIDEO_FIX.getValue()) {
            str = "video_fix";
        } else if (i == RedPacketType.VIDEO_RANDOM.getValue()) {
            str = "video_random";
        } else {
            str = "";
        }
        eventMapBuilder.appendParam("redpacket_type", str);
    }

    public static void LJIIJJI(String teaSource, String lynxSource) {
        Intrinsics.checkNotNullParameter(teaSource, "teaSource");
        Intrinsics.checkNotNullParameter(lynxSource, "lynxSource");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(teaSource);
        eventMapBuilderLIZJ.appendParam("lynx_source", lynxSource);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_open_lynx_schema", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logOpenLynxSchema", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILIIL(String teaSource, String errorMsg) {
        Intrinsics.checkNotNullParameter(teaSource, "teaSource");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(teaSource);
        eventMapBuilderLIZJ.appendParam("rp_error_msg", errorMsg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_open_send_error", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logOpenSendError", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIJ(int i, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ("");
        LIZ(conversationId, eventMapBuilderLIZJ);
        LIZIZ(i, eventMapBuilderLIZJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_redpacket_detail_follow_click", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logRedPacketFollowClick", "(Ljava/lang/String;I)V", "0");
    }

    public static void LJIIIZ(String method, String params, String activityId) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ("");
        eventMapBuilderLIZJ.appendParam("params_for_activity", activityId);
        eventMapBuilderLIZJ.appendParam("jsb_method", method);
        eventMapBuilderLIZJ.appendParam("jsb_params", params);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_jsb_invoke", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logJsbInvoke", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJ(String method, String params, String paramValue) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(paramValue, "paramValue");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ("");
        eventMapBuilderLIZJ.appendParam("jsb_method", method);
        eventMapBuilderLIZJ.appendParam("jsb_params", params);
        eventMapBuilderLIZJ.appendParam("params_value", paramValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_jsb_params_error", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logJsbParamsError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJII(String msg, boolean z, C1298230jmM c1298230jmM) {
        String str;
        String str2;
        Object objValueOf;
        String str3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str4 = "";
        EventMapBuilder eventMapBuilderLIZJ = LIZJ("");
        if (c1298230jmM == null || (str = c1298230jmM.LIZIZ) == null) {
            str = "";
        }
        LIZ(str, eventMapBuilderLIZJ);
        if (c1298230jmM == null || (str2 = c1298230jmM.LIZ) == null) {
            str2 = "";
        }
        eventMapBuilderLIZJ.appendParam("resource_name", str2);
        eventMapBuilderLIZJ.appendParam("status", msg);
        eventMapBuilderLIZJ.appendParam("is_success", z ? 1 : 0);
        if (c1298230jmM != null && (str3 = c1298230jmM.LIZJ) != null) {
            str4 = str3;
        }
        eventMapBuilderLIZJ.appendParam("enter_from", str4);
        if (c1298230jmM != null) {
            objValueOf = Integer.valueOf(c1298230jmM.LJ);
        } else {
            objValueOf = null;
        }
        eventMapBuilderLIZJ.appendParam("is_owner", objValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rp_easter_play_result", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logEmojiPlay", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/fund/base/model/FullEmojiParams;)V", "0");
    }

    public static void LJIIL(Message message, Integer num, String errorMsg) {
        String str;
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (message == null || (localExt = message.getLocalExt()) == null || (str = localExt.get("a:s_awe_red_packet_tea_source")) == null) {
            str = "";
        }
        EventMapBuilder eventMapBuilderLIZJ = LIZJ(str);
        eventMapBuilderLIZJ.appendParam("error_msg", errorMsg);
        if (message != null) {
            eventMapBuilderLIZJ.appendParam("message_id", message.getMsgId());
            String uuid = message.getUuid();
            if (uuid != null) {
                eventMapBuilderLIZJ.appendParam(UserBox.TYPE, uuid);
            }
        }
        eventMapBuilderLIZJ.appendParam("redpacket_type_server", num);
        if (LJFF(message)) {
            eventMapBuilderLIZJ.appendParam("params_for_activity", "2025mango");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_open_receive_page_error", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logOpenReceivePageError", "(Lcom/bytedance/im/core/model/Message;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    public static void LJIJI(String event, C1AYO logData, Map map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(logData, "logData");
        EventMapBuilder eventMapBuilderLJ = LJ(logData);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderLJ.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderLJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logRedPacketReceiveEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/redpacket/model/RedPacketOpenLogData;Ljava/util/Map;)V", "0");
    }

    public static void LJIJJ(String event, C1AYO logData, Map map) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(logData, "logData");
        try {
            Map<String, String> mapBuilder = LJ(logData).builder();
            Intrinsics.checkNotNull(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            jSONObject = new JSONObject(mapBuilder);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ut.red2", "lredpac2rec1ej", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, jSONObject, "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logRedPacketReceiveEventJson", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/redpacket/model/RedPacketOpenLogData;Ljava/util/Map;)V", "0");
    }

    public static void LJIJJLI(String event, String teaSource, Map map) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(teaSource, "teaSource");
        try {
            Map<String, String> mapBuilder = LIZJ(teaSource).builder();
            Intrinsics.checkNotNull(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            jSONObject = new JSONObject(mapBuilder);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ut.red2", "lredpac2senut", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, jSONObject, "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logRedPacketSendUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIZILJ(java.lang.String r13, com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel r14, java.util.Map r15) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1AYN.LJIIZILJ(java.lang.String, com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel, java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILL(com.bytedance.im.core.model.Message r13, X.C1733220v5x r14, boolean r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1AYN.LJIILL(com.bytedance.im.core.model.Message, X.0v5x, boolean, java.lang.String):void");
    }

    public static void LJIIIIZZ(int i, String method, String params, String resMsg, String activityId) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resMsg, "resMsg");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        EventMapBuilder eventMapBuilderLIZJ = LIZJ("");
        eventMapBuilderLIZJ.appendParam("params_for_activity", activityId);
        eventMapBuilderLIZJ.appendParam("jsb_method", method);
        eventMapBuilderLIZJ.appendParam("jsb_params", params);
        eventMapBuilderLIZJ.appendParam("res_code", i);
        eventMapBuilderLIZJ.appendParam("res_msg", resMsg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_jsb_callback", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logJsbCallback", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILJJIL(Message message, C1733220v5x content, boolean z, boolean z2, String str) {
        PetFansRedPacketContent petFansRedPacketContent;
        String str2;
        boolean z3;
        String str3;
        String str4;
        String title;
        String str5;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(content, "content");
        String redPacketOrderNo = null;
        if (content instanceof PetFansRedPacketContent) {
            petFansRedPacketContent = (PetFansRedPacketContent) content;
        } else {
            petFansRedPacketContent = null;
        }
        String str6 = message.getLocalExt().get("a:s_awe_red_packet_tea_source");
        if (str6 == null) {
            str6 = "";
        }
        EventMapBuilder eventMapBuilderLIZLLL = LIZLLL(str6);
        Map<String, String> localExt = message.getLocalExt();
        if (localExt.containsKey("a:s_awe_red_packet_state")) {
            String str7 = localExt.get("a:s_awe_red_packet_state");
            Intrinsics.checkNotNull(str7);
            str2 = str7;
        } else {
            str2 = "unopened";
        }
        if (petFansRedPacketContent != null && petFansRedPacketContent.getType() == 13901) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            eventMapBuilderLIZLLL.appendParam("merchant_id", "1200002970");
            eventMapBuilderLIZLLL.appendParam("author_id", petFansRedPacketContent.getVideoAuthorUid());
            eventMapBuilderLIZLLL.appendParam("item_id", petFansRedPacketContent.getVideoId());
            eventMapBuilderLIZLLL.appendParam("redpacket_product_type", "视频红包");
            eventMapBuilderLIZLLL.appendParam("is_dengeredpacket", ((PetFansRedPacketContent) content).isDengeRedpacket());
        } else if (petFansRedPacketContent != null && petFansRedPacketContent.getType() == 13900) {
            eventMapBuilderLIZLLL.appendParam("merchant_id", "1200009636");
            eventMapBuilderLIZLLL.appendParam("anchor_id", petFansRedPacketContent.getRoomOwnerId());
            if (z2) {
                str3 = "直播中";
            } else {
                str3 = "直播未开始";
            }
            eventMapBuilderLIZLLL.appendParam("live_status", str3);
            eventMapBuilderLIZLLL.appendParam("live_redpacket_status", str2);
            eventMapBuilderLIZLLL.appendParam("author_redpacket_recv_form", "站内粉丝群");
            eventMapBuilderLIZLLL.appendParam("redpacket_source_type", RedPacketSourceType.SOURCE_LIVE.getValue());
            eventMapBuilderLIZLLL.appendParam("redpacket_product_type", "直播红包");
            eventMapBuilderLIZLLL.appendParam("is_dengeredpacket", ProfileManager.VERSION);
            String roomSchema = petFansRedPacketContent.getRoomSchema();
            if (roomSchema != null && roomSchema.length() != 0) {
                Intrinsics.checkNotNull(roomSchema);
                Uri uri = Uri.parse(roomSchema);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "to_whom");
                if (queryParameterSafely == null) {
                    queryParameterSafely = "";
                }
                eventMapBuilderLIZLLL.appendParam("to_whom", queryParameterSafely);
                Uri uri2 = Uri.parse(roomSchema);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri2, "currency");
                if (queryParameterSafely2 == null) {
                    queryParameterSafely2 = "";
                }
                eventMapBuilderLIZLLL.appendParam("author_redpacket_tab_name", queryParameterSafely2);
            }
        }
        long jLJ = C1754620veT.LJ(message.getConversationId());
        eventMapBuilderLIZLLL.appendParam("conversation_id", message.getConversationId());
        if (jLJ > 0) {
            eventMapBuilderLIZLLL.appendParam("chat_type", "private");
            eventMapBuilderLIZLLL.appendParam("to_user_id", jLJ);
        } else {
            eventMapBuilderLIZLLL.appendParam("chat_type", "group");
        }
        eventMapBuilderLIZLLL.appendParam("open_command", "");
        eventMapBuilderLIZLLL.appendParam("cover_id", "");
        eventMapBuilderLIZLLL.appendParam("cover_type", "");
        eventMapBuilderLIZLLL.appendParam("status", str2);
        if (message.isSelf()) {
            str4 = "sender";
        } else {
            str4 = "receiver";
        }
        eventMapBuilderLIZLLL.appendParam("self_role", str4);
        if (petFansRedPacketContent != null) {
            title = petFansRedPacketContent.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderLIZLLL.appendParam("is_with_text", !Intrinsics.areEqual(title, C23435090c.LIZ(R.string.__res_0x7f114820)) ? 1 : 0);
        eventMapBuilderLIZLLL.appendParam("redpacket_type", "");
        if (jLJ <= 0 && StringExtKt.isNotNullOrEmpty(str)) {
            eventMapBuilderLIZLLL.appendParam("group_type", str);
        }
        if (petFansRedPacketContent != null) {
            redPacketOrderNo = petFansRedPacketContent.getRedPacketOrderNo();
        }
        eventMapBuilderLIZLLL.appendParam("envelope_order_no", redPacketOrderNo);
        eventMapBuilderLIZLLL.appendParam("redpacket_subtype", "");
        if (LJFF(message)) {
            eventMapBuilderLIZLLL.appendParam("params_for_activity", "2025mango");
        }
        Map<String, String> mapBuilder = eventMapBuilderLIZLLL.builder();
        if (z) {
            str5 = "chat_redpacket_card_click";
        } else {
            str5 = "chat_redpacket_card_show";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str5, mapBuilder, "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logPetFansPacketCard", "(Lcom/bytedance/im/core/model/Message;Lcom/bytedance/ies/im/core/api/model/PlatformBaseContent;ZZLjava/lang/String;)V", "0");
    }

    public static void LJIILLIIL(String conversationId, Boolean bool, boolean z, String str, RedPacketSendParams.FansCreatorRedPacketInfo fansCreatorRedPacketInfo, String teaSource, String coverId) {
        String str2;
        long jLJ;
        String str3;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(teaSource, "teaSource");
        Intrinsics.checkNotNullParameter(coverId, "coverId");
        if (z) {
            str2 = "chat_redpacket_click";
        } else {
            str2 = "chat_redpacket_click_reject";
        }
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            jLJ = -1;
        } else {
            jLJ = C1754620veT.LJ(conversationId);
        }
        EventMapBuilder eventMapBuilderLIZLLL = LIZLLL("");
        eventMapBuilderLIZLLL.appendParam("conversation_id", conversationId);
        if (Intrinsics.areEqual(bool, bool2)) {
            str3 = "group";
        } else {
            str3 = "private";
        }
        eventMapBuilderLIZLLL.appendParam("chat_type", str3);
        eventMapBuilderLIZLLL.appendParam("merchant_id", "1200006765");
        eventMapBuilderLIZLLL.appendParam("redpacket_product_type", "私信红包");
        if (teaSource.length() > 0) {
            eventMapBuilderLIZLLL.appendParam("tea_source", teaSource);
        }
        if (coverId.length() > 0) {
            eventMapBuilderLIZLLL.appendParam("cover_id", coverId);
        }
        if (jLJ > 0) {
            eventMapBuilderLIZLLL.appendParam("to_user_id", jLJ);
        }
        if (Intrinsics.areEqual(bool, bool2)) {
            eventMapBuilderLIZLLL.appendParam("group_type", ConversationExtKt.LJJJLZIJ(C1723450uqC.LIZ().LJII(conversationId)));
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            eventMapBuilderLIZLLL.appendParam("enter_method", str);
        }
        if (fansCreatorRedPacketInfo != null) {
            eventMapBuilderLIZLLL.appendParam("relation_tag", fansCreatorRedPacketInfo.getFollowStatus());
            eventMapBuilderLIZLLL.appendParam("role_id", fansCreatorRedPacketInfo.getLogRoleIds());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderLIZLLL.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logRedPacketClick", "(Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Lcom/ss/android/ugc/aweme/fund/redpacket/model/RedPacketSendParams$FansCreatorRedPacketInfo;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
