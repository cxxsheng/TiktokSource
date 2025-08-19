package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0nSH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439540nSH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Map map) {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck(str, false, linkedHashMap, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024 A[PHI: r3
      0x0024: PHI (r3v1 long) = (r3v0 long), (r3v0 long), (r3v0 long), (r3v3 long) binds: [B:3:0x000a, B:5:0x0010, B:7:0x0018, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r5, int r6, int r7) {
        /*
            X.04YG r2 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 3
            r0 = 0
            r3 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r2, r0, r3, r1)
            if (r0 == 0) goto L24
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L24
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto L24
            long r3 = r0.getRoomId()
            java.lang.String r1 = r0.getAnchorId()
            if (r1 != 0) goto L26
        L24:
            java.lang.String r1 = ""
        L26:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r0 = "anchor_id"
            r2.put(r0, r1)
            java.lang.String r1 = "room_id"
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r2.put(r1, r0)
            java.lang.String r1 = "from_source"
            java.lang.String r0 = java.lang.String.valueOf(r5)
            r2.put(r1, r0)
            java.lang.String r1 = "identifier"
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r2.put(r1, r0)
            java.lang.String r1 = "role"
            java.lang.String r0 = java.lang.String.valueOf(r7)
            r2.put(r1, r0)
            java.lang.String r0 = "mp_handle_entrance_msg"
            LIZ(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1439540nSH.LIZJ(int, int, int):void");
    }

    public static void LIZLLL(int i, int i2, int i3, String str, String str2) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        long roomId = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("roomid", String.valueOf(roomId));
        linkedHashMap.put("role", String.valueOf(i));
        linkedHashMap.put("live_status", String.valueOf(i2));
        linkedHashMap.put("page", String.valueOf(i3));
        linkedHashMap.put("errNo", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        LIZ("mp_mount_page_show", linkedHashMap);
    }

    public static void LIZIZ(String entranceType, String stage, String stageDesc, String pageType, JSONObject jSONObject) {
        Object objCreateFailure;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Object obj = "0";
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(stageDesc, "stageDesc");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        long roomId = 0;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_app");
        linkedHashMap.put("room_id", String.valueOf(roomId));
        try {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (objCreateFailure = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                objCreateFailure = "0";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.ba.app1.ope155", "rchopagmo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        String str = (String) obj;
        str.toString();
        linkedHashMap.put("anchor_id", str);
        linkedHashMap.put("entrance_type", entranceType);
        linkedHashMap.put("stage", stage);
        linkedHashMap.put("stage_desc", stageDesc);
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        linkedHashMap.put("stage_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        linkedHashMap.put("page_type", pageType);
        LIZ("mp_live_choose_page_monitor", linkedHashMap);
    }

    public static void LJ(long j, String str, String str2, String str3, String str4) {
        Room value;
        String anchorId;
        boolean z;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<Room> room;
        String currentUserIdStr = null;
        long roomId = 0;
        int i = 3;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
            if (value != null) {
                roomId = value.getRoomId();
            }
        } else {
            value = null;
        }
        if (value == null || (anchorId = value.getAnchorId()) == null) {
            anchorId = "";
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        }
        if ((!StringsKt__StringsKt.isBlank(anchorId)) && Intrinsics.areEqual(anchorId, currentUserIdStr)) {
            z = true;
        } else {
            z = false;
        }
        boolean zInLivingRoom = ((ILiveRoomService) ServiceManager.LJIIJ(ILiveRoomService.class)).inLivingRoom();
        if (z) {
            if (zInLivingRoom) {
                i = 1;
            } else {
                i = 2;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("fromSource", String.valueOf(i));
        linkedHashMap.put("anchorId", anchorId);
        linkedHashMap.put("roomid", String.valueOf(roomId));
        if (str == null) {
            str = "";
        }
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        linkedHashMap.put("errNo", str2);
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str3);
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put(Constants.APP_ID, str4);
        linkedHashMap.put("duration", String.valueOf(j));
        LIZ("mp_live_req_result", linkedHashMap);
        if (z) {
            LIZ("mp_live_anchor_req_result", linkedHashMap);
        }
    }
}
