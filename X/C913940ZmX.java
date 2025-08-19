package X;

import android.app.Activity;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913940ZmX {
    public static final /* synthetic */ int LJIIL = 0;
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public AbsLiveBizWindowLogAbility LJI;
    public final String LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public HashMap<String, String> LJIIJ;
    public String LJIIJJI;

    public final void LJIILIIL() {
        if (this.LIZJ == -1) {
            return;
        }
        this.LIZLLL += SystemClock.elapsedRealtime() - this.LIZJ;
    }

    public final void LJIIL() {
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LJI = "click";
        iLiveLoggerLIZLLL.sendLog("livesdk_mini_window_move", null, c274780Aj3, new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ), Room.class);
    }

    public static void LIZLLL(HashMap map) {
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (C270180Abd.LIZ(linkMode, 8) || C270180Abd.LIZ(linkMode, 32)) {
            boolean z = false;
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIIIZ(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr(), false) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().W(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr())) {
                z = true;
            }
            if (z) {
                map.put("user_type", "connection_user");
            } else {
                map.put("user_type", "live_user");
            }
        }
    }

    public static void LIZ(HashMap map, HashMap map2) {
        Object obj;
        if (map2 != null && (obj = map2.get("enter_from")) != null) {
            map.put("enter_from", obj);
        }
    }

    public final void LIZJ(HashMap map, boolean z) {
        Map<String, String> bizExtra;
        AbsLiveBizWindowLogAbility absLiveBizWindowLogAbility = this.LJI;
        if (absLiveBizWindowLogAbility != null && (bizExtra = absLiveBizWindowLogAbility.getBizExtra(z)) != null) {
            map.putAll(bizExtra);
        }
    }

    public static void LIZIZ(HashMap map, HashMap map2) {
        Object obj;
        if (map2 != null) {
            obj = map2.get("is_life");
        } else {
            obj = null;
        }
        if (ProfileManager.VERSION.equals(obj)) {
            map.put("is_life", ProfileManager.VERSION);
        }
    }

    public final void LJI(Room room, InnerContextEntity innerContextEntity) {
        HashMap<String, String> map;
        HashMap<String, String> map2 = null;
        if (C1133404Or.LIZ(room)) {
            LJ("mini_window_finish_show", innerContextEntity, room, null);
            return;
        }
        HashMap map3 = new HashMap();
        if (innerContextEntity != null) {
            map = innerContextEntity.LJIIIIZZ;
        } else {
            map = null;
        }
        LIZIZ(map3, map);
        if (innerContextEntity != null) {
            map2 = innerContextEntity.LJIIIIZZ;
        }
        LIZ(map3, map2);
        if (this.LJIIIZ.length() > 0) {
            map3.put("business_line", this.LJIIIZ);
        }
        LJIILJJIL(room, this.LJIIJJI, map3);
        LIZJ(map3, true);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("mini_window_finish_show", map3, c274780Aj3, new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ), Room.class);
    }

    public final void LJII(Room room, InnerContextEntity innerContextEntity) {
        if (this.LIZIZ == -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZIZ;
        this.LIZIZ = -1L;
        if (C1133404Or.LIZ(room)) {
            LJ("mini_window_silent_live_duration", innerContextEntity, room, new C913950ZmY(jElapsedRealtime));
            return;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        LIZLLL(map);
        C16027069e.LIZ(map);
        C16027069e.LIZIZ(map);
        LIZJ(map, true);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("mini_window_silent_live_duration", map, c274780Aj3, new C913950ZmY(jElapsedRealtime), new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ), Room.class);
    }

    public final void LJIIIIZZ(Room room, InnerContextEntity innerContextEntity) {
        if (C1133404Or.LIZ(room)) {
            LJ("mini_window_silent", innerContextEntity, room, null);
            return;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        LIZLLL(map);
        C16027069e.LIZ(map);
        C16027069e.LIZIZ(map);
        LIZJ(map, true);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("mini_window_silent", map, c274780Aj3, new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ), Room.class);
    }

    public final void LJFF(Room room, InnerContextEntity innerContextEntity) {
        HashMap<String, String> map;
        if (this.LIZ == -1) {
            return;
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.LIZ) - this.LIZLLL;
        this.LIZ = -1L;
        if (C1133404Or.LIZ(room)) {
            LJ("mini_window_live_duration", innerContextEntity, room, new C913950ZmY(jElapsedRealtime));
            return;
        }
        HashMap map2 = new HashMap();
        LIZLLL(map2);
        HashMap<String, String> map3 = null;
        if (innerContextEntity != null) {
            map = innerContextEntity.LJIIIIZZ;
        } else {
            map = null;
        }
        LIZIZ(map2, map);
        if (innerContextEntity != null) {
            map3 = innerContextEntity.LJIIIIZZ;
        }
        LIZ(map2, map3);
        C16027069e.LIZ(map2);
        C16027069e.LIZIZ(map2);
        if (this.LJIIIZ.length() > 0) {
            map2.put("business_line", this.LJIIIZ);
        }
        LJIILJJIL(room, this.LJIIJJI, map2);
        LIZJ(map2, true);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("mini_window_live_duration", map2, c274780Aj3, new C913950ZmY(jElapsedRealtime), new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ), Room.class);
    }

    public final void LJIIJ(Room room, InnerContextEntity innerContextEntity) {
        HashMap<String, String> map;
        HashMap<String, String> map2;
        if (C1133404Or.LIZ(room)) {
            LJ("mini_window_return_full", innerContextEntity, room, new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ));
            return;
        }
        HashMap map3 = new HashMap();
        LIZLLL(map3);
        HashMap<String, String> map4 = null;
        if (innerContextEntity != null) {
            map = innerContextEntity.LJIIIIZZ;
        } else {
            map = null;
        }
        LIZIZ(map3, map);
        if (innerContextEntity != null) {
            map4 = innerContextEntity.LJIIIIZZ;
        }
        LIZ(map3, map4);
        C16027069e.LIZ(map3);
        C16027069e.LIZIZ(map3);
        if (innerContextEntity != null && (map2 = innerContextEntity.LJIIIIZZ) != null) {
            map3.putAll(map2);
        }
        if (this.LJIIIZ.length() > 0) {
            map3.put("business_line", this.LJIIIZ);
        }
        LJIILJJIL(room, this.LJIIJJI, map3);
        LIZJ(map3, true);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("mini_window_return_full", map3, c274780Aj3, new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ), Room.class);
    }

    public static void LJIILL(int i, Room room, Map map) {
        List<Long> list;
        LinkMicBattleSetting linkMicBattleSetting;
        List<Long> list2;
        List<Long> list3;
        if (i != 1) {
            if (i == 7) {
                HashMap map2 = (HashMap) map;
                map2.put("room_link_status", "connection");
                LinkerDetail linkerDetail = room.linkerDetail;
                if (linkerDetail != null && (list3 = linkerDetail.playModes) != null && list3.contains(15L)) {
                    map2.put("room_link_status", "team_pvp");
                    return;
                }
                LinkerDetail linkerDetail2 = room.linkerDetail;
                if (linkerDetail2 == null || (list2 = linkerDetail2.playModes) == null || !list2.contains(3L)) {
                    return;
                }
                map2.put("room_link_status", "individual_pvp");
                return;
            }
            return;
        }
        HashMap map3 = (HashMap) map;
        map3.put("room_link_status", "individual_pvp");
        RoomLinkInfo linkMicInfo = room.getLinkMicInfo();
        if (linkMicInfo != null && (linkMicBattleSetting = linkMicInfo.battleSetting) != null && linkMicBattleSetting.finished == 1) {
            map3.put("room_link_status", "connection");
        }
        LinkerDetail linkerDetail3 = room.linkerDetail;
        if (linkerDetail3 == null || (list = linkerDetail3.playModes) == null || !list.contains(30L)) {
            return;
        }
        map3.put("room_link_status", "pve");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILJJIL(com.bytedance.android.livesdkapi.depend.model.live.Room r6, java.lang.String r7, java.util.Map r8) {
        /*
            java.lang.String r3 = "app_data"
            if (r6 == 0) goto L1e
            java.util.Map<java.lang.String, java.lang.Long> r1 = r6.linkMap
            if (r1 == 0) goto L1e
            java.lang.String r5 = "1"
            boolean r0 = r1.containsKey(r5)
            r2 = 1
            java.lang.String r4 = "anchor_connect_status"
            if (r0 == 0) goto L1f
            java.lang.String r1 = "2"
            r0 = r8
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r4, r1)
            LJIILL(r2, r6, r8)
        L1e:
            return
        L1f:
            java.lang.String r0 = "7"
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto L1e
            if (r7 == 0) goto L7c
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)     // Catch: org.json.JSONException -> L6f
            if (r0 != 0) goto L7c
            com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil r0 = com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil.INSTANCE     // Catch: org.json.JSONException -> L6f
            org.json.JSONObject r1 = r0.getRawSeiJsonObject(r7)     // Catch: org.json.JSONException -> L6f
            boolean r0 = r1.has(r3)     // Catch: org.json.JSONException -> L6f
            if (r0 == 0) goto L7c
            java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r3)     // Catch: org.json.JSONException -> L6f
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: org.json.JSONException -> L6f
            kotlin.text.Regex r1 = new kotlin.text.Regex     // Catch: org.json.JSONException -> L6f
            java.lang.String r0 = "\\\\"
            r1.<init>(r0)     // Catch: org.json.JSONException -> L6f
            java.lang.String r0 = ""
            java.lang.String r0 = r1.replace(r2, r0)     // Catch: org.json.JSONException -> L6f
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L6f
            r1.<init>(r0)     // Catch: org.json.JSONException -> L6f
            java.lang.String r0 = "ver"
            boolean r0 = r1.has(r0)     // Catch: org.json.JSONException -> L6f
            if (r0 != 0) goto L5f
            return
        L5f:
            java.lang.String r0 = "grids"
            java.lang.String r1 = r1.optString(r0)     // Catch: org.json.JSONException -> L6f
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: org.json.JSONException -> L6f
            r0.<init>(r1)     // Catch: org.json.JSONException -> L6f
            int r0 = r0.length()     // Catch: org.json.JSONException -> L6f
            goto L7d
        L6f:
            r3 = move-exception
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "c.b.a.li.flo2.mob.vid235"
            java.lang.String r0 = "purolinfie"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        L7c:
            r0 = -1
        L7d:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            r0 = r8
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r4, r1)
            r0 = 7
            LJIILL(r0, r6, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C913940ZmX.LJIILJJIL(com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String, java.util.Map):void");
    }

    public final void LJIIIZ(boolean z, Room room, InnerContextEntity innerContextEntity) {
        HashMap<String, String> map;
        this.LJIIIIZZ = z;
        HashMap<String, String> map2 = null;
        if (C1133404Or.LIZ(room)) {
            LJ("mini_window_live_play", innerContextEntity, room, null);
            return;
        }
        HashMap map3 = new HashMap();
        LIZLLL(map3);
        if (innerContextEntity != null) {
            map = innerContextEntity.LJIIIIZZ;
        } else {
            map = null;
        }
        LIZIZ(map3, map);
        if (innerContextEntity != null) {
            map2 = innerContextEntity.LJIIIIZZ;
        }
        LIZ(map3, map2);
        map3.put("duration", String.valueOf(SystemClock.elapsedRealtime() - this.LIZ));
        map3.put("is_link_reserve", "0");
        C16027069e.LIZ(map3);
        C16027069e.LIZIZ(map3);
        if (this.LJIIIZ.length() > 0) {
            map3.put("business_line", this.LJIIIZ);
        }
        LJIILJJIL(room, this.LJIIJJI, map3);
        LIZJ(map3, true);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("mini_window_live_play", map3, c274780Aj3, new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ), Room.class);
    }

    public final void LJIIJJI(boolean z, Room room, InnerContextEntity innerContextEntity) {
        HashMap<String, String> map;
        HashMap map2 = new HashMap();
        if (Intrinsics.areEqual(this.LJ, "out")) {
            map2.put("is_auto_close", C279740Ar3.LIZIZ(z));
        }
        if (C1133404Or.LIZ(room)) {
            LJ("livesdk_mini_window_close", innerContextEntity, room, map2);
            return;
        }
        HashMap<String, String> map3 = null;
        if (innerContextEntity != null) {
            map = innerContextEntity.LJIIIIZZ;
        } else {
            map = null;
        }
        LIZIZ(map2, map);
        if (innerContextEntity != null) {
            map3 = innerContextEntity.LJIIIIZZ;
        }
        LIZ(map2, map3);
        LIZLLL(map2);
        C16027069e.LIZ(map2);
        C16027069e.LIZIZ(map2);
        if (this.LJIIIZ.length() > 0) {
            map2.put("business_line", this.LJIIIZ);
        }
        LJIILJJIL(room, this.LJIIJJI, map2);
        LIZJ(map2, true);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LJI = "click";
        iLiveLoggerLIZLLL.sendLog("livesdk_mini_window_close", map2, c274780Aj3, new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ), Room.class);
    }

    public C913940ZmX(int i, String initialPage, String triggerScene, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(initialPage, "initialPage");
        Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
        this.LIZ = -1L;
        this.LIZIZ = -1L;
        this.LIZJ = -1L;
        this.LJ = "out";
        this.LJII = "";
        this.LJIIIZ = "";
        this.LJ = i == 1 ? "in" : "out";
        this.LJIIJ = map;
        this.LJII = triggerScene;
        this.LJFF = initialPage;
    }

    public final void LJ(String str, InnerContextEntity innerContextEntity, Room room, Object obj) {
        String str2;
        String str3;
        WeakReference<Activity> weakReference;
        WeakReference<Activity> weakReference2;
        Activity activity;
        Activity activity2;
        HashMap<String, String> map;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map2 = new HashMap();
        C16027069e.LIZ(map2);
        map2.put("enter_from_merge", "order_center");
        map2.put("action_type", "click");
        LIZJ(map2, false);
        if (innerContextEntity != null && (map = innerContextEntity.LJIIIIZZ) != null) {
            map2.putAll(map);
        }
        if (this.LJIIIZ.length() > 0) {
            map2.put("business_line", this.LJIIIZ);
        }
        if (room != null && room.isMergeVSRoom()) {
            LiveVSLog.p.getClass();
            map2.putAll(C930870aDq.LIZIZ(room).LIZ());
            if (innerContextEntity != null && (((weakReference = innerContextEntity.LIZ) != null && (activity2 = weakReference.get()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity2) == 0) || ((weakReference2 = innerContextEntity.LIZ) != null && (activity = weakReference2.get()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 6))) {
                str2 = "landscape";
            } else {
                str2 = "portrait";
            }
            map2.put("vs_screen_type", str2);
            PaidLiveData paidLiveData = room.paidLiveData;
            if (paidLiveData != null && paidLiveData.paidType == 1) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            map2.put("is_paidlive", str3);
        }
        HashMap<String, String> map3 = this.LJIIJ;
        if (map3 != null) {
            map2.putAll(map3);
        }
        LJIILJJIL(room, this.LJIIJJI, map2);
        iLiveLoggerLIZLLL.sendLog(str, map2, new C941020aUD(this.LJ, this.LJFF, this.LJII, this.LJIIIIZZ), room, obj);
    }
}
