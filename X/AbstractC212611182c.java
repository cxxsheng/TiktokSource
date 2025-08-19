package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.182c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC212611182c {
    public abstract JSONObject LJIIIZ();

    public static JSONObject LJIILIIL(Map map) throws JSONException {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.log.tra30", "matj", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public static void LJIILJJIL(StackTraceElement[] stackTraceElementArr, int i) {
        ALogger.stacktrace(i, "ttlive_exception", stackTraceElementArr);
    }

    public static void LIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ALogger.d(str, str2);
        }
    }

    public static void LIZLLL(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ALogger.e(str, str2);
        }
    }

    public static void LJFF(String str, Throwable th) {
        if (!TextUtils.isEmpty(str) && th != null) {
            ALogger.e(str, th);
        }
    }

    public static void LJIIJ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ALogger.i(str, str2);
        }
    }

    public static void LJIILL(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ALogger.w(str, str2);
        }
    }

    public final void LJII(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str)) {
            ALogger.e(str, LJIIIIZZ(str, jSONObject));
        }
    }

    public final void LJIIJJI(String str, Map<String, ?> map) {
        if (!TextUtils.isEmpty(str) && map != null) {
            LJIIL(str, LJIILIIL(map));
        }
    }

    public final void LJIIL(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            ALogger.i(str, LJIIIIZZ(str, jSONObject));
        }
    }

    public final void LJIILLIIL(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str)) {
            ALogger.w(str, LJIIIIZZ(str, jSONObject));
        }
    }

    public final void LIZIZ(final String str, final Map<String, ?> map) {
        if (!TextUtils.isEmpty(str) && map != null) {
            ALogger.d(str, new InterfaceC212618182j() { // from class: X.182a
                @Override // X.InterfaceC212618182j
                public final String generate() {
                    AbstractC212611182c abstractC212611182c = this.LIZ;
                    String str2 = str;
                    Map map2 = map;
                    abstractC212611182c.getClass();
                    return abstractC212611182c.LJIIIIZZ(str2, AbstractC212611182c.LJIILIIL(map2));
                }
            });
        }
    }

    public final void LIZJ(final String str, final JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            ALogger.d(str, new InterfaceC212618182j() { // from class: X.182b
                @Override // X.InterfaceC212618182j
                public final String generate() {
                    return this.LIZ.LJIIIIZZ(str, jSONObject);
                }
            });
        }
    }

    public final void LJI(String str, Map<String, ?> map) {
        if (!TextUtils.isEmpty(str) && map != null) {
            ALogger.e(str, LJIIIIZZ(str, LJIILIIL(map)));
        }
    }

    public final String LJIIIIZZ(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectLJIIIZ = LJIIIZ();
        try {
            jSONObject2.put("tag", str);
            if (jSONObjectLJIIIZ != null) {
                jSONObject2.put("params", LJIIIZ());
            }
            jSONObject2.put("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.log.tra30", "gealoms", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
    }

    public static void LJ(String str, String str2, Throwable th) {
        if (!TextUtils.isEmpty(str) && th != null) {
            ALogger.e(str, str2, th);
        }
    }
}
