package X;

import Y.AConsumerS119S0100000_32;
import Y.AObjectS63S1100000_32;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.trace.api.ProductId;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftResultData;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sk7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642800sk7 {
    public static int LIZJ;
    public static final C1642800sk7 LIZ = new C1642800sk7();
    public static String LIZIZ = "";
    public static final ConcurrentHashMap<String, Map<String, Object>> LIZLLL = new ConcurrentHashMap<>();

    public static InterfaceC1636450sZs LJIIJJI() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1636450sZs) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1636450sZs.class);
    }

    public static String LJFF() {
        String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iNextDouble = (int) (Random.Default.nextDouble() * 1000);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserId);
        sb.append(jCurrentTimeMillis);
        sb.append(iNextDouble);
        return C21244217y9.LIZ(StringBuilderCache.release(sb));
    }

    public static String LJI() {
        String strLIZ;
        if (LIZIZ.length() == 0) {
            IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
            if (currentUser == null || (strLIZ = C1641480shz.LIZ(currentUser)) == null) {
                strLIZ = "";
            }
            LIZIZ = strLIZ;
        }
        return LIZIZ;
    }

    public static String LJIIIIZZ(String str) {
        Map<String, Object> map;
        String strLJIIJ = LJIIJ(str);
        if (strLJIIJ != null && (map = LIZLLL.get(strLJIIJ)) != null) {
            Object obj = map.get("gift_id");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }
        return null;
    }

    public static boolean LIZIZ(IGiftMessage iGiftMessage) {
        String traceId;
        if (!C1641430shu.LIZIZ() || LJI().length() == 0 || (traceId = iGiftMessage.getTraceId()) == null || traceId.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual("1060288732361669873273777357", traceId) || iGiftMessage.isLocal()) {
            return true;
        }
        return LJJIJIIJI(iGiftMessage.getToUser());
    }

    public static boolean LIZJ(InterfaceC1642830skA interfaceC1642830skA) {
        String traceId;
        if (!C1641430shu.LIZIZ() || LJI().length() == 0 || interfaceC1642830skA == null || (traceId = interfaceC1642830skA.getTraceId()) == null || traceId.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual("1060288732361669873273777357", traceId) || interfaceC1642830skA.isLocal()) {
            return true;
        }
        return LJJIJIIJI(interfaceC1642830skA.getToUser());
    }

    public static boolean LIZLLL(InterfaceC1642820sk9 interfaceC1642820sk9) {
        String traceId;
        if (!C1641430shu.LIZIZ() || (traceId = interfaceC1642820sk9.getTraceId()) == null || traceId.length() == 0) {
            return false;
        }
        if (Intrinsics.areEqual("1060288732361669873273777357", traceId) || interfaceC1642820sk9.isLocal()) {
            return true;
        }
        return LJJIJIIJI(interfaceC1642820sk9.getToUser());
    }

    public static String LJIIJ(String str) {
        String str2 = null;
        for (Map.Entry<String, Map<String, Object>> entry : LIZLLL.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(entry.getValue().get("msg_id"), str)) {
                str2 = key;
            }
        }
        return str2;
    }

    public static void LJIILJJIL(IGiftMessage giftMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        if (!LIZIZ(giftMessage)) {
            return;
        }
        String traceId = giftMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        LJ(traceId, "msg_id", String.valueOf(giftMessage.getMessageId()));
        JSONObject jSONObject = new JSONObject();
        LJJIIJ(giftMessage, jSONObject);
        LJIJ("mock_gift_message", traceId, jSONObject);
    }

    public static void LJIJJLI(String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        if (!C1641430shu.LIZIZ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errormessage", errorMessage);
        LJIJ("playExceptionEvent", "0", jSONObject);
        C1634920sXP.LIZ("0", errorMessage);
    }

    public static boolean LJJIJIIJI(IBaseUser iBaseUser) {
        String strLIZ;
        if (!((Boolean) C1641430shu.LIZLLL.getValue(null, C1641430shu.LIZ[2])).booleanValue()) {
            return false;
        }
        if (iBaseUser != null && (strLIZ = C1641480shz.LIZ(iBaseUser)) != null && strLIZ.length() != 0) {
            if (Intrinsics.areEqual(C1641480shz.LIZ(iBaseUser), LJI())) {
                return true;
            }
        } else {
            InterfaceC1636450sZs interfaceC1636450sZsLJIIJJI = LJIIJJI();
            if (interfaceC1636450sZsLJIIJJI != null && interfaceC1636450sZsLJIIJJI.isAnchor()) {
                return true;
            }
        }
        return false;
    }

    public static String LJIIIZ(String str, String str2) {
        Object obj;
        Map<String, Object> map = LIZLLL.get(str);
        if (map != null) {
            obj = map.get(str2);
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public static void LJIILL(String str, JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!C1641430shu.LIZIZ()) {
            return;
        }
        if (str != null && str.length() != 0) {
            LJIJ("mockGiftMessage", str, extra);
        } else {
            LJIJ("mockGiftMessage", "0", extra);
        }
    }

    public static void LJJIJIL(String transactionId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        if (!C1641430shu.LIZIZ()) {
            return;
        }
        LJ(transactionId, "log_id", "0");
        LJIIZILJ("sendGift fail", "send_gift_callback", 1, jSONObject, transactionId);
    }

    public static void LJIJJ(InterfaceC1642820sk9 interfaceC1642820sk9, int i) throws JSONException {
        if (!LIZLLL(interfaceC1642820sk9)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String traceId = interfaceC1642820sk9.getTraceId();
        if (traceId == null) {
            traceId = "";
        }
        if (traceId.length() == 0) {
            return;
        }
        jSONObject.put("status", i);
        LJJIIZ(interfaceC1642820sk9, jSONObject);
        LJIJ("notifyConsumeMsgEvent", traceId, jSONObject);
    }

    public static void LJIL(String errorMessage, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        if (!C1641430shu.LIZIZ()) {
            return;
        }
        if (str == null || str.length() == 0) {
            str = "0";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errormessage", errorMessage);
        LJIJ("playExceptionEvent", str, jSONObject);
        C1634920sXP.LIZ(str, errorMessage);
    }

    public static void LJJ(InterfaceC1642830skA effectMessage, JSONObject extra) throws JSONException {
        Intrinsics.checkNotNullParameter(effectMessage, "effectMessage");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!LIZJ(effectMessage)) {
            return;
        }
        extra.put("play_type", "mp4");
        LJJIII(effectMessage, extra);
        String traceId = effectMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        LJIJ("effect_play_begin", traceId, extra);
    }

    public static void LJJIJLIJ(InterfaceC1642830skA effectMessage, JSONObject extra) throws JSONException {
        Intrinsics.checkNotNullParameter(effectMessage, "effectMessage");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!LIZJ(effectMessage)) {
            return;
        }
        LJJIII(effectMessage, extra);
        String traceId = effectMessage.getTraceId();
        if (traceId == null) {
            traceId = "";
        }
        LJIJ("tryConsumeEffectMessageEvent", traceId, extra);
    }

    public final void onConsumeCGiftMessageEvent(InterfaceC1642820sk9 normalGiftMessage, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(normalGiftMessage, "normalGiftMessage");
        if (!LIZLLL(normalGiftMessage)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String traceId = normalGiftMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        LJJIIZ(normalGiftMessage, jSONObject);
        jSONObject.put("effectPlayDone", z);
        LJIJ("onConsumeCGiftMessageEvent", traceId, jSONObject);
    }

    public final void onConsumeTimeoutEvent(String msgIdStr, String assetId) {
        Intrinsics.checkNotNullParameter(msgIdStr, "msgIdStr");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        if (!C1641430shu.LIZIZ()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String strLJIIJ = LJIIJ(msgIdStr);
        if (strLJIIJ != null && strLJIIJ.length() != 0) {
            jSONObject.put("assertId", assetId);
            if (strLJIIJ == null) {
                strLJIIJ = "0";
            }
            LJIJ("onConsumeTimeoutEvent", strLJIIJ, jSONObject);
        }
    }

    public static void LJJIJIIJIL(String transactionId, C1642810sk8 giftParams) throws JSONException {
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(giftParams, "giftParams");
        if (C1641430shu.LIZ().getSendTrace()) {
            LIZ(transactionId, giftParams);
            return;
        }
        Single singleJust = Single.just(Unit.INSTANCE);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
        Single singleDoOnSuccess = singleJust.doOnSuccess(new AConsumerS119S0100000_32((Object) new AObjectS63S1100000_32(transactionId, giftParams, 1), 443));
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        singleDoOnSuccess.subscribeOn(schedulerMainThread).subscribe();
    }

    public static void LJJIII(InterfaceC1642830skA interfaceC1642830skA, JSONObject jSONObject) throws JSONException {
        String idString;
        jSONObject.put("gift_id", interfaceC1642830skA.getGiftId());
        jSONObject.put("msg_id", String.valueOf(interfaceC1642830skA.getMsgId()));
        jSONObject.put("effect_id", interfaceC1642830skA.getEffectId());
        jSONObject.put("priority", interfaceC1642830skA.getPriority());
        IBaseUser toUser = interfaceC1642830skA.getToUser();
        String strLIZ = null;
        if (toUser != null) {
            idString = toUser.getIdString();
        } else {
            idString = null;
        }
        jSONObject.put("toUser", idString);
        jSONObject.put("repeatCount", interfaceC1642830skA.getRepeatCount());
        jSONObject.put("logId", interfaceC1642830skA.getLogId());
        jSONObject.put("isIntercepted", interfaceC1642830skA.LIZ());
        IBaseUser fromUser = interfaceC1642830skA.getFromUser();
        if (fromUser != null) {
            strLIZ = C1641480shz.LIZ(fromUser);
        }
        jSONObject.put("fromUserId", strLIZ);
        jSONObject.put("interactGiftInfo", interfaceC1642830skA.getInteractGiftInfo());
        jSONObject.put("resourceLocalPath", interfaceC1642830skA.LJFF());
        jSONObject.put(MiPushMessage.KEY_DESC, interfaceC1642830skA.getDescription());
        jSONObject.put("isHarmony", false);
    }

    public static void LJJIIJ(IGiftMessage iGiftMessage, JSONObject jSONObject) throws JSONException {
        String idString;
        jSONObject.put("giftId", iGiftMessage.getGiftId());
        jSONObject.put("repeatCount", iGiftMessage.getRepeatCount());
        jSONObject.put("repeatEnd", iGiftMessage.getRepeatEnd());
        jSONObject.put("comboCount", iGiftMessage.getComboCount());
        jSONObject.put("groupCount", iGiftMessage.getGroupCount());
        jSONObject.put("groupId", iGiftMessage.getGroupId());
        IBaseUser toUser = iGiftMessage.getToUser();
        String idString2 = null;
        if (toUser != null) {
            idString = toUser.getIdString();
        } else {
            idString = null;
        }
        jSONObject.put("toUser", idString);
        jSONObject.put("isLocal", iGiftMessage.isLocal());
        jSONObject.put("logId", iGiftMessage.getLogId());
        String strValueOf = String.valueOf(iGiftMessage.getMessageId());
        if (strValueOf == null) {
            strValueOf = "";
        }
        jSONObject.put("msg_id", strValueOf);
        IBaseUser fromUser = iGiftMessage.getFromUser();
        if (fromUser != null) {
            idString2 = fromUser.getIdString();
        }
        jSONObject.put("fromUserId", idString2);
        jSONObject.put("isDisplayForSelf", iGiftMessage.getDisplayForSelf());
        jSONObject.put("interactGiftInfo", iGiftMessage.getInteractGiftInfo());
        jSONObject.put("roomFanTicketCount", iGiftMessage.getRoomFanTicketCount());
        jSONObject.put("fanTicketCount", iGiftMessage.getFanTicketCount());
        jSONObject.put("isUrgent", iGiftMessage.isUrgent());
        jSONObject.put("bannedDisplayEffects", iGiftMessage.getBannedDisplayEffects());
        if (LIZJ == 0) {
            LIZJ = ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getAppId();
        }
        jSONObject.put("appId", LIZJ);
        jSONObject.put("isHarmony", false);
    }

    public static void LJJIIZ(InterfaceC1642820sk9 interfaceC1642820sk9, JSONObject jSONObject) throws JSONException {
        String idString;
        jSONObject.put("giftId", interfaceC1642820sk9.getGiftId());
        jSONObject.put("giftInfo", interfaceC1642820sk9.getGiftInfo());
        jSONObject.put("giftEnd", interfaceC1642820sk9.LIZJ());
        jSONObject.put("comboCount", interfaceC1642820sk9.LIZLLL());
        jSONObject.put("groupCount", interfaceC1642820sk9.getGroupCount());
        jSONObject.put("groupId", interfaceC1642820sk9.getGroupId());
        IBaseUser toUser = interfaceC1642820sk9.getToUser();
        if (toUser != null) {
            idString = toUser.getIdString();
        } else {
            idString = null;
        }
        jSONObject.put("toUser", idString);
        jSONObject.put(MiPushMessage.KEY_MESSAGE_ID, String.valueOf(interfaceC1642820sk9.getMsgId()));
        jSONObject.put("isLocal", interfaceC1642820sk9.isLocal());
        jSONObject.put("logId", interfaceC1642820sk9.getLogId());
        jSONObject.put("fromUserId", interfaceC1642820sk9.getFromUserId());
        jSONObject.put("userJson", interfaceC1642820sk9.LJ());
        jSONObject.put("endDescription", interfaceC1642820sk9.LIZIZ());
        jSONObject.put(MiPushMessage.KEY_DESC, interfaceC1642820sk9.getDescription());
        jSONObject.put("isLocal", interfaceC1642820sk9.isLocal());
        jSONObject.put("assetId", interfaceC1642820sk9.getAssetId());
        if (LIZJ == 0) {
            LIZJ = ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getAppId();
        }
        jSONObject.put("appId", LIZJ);
        jSONObject.put("isHarmony", false);
    }

    public static void LIZ(String str, C1642810sk8 c1642810sk8) throws JSONException {
        InterfaceC1636450sZs interfaceC1636450sZsLJIIJJI;
        IRoom iRoomK6;
        InterfaceC1636450sZs interfaceC1636450sZsLJIIJJI2;
        IRoom iRoomK62;
        String anchorId;
        InterfaceC1636450sZs interfaceC1636450sZsLJIIJJI3;
        IRoom iRoomK63;
        String idStr;
        if (C1641430shu.LIZIZ() && (interfaceC1636450sZsLJIIJJI = LJIIJJI()) != null && (iRoomK6 = interfaceC1636450sZsLJIIJJI.k6()) != null) {
            String idStr2 = iRoomK6.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr2, "<get-idStr>(...)");
            String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
            String anchorId2 = iRoomK6.getAnchorId();
            Object obj = "";
            if (anchorId2 == null) {
                anchorId2 = "";
            }
            String str2 = c1642810sk8.LJIILLIIL;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gift_id", c1642810sk8.LIZ);
            jSONObject.put("toUserId", c1642810sk8.LIZJ);
            jSONObject.put("sendGiftFrom", c1642810sk8.LIZIZ.getSourceName());
            jSONObject.put("_toRoomId", c1642810sk8.LIZLLL);
            jSONObject.put("sendType", c1642810sk8.LJ);
            jSONObject.put("buffLevel", c1642810sk8.LJFF);
            jSONObject.put("isCustomizeGift", c1642810sk8.LJI);
            jSONObject.put("sendGiftStrategy", c1642810sk8.LJII.toString());
            jSONObject.put("groupCount", c1642810sk8.LJIIIIZZ);
            jSONObject.put("isProp", c1642810sk8.LJIIIZ);
            jSONObject.put("toEpisodeId", c1642810sk8.LJIIJ);
            jSONObject.put(Scene.SCENE_SERVICE, c1642810sk8.LJIIJJI);
            jSONObject.put("sendToAllMic", c1642810sk8.LJIIL);
            jSONObject.put(MiPushMessage.KEY_EXTRA, c1642810sk8.LJIILIIL);
            jSONObject.put("isHarmony", false);
            IGift iGift = c1642810sk8.LJIILL;
            if (iGift != null) {
                if (iGift.isFreeDisplay()) {
                    jSONObject.put("free_display", 1);
                } else {
                    jSONObject.put("free_display", 0);
                }
                if (iGift.getType() == 4) {
                    jSONObject.put("anchor_closed_sticker_effect_status", c1642810sk8.LJIJ);
                }
            }
            jSONObject.put("userTrace", str2);
            JSONArray jSONArray = new JSONArray();
            List<IBaseUser> list = c1642810sk8.LJIILJJIL;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((IBaseUserBase) it.next()).getIdString());
                }
            }
            jSONObject.put("toUserList", jSONArray);
            LJ(str, "gift_id", String.valueOf(c1642810sk8.LIZ));
            LJ(str, "room_id", idStr2);
            LJ(str, "anchor_id", anchorId2);
            LJ(str, "user_id", currentUserId);
            LJ(str, "link_type", "0");
            LJIJ("send_gift_api", str, jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action_trace", c1642810sk8.LJIILLIIL);
            Object obj2 = c1642810sk8.LJIIZILJ;
            if (obj2 != null) {
                obj = obj2;
            }
            jSONObject2.put("initial_state", obj);
            if (((Boolean) C1641430shu.LIZJ.getValue(null, C1641430shu.LIZ[1])).booleanValue() && (interfaceC1636450sZsLJIIJJI2 = LJIIJJI()) != null && (iRoomK62 = interfaceC1636450sZsLJIIJJI2.k6()) != null && (anchorId = iRoomK62.getAnchorId()) != null && (interfaceC1636450sZsLJIIJJI3 = LJIIJJI()) != null && (iRoomK63 = interfaceC1636450sZsLJIIJJI3.k6()) != null && (idStr = iRoomK63.getIdStr()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String currentUserId2 = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
                linkedHashMap.put("gift_id", LJIIIZ(str, "gift_id"));
                linkedHashMap.put("room_id", LJIIIZ(str, "room_id"));
                linkedHashMap.put("user_id", LJIIIZ(str, "user_id"));
                linkedHashMap.put("anchor_id", LJIIIZ(str, "anchor_id"));
                linkedHashMap.put("log_id", LJIIIZ(str, "log_id"));
                String strLJIIIZ = LJIIIZ(str, "link_type");
                if (strLJIIIZ == null) {
                    strLJIIIZ = ProfileManager.VERSION;
                }
                linkedHashMap.put("link_type", strLJIIIZ);
                JSONObject jSONObject3 = new JSONObject();
                C946760adT.LIZ(jSONObject3, jSONObject2);
                C1642910skI c1642910skI = new C1642910skI("send_gift_panel_action", "gift");
                JSONObject jSONObject4 = new JSONObject();
                JSONObject jSONObject5 = new JSONObject();
                JSONObject jSONObject6 = new JSONObject();
                C1642840skB c1642840skB = new C1642840skB(c1642910skI, jSONObject5, jSONObject6, jSONObject4);
                C1642910skI c1642910skI2 = c1642840skB.LIZ;
                c1642910skI2.LJFF(str);
                c1642910skI2.LIZJ(ProductId.REVENUE_GIFT_PANEL_SEND_ACTION);
                c1642910skI2.LJI(currentUserId2);
                c1642910skI2.LIZ.LJIIJJI = linkedHashMap;
                c1642910skI2.LJ("send_gift");
                c1642910skI2.LIZ.LJIIIZ = 0;
                c1642910skI2.LIZ(anchorId);
                c1642910skI2.LIZLLL(idStr);
                c1642910skI2.LIZIZ(String.valueOf(linkedHashMap.get("log_id")));
                C946760adT.LIZ(new C1642880skF(c1642840skB.LIZJ).LIZ, jSONObject3);
                ((InterfaceC1642850skC) C1486800ogV.LIZ(InterfaceC1642850skC.class)).T0(c1642910skI.LIZ, jSONObject5, jSONObject6, jSONObject4);
            }
        }
    }

    public static void LJIJ(String str, String transactionId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        if (!C1641430shu.LIZIZ()) {
            return;
        }
        LJIIZILJ("", str, 0, jSONObject, transactionId);
    }

    public static void LJ(String str, String str2, String str3) {
        Map<String, Object> map;
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = LIZLLL;
        if (concurrentHashMap.get(str) == null) {
            concurrentHashMap.put(str, new LinkedHashMap());
        }
        if (str2.length() != 0 && (map = concurrentHashMap.get(str)) != null) {
            map.put(str2, str3);
        }
    }

    public static void LJII(InterfaceC1642820sk9 normalGiftMessage, int i, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(normalGiftMessage, "normalGiftMessage");
        if (!LIZLLL(normalGiftMessage)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String traceId = normalGiftMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        LJJIIZ(normalGiftMessage, jSONObject);
        jSONObject.put("errorMsg", str);
        new JSONObject().put("result", i);
        LJIJ("dispatchToEffectMsgManagerEvent", traceId, jSONObject);
    }

    public static void LJIILIIL(InterfaceC1642820sk9 giftMessage, boolean z, String enableReason) throws JSONException {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        Intrinsics.checkNotNullParameter(enableReason, "enableReason");
        if (!LIZLLL(giftMessage)) {
            return;
        }
        String traceId = giftMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enableReason", enableReason);
        jSONObject.put("isEnable", z);
        LJJIIZ(giftMessage, jSONObject);
        LJIJ("managerReceiveGiftMessageEvent", traceId, jSONObject);
    }

    public static void LJJI(long j, String state, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!C1641430shu.LIZIZ()) {
            return;
        }
        String strLJIIJ = LJIIJ(String.valueOf(j));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("giftID", LJIIIIZZ(String.valueOf(j)));
        if (strLJIIJ != null && strLJIIJ.length() != 0) {
            LJIJ(state, strLJIIJ, jSONObject);
            if (z) {
                LIZLLL.remove(strLJIIJ);
            }
        }
    }

    public static void LJJII(NormalGiftMessage giftMessage, boolean z, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        if (!LIZLLL(giftMessage)) {
            return;
        }
        String traceId = giftMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z);
        jSONObject.put("download_time", String.valueOf(j));
        LJJIIZ(giftMessage, jSONObject);
        LJIJ("preDownloadAssetForGiftMessageEvent", traceId, jSONObject);
    }

    public final void onMsgLoadEffectOnceEvent(InterfaceC1642830skA effectMessage, int i, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(effectMessage, "effectMessage");
        if (!LIZJ(effectMessage)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("queueSize", i);
        jSONObject.put("isSuccess", i2);
        LJJIII(effectMessage, jSONObject);
        String traceId = effectMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        LJIJ("onMsgLoadEffectOnceEvent", traceId, jSONObject);
    }

    public final void onPlayEffectGiftEvent(InterfaceC1642830skA effectMessage, IAssetsModel assets, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(effectMessage, "effectMessage");
        Intrinsics.checkNotNullParameter(assets, "assets");
        if (!LIZJ(effectMessage)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, i);
        jSONObject.put("assetId", assets.getId());
        jSONObject.put("resourceType", assets.getResourceType());
        LJJIII(effectMessage, jSONObject);
        String traceId = effectMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        LJIJ("onPlayEffectGiftEvent", traceId, jSONObject);
    }

    public static void LJIIL(InterfaceC1642830skA effectMessage, IAssetsModel assets, Integer num) throws JSONException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(effectMessage, "effectMessage");
        Intrinsics.checkNotNullParameter(assets, "assets");
        if (!LIZJ(effectMessage)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iIntValue);
        jSONObject.put("assetId", assets.getId());
        jSONObject.put("play_type", "lynx");
        LJJIII(effectMessage, jSONObject);
        String traceId = effectMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        LJIJ("effect_play_begin", traceId, jSONObject);
    }

    public static void LJJIIJZLJL(InterfaceC1642820sk9 giftMessage, int i, List mListeners) throws JSONException {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        Intrinsics.checkNotNullParameter(mListeners, "mListeners");
        if (!LIZLLL(giftMessage)) {
            return;
        }
        String traceId = giftMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("queueSize", i);
        LJJIIZ(giftMessage, jSONObject);
        for (Object obj : mListeners) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener");
            sb.append(0);
            jSONObject.put(StringBuilderCache.release(sb), obj);
        }
        LJIJ("putMsgIntoQueueEvent", traceId, jSONObject);
    }

    public final void onStickerGiftFirstFrameEvent(String str, JSONObject jSONObject, Map<String, String> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (str != null && str.length() != 0) {
            LJIJ("effect_first_frame", str, jSONObject);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(param);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
            new C20924216nd(c1611370rvQYP0);
            ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_effect_render", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    public static void LJJIIZI(IGiftMessage iGiftMessage, boolean z, boolean z2) throws JSONException {
        String string;
        String idString;
        if (iGiftMessage == null || !LIZIZ(iGiftMessage)) {
            return;
        }
        String traceId = iGiftMessage.getTraceId();
        String str = "0";
        if (traceId == null) {
            traceId = "0";
        }
        if (!iGiftMessage.isLocal()) {
            String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
            LJ(traceId, "msg_id", String.valueOf(iGiftMessage.getMessageId()));
            String strValueOf = String.valueOf(iGiftMessage.getGiftId());
            if (strValueOf == null) {
                strValueOf = "0";
            }
            LJ(traceId, "gift_id", strValueOf);
            ICommonMessageData commonData = iGiftMessage.getCommonData();
            if (commonData == null || (string = Long.valueOf(commonData.getRoomId()).toString()) == null) {
                string = "0";
            }
            LJ(traceId, "room_id", string);
            IBaseUser toUser = iGiftMessage.getToUser();
            if (toUser == null || (idString = toUser.getIdString()) == null) {
                idString = currentUserId;
            }
            LJ(traceId, "anchor_id", idString);
            if (currentUserId != null) {
                str = currentUserId;
            }
            LJ(traceId, "user_id", str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("quick_play", z2);
        LJJIIJ(iGiftMessage, jSONObject);
        new JSONObject().put("isViewValid", z);
        String traceId2 = iGiftMessage.getTraceId();
        if (traceId2 == null) {
            traceId2 = "";
        }
        LJIJ("receive_gift_message", traceId2, jSONObject);
    }

    public static void LJJIJ(IGiftMessage iGiftMessage, boolean z, int i) throws JSONException {
        String string;
        String idString;
        if (iGiftMessage == null || !LIZIZ(iGiftMessage)) {
            return;
        }
        String traceId = iGiftMessage.getTraceId();
        String str = "0";
        if (traceId == null) {
            traceId = "0";
        }
        if (!iGiftMessage.isLocal()) {
            String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
            LJ(traceId, "msg_id", String.valueOf(iGiftMessage.getMessageId()));
            String strValueOf = String.valueOf(iGiftMessage.getGiftId());
            if (strValueOf == null) {
                strValueOf = "0";
            }
            LJ(traceId, "gift_id", strValueOf);
            ICommonMessageData commonData = iGiftMessage.getCommonData();
            if (commonData == null || (string = Long.valueOf(commonData.getRoomId()).toString()) == null) {
                string = "0";
            }
            LJ(traceId, "room_id", string);
            IBaseUser toUser = iGiftMessage.getToUser();
            if (toUser == null || (idString = toUser.getIdString()) == null) {
                idString = currentUserId;
            }
            LJ(traceId, "anchor_id", idString);
            if (currentUserId != null) {
                str = currentUserId;
            }
            LJ(traceId, "user_id", str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("quick_play", false);
        jSONObject.put("flag_code", i);
        LJJIIJ(iGiftMessage, jSONObject);
        new JSONObject().put("isViewValid", z);
        LJIJ("receive_gift_msg_pre_intercept", traceId, jSONObject);
    }

    public static void LJJIFFI(int i, long j, long j2, long j3) throws JSONException {
        String strLJIIJ;
        if (C1641430shu.LIZIZ() && (strLJIIJ = LJIIJ(String.valueOf(j))) != null && strLJIIJ.length() != 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msgId", j);
            jSONObject.put("playStartResult", i);
            jSONObject.put("giftId", j2);
            jSONObject.put("effectId", j3);
            LJIJ("playerStartResultEvent", strLJIIJ, jSONObject);
        }
    }

    public static void LJIILLIIL(IGiftMessage giftMessage, String step, int i, String str, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(giftMessage, "giftMessage");
        Intrinsics.checkNotNullParameter(step, "step");
        if (!LIZIZ(giftMessage)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        LJJIIJ(giftMessage, jSONObject);
        String traceId = giftMessage.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        LJIIZILJ(str, step, i, jSONObject, traceId);
    }

    public static void LJIJI(InterfaceC1642830skA message, String step, int i, String str, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(step, "step");
        if (!LIZJ(message)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        LJJIII(message, jSONObject);
        String traceId = message.getTraceId();
        if (traceId == null) {
            traceId = "0";
        }
        LJIIZILJ(str, step, i, jSONObject, traceId);
    }

    public static void LJIIZILJ(String str, String str2, int i, JSONObject jSONObject, String str3) {
        InterfaceC1636450sZs interfaceC1636450sZsLJIIJJI;
        IRoom iRoomK6;
        JSONObject jSONObject2 = jSONObject;
        if (C1641430shu.LIZIZ() && (interfaceC1636450sZsLJIIJJI = LJIIJJI()) != null && (iRoomK6 = interfaceC1636450sZsLJIIJJI.k6()) != null) {
            iRoomK6.getId();
            String anchorId = iRoomK6.getAnchorId();
            String str4 = "";
            if (anchorId == null) {
                anchorId = "";
            }
            String idStr = iRoomK6.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
            linkedHashMap.put("gift_id", LJIIIZ(str3, "gift_id"));
            linkedHashMap.put("room_id", LJIIIZ(str3, "room_id"));
            linkedHashMap.put("user_id", LJIIIZ(str3, "user_id"));
            linkedHashMap.put("anchor_id", LJIIIZ(str3, "anchor_id"));
            linkedHashMap.put("log_id", LJIIIZ(str3, "log_id"));
            String strLJIIIZ = LJIIIZ(str3, "link_type");
            if (strLJIIIZ == null) {
                strLJIIIZ = ProfileManager.VERSION;
            }
            linkedHashMap.put("link_type", strLJIIIZ);
            C1642910skI c1642910skI = new C1642910skI("live_send_gift", "gift");
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            C1642840skB c1642840skB = new C1642840skB(c1642910skI, jSONObject4, jSONObject5, jSONObject3);
            C1642910skI c1642910skI2 = c1642840skB.LIZ;
            c1642910skI2.LJFF(str3);
            c1642910skI2.LIZJ(ProductId.REVENUE_SEND_GIFT);
            c1642910skI2.LJI(currentUserId);
            c1642910skI2.LIZ.LJIIJJI = linkedHashMap;
            if (str2 == null) {
                str2 = "";
            }
            c1642910skI2.LJ(str2);
            c1642910skI2.LIZ.LJIIIZ = Integer.valueOf(i);
            if (str != null) {
                str4 = str;
            }
            c1642910skI2.LIZ.LJIIJ = str4;
            c1642910skI2.LIZ(anchorId);
            c1642910skI2.LIZLLL(idStr);
            c1642910skI2.LIZIZ(String.valueOf(linkedHashMap.get("log_id")));
            C1642880skF c1642880skF = new C1642880skF(c1642840skB.LIZLLL);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            C946760adT.LIZ(c1642880skF.LIZ, jSONObject2);
            ((InterfaceC1642850skC) C1486800ogV.LIZ(InterfaceC1642850skC.class)).T0(c1642910skI.LIZ, jSONObject4, jSONObject5, jSONObject3);
        }
    }

    public static void LJJIJL(ISendGiftResult ISendGiftResult, String traceId, String logId, long j, long j2) throws JSONException {
        Intrinsics.checkNotNullParameter(ISendGiftResult, "ISendGiftResult");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (!C1641430shu.LIZIZ()) {
            return;
        }
        LJ(traceId, "log_id", logId);
        for (IGiftResultData iGiftResultData : ISendGiftResult.getGifts()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("giftId", iGiftResultData.getGiftId());
            jSONObject.put("buffLevel", iGiftResultData.getBuffLevel());
            jSONObject.put("comboCount", iGiftResultData.getComboCount());
            jSONObject.put("groupCount", iGiftResultData.getGroupCount());
            jSONObject.put("repeatCount", iGiftResultData.getRepeatCount());
            jSONObject.put("msgId", String.valueOf(iGiftResultData.getMsgId()));
            jSONObject.put("describe", iGiftResultData.getDescribe());
            jSONObject.put("logId", logId);
            jSONObject.put("duration", j2 - j);
            jSONObject.put("isHarmony", false);
            LJIJ("send_gift_callback", traceId, jSONObject);
        }
    }
}
