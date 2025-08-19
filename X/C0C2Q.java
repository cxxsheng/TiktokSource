package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C2Q, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C2Q {
    public static boolean LIZJ() {
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null && interfaceC309940ByfLIZ.isLinkCasting()) {
            return true;
        }
        return false;
    }

    public static void LIZ() {
        IRoom value;
        IRoom value2;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            value2.setLiveRoomStampsJson("");
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            value.setLiveRoomStampsInfo(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI() {
        /*
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.getCurrentRoom()
            r2 = 0
            if (r0 == 0) goto L80
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L80
            java.lang.String r1 = r0.getIdString()
        L15:
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            java.lang.String r0 = r0.getCurrentUserIdStr()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            X.0C27 r0 = X.C0C25.c
            r0.getClass()
            X.0C25 r0 = X.C0C27.LIZ()
            if (r0 == 0) goto L4a
            X.04Zy r0 = r0.Zk1()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo r0 = (com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo) r0
            if (r0 == 0) goto L4a
            int r0 = r0.getItemType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L4a:
            if (r1 != 0) goto L7d
            com.bytedance.android.live.liveinteract.model.LinkScreenCastType r0 = com.bytedance.android.live.liveinteract.model.LinkScreenCastType.CAST_TYPE_MINI_APP
            int r1 = r0.getTypeValue()
            if (r2 == 0) goto L7d
            int r0 = r2.intValue()
            if (r0 != r1) goto L7d
            long r0 = java.lang.System.currentTimeMillis()
            X.C0C2T.LIZ = r0
            java.lang.Class<com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService> r0 = com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService r2 = (com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService) r2
            X.0C7v r0 = X.InterfaceC309940Byf.o2
            r0.getClass()
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto L7e
            boolean r1 = r0.isEngineOn()
            r0 = 1
            if (r1 != r0) goto L7e
        L7a:
            r2.reportAudienceLiveProjectionWatch(r0)
        L7d:
            return
        L7e:
            r0 = 0
            goto L7a
        L80:
            r1 = r2
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C2Q.LJI():void");
    }

    public static String LIZIZ(int i) {
        if (i == LinkScreenCastType.CAST_TYPE_GAME.getTypeValue()) {
            return "game";
        }
        if (i == LinkScreenCastType.CAST_TYPE_MINI_APP.getTypeValue()) {
            return "program";
        }
        return "";
    }

    public static void LJII(boolean z) {
        String idString;
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk1;
        ILinkScreenCastInfo value;
        IBaseUser owner;
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        Integer numValueOf = null;
        if (currentRoom != null && (owner = currentRoom.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        C0C25.c.getClass();
        C0C25 c0c25LIZ = C0C27.LIZ();
        if (c0c25LIZ != null && (interfaceC1162704ZyZk1 = c0c25LIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            numValueOf = Integer.valueOf(value.getItemType());
        }
        if (!zAreEqual) {
            int typeValue = LinkScreenCastType.CAST_TYPE_MINI_APP.getTypeValue();
            if (numValueOf != null && numValueOf.intValue() == typeValue) {
                ((IMiddlewareOpenPlatformAudienceService) ServiceManager.LJIIJ(IMiddlewareOpenPlatformAudienceService.class)).reportAudienceLiveProjectionWatchDuration((System.currentTimeMillis() - C0C2T.LIZ) / 1000, z);
            }
        }
    }

    public static void LIZLLL(String str, boolean z) {
        String str2;
        HashMap map = new HashMap();
        map.put("_param_for_special", "micro_app");
        String str3 = "";
        if (str == null) {
            str = "";
        }
        map.put("mp_id", str);
        map.put("entrance_from", "solid_entrance");
        map.put("enter_position", "connection_panel");
        map.put("enter_from_merge", "connection_panel");
        map.put("launch_from", "live");
        map.put(Scene.SCENE_SERVICE, "023009");
        map.put("location", "connection_panel");
        int iLJ = C309430Bxq.LJ();
        if (iLJ != 8) {
            if (iLJ == 12) {
                str3 = "party";
            }
        } else {
            str3 = "1v6";
        }
        map.put("live_category", str3);
        if (z) {
            str2 = "anchor";
        } else {
            str2 = "guest";
        }
        map.put("projection_user_type", str2);
        MiddlewareLiveLogger.inst().sendLog("mp_click", map, IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0107 A[PHI: r6
      0x0107: PHI (r6v2 com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo) = 
      (r6v1 com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo)
      (r6v4 com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo)
     binds: [B:69:0x0105, B:63:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.util.Map r7, X.C0C2R r8) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C2Q.LJFF(java.util.Map, X.0C2R):void");
    }

    public static void LJ(int i, String str, String str2, boolean z) {
        String str3;
        String str4;
        IRoom value;
        HashMap map = new HashMap();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            str3 = "voice_live";
        } else {
            str3 = "video_live";
        }
        map.put("live_type", str3);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        if (str == null) {
            str = "";
        }
        map.put("content_id", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("content_name", str2);
        map.put("source", LIZIZ(i));
        if (z) {
            str4 = "anchor";
        } else {
            str4 = "guest";
        }
        map.put("user_type", str4);
        MiddlewareLiveLogger.inst().sendLog("livesdk_seat_interact_panel_game_click", map, IRoom.class, C274780Aj3.class);
    }
}
