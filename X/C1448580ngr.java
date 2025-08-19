package X;

import android.os.SystemClock;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ngr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448580ngr {
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static long LJIIJJI;
    public static long LJIIL;
    public static long LJIILIIL;
    public static boolean LJIILJJIL;
    public static long LJIILL;
    public static long LJIIZILJ;
    public static boolean LJIJ;
    public static final LiveTracingMonitor.EventModule LIZ = LiveTracingMonitor.EventModule.GAME_LIVE;
    public static float LIZIZ = -1.0f;
    public static long LJIILLIIL = -1;

    public static void LIZIZ() {
        LJFF();
        LJIILL = 0L;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "uid", currentUserIdStr);
        BaseMonitor.LJIILIIL(jSONObject, "continue_room", LJIILL);
        LIZJ = SystemClock.uptimeMillis();
        LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", LIZ, 10, 0L, jSONObject);
    }

    public static void LJFF() {
        LIZJ = 0L;
        LIZLLL = 0L;
        LJ = 0L;
        LJFF = 0L;
        LJI = 0L;
        LJII = 0L;
        LJIIIIZZ = 0L;
        LJIIIZ = 0L;
        LJIIJ = 0L;
        LJIIJJI = 0L;
        LJIIL = 0L;
        LJIILIIL = 0L;
        LJIILJJIL = false;
        LJIIZILJ = 0L;
        LJIJ = false;
        LJIILL = 0L;
    }

    public static void LIZJ(Room room) throws JSONException {
        String idStr;
        LJFF();
        LJIILL = 1L;
        if (room != null && (idStr = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", LJIILL);
            long j = LJIILLIIL + 1;
            LJIILLIIL = j;
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", j);
            LIZJ = SystemClock.uptimeMillis();
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", LIZ, 11, 0L, jSONObject);
        }
    }

    public static void LJ(boolean z) {
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "uid", currentUserIdStr);
        BaseMonitor.LJIILIIL(jSONObject, "continue_room", LJIILL);
        int i = !z ? 1 : 0;
        long jUptimeMillis = SystemClock.uptimeMillis();
        LJ = jUptimeMillis;
        LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_capture_permission_all", LIZ, i, jUptimeMillis - LIZLLL, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.Room r7) throws org.json.JSONException {
        /*
            if (r7 == 0) goto L55
            java.lang.String r1 = r7.getIdStr()
        L6:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Le
            X.C1451120nkx.LJFF = r1
        Le:
            if (r7 == 0) goto L51
            java.lang.String r1 = r7.getIdStr()
            if (r1 == 0) goto L51
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r0 = "room_id"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r7, r0, r1)
            java.lang.String r2 = "continue_room"
            long r0 = X.C1448580ngr.LJIILL
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILIIL(r7, r2, r0)
            long r2 = X.C1448580ngr.LJIILLIIL
            r0 = 1
            long r2 = r2 + r0
            X.C1448580ngr.LJIILLIIL = r2
            java.lang.String r0 = "broadcast_times"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILIIL(r7, r0, r2)
            long r5 = android.os.SystemClock.uptimeMillis()
            X.C1448580ngr.LJI = r5
            long r1 = X.C1448580ngr.LJIILL
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L52
            long r1 = X.C1448580ngr.LJFF
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 == 0) goto L52
            long r5 = r5 - r1
        L48:
            java.lang.String r2 = "ttlive_anchor_gamelive_track"
            com.bytedance.android.live.core.monitor.LiveTracingMonitor$EventModule r3 = X.C1448580ngr.LIZ
            r4 = 100
            com.bytedance.android.live.core.monitor.LiveTracingMonitor.LJIIIIZZ(r2, r3, r4, r5, r7)
        L51:
            return
        L52:
            r5 = 0
            goto L48
        L55:
            r1 = 0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1448580ngr.LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    public static void LIZ(Room room, boolean z) {
        String idStr;
        if (room != null && (idStr = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            BaseMonitor.LJIILJJIL(jSONObject, "mute", String.valueOf(z ? 1 : 0));
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", LJIILL);
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", LJIILLIIL);
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", LIZ, CameraPositionSearchWaitTime.DEFAULT, 0L, jSONObject);
        }
    }
}
