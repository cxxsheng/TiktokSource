package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0csk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1033110csk {
    public AwemeRawAd LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public JSONObject LIZLLL;
    public Map<String, String> LJ;

    public final JSONObject LIZ() {
        JSONObject jSONObject = this.LIZLLL;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            AwemeRawAd awemeRawAd = this.LIZ;
            if (awemeRawAd != null) {
                Intrinsics.checkNotNull(awemeRawAd);
                String logExtra = awemeRawAd.getLogExtra();
                if (!TextUtils.isEmpty(logExtra)) {
                    jSONObject.put("log_extra", logExtra);
                }
                jSONObject.put("is_ad_event", ProfileManager.VERSION);
                String networkAccessTypeWithCert = NetworkUtils.getNetworkAccessTypeWithCert(AppContextManager.INSTANCE.getApplicationContext(), TokenCert.Companion.with("bpea-commercialize_log_CommonLogUtils"));
                Intrinsics.checkNotNullExpressionValue(networkAccessTypeWithCert, "getNetworkAccessTypeWithCert(...)");
                if (!StringUtils.isEmpty(networkAccessTypeWithCert)) {
                    jSONObject.put("nt", networkAccessTypeWithCert);
                }
            }
            if (this.LIZJ) {
                jSONObject.put("has_v3", ProfileManager.VERSION);
            }
            Map<String, String> map = this.LJ;
            if (map != null) {
                Intrinsics.checkNotNull(map);
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            if (!TextUtils.isEmpty(this.LIZIZ)) {
                jSONObject.put("refer", this.LIZIZ);
                return jSONObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.ext48", "c", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return jSONObject;
    }
}
