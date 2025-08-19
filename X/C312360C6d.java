package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.config.FunctionType2Config;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0C6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312360C6d {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ() {
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        String str = TalkRoomLogUtils.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        TalkRoomLogUtils.LJIIIZ = str;
        TalkRoomLogUtils.LJIIIIZZ = "live";
    }

    @JvmStatic
    public static final void LJFF(ILinkerDetail linkerDetail) {
        Intrinsics.checkNotNullParameter(linkerDetail, "linkerDetail");
        String functionType2 = linkerDetail.getFunctionType2();
        if (functionType2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "room/enter");
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            linkedHashMap.put("last_function_type2", TalkRoomLogUtils.LJIIIIZZ);
            linkedHashMap.put("new_function_type2", functionType2);
            LiveTraceLogger.inst().LJIIJJI("FunctionType2", linkedHashMap);
            if (functionType2.length() == 0) {
                TalkRoomLogUtils.LJIIIIZZ = "live";
                return;
            } else {
                TalkRoomLogUtils.LJIIIIZZ = functionType2;
                return;
            }
        }
        TalkRoomLogUtils talkRoomLogUtils2 = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LJIIIIZZ = "live";
    }

    @JvmStatic
    public static final void LJI(ILinkMicMessageBridge linkMicMessage) {
        String str;
        String functionType2;
        Intrinsics.checkNotNullParameter(linkMicMessage, "linkMicMessage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int type = (int) linkMicMessage.getType();
        String str2 = "";
        if (type != 1) {
            if (type != 17) {
                str = "";
            } else {
                str = "receive_switch_scene_msg";
            }
        } else {
            str = "receive_turn_on_msg";
        }
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str);
        linkedHashMap.put("msg_id", String.valueOf(linkMicMessage.getMessageId()));
        ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) linkMicMessage.castTo(ILinkMicMessage.class);
        if (iLinkMicMessage != null && (functionType2 = iLinkMicMessage.getFunctionType2()) != null) {
            str2 = functionType2;
        }
        if (C0Q6W.LJLJLLL()) {
            LJII(str2, linkedHashMap);
        } else if ("new_audience".equals(str2)) {
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LJIIIIZZ = str2;
        } else {
            LIZJ(linkMicMessage.getValidScene(), linkMicMessage.getUiLayout(), linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJII(String str, Map<String, String> logExtra) {
        String str2;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        if (str == null) {
            str2 = TalkRoomLogUtils.LJIIIIZZ;
        } else {
            str2 = str;
        }
        logExtra.put("function_type", str2);
        LiveTraceLogger.inst().LJIIJJI("FunctionType2", logExtra);
        if (str != null) {
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LJIIIIZZ = str;
        }
    }

    @JvmStatic
    public static final void LIZLLL(ILinkInitResult linkInitResult, String logId) {
        Intrinsics.checkNotNullParameter(linkInitResult, "linkInitResult");
        Intrinsics.checkNotNullParameter(logId, "logId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "init_v2_api");
        linkedHashMap.put("log_id", logId);
        if (C0Q6W.LJLJLLL()) {
            LJII(linkInitResult.getFunctionType2(), linkedHashMap);
        } else {
            LIZJ(linkInitResult.getScene(), linkInitResult.getUiLayout(), linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LJ(ISwitchSceneResponse switchSceneResponse, String logId) {
        Intrinsics.checkNotNullParameter(switchSceneResponse, "switchSceneResponse");
        Intrinsics.checkNotNullParameter(logId, "logId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "switch_scene_api");
        linkedHashMap.put("log_id", logId);
        if (C0Q6W.LJLJLLL()) {
            LJII(switchSceneResponse.getFunctionType2(), linkedHashMap);
        } else {
            LIZJ(switchSceneResponse.getScene(), switchSceneResponse.getUiLayout(), linkedHashMap);
        }
    }

    @JvmStatic
    public static final void LIZJ(int i, int i2, Map<String, String> logExtra) {
        String str;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        String strLIZ = LIZ(i, i2, false);
        logExtra.put("target_scene", String.valueOf(i));
        logExtra.put("target_ui_layout", String.valueOf(i2));
        logExtra.put("last_function_type2", TalkRoomLogUtils.LJIIIIZZ);
        if (strLIZ == null) {
            str = TalkRoomLogUtils.LJIIIIZZ;
        } else {
            str = strLIZ;
        }
        logExtra.put("new_function_type2", str);
        LiveTraceLogger.inst().LJIIJJI("FunctionType2", logExtra);
        if (strLIZ != null) {
            TalkRoomLogUtils.LJIIIIZZ = strLIZ;
        }
    }

    @JvmStatic
    public static final String LIZ(int i, int i2, boolean z) {
        Map<String, String> targetFunctionType;
        if (C0Q6W.LJLJLLL() && !z) {
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            return TalkRoomLogUtils.LJIIIIZZ;
        }
        FunctionType2Config functionType2Config = (FunctionType2Config) C0Q6W.e0.getValue(null, C0Q6W.LIZ[288]);
        List<Integer> needChangeUiLayout = functionType2Config.getNeedChangeUiLayout();
        if (needChangeUiLayout != null && needChangeUiLayout.contains(Integer.valueOf(i2)) && (targetFunctionType = functionType2Config.getTargetFunctionType()) != null) {
            for (Map.Entry<String, String> entry : targetFunctionType.entrySet()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"_"}, false, 0, 6, (Object) null);
                Object obj = listSplit$default.get(0);
                Object obj2 = listSplit$default.get(1);
                if (i2 == 7 && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                    return "new_audience";
                }
                if (Intrinsics.areEqual(String.valueOf(i), obj) && (Intrinsics.areEqual(obj2, "*") || Intrinsics.areEqual(obj2, String.valueOf(i2)))) {
                    return entry.getValue();
                }
            }
        }
        return null;
    }
}
