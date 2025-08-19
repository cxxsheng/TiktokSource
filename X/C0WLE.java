package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.EventReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WLE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WLE {
    public static volatile C0WLE LJ;
    public final List<JSONObject> LIZ = new ArrayList();
    public String LIZIZ;
    public int LIZJ;
    public C0WLG LIZLLL;

    public static C0WLE LIZ() {
        if (LJ == null) {
            synchronized (C0WLE.class) {
                if (LJ == null) {
                    LJ = new C0WLE();
                }
            }
        }
        return LJ;
    }

    public final void LIZJ() {
        C0WLG c0wlg = this.LIZLLL;
        if (c0wlg != null && c0wlg.b) {
            c0wlg.b = false;
            HandlerC826170WMi handlerC826170WMi = C0WBR.LIZ.LIZIZ;
            if (handlerC826170WMi != null) {
                QmiHandler.removeCallbacks2(handlerC826170WMi, c0wlg);
            }
        }
        if (((ArrayList) this.LIZ).isEmpty()) {
            return;
        }
        this.LIZJ = 0;
        synchronized (C0WLE.class) {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
                jSONArray.put(((ArrayList) this.LIZ).get(i));
            }
            ((ArrayList) this.LIZ).clear();
            LIZIZ(jSONArray);
        }
    }

    public final void LIZIZ(final JSONArray jSONArray) throws JSONException {
        if (TextUtils.isEmpty(this.LIZIZ)) {
            C825650WKi c825650WKi = C825650WKi.LIZ;
            String strLIZLLL = C825650WKi.LIZLLL("verify");
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(strLIZLLL)) {
                if (!strLIZLLL.startsWith("https://")) {
                    sb.append("https://");
                }
                sb.append(strLIZLLL);
                if (!strLIZLLL.endsWith("/")) {
                    sb.append("/");
                }
            }
            sb.append("captcha/report_client_status");
            this.LIZIZ = sb.toString();
        }
        String str = this.LIZIZ;
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data_type", "verify_conflict");
            jSONObject.put("data", jSONArray);
            new C825890WLg(str, null, null, jSONObject, map).LIZJ(new InterfaceC825920WLj() { // from class: X.0WLF
                @Override // X.InterfaceC825920WLj
                public final void LIZ(C825910WLi c825910WLi) throws JSONException {
                    if (c825910WLi.LIZ == 200) {
                        EventReport.LJJJJZI("", true);
                        return;
                    }
                    EventReport.LJJJJZI(c825910WLi.LIZJ, false);
                    C0WLE c0wle = this.LIZIZ;
                    int i = c0wle.LIZJ;
                    if (i >= 1) {
                        return;
                    }
                    c0wle.LIZJ = i + 1;
                    c0wle.LIZIZ(jSONArray);
                }

                @Override // X.InterfaceC825920WLj
                public final void onError(Throwable th) throws JSONException {
                    EventReport.LJJJJZI("net work error:" + th, false);
                    C0WLE c0wle = this.LIZIZ;
                    int i = c0wle.LIZJ;
                    if (i < 1) {
                        c0wle.LIZJ = i + 1;
                        c0wle.LIZIZ(jSONArray);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.mon.VerifyStateManager", "reportConflictRecord", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZLLL(AbstractC825440WJn abstractC825440WJn) {
        if (abstractC825440WJn == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_id", abstractC825440WJn.LJ);
            jSONObject.put("subtype", abstractC825440WJn.LJIIIIZZ());
            jSONObject.put("detail", abstractC825440WJn.LJIIJ);
            synchronized (C0WLE.class) {
                ((ArrayList) this.LIZ).add(jSONObject);
            }
            if (((ArrayList) this.LIZ).size() >= 5) {
                LIZJ();
                return;
            }
            C0WLG c0wlg = this.LIZLLL;
            if (c0wlg != null && c0wlg.b) {
                return;
            }
            C0WLG c0wlg2 = new C0WLG(new C0WLJ() { // from class: X.0WLH
                @Override // X.C0WLJ
                public final void LIZ() {
                    this.LIZ.LIZJ();
                }
            });
            this.LIZLLL = c0wlg2;
            if (!c0wlg2.b) {
                c0wlg2.b = true;
                C0WBR.LIZ.LIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, c0wlg2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.mon.VerifyStateManager", "verifyConflict", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
