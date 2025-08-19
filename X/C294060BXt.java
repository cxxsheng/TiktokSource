package X;

import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.HostEnv;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294060BXt {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ() {
        String str;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            str = "anchor";
        } else {
            str = "admin";
        }
        return TuplesKt.to("user_type", str);
    }

    public static boolean LIZIZ() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if ((roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) || ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin()) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        map.put("live_type", str);
        map.put("user_type", "anchor");
        C297250BeC.LJIIIZ(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
        C297250BeC.LJIILIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
        LJI("livesdk_anchor_audience_connection_invite_more_button_click", map, new Object[0]);
    }

    public static void LJ(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        map.put("live_type", str);
        map.put("user_type", "anchor");
        C297250BeC.LJIIIZ(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
        C297250BeC.LJIILIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
        LJI("livesdk_anchor_audience_connection_invite_more_button_show", map, new Object[0]);
    }

    public static void LJI(String str, Map map, Object... objArr) {
        if (HostEnv.LIZIZ() || HostEnv.LIZJ()) {
            C2359291HGy.LIZLLL().sendLog(str, map, Room.class, C274780Aj3.class, objArr);
        }
    }

    public static void LIZJ(long j, boolean z, boolean z2, boolean z3, boolean z4) {
        String str;
        String str2;
        String str3;
        Object obj;
        Object obj2;
        String strLJ;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (LIZIZ()) {
            HashMap map = new HashMap();
            if (z) {
                str = "voice_live";
            } else {
                str = "video_live";
            }
            map.put("live_type", str);
            C297250BeC.LJIIIZ(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
            map.put("invitee_id", String.valueOf(j));
            if (z2) {
                str2 = "online";
            } else {
                str2 = BuiltinFetcher.BUILTIN_DIR;
            }
            map.put("online_status", str2);
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                str3 = "anchor";
            } else {
                str3 = "admin";
            }
            map.put("user_type", str3);
            String str4 = "0";
            if (!z3) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("icon_type", obj);
            if (!z4) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("if_invitee_subscribe", obj2);
            map.put("pk_id", String.valueOf(C294070BXu.LIZ().LJJJJLL()));
            map.put("is_in_pk", ProfileManager.VERSION);
            if (C267220ASn.LIZLLL()) {
                strLJ = C267220ASn.LJ();
            } else {
                strLJ = "";
            }
            map.put("admin_id", strLJ);
            if (C267220ASn.LIZLLL()) {
                str4 = ProfileManager.VERSION;
            }
            map.put("is_admin", str4);
            LJI("livesdk_anchor_invitee_show", map, new Object[0]);
        }
    }

    public static void LJFF(boolean z, long j, boolean z2, String str, boolean z3, String str2, int i) {
        String str3;
        String str4;
        String str5;
        Object obj;
        String strLJ;
        Object obj2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if ((i & 32) != 0) {
            str2 = null;
        }
        HashMap map = new HashMap();
        C297250BeC.LJIIIZ(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map.put("function_type2", "new_audience");
        }
        if (z) {
            str3 = "voice_live";
        } else {
            str3 = "video_live";
        }
        map.put("live_type", str3);
        if (z2) {
            str4 = "online";
        } else {
            str4 = BuiltinFetcher.BUILTIN_DIR;
        }
        map.put("online_status", str4);
        map.put("enter_from", "live_detail");
        map.put("request_page", str);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            str5 = "anchor";
        } else if (C267220ASn.LIZLLL()) {
            str5 = "admin";
        } else {
            str5 = "link_user";
        }
        map.put("user_type", str5);
        map.put("invitee_id", String.valueOf(j));
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        String str6 = ProfileManager.VERSION;
        if (!zIsEmpty) {
            map.put("is_task", ProfileManager.VERSION);
            Intrinsics.checkNotNull(str2);
            map.put("activity_name", str2);
        }
        C297250BeC.LJIILL(map);
        if (!z3) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("if_invitee_subscribe", obj);
        map.put("pk_id", String.valueOf(C294070BXu.LIZ().LJJJJLL()));
        map.put("is_in_pk", ProfileManager.VERSION);
        if (C267220ASn.LIZLLL()) {
            strLJ = C267220ASn.LJ();
        } else {
            strLJ = "";
        }
        map.put("admin_id", strLJ);
        if (!C267220ASn.LIZLLL()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_admin", obj2);
        if (!C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            str6 = "0";
        }
        map.put("is_invite_only", str6);
        LJI("livesdk_anchor_friend_connection_invite", map, new Object[0]);
    }
}
