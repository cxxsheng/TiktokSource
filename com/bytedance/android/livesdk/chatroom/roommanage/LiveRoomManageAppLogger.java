package com.bytedance.android.livesdk.chatroom.roommanage;

import X.C04YG;
import X.C0C7G;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1485280oe3;
import X.InterfaceC1702306eo;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS16S0010000_5;
import kotlin.jvm.internal.ALambdaS1S2010000_5;
import kotlin.jvm.internal.ALambdaS38S0010000_30;
import kotlin.jvm.internal.ALambdaS4S1010000_5;
import kotlin.jvm.internal.ALambdaS4S2010000_30;
import kotlin.jvm.internal.ALambdaS81S1000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveRoomManageAppLogger {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    @JvmStatic
    public static final void LJII() {
        LJIJJLI("livesdk_admin_privilege_set_show", AFLambdaS388S0000000_30.get$arr$(274));
    }

    @JvmStatic
    public static final void LJIIIZ() {
        LJIJJLI("livesdk_anchor_admin_list_click", AFLambdaS388S0000000_30.get$arr$(275));
    }

    @JvmStatic
    public static final void LJIIJ() {
        LJIJJLI("livesdk_anchor_admin_list_show", AFLambdaS388S0000000_30.get$arr$(276));
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && roomContextLIZLLL.Fo1()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL2.isAnchor()) != null && !interfaceC1702306eoIsAnchor.getValue().booleanValue() && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && roomContextLIZLLL.isMediaRoom()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIIL(boolean z) {
        LJIJJLI("livesdk_anchor_blocklist_show", new ALambdaS16S0010000_5(z, 2));
    }

    @JvmStatic
    public static final void LJIILJJIL(boolean z) {
        LJIJJLI("livesdk_anchor_mute_list_show", new ALambdaS16S0010000_5(z, 3));
    }

    @JvmStatic
    public static final void LJIILL(final boolean z) {
        final String str = "admin_page";
        LJIJJLI("livesdk_anchor_room_manage_click", new Function1<HashMap<String, String>, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger$sendAnchorRoomManageClickEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, String> map) {
                String str2;
                HashMap<String, String> sendEvent = map;
                Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
                if (z) {
                    str2 = "anchor";
                } else {
                    str2 = "user";
                }
                sendEvent.put("user_type", str2);
                sendEvent.put("event_page", "live_take_detail");
                sendEvent.put("request_page", str);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJIILLIIL(boolean z) {
        LJIJJLI("livesdk_anchor_set_page_click", new ALambdaS38S0010000_30(z, 9));
    }

    @JvmStatic
    public static final void LJIIZILJ(boolean z) {
        LJIJJLI("livesdk_anchor_set_page_show", new ALambdaS38S0010000_30(z, 10));
    }

    @JvmStatic
    public static final void LJJII(boolean z) {
        LJIJJLI("livesdk_stopword_set", new ALambdaS16S0010000_5(z, 4));
    }

    @JvmStatic
    public static final void LJFF(String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        LJIJJLI("livesdk_admin_privilege_button_click", new ALambdaS81S1000000_30(buttonType, 8));
    }

    @JvmStatic
    public static final void LJI(final String name, final String status) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(status, "status");
        LJIJJLI("livesdk_admin_privilege_set_click", new Function1<HashMap<String, String>, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger$sendAdminPrivilegeClickEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, String> map) {
                HashMap<String, String> sendEvent = map;
                Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
                sendEvent.put("event_page", "live_take_detail");
                sendEvent.put("function_status", status);
                sendEvent.put("function_name", name);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LJIJ(String toUserId, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LJIJJLI("livesdk_blocklist_click", new ALambdaS4S1010000_5(z, toUserId, 0));
    }

    @JvmStatic
    public static final void LJJIFFI(String content, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        LJIJJLI("livesdk_stopword_cancel", new ALambdaS4S1010000_5(z, content, 1));
    }

    @JvmStatic
    public static final void LJJIII(String content, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        LJIJJLI("livesdk_stopword_set_success", new ALambdaS4S1010000_5(z, content, 2));
    }

    @JvmStatic
    public static final void LJJIIJ(String toastType, boolean z) {
        Intrinsics.checkNotNullParameter(toastType, "toastType");
        LJIJJLI("livesdk_stopword_set_toast", new ALambdaS4S1010000_5(z, toastType, 3));
    }

    public static void LIZLLL(boolean z, boolean z2) {
        String str;
        String str2;
        if (z2) {
            str = "livesdk_earphone_monitor_effective_switch";
        } else {
            str = "livesdk_earphone_monitor_switch";
        }
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C2359291HGy.LIZLLL().sendLogAsync(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", str2)), Room.class, C274780Aj3.class);
    }

    public static void LJIJJLI(String str, Function1 function1) {
        try {
            HashMap map = new HashMap();
            function1.invoke(map);
            C2359291HGy.LIZLLL().sendLog(str, map, new C274780Aj3(), Room.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.LiveRoomManageAppLogger", "sene", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LJ(String toUserId, String actionType, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LJIJJLI("livesdk_admin_click", new ALambdaS4S2010000_30(z, toUserId, actionType, 0));
    }

    @JvmStatic
    public static final void LJIIIIZZ(String toUserId, String buttonType, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        LJIJJLI("livesdk_anchor_admin_cancel_click", new ALambdaS4S2010000_30(z, toUserId, buttonType, 1));
    }

    @JvmStatic
    public static final void LJIIJJI(String toUserId, String buttonType, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        LJIJJLI("livesdk_anchor_blocklist_cancel_click", new ALambdaS1S2010000_5(z, toUserId, buttonType, 0));
    }

    @JvmStatic
    public static final void LJIILIIL(String toUserId, String buttonType, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        LJIJJLI("livesdk_anchor_mute_cancel_click", new ALambdaS1S2010000_5(z, toUserId, buttonType, 1));
    }

    @JvmStatic
    public static final void LJIJI(String toUserId, String actionType, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LJIJJLI("livesdk_blocklist_toast_click", new ALambdaS1S2010000_5(z, toUserId, actionType, 2));
    }

    @JvmStatic
    public static final void LJIL(String toUserId, String actionType, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LJIJJLI("livesdk_mute_click", new ALambdaS1S2010000_5(z, toUserId, actionType, 3));
    }

    @JvmStatic
    public static final void LJJ(final long j, final String anchorId, final String actionType) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LJIJJLI("livesdk_manager_list_click", new Function1<HashMap<String, String>, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger$sendNewAdminClickEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, String> map) {
                HashMap<String, String> sendEvent = map;
                Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
                String str = anchorId;
                str.toString();
                sendEvent.put("anchor_id", str);
                sendEvent.put("room_id", String.valueOf(j));
                sendEvent.put("event_page", "detail_card");
                sendEvent.put("action_type", actionType);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIJJ(Room room, boolean z, boolean z2, boolean z3) {
        String idStr;
        Object obj;
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Pair[] pairArr = new Pair[4];
        String currentUserIdStr = null;
        if (room != null) {
            idStr = room.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[0] = TuplesKt.to("room_id", idStr);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        }
        pairArr[1] = TuplesKt.to("user_id", currentUserIdStr);
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("result", obj);
        if (z3) {
            str = "turn_on";
        } else {
            str = "turn_off";
        }
        pairArr[3] = TuplesKt.to("click_type", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (!z) {
            if (!z2) {
                str2 = "0";
            }
            mapMutableMapOf.put("error_code", str2);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_receive_button_click", mapMutableMapOf, new C274780Aj3(), Room.class);
    }

    public static void LIZ(Room room, boolean z, boolean z2, boolean z3) {
        String idStr;
        String ownerUserIdString;
        String str;
        String str2;
        Object obj;
        Pair[] pairArr = new Pair[7];
        LiveMode streamType = null;
        if (room != null) {
            idStr = room.getIdStr();
        } else {
            idStr = null;
        }
        pairArr[0] = TuplesKt.to("room_id", idStr);
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        pairArr[1] = TuplesKt.to("anchor_id", ownerUserIdString);
        if (room != null) {
            streamType = room.getStreamType();
        }
        pairArr[2] = TuplesKt.to("live_type", C0C7G.LIZ(streamType));
        if (room != null && room.isMediaRoom()) {
            str = "media";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        pairArr[3] = TuplesKt.to("room_layout", str);
        if (z) {
            str2 = "click";
        } else {
            str2 = "modify";
        }
        pairArr[4] = TuplesKt.to("action_type", str2);
        String str3 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[5] = TuplesKt.to("live_mini_window_switch_status", obj);
        if (!z3) {
            str3 = "0";
        }
        pairArr[6] = TuplesKt.to("live_mini_window_status_os", str3);
        C2359291HGy.LIZLLL().sendLog("livesdk_mini_window_live_switch", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    public static void LJJI(final long j, final String anchorId, final String userId, final String type, final String actionType) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LJIJJLI("livesdk_block_mute_list_click", new Function1<HashMap<String, String>, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger$sendNewBlockMuteClickEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HashMap<String, String> map) {
                HashMap<String, String> sendEvent = map;
                Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
                String str = anchorId;
                str.toString();
                sendEvent.put("anchor_id", str);
                sendEvent.put("room_id", String.valueOf(j));
                String str2 = userId;
                str2.toString();
                sendEvent.put("user_id", str2);
                sendEvent.put("event_page", "detail_card");
                sendEvent.put("block_mute_type", type);
                sendEvent.put("action_type", actionType);
                return Unit.INSTANCE;
            }
        });
    }
}
