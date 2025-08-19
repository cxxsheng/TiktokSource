package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416580mrF extends BaseStatefulMethod<C1416600mrH, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1416600mrH c1416600mrH, CallContext callContext) {
        String str;
        String str2;
        C1416600mrH c1416600mrH2 = c1416600mrH;
        C1416510mr8 c1416510mr8LIZ = C1416480mr5.LIZ(0);
        C1416590mrG c1416590mrG = new C1416590mrG();
        c1416590mrG.LIZ = callContext.getContext();
        C1416610mrI c1416610mrI = c1416600mrH2.LIZIZ;
        String str3 = null;
        if (c1416610mrI != null) {
            str = c1416610mrI.LIZJ;
        } else {
            str = null;
        }
        c1416590mrG.LIZIZ = str;
        if (c1416610mrI != null) {
            str2 = c1416610mrI.LIZIZ;
        } else {
            str2 = "identity_code";
        }
        c1416590mrG.LJFF = str2;
        if (c1416610mrI != null) {
            str3 = c1416610mrI.LIZ;
        }
        c1416590mrG.LJ = str3;
        c1416590mrG.LIZLLL = c1416600mrH2.LIZJ;
        c1416590mrG.LIZJ = c1416600mrH2.LIZ;
        c1416590mrG.LJI = new InterfaceC1416620mrJ() { // from class: X.08Hf
            @Override // X.InterfaceC1416620mrJ
            public final void onDetectOCRFinish(int i, int i2, String str4, JSONObject jSONObject) throws JSONException {
                C1416580mrF c1416580mrF = this.LIZ;
                c1416580mrF.getClass();
                if (i == -10000 && str4.equals("error_ocr_system")) {
                    c1416580mrF.finishWithResult(C21000084l.LIZ(-1000, "ocr service proxy is unavaliable"));
                    return;
                }
                if (jSONObject == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("status_code", i);
                        jSONObject2.put("message", str4);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.ocr3", "gsimjsonret4", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    c1416580mrF.finishWithResult(jSONObject2);
                    return;
                }
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("status_code", i);
                    jSONObject3.put("message", str4);
                    jSONObject3.put("data", jSONObject);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.j.met1.ocr3", "gsujsonret4", "org/json/JSONException", ProfileManager.VERSION);
                }
                c1416580mrF.finishWithResult(jSONObject3);
            }
        };
        c1416510mr8LIZ.LIZ(new C1416570mrE(c1416590mrG));
    }
}
