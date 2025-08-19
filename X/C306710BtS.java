package X;

import android.os.SystemClock;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0BtS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306710BtS {
    public static long LIZ;
    public static boolean LIZIZ;

    public static String LJFF(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "none" : "rush" : "fight" : "start";
    }

    public static void LJI() {
        String str;
        if (LIZ == 0) {
            return;
        }
        String strValueOf = String.valueOf((SystemClock.uptimeMillis() - LIZ) / 1000);
        LIZ = 0L;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("play_mode", "boom");
        linkedHashMap.put("duration", strValueOf);
        C306580BtF.k.getClass();
        if (C306570BtE.LIZLLL()) {
            str = "ongoing";
        } else {
            str = "over";
        }
        linkedHashMap.put("play_stage", str);
        linkedHashMap.put("play_period", LJFF(C306570BtE.LIZ()));
        LIZLLL(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link_duration", linkedHashMap, IRoom.class);
    }

    public static void LJII() {
        String str;
        if (LIZ != 0) {
            return;
        }
        LIZ = SystemClock.uptimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("play_mode", "boom");
        C306580BtF.k.getClass();
        if (C306570BtE.LIZLLL()) {
            str = "ongoing";
        } else {
            str = "over";
        }
        linkedHashMap.put("play_stage", str);
        linkedHashMap.put("play_period", LJFF(C306570BtE.LIZ()));
        LIZLLL(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_link", linkedHashMap, IRoom.class);
    }

    public static void LIZ(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        HashMap map = (HashMap) logMap;
        String str = (String) map.get("play_type");
        if (str == null) {
            str = "";
        }
        String str2 = "bomb";
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "bomb", false, 2, (Object) null)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        if (str.length() > 0) {
            str2 = ",bomb";
        }
        sb.append(str2);
        map.put("play_type", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(Map map) {
        String str;
        IGuestBattleInfo iGuestBattleInfoLJ;
        Long lValueOf;
        C306480Bt5.h.getClass();
        InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
        if (interfaceC306190BscLIZ != null && (iGuestBattleInfoLJ = interfaceC306190BscLIZ.LJ()) != null && (lValueOf = Long.valueOf(iGuestBattleInfoLJ.getUiType())) != null && lValueOf.longValue() != 2 && lValueOf.longValue() == 1) {
            str = "flexible";
        } else {
            str = "classic";
        }
        map.put("play_layout", str);
    }

    public static void LJ(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        map.put("user_id", currentUserIdStr);
        map.put("user_cnt", String.valueOf(C309430Bxq.LJJJI()));
        map.put("game_name", "bomb");
        map.put("request_page", requestPage);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIIIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_game_window_show", map, IRoom.class);
    }

    public static void LIZJ(Map params, boolean z) {
        IGuestBattleInfo iGuestBattleInfoLJ;
        IGuestBattleInfo iGuestBattleInfoLJ2;
        Intrinsics.checkNotNullParameter(params, "params");
        Integer numValueOf = null;
        if (z) {
            C306580BtF.k.getClass();
            if (C306570BtE.LJ()) {
                C306480Bt5.h.getClass();
                InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
                if (interfaceC306190BscLIZ != null && (iGuestBattleInfoLJ2 = interfaceC306190BscLIZ.LJ()) != null) {
                    numValueOf = Integer.valueOf(iGuestBattleInfoLJ2.getScoreType());
                }
                params.put("compete_mode", String.valueOf(numValueOf));
                LIZLLL(params);
                params.put("play_period", LJFF(C306570BtE.LIZ()));
                return;
            }
            return;
        }
        C306480Bt5.h.getClass();
        InterfaceC306190Bsc interfaceC306190BscLIZ2 = C306470Bt4.LIZ();
        if (interfaceC306190BscLIZ2 != null && (iGuestBattleInfoLJ = interfaceC306190BscLIZ2.LJ()) != null) {
            numValueOf = Integer.valueOf(iGuestBattleInfoLJ.getScoreType());
        }
        params.put("compete_mode", String.valueOf(numValueOf));
        LIZLLL(params);
    }

    public static void LIZIZ(int i, int i2, String actionType, int i3, String result, String requestPage, boolean z) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        map.put("user_cnt", String.valueOf(C309430Bxq.LJJJI()));
        map.put("game_name", "bomb");
        map.put("game_time", String.valueOf(i));
        map.put("action_type", actionType);
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_anchor_in", obj);
        if (i3 == 1) {
            str = "flexible";
        } else {
            str = "classic";
        }
        map.put("play_layout", str);
        if (result.length() > 0) {
            map.put("result", result);
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        if (!TalkRoomLogUtils.LJJIIZ()) {
            str2 = "0";
        }
        map.put("if_enlarge", str2);
        map.put("request_page", requestPage);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        TalkRoomLogUtils.LLIIIZ(map);
        map.put("compete_mode", String.valueOf(i2));
        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_game_window_start_result", map, IRoom.class);
    }
}
