package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ntO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456350ntO {
    public static C1451550nle LIZ;

    public static Map LJ() {
        String anchorId;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        Object objValueOf = "";
        if (roomContextLIZLLL == null || (room2 = roomContextLIZLLL.getRoom()) == null || (value2 = room2.getValue()) == null || (anchorId = value2.getAnchorId()) == null) {
            anchorId = "";
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
            objValueOf = Long.valueOf(value.getRoomId());
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", anchorId), TuplesKt.to("room_id", String.valueOf(objValueOf)));
    }

    public static void LIZ(String btn) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        Map<String, String> mapLJ = LJ();
        mapLJ.put("window_type", btn);
        C2359291HGy.LIZLLL().sendLog("livesdk_suspension_window_btn_click", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickFullWindowBtn:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(MenuType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, String> mapLJ = LJ();
        mapLJ.put("window_type", LJFF(type));
        C2359291HGy.LIZLLL().sendLog("livesdk_suspension_window_btn_click", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickMenuTab:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
    }

    public static void LIZJ(String btn) {
        Intrinsics.checkNotNullParameter(btn, "btn");
        Map<String, String> mapLJ = LJ();
        mapLJ.put("btn_type", btn);
        C2359291HGy.LIZLLL().sendLog("livesdk_suspension_window_setup_btn_click", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickSetupWindowBtn:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
    }

    public static String LJFF(MenuType menuType) {
        int i = C1456310ntK.LIZIZ[menuType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return "";
                    }
                    return "setup_tab";
                }
                return "promote_tab";
            }
            return "gift_tab";
        }
        return "message_tab";
    }

    public static String LJII(AbstractC1456370ntQ abstractC1456370ntQ) {
        if (Intrinsics.areEqual(abstractC1456370ntQ, C1456410ntU.LIZ)) {
            return "stick_edge";
        }
        if (Intrinsics.areEqual(abstractC1456370ntQ, C1456390ntS.LIZ)) {
            return "default";
        }
        if (Intrinsics.areEqual(abstractC1456370ntQ, C1456380ntR.LIZ)) {
            return "open";
        }
        if (Intrinsics.areEqual(abstractC1456370ntQ, new AbstractC1456370ntQ() { // from class: X.0ntP
        })) {
            return "destroy";
        }
        if (Intrinsics.areEqual(abstractC1456370ntQ, C1456400ntT.LIZ)) {
            return "init";
        }
        return "";
    }

    public static void LJIIJJI(AbstractC1456370ntQ abstractC1456370ntQ) {
        Map<String, String> mapLJ = LJ();
        mapLJ.put("ball_status", LJII(abstractC1456370ntQ));
        C2359291HGy.LIZLLL().sendLog("livesdk_suspension_ball_show", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
        LJIIIIZZ(abstractC1456370ntQ, null);
    }

    @JvmStatic
    public static final void LJIIL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, String> mapLJ = LJ();
        mapLJ.put("ball_status", type);
        C2359291HGy.LIZLLL().sendLog("livesdk_suspension_ball_show", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
    }

    public static void LJIILJJIL(int i) {
        String str;
        if (i == 3) {
            str = "network_lag";
        } else {
            str = "";
            if (i == 4) {
                str = "network_no";
            }
        }
        Map<String, String> mapLJ = LJ();
        mapLJ.put("abnormal_reason", "network");
        mapLJ.put("network_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_function_abnormal_show", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNetPerfState:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
    }

    public static void LJIILL(int i) {
        String str;
        if (i == 3) {
            str = "severe_hot";
        } else {
            str = "";
            if (i == 2) {
                str = "obvious_hot";
            }
        }
        Map<String, String> mapLJ = LJ();
        mapLJ.put("abnormal_reason", "temperature");
        mapLJ.put("network_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_function_abnormal_show", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showTempPerfState:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
    }

    public static void LJIILLIIL(AbstractC1456370ntQ curState) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        Map<String, String> mapLJ = LJ();
        mapLJ.put("ball_status", LJII(curState));
        C2359291HGy.LIZLLL().sendLog("livesdk_suspension_ball_click", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transitionFrom:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
    }

    public static String LJI(MessageSource messageSource) {
        switch (C1456310ntK.LIZ[messageSource.ordinal()]) {
            case 1:
                return "live_conflict_authorize";
            case 2:
                return "internet_break_back";
            case 3:
                return "live_abnormal_back";
            case 4:
                return "live_pause_error";
            case 5:
                return "live_pause_recover";
            case 6:
                return "live_porn";
            case 7:
                return "microphone_quiet_back";
            case 8:
                return "without_headphone";
            case 9:
                return "device_hot";
            case 10:
                return "low_volume";
            case 11:
                return "promote";
            case 12:
                return "introduce";
            case 13:
                return "remind_authorize";
            case 14:
                return "gift_info";
            case 15:
                return UGCMonitor.EVENT_COMMENT;
            case 16:
                return "reminder_restart";
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return "team_application";
            default:
                return "";
        }
    }

    public static void LJIILIIL(MenuType type) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, String> mapLJ = LJ();
        String strLJFF = LJFF(type);
        if (strLJFF.length() == 0) {
            return;
        }
        mapLJ.put("window_type", strLJFF);
        C2359291HGy.LIZLLL().sendLog("livesdk_suspension_window_show", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showMenuPanel:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        int i = C1456310ntK.LIZIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "setup_page";
                    }
                } else {
                    str = "promote_page";
                }
            } else {
                str = "gift_page";
            }
        } else {
            str = "msg_page";
        }
        LJIIIIZZ(c1456380ntR, str);
    }

    public static void LIZLLL(String callUserId, String type) {
        Intrinsics.checkNotNullParameter(callUserId, "callUserId");
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, String> mapLJ = LJ();
        mapLJ.put("call_user_id", callUserId);
        mapLJ.put("btn_type", type);
        C2359291HGy.LIZLLL().sendLog("livesdk_interact_call_info_click", mapLJ, new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickVoiceLinkMessage:");
        sb.append(mapLJ);
        FloatWindowDebugLog.LIZIZ("FloatWindowTeaLog", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJIIIIZZ(AbstractC1456370ntQ abstractC1456370ntQ, String str) {
        if (abstractC1456370ntQ == null) {
            C1451550nle c1451550nle = LIZ;
            if (c1451550nle != null) {
                LJIIJ(c1451550nle, false);
            }
            LIZ = null;
            return;
        }
        if (Intrinsics.areEqual(abstractC1456370ntQ, C1456380ntR.LIZ) && str == null) {
            return;
        }
        C1451550nle c1451550nle2 = LIZ;
        if (c1451550nle2 == null) {
            LIZ = new C1451550nle(LJII(abstractC1456370ntQ), str, System.currentTimeMillis());
        } else {
            LJIIJ(c1451550nle2, false);
            LIZ = new C1451550nle(LJII(abstractC1456370ntQ), str, System.currentTimeMillis());
        }
    }

    @JvmStatic
    public static final void LJIIIZ(String status, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!Intrinsics.areEqual(status, "back_to_front") && !Intrinsics.areEqual(status, "unknown")) {
            C1451550nle c1451550nle = new C1451550nle(status, str, System.currentTimeMillis());
            C1451550nle c1451550nle2 = LIZ;
            if (c1451550nle2 == null) {
                LIZ = c1451550nle;
                return;
            } else {
                if (!Intrinsics.areEqual(c1451550nle2, c1451550nle)) {
                    C1451550nle c1451550nle3 = LIZ;
                    if (c1451550nle3 != null) {
                        LJIIJ(c1451550nle3, false);
                    }
                    LIZ = c1451550nle;
                    return;
                }
                return;
            }
        }
        C1451550nle c1451550nle4 = LIZ;
        if (c1451550nle4 != null) {
            LJIIJ(c1451550nle4, false);
        }
        LIZ = null;
    }

    public static void LJIIJ(C1451550nle c1451550nle, boolean z) {
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("ball_status", c1451550nle.LIZ);
        String str = c1451550nle.LIZIZ;
        if (str == null) {
            str = "null";
        }
        pairArr[1] = TuplesKt.to("page_type", str);
        pairArr[2] = TuplesKt.to("duration", String.valueOf(((System.currentTimeMillis() - c1451550nle.LIZJ) * 1.0d) / 1000));
        pairArr[3] = TuplesKt.to("is_end", String.valueOf(z));
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        mapHashMapOf.putAll(LJ());
        C2359291HGy.LIZLLL().sendLog("livesdk_suspension_ball_show_duration", mapHashMapOf, new Object[0]);
    }
}
