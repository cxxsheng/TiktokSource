package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.net.URL;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.1HF9, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HF9 extends C1HFH implements C1HF7 {
    public static volatile C1HF9 LIZIZ;

    public C1HF9() {
        new HashMap();
    }

    public static C1HF7 LIZ() {
        if (LIZIZ == null) {
            synchronized (C1HF9.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1HF9();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
        String[] strArr;
        if (str != null && str.length() != 0) {
            try {
                URL url = new URL(str);
                strArr = new String[]{url.getHost(), url.getPath()};
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon.ut.url6", "getHostAndPath", "java/lang/Exception", ProfileManager.VERSION);
                strArr = new String[]{"", ""};
            }
            C1280480jJj.LIZ(jSONObject, "url", str);
            C1280480jJj.LIZ(jSONObject, "host", strArr[0]);
            C1280480jJj.LIZ(jSONObject, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strArr[1]);
            String str3 = strArr[0];
            String str4 = strArr[1];
            C1280480jJj.LIZIZ(jSONObject3, "event_name", str2);
            JSONObject jSONObject4 = new JSONObject();
            C1280480jJj.LIZ(jSONObject4, "client_category", jSONObject);
            C1280480jJj.LIZ(jSONObject4, "client_metric", jSONObject2);
            C1280480jJj.LIZ(jSONObject4, "client_extra", jSONObject3);
            String str5 = "custom";
            C1280480jJj.LIZIZ(jSONObject4, "ev_type", "custom");
            C1280480jJj.LIZIZ(jSONObject4, "url", str);
            C1280480jJj.LIZIZ(jSONObject4, "host", str3);
            C1280480jJj.LIZIZ(jSONObject4, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str4);
            C1280480jJj.LIZ(jSONObject4, "platform", Integer.valueOf(i));
            C1HFE c1hfe = this.LIZ;
            if (c1hfe != null && c1hfe.LIZ != null) {
                if (c1hfe.LIZIZ != null) {
                    String str6 = (String) ((HashMap) C1HFA.LIZJ).get("custom");
                    if (str6 != null && str6.length() != 0) {
                        str5 = str6;
                    }
                    C1280480jJj.LIZIZ(jSONObject4, "service", str5);
                }
                this.LIZ.LIZ.LIZ(str5, jSONObject4);
            }
        }
    }
}
