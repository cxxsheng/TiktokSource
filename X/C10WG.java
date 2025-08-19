package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10WG, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10WG {
    public static final int LJ = AppContextManager.INSTANCE.getAppId();
    public int LIZ;
    public int LIZIZ = 12;
    public final int LIZJ = LJ;
    public String LIZLLL;

    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("business_scenario", 7);
            int i = this.LIZ;
            if (i > 0) {
                jSONObject.putOpt("sub_business_scenario", Integer.valueOf(i));
            }
            jSONObject.putOpt("technology_impl", 6);
            jSONObject.putOpt("technology_support", Integer.valueOf(this.LIZIZ));
            jSONObject.putOpt("app_code", Integer.valueOf(this.LIZJ));
            jSONObject.putOpt("orit", this.LIZLLL);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mo.sma57", "bu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
