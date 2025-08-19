package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pO2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513790pO2 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final JSONObject LJ = new JSONObject();

    public final void LIZ() throws JSONException {
        IAppLogDepend iAppLogDepend;
        Application application;
        Context applicationContext;
        this.LJ.put("is_ad_event", ProfileManager.VERSION);
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (application = iHostContextDepend.getApplication()) != null && (applicationContext = application.getApplicationContext()) != null) {
            String networkAccessType = NetworkUtils.getNetworkAccessType(applicationContext);
            if (!TextUtils.isEmpty(networkAccessType)) {
                this.LJ.put("nt", networkAccessType);
            }
        }
        try {
            String category = null;
            if (TextUtils.isEmpty(this.LIZIZ)) {
                IAppLogDepend iAppLogDepend2 = C1544500qBZ.LIZIZ;
                if (iAppLogDepend2 != null) {
                    category = iAppLogDepend2.getCategory(true);
                }
                if (!TextUtils.isEmpty(category)) {
                    this.LJ.put("category", category);
                }
            } else {
                this.LJ.put("category", this.LIZIZ);
            }
            if (!TextUtils.isEmpty(this.LIZ)) {
                this.LJ.put("tag", this.LIZ);
            }
            if (!TextUtils.isEmpty(this.LIZJ)) {
                this.LJ.put("label", this.LIZJ);
            }
            if (!TextUtils.isEmpty(this.LIZLLL)) {
                this.LJ.put("creativeId", this.LIZLLL);
                this.LJ.put("value", this.LIZLLL);
            }
            String str = this.LIZJ;
            if (str != null && str.length() > 0 && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
                iAppLogDepend.onEventV3Json(str, this.LJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.br.AdLogTask$Log", "senasv3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
