package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Htw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459890Htw {
    public static final ClassLoader LIZ = C459890Htw.class.getClassLoader();
    public static final ClassLoader LIZIZ = Class.class.getClassLoader();
    public static volatile C459890Htw LIZJ;

    public static C459890Htw LIZ() {
        if (LIZJ == null) {
            synchronized (C459890Htw.class) {
                if (LIZJ == null) {
                    LIZJ = new C459890Htw();
                }
            }
        }
        return LIZJ;
    }

    public static boolean LIZJ(String str) throws JSONException {
        C458800HsB c458800HsB;
        if (str == null || (c458800HsB = C457700HqP.LIZ().LIZLLL) == null || !c458800HsB.LJJIZ || c458800HsB.LJJJ == null || !C459880Htv.LIZ().LJFF.LIZ().contains(str)) {
            return false;
        }
        c458800HsB.LJJJ.getClass();
        if (!C01R1.LIZ()) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", str);
            C2319721FkN.LJII("mira_component_protect_hint", null, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.uti.PluginLogger", "reportComponentProtectHint", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AhaUtil.Companion.getClass();
        C459900Htx.LIZ();
        return true;
    }

    public static void LIZIZ(Activity activity, String str) {
        C458800HsB c458800HsB;
        ClassLoader classLoader;
        if (str != null && activity != null && (c458800HsB = C457700HqP.LIZ().LIZLLL) != null && c458800HsB.LJJIZ && c458800HsB.LJJJ != null && (classLoader = activity.getClass().getClassLoader()) != null && classLoader != LIZIZ && classLoader != LIZ) {
            C459880Htv c459880HtvLIZ = C459880Htv.LIZ();
            c459880HtvLIZ.LJFF.LIZIZ(str);
            C02NI<String, Object> c02ni = c459880HtvLIZ.LJFF;
            synchronized (c02ni) {
                if (c02ni.LIZ.get(str) != null) {
                    c02ni.LIZJ++;
                } else {
                    c02ni.LIZLLL++;
                }
            }
            c459880HtvLIZ.LIZIZ.edit().putStringSet(c459880HtvLIZ.LJ, c459880HtvLIZ.LJFF.LIZ()).apply();
        }
    }
}
