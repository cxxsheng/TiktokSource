package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H12, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H12 {
    public final int LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public C0H12(JSONObject jSONObject) {
        this.LIZLLL = 300;
        try {
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "StatusCode");
            this.LIZ = i;
            JSONObjectProtectorUtils.getString(jSONObject, "StatusMessage");
            if (i == 0) {
                this.LIZIZ = JSONObjectProtectorUtils.getJSONObject(jSONObject, "IpMap");
                this.LIZJ = JSONObjectProtectorUtils.getString(jSONObject, "Symbol");
            }
            this.LIZLLL = JSONObjectProtectorUtils.getInt(jSONObject, "DnsTTL");
            this.LJ = JSONObjectProtectorUtils.getBoolean(jSONObject, "EnableIpSettings");
            this.LJFF = JSONObjectProtectorUtils.getBoolean(jSONObject, "EnablePing");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.optimizer.l.sd.ba.mo.LiveSettings", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
