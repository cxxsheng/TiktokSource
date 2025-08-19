package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19EJ, reason: invalid class name */
/* loaded from: classes40.dex */
public class C19EJ {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final C11H2 LJ = new C11H2();
    public String LJFF;
    public String LJI;

    public final void LJI() throws JSONException, NumberFormatException {
        String str;
        long j;
        String str2;
        C19GM c19gm = C928880aAd.LIZ;
        Context applicationContext = c19gm.LIZ.getApplicationContext();
        LJ(applicationContext);
        C19EI adLogService = c19gm.LIZ.getAdLogService();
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.log.adl4", "ggrid", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (str2 != null) {
            j = Long.parseLong(str2);
        } else {
            j = 0;
        }
        adLogService.onV1AdEvent(applicationContext, str3, str4, jSONObject, str, j);
        synchronized (C19EK.class) {
            if (C19EK.LIZ == null) {
                C19EK.LIZ = this;
                this.LIZ = null;
                this.LIZIZ = null;
                this.LIZJ = null;
                this.LIZLLL = null;
                this.LJI = null;
                this.LJ.LIZ = null;
            }
        }
    }

    public final void LJII() throws JSONException {
        try {
            Context applicationContext = C928880aAd.LIZ.LIZ.getApplicationContext();
            if (applicationContext != null) {
                LJ(applicationContext);
                HashMap map = new HashMap();
                try {
                    map.put("category", "umeng");
                    if (!TextUtils.isEmpty(this.LIZ)) {
                        map.put("tag", this.LIZ);
                    }
                    if (!TextUtils.isEmpty(this.LIZIZ)) {
                        map.put("label", this.LIZIZ);
                    }
                    if (!TextUtils.isEmpty(this.LIZJ)) {
                        map.put("value", this.LIZJ);
                    }
                    if (!TextUtils.isEmpty(this.LIZLLL)) {
                        map.put("ext_value", this.LIZLLL);
                    }
                    C11H2 c11h2 = this.LJ;
                    if (c11h2.LIZ == null) {
                        c11h2.LIZ = new JSONObject();
                    }
                    JSONObject jSONObject = c11h2.LIZ;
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.log.adl4", "senasv3", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(this.LJFF)) {
                        C928880aAd.LIZ.LIZ.getAdLogService().onEventV3(this.LJFF, map);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv9.log.adl4", "senasv3", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                synchronized (C19EK.class) {
                    if (C19EK.LIZ == null) {
                        C19EK.LIZ = this;
                        this.LIZ = null;
                        this.LIZIZ = null;
                        this.LIZJ = null;
                        this.LIZLLL = null;
                        this.LJI = null;
                        this.LJ.LIZ = null;
                    }
                }
            }
        } catch (NullPointerException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.liv9.log.adl4", "senasv3", "java/lang/NullPointerException", ProfileManager.VERSION);
            AdALogHelper.LIZJ("AdLog", e3.getMessage());
        }
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        this.LJ.LIZ("ad_extra_data", jSONObject);
    }

    public final void LIZLLL(String str) throws JSONException {
        this.LJ.LIZ("log_extra", str);
    }

    public final void LIZIZ(Long l) {
        String string;
        if (l == null) {
            string = null;
        } else {
            string = l.toString();
        }
        this.LIZJ = string;
    }

    public final void LIZJ(Long l) {
        String string;
        if (l == null) {
            string = null;
        } else {
            string = l.toString();
        }
        this.LIZLLL = string;
    }

    public final void LJFF(String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            this.LJ.LIZ("refer", str);
        }
    }

    public final void LJ(Context context) throws JSONException {
        if (!TextUtils.isEmpty(this.LJI)) {
            this.LJ.LIZ("is_ad_live_event", this.LJI);
        } else {
            this.LJ.LIZ("is_ad_event", ProfileManager.VERSION);
        }
        String networkAccessType = NetworkUtils.getNetworkAccessType(context);
        if (!StringUtils.isEmpty(networkAccessType)) {
            this.LJ.LIZ("nt", networkAccessType);
        }
    }
}
