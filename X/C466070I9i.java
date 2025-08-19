package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466070I9i extends AbstractC453210HjA {
    public final C466050I9g LJ;

    public C466070I9i(C466050I9g c466050I9g) {
        super(false, true);
        this.LJ = c466050I9g;
    }

    @Override // X.AbstractC453210HjA
    public final void LIZIZ(JSONObject jSONObject) {
        jSONObject.remove("channel");
        jSONObject.remove("not_request_sender");
        jSONObject.remove("aid");
        jSONObject.remove("release_build");
        jSONObject.remove("user_agent");
        jSONObject.remove("ab_version");
        jSONObject.remove("app_language");
        jSONObject.remove("app_region");
        jSONObject.remove("app_track");
        jSONObject.remove("custom");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    @Override // X.AbstractC453210HjA
    public final boolean LIZ(JSONObject jSONObject) throws JSONException {
        String string;
        String abVersion;
        String string2;
        String string3;
        ?? map;
        jSONObject.put("channel", this.LJ.LJI);
        jSONObject.put("not_request_sender", 1);
        jSONObject.put("aid", this.LJ.LIZ);
        String str = this.LJ.LJIIIIZZ;
        if (str == null) {
            str = "";
        }
        jSONObject.put("release_build", str);
        C466050I9g c466050I9g = this.LJ;
        if (!TextUtils.isEmpty(c466050I9g.LJIIJ)) {
            string = c466050I9g.LJIIJ;
        } else {
            string = C466460IAv.LIZ(c466050I9g.LIZJ, c466050I9g).getString("user_agent", null);
        }
        C440250H8a.LJIIIIZZ("user_agent", string, jSONObject);
        C0IBS c0ibs = this.LJ.LJIIIZ;
        if (c0ibs != null) {
            abVersion = c0ibs.getAbVersion();
        } else {
            abVersion = null;
        }
        C440250H8a.LJIIIIZZ("ab_version", abVersion, jSONObject);
        C466050I9g c466050I9g2 = this.LJ;
        if (!TextUtils.isEmpty(c466050I9g2.LJIIJJI)) {
            string2 = c466050I9g2.LJIIJJI;
        } else {
            string2 = C466460IAv.LIZ(c466050I9g2.LIZJ, c466050I9g2).getString("app_language", null);
        }
        if (TextUtils.isEmpty(string2)) {
            string2 = this.LJ.LIZJ().getString("app_language", null);
        }
        C440250H8a.LJIIIIZZ("app_language", string2, jSONObject);
        C466050I9g c466050I9g3 = this.LJ;
        if (!TextUtils.isEmpty(c466050I9g3.LJIIL)) {
            string3 = c466050I9g3.LJIIL;
        } else {
            string3 = C466460IAv.LIZ(c466050I9g3.LIZJ, c466050I9g3).getString("app_region", null);
        }
        if (TextUtils.isEmpty(string3)) {
            string3 = this.LJ.LIZJ().getString("app_region", null);
        }
        C440250H8a.LJIIIIZZ("app_region", string3, jSONObject);
        C466050I9g c466050I9g4 = this.LJ;
        JSONObject jSONObject2 = c466050I9g4.LJIILIIL;
        if (jSONObject2 == null) {
            String string4 = C466460IAv.LIZ(c466050I9g4.LIZJ, c466050I9g4).getString("app_track", null);
            if (string4 != null) {
                try {
                    jSONObject2 = new JSONObject(string4);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdinstall.InstallOptions", "getAppTrack", "org/json/JSONException", ProfileManager.VERSION);
                }
            } else {
                jSONObject2 = null;
            }
        }
        if (jSONObject2 != null) {
            try {
                jSONObject.put("app_track", jSONObject2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.loa.ConfigLoader", "dolo", "java/lang/Throwable", ProfileManager.VERSION);
                C0I9Q.LJ(th);
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("custom");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (!TextUtils.isEmpty(this.LJ.LJ)) {
            jSONObjectOptJSONObject.put("real_package_name", this.LJ.LIZJ.getPackageName());
        }
        try {
            InterfaceC466670IBq interfaceC466670IBq = this.LJ.LJJIFFI;
            if (interfaceC466670IBq != null) {
                JSONObject jSONObjectLIZIZ = ((C0IEF) interfaceC466670IBq).LIZIZ();
                if (jSONObjectLIZIZ == null) {
                    map = Collections.emptyMap();
                    if (map != 0) {
                    }
                } else {
                    map = new HashMap();
                    Iterator<String> itKeys = jSONObjectLIZIZ.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (next != null) {
                            map.put(next, jSONObjectLIZIZ.opt(next));
                        }
                    }
                }
                if (map.size() > 0) {
                    for (String str2 : map.keySet()) {
                        jSONObjectOptJSONObject.put(str2, map.get(str2));
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bdinstall.loa.ConfigLoader", "dolo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        jSONObject.put("custom", jSONObjectOptJSONObject);
        return true;
    }
}
