package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenManager;
import com.ss.android.token.TTTokenMonitor;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802030VRm {
    public static volatile C802030VRm LIZLLL;
    public final C810020VjJ LIZ;
    public volatile boolean LIZIZ;
    public C801630VPy LIZJ;

    public C802030VRm(C810020VjJ c810020VjJ) {
        this.LIZ = c810020VjJ;
    }

    public final void LIZ(C801630VPy c801630VPy) throws JSONException {
        if (c801630VPy != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("logId", c801630VPy.LJ);
                jSONObject.put("protocol_type", c801630VPy.LIZJ);
                jSONObject.put("is_login", this.LIZ.isLogin());
                jSONObject.put("user_id", this.LIZ.getUserId());
                C804750Vao.LIZ("passport_receive_frontier_message", jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.SessionDropManager", "monitorReceiveMessageEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final synchronized void LIZIZ(String str) {
        C801630VPy c801630VPyLIZ = C801630VPy.LIZ(str);
        LIZ(c801630VPyLIZ);
        if (this.LIZIZ) {
            return;
        }
        if (!this.LIZ.isLogin()) {
            return;
        }
        if (c801630VPyLIZ == null) {
            return;
        }
        if (c801630VPyLIZ.LJFF) {
            return;
        }
        if (TTAccountInit.getConfig().LIZLLL() && c801630VPyLIZ.LIZLLL != this.LIZ.getUserId()) {
            return;
        }
        this.LIZJ = c801630VPyLIZ;
        if (TTTokenManager.LIZ) {
            C0VZ8 c0vz8LJII = C0VZ8.LJII();
            if (!C0VZ8.M) {
                c0vz8LJII.getClass();
            } else {
                QmiHandler.removeMessages2(c0vz8LJII.k, 1000);
            }
        }
        this.LIZIZ = true;
        final String strLJIIJJI = C0VZ8.LJII().LJIIJJI("frontier", false, false);
        C0VRT.LJIILJJIL(this.LIZ.V0, strLJIIJJI, new C0VGS() { // from class: X.0VRn
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) throws JSONException {
                C801630VPy c801630VPy = this.d.LIZJ;
                if (c801630VPy != null) {
                    int i = c801630VPy.LIZJ;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("protocol_type", i);
                        C804750Vao.LIZ("passport_frontier_message_error", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.SessionDropManager", "monitorMessageError", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                this.d.LIZJ(strLJIIJJI, null, false);
            }

            @Override // X.AbstractC795540V2n
            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException {
                String str2;
                C801910VRa c801910VRa = (C801910VRa) baseApiResponse;
                if (c801910VRa != null) {
                    if ("session_expired".equalsIgnoreCase(c801910VRa.LIZ)) {
                        ArrayList arrayList = new ArrayList();
                        JSONObject jSONObject = c801910VRa.result;
                        if (jSONObject != null && jSONObject.optJSONObject("data") != null) {
                            String strOptString = c801910VRa.result.optJSONObject("data").optString("log_id");
                            if (!TextUtils.isEmpty(strOptString)) {
                                arrayList.add(new C0VXG("X-TT-LOGID", strOptString));
                            }
                        }
                        this.d.LIZJ(strLJIIJJI, arrayList, true);
                        return;
                    }
                    str2 = c801910VRa.mDetailErrorMsg;
                } else {
                    str2 = "";
                }
                TTTokenMonitor.LJIIIIZZ(i, str2);
                this.d.LIZJ(strLJIIJJI, null, false);
            }
        }).LJIIJJI();
    }

    public final void LIZJ(String str, List list, boolean z) {
        C801630VPy c801630VPy;
        if (z) {
            if (TTTokenManager.LIZ) {
                C0VZ8 c0vz8LJII = C0VZ8.LJII();
                c0vz8LJII.getClass();
                TTTokenMonitor.LJII(str, list, true);
                if (C0VZ8.M && c0vz8LJII.o.LIZ() != null && c0vz8LJII.o.LIZ().isLogin()) {
                    String str2 = c0vz8LJII.f.LIZ;
                    c0vz8LJII.LJ();
                    TTTokenMonitor.LIZIZ("session_drop", str2);
                    if (LIZLLL == null || (c801630VPy = LIZLLL.LIZJ) == null) {
                        c801630VPy = null;
                    }
                    if (c0vz8LJII.o.LIZ() != null) {
                        Long lValueOf = Long.valueOf(c0vz8LJII.o.LIZ().getUserId());
                        c0vz8LJII.o.LIZ().LJ(true);
                        TTTokenMonitor.LJIIJ(lValueOf, 0L, TTTokenMonitor.LIZ(str), "session_drop");
                    }
                    C0VP0.LIZ().LIZIZ("frontier", null, c801630VPy, null);
                }
            }
        } else {
            this.LIZJ = null;
        }
        if (TTTokenManager.LIZ) {
            C0VZ8 c0vz8LJII2 = C0VZ8.LJII();
            if (!C0VZ8.M) {
                c0vz8LJII2.getClass();
            } else {
                c0vz8LJII2.k.sendEmptyMessageDelayed(1000, c0vz8LJII2.i.LJI);
            }
        }
        this.LIZIZ = false;
    }
}
