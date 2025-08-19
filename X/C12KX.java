package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12KX, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12KX {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final C11H0 LJ = new C11H0();

    public final void LIZ() throws JSONException, NumberFormatException {
        String str;
        long j;
        String str2;
        this.LJ.LIZ("is_ad_event", ProfileManager.VERSION);
        String networkAccessType = NetworkUtils.getNetworkAccessType(C1544500qBZ.LIZLLL.getApplicationContext());
        if (!StringUtils.isEmpty(networkAccessType)) {
            this.LJ.LIZ("nt", networkAccessType);
        }
        String str3 = this.LIZ;
        String str4 = this.LIZIZ;
        JSONObject jSONObject = this.LJ.LIZ;
        String str5 = this.LIZJ;
        if (str5 != null && str5.matches("[+-]?\\d+")) {
            str = this.LIZJ;
        } else {
            str = "0";
        }
        try {
            str2 = this.LIZLLL;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.leg.log.adl4", "ggrid", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (str2 != null) {
            j = Long.parseLong(str2);
        } else {
            j = 0;
        }
        C12YT.LIZ(str3, str4, str, null, j, jSONObject);
        synchronized (C11H1.class) {
            if (C11H1.LIZ == null) {
                C11H1.LIZ = this;
                this.LIZ = null;
                this.LIZIZ = null;
                this.LIZJ = null;
                this.LIZLLL = null;
                this.LJ.LIZ = null;
            }
        }
    }
}
