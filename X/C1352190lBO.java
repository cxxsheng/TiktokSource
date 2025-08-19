package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0lBO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352190lBO {
    public static JSONObject LIZLLL;
    public static final Keva LIZ = Keva.getRepo("adx_explain_banner");
    public static int LIZIZ = -1;
    public static int LIZJ = -1;
    public static long LJ = -1;

    public static JSONObject LIZ() {
        if (LIZLLL == null) {
            String string = LIZ.getString("adx_explain_banner_dsp_show", "{}");
            LIZLLL = new JSONObject();
            try {
                LIZLLL = new JSONObject(string);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.adx4.adx5", "gdspscou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return LIZLLL;
    }
}
