package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19863412gv {
    public String LIZ;
    public final C19516211Gz LIZIZ = new C19516211Gz();
    public String LIZJ;
    public String LIZLLL;

    public final void LIZ() throws JSONException {
        if (!TextUtils.isEmpty("card")) {
            this.LIZIZ.LIZ("refer", "card");
        }
    }

    public final void LIZIZ(Context context) throws JSONException {
        if (!TextUtils.isEmpty(this.LIZLLL)) {
            this.LIZIZ.LIZ("is_ad_live_event", this.LIZLLL);
        } else {
            this.LIZIZ.LIZ("is_ad_event", ProfileManager.VERSION);
        }
        String networkAccessType = NetworkUtils.getNetworkAccessType(context);
        if (!StringUtils.isEmpty(networkAccessType)) {
            this.LIZIZ.LIZ("nt", networkAccessType);
        }
        HashMap map = new HashMap();
        try {
            map.put("category", "umeng");
            if (!TextUtils.isEmpty(this.LIZ)) {
                map.put("tag", this.LIZ);
            }
            if (!TextUtils.isEmpty(null)) {
                map.put("label", null);
            }
            if (!TextUtils.isEmpty(null)) {
                map.put("value", null);
            }
            if (!TextUtils.isEmpty(null)) {
                map.put("ext_value", null);
            }
            C19516211Gz c19516211Gz = this.LIZIZ;
            if (c19516211Gz.LIZ == null) {
                c19516211Gz.LIZ = new JSONObject();
            }
            JSONObject jSONObject = c19516211Gz.LIZ;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.equals("has_v3", next)) {
                    try {
                        Object objOpt = jSONObject.opt(next);
                        if (objOpt instanceof String) {
                            map.put(next, (String) objOpt);
                        } else if (objOpt instanceof JSONObject) {
                            map.put(next, objOpt.toString());
                        } else {
                            map.put(next, new Gson().toJson(objOpt));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.in.ut.adl4", "senasv3", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            if (!TextUtils.isEmpty(this.LIZJ)) {
                AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
                if (adCardDependManager.LIZ() != null) {
                    adCardDependManager.LIZ().onEventV3(this.LIZJ, map);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.in.ut.adl4", "senasv3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        synchronized (C19863512gw.class) {
            if (C19863512gw.LIZ == null) {
                C19863512gw.LIZ = this;
                this.LIZ = null;
                this.LIZLLL = null;
                this.LIZIZ.LIZ = null;
            }
        }
    }
}
