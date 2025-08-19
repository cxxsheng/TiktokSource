package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nhA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448770nhA {
    public static long LIZIZ;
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
    public static boolean LJIILIIL;
    public static long LJIILJJIL;
    public static long LJIILLIIL;
    public static boolean LJIIZILJ;
    public static boolean LJIJ;
    public static boolean LJIJI;
    public static float LIZ = -1.0f;
    public static long LJIILL = -1;
    public static String LJIJJ = "";

    public static void LIZJ() {
        LJI();
        LJIILJJIL = 0L;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "uid", currentUserIdStr);
        BaseMonitor.LJIILIIL(jSONObject, "continue_room", LJIILJJIL);
        LIZIZ = SystemClock.uptimeMillis();
        C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", 10, jSONObject);
    }

    public static void LJI() {
        LIZIZ = 0L;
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
        LJIILIIL = false;
        LJIILLIIL = 0L;
        LJIIZILJ = false;
        LJIILJJIL = 0L;
    }

    public static void LIZ(JSONObject extra) {
        String str;
        Intrinsics.checkNotNullParameter(extra, "extra");
        boolean z = LJIJI;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!LJIILIIL) {
            str2 = "0";
        }
        BaseMonitor.LJIILJJIL(extra, "service_running", str);
        BaseMonitor.LJIILJJIL(extra, "projection_ready", str2);
    }

    public static void LIZLLL(Room room) throws JSONException {
        String idStr;
        LJI();
        LJIILJJIL = 1L;
        if (room != null && (idStr = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", LJIILJJIL);
            long j = LJIILL + 1;
            LJIILL = j;
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", j);
            LIZIZ = SystemClock.uptimeMillis();
            C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", 11, jSONObject);
        }
    }

    public static void LJFF(boolean z) {
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "uid", currentUserIdStr);
        BaseMonitor.LJIILIIL(jSONObject, "continue_room", LJIILJJIL);
        int i = !z ? 1 : 0;
        long jUptimeMillis = SystemClock.uptimeMillis();
        LIZLLL = jUptimeMillis;
        C936910aNa.LJIIJ("ttlive_anchor_screenshot_capture_permission_all", i, jUptimeMillis - LIZJ, jSONObject);
    }

    public static void LJ(Room room) throws JSONException {
        String idStr;
        String idStr2;
        if (room != null) {
            idStr = room.getIdStr();
        } else {
            idStr = null;
        }
        if (!TextUtils.isEmpty(idStr)) {
            C1451130nky.LJ = idStr;
        }
        if (room != null && (idStr2 = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr2);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", LJIILJJIL);
            long j = LJIILL + 1;
            LJIILL = j;
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", j);
            long jUptimeMillis = SystemClock.uptimeMillis();
            LJFF = jUptimeMillis;
            long j2 = 0;
            if (LJIILJJIL == 0) {
                long j3 = LJ;
                if (j3 != 0) {
                    j2 = jUptimeMillis - j3;
                }
            }
            C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 100, j2, jSONObject);
        }
    }

    public static void LIZIZ(Room room, boolean z) {
        String idStr;
        if (room != null && (idStr = room.getIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr);
            BaseMonitor.LJIILJJIL(jSONObject, "mute", String.valueOf(z ? 1 : 0));
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", LJIILJJIL);
            BaseMonitor.LJIILIIL(jSONObject, "broadcast_times", LJIILL);
            C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", CameraPositionSearchWaitTime.DEFAULT, jSONObject);
        }
    }
}
