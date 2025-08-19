package X;

import O.O;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0MCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568800MCl {
    public static String LIZ = "";

    public static void LIZ() {
        if (LJFF()) {
        } else {
            throw new IllegalStateException("cannot call in sub thread");
        }
    }

    public static long LIZLLL() {
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        return Long.parseLong(strLIZ);
    }

    public static boolean LJ() {
        return PlatformAbility.LIZIZ.getAccount().isLogin();
    }

    public static CharSequence LIZIZ() {
        String strLJII = PlatformAbility.LIZIZ.getMobEvent().LJII();
        if (TextUtils.isEmpty(strLJII)) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return strLJII;
    }

    public static String LIZJ() {
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null && userLIZIZ.getSecUid() != null) {
            return userLIZIZ.getSecUid();
        }
        IMLog.e("SecUidHelper", new IllegalArgumentException("Null or empty SecUid"));
        return "";
    }

    public static boolean LJFF() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper() && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static boolean LJII(String str) {
        return C0FQE.LIZ().equals(str);
    }

    public static boolean LJI(IMUser iMUser) {
        if (iMUser != null && C0FQE.LIZ().equals(iMUser.getUid())) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ(String str) {
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ == null) {
            return false;
        }
        return TextUtils.equals(str, userLIZIZ.getSecUid());
    }

    public static void LJIIJ(String str, Map<String, Object> map) {
        LJIIIZ(str, null, "im_error_event", map);
    }

    public static void LJIIIZ(String str, String str2, String str3, Map map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    jSONObject.put("service", str);
                } else {
                    new StringBuilder();
                    jSONObject.put("service", O.C(str, "_", str2));
                }
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                MonitorUtils.monitorCommonLog(str3, jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.app50", "mo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
