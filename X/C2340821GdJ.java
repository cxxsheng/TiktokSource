package X;

import android.os.SystemClock;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.ServerTimeExtra;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340821GdJ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        LiveLocalLifeUtil.LIZ.getClass();
        if (LiveLocalLifeUtil.LIZJ && Intrinsics.areEqual("enter", str)) {
            return "cood_boot";
        }
        if (Intrinsics.areEqual("enter", str)) {
            return "enter";
        }
        if (Intrinsics.areEqual("push", str)) {
            return "push";
        }
        if (Intrinsics.areEqual("update", str)) {
            return "message";
        }
        return null;
    }

    public static void LJ(String str, String str2, Map map) {
        Map<String, Object> map2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            Object key = entry.getKey();
            if (key != null) {
                linkedHashMap.put(key, entry.getValue());
            }
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str);
        if (liveLocalLifeViewModelLIZ != null && (map2 = liveLocalLifeViewModelLIZ.B) != null) {
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        LiveLocalLifeUtil.LIZ.getClass();
        linkedHashMap.put("gecko_id", LiveLocalLifeUtil.LJI());
        C2340401Gcd.LIZ(str2, linkedHashMap, false);
    }

    public static void LJFF(String roomId, LiveLocalLifeMessage message, Map map) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(message, "message");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, String.valueOf(message.type));
        linkedHashMap.put("update_type", String.valueOf(message.getUpdateType()));
        String str = message.body;
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("body", str);
        C2341861Gez c2341861Gez = message.messageBody;
        if (c2341861Gez != null) {
            linkedHashMap.put("delay_time", String.valueOf(System.currentTimeMillis() - c2341861Gez.LIZLLL()));
        }
        linkedHashMap.put("room_id", roomId);
        linkedHashMap.putAll(map);
        C1002310c54.LIZJ("live_life_message", linkedHashMap);
    }

    public static void LIZIZ(String uniqueKey, String event, Map map) {
        String str;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(event, "event");
        if (map == null) {
            map = new LinkedHashMap();
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(uniqueKey);
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("anchor_id", liveLocalLifeRoomInfoLJFF.getAnchorId());
        pairArr[1] = TuplesKt.to("room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
        pairArr[2] = TuplesKt.to("enter_from_merge", liveLocalLifeRoomInfoLJFF.getEnterFromMerge());
        pairArr[3] = TuplesKt.to("enter_method", liveLocalLifeRoomInfoLJFF.getEnterMethod());
        pairArr[4] = TuplesKt.to("request_id", liveLocalLifeRoomInfoLJFF.getRequestId());
        pairArr[5] = TuplesKt.to("action_type", liveLocalLifeRoomInfoLJFF.getActionType());
        pairArr[6] = TuplesKt.to("log_extra", liveLocalLifeRoomInfoLJFF.getLogExtra());
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            str = "live_window_interact_area";
        } else {
            str = "live_detail";
        }
        pairArr[7] = TuplesKt.to("life_live_event_page", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(liveLocalLifeRoomInfoLJFF.getClickMethod())) {
            mapMutableMapOf.put("click_method", liveLocalLifeRoomInfoLJFF.getClickMethod());
        }
        mapMutableMapOf.putAll(map);
        C1002310c54.LIZJ(event, mapMutableMapOf);
    }

    public static void LIZJ(long j, String uniqueKey, Throwable th, boolean z) {
        String localizedMessage;
        String str;
        int cronetInternalErrorCode;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            localizedMessage = String.valueOf(cronetInternalErrorCode);
        } else if (th != null) {
            localizedMessage = th.getLocalizedMessage();
        } else {
            localizedMessage = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", String.valueOf(SystemClock.elapsedRealtime() - j));
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        linkedHashMap.put("status", str);
        linkedHashMap.put("location", "live_card");
        linkedHashMap.put("time", "0");
        if (localizedMessage != null) {
            linkedHashMap.put("error_code", localizedMessage);
        }
        LJ(uniqueKey, "live_life_performance_picture_net_request", linkedHashMap);
    }

    public static void LIZLLL(long j, String uniqueKey, long j2, String fmpResult, long j3, String str, long j4) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(fmpResult, "fmpResult");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", String.valueOf(j));
        linkedHashMap.put("render_duration", String.valueOf(j2));
        if (j4 > 0) {
            linkedHashMap.put("enter_room_duration", String.valueOf(j4));
        }
        linkedHashMap.put("location", "live_card");
        linkedHashMap.put("live_platform_duration", String.valueOf(j3));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("from", str);
        linkedHashMap.put("fmp_result", fmpResult);
        LJ(uniqueKey, "live_life_performance_first_frame", linkedHashMap);
    }

    public static void LJI(String uniqueKey, long j, boolean z, String str, Throwable th, String str2, ServerTimeExtra serverTimeExtra, String str3, String str4, String str5, int i) {
        String strValueOf;
        String str6;
        String localizedMessage;
        int cronetInternalErrorCode;
        String cardNeedShow = str;
        Throwable th2 = th;
        String str7 = str2;
        String requestType = str5;
        String stickerNeedShow = str4;
        if ((i & 16) != 0) {
            cardNeedShow = "0";
        }
        String str8 = null;
        if ((i & 32) != 0) {
            th2 = null;
        }
        if ((i & 64) != 0) {
            str7 = null;
        }
        if ((i & 128) != 0) {
            serverTimeExtra = null;
        }
        if ((i & 256) == 0) {
            str8 = str3;
        }
        if ((i & 512) != 0) {
            stickerNeedShow = "0";
        }
        if ((i & 1024) != 0) {
            requestType = "network";
        }
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(cardNeedShow, "cardNeedShow");
        Intrinsics.checkNotNullParameter(stickerNeedShow, "stickerNeedShow");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        if (th2 instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th2;
            if (cronetIOException.getStatusCode() != 0) {
                cronetInternalErrorCode = cronetIOException.getStatusCode();
            } else {
                cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
            }
            strValueOf = String.valueOf(cronetInternalErrorCode);
        } else {
            strValueOf = "-10001";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", String.valueOf(j));
        if (z) {
            str6 = "success";
        } else {
            str6 = "fail";
        }
        linkedHashMap.put("status", str6);
        linkedHashMap.put("location", "live_card");
        linkedHashMap.put("time", "0");
        linkedHashMap.put("card_need_show", cardNeedShow);
        if (str7 != null) {
            linkedHashMap.put("from", str7);
        }
        linkedHashMap.put("error_code", strValueOf);
        if (th2 == null || (localizedMessage = th2.getLocalizedMessage()) == null) {
            localizedMessage = "";
        }
        linkedHashMap.put("error_msg", localizedMessage);
        if (str8 != null) {
            linkedHashMap.put(Scene.SCENE_SERVICE, str8);
        }
        linkedHashMap.put("sticker_need_show", stickerNeedShow);
        linkedHashMap.put("request_type", requestType);
        if (serverTimeExtra != null) {
            long serverEndTime = serverTimeExtra.getServerEndTime() - serverTimeExtra.getServerStartTime();
            linkedHashMap.put("server_inner_time", String.valueOf(serverEndTime));
            linkedHashMap.put("link_time", String.valueOf(j - serverEndTime));
        }
        LJ(uniqueKey, "live_life_performance_net_request", linkedHashMap);
    }
}
