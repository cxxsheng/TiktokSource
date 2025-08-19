package X;

import android.os.SystemClock;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301430Bkw {
    public static float LIZ = -1.0f;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static boolean LJIIIZ;

    public static void LIZ() throws JSONException {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        LIZ = -1.0f;
        LIZIZ = 0L;
        LIZJ = 0L;
        LIZLLL = 0L;
        LJ = 0L;
        LJFF = 0L;
        LJI = 0L;
        LJII = 0L;
        LJIIIZ = false;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "uid", currentUserIdStr);
            LIZIZ = SystemClock.uptimeMillis();
            C936910aNa.LJIIIIZZ("ttlive_anchor_mirror_track", 10, jSONObject);
        }
    }

    public static void LIZIZ(boolean z) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "uid", currentUserIdStr);
            C936910aNa.LJIIJ("ttlive_anchor_mirror_capture_permission_all", !z ? 1 : 0, SystemClock.uptimeMillis() - LJ, jSONObject);
        }
    }
}
