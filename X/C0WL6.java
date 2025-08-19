package X;

import O.O;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WL6, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WL6 implements InterfaceC825920WLj {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ C0WK6 LIZIZ;
    public final /* synthetic */ InterfaceC825730WKq LIZJ;
    public final /* synthetic */ C0WJB LIZLLL;
    public final /* synthetic */ C0WL5 LJ;

    @Override // X.InterfaceC825920WLj
    public final void onError(Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live verify dispatch fail net_work_error:");
        sb.append(th);
        String strRelease = StringBuilderCache.release(sb);
        C01ZZ.LIZIZ("errorMessage", strRelease, jSONObject);
        EventReport.LJIJ(false, this.LIZ, "", strRelease, this.LIZIZ);
        InterfaceC825730WKq interfaceC825730WKq = this.LIZJ;
        if (interfaceC825730WKq != null) {
            ((C825680WKl) interfaceC825730WKq).LIZ();
        }
    }

    @Override // X.InterfaceC825920WLj
    public final void LIZ(C825910WLi c825910WLi) throws JSONException {
        String strOptString;
        final String strOptString2;
        Activity topActivity;
        JSONObject jSONObject = c825910WLi.LIZIZ;
        if (jSONObject == null) {
            strOptString = "";
        } else {
            strOptString = jSONObject.optString("decision");
        }
        if (TextUtils.isEmpty(strOptString)) {
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live verify dispatch fail:decision_is_null,");
            sb.append(c825910WLi);
            String strRelease = StringBuilderCache.release(sb);
            C01ZZ.LIZIZ("errorMessage", strRelease, jSONObject2);
            EventReport.LJIJ(false, this.LIZ, "", strRelease, this.LIZIZ);
            InterfaceC825730WKq interfaceC825730WKq = this.LIZJ;
            if (interfaceC825730WKq != null) {
                ((C825680WKl) interfaceC825730WKq).LIZ();
                return;
            }
            return;
        }
        try {
            strOptString2 = new JSONObject(strOptString).optString("detail");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.LiveFallbackStrategy$2", "ores1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strOptString2 = "";
        }
        C825670WKk c825670WKk = C0WBQ.LIZ;
        BdTuringConfig bdTuringConfig = c825670WKk.LIZ;
        if (bdTuringConfig != null) {
            topActivity = bdTuringConfig.getTopActivity();
        } else {
            topActivity = null;
        }
        C0WK6 c0wk6 = new C0WK6(strOptString);
        EventReport.LJIJ(true, this.LIZ, c0wk6.LJIIIIZZ(), "", this.LIZIZ);
        final String strLJIIIIZZ = c0wk6.LJIIIIZZ();
        c825670WKk.LJIIIIZZ(topActivity, c0wk6, new C0WJB() { // from class: X.0WL9
            @Override // X.C0WJB
            public final void LIZ(int i, JSONObject jSONObject3) {
                this.c.LIZLLL.LIZ(i, jSONObject3);
                EventReport.LJIJI(this.c.LIZIZ, strLJIIIIZZ, "verify_fail", false);
            }

            @Override // X.C0WJB
            public final void onSuccess(final int i, final JSONObject jSONObject3) {
                JSONObject jSONObjectOptJSONObject;
                if (jSONObject3 != null && (jSONObjectOptJSONObject = jSONObject3.optJSONObject("notify_data")) != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("subtype"))) {
                    C0WL6 c0wl6 = this.c;
                    final C0WK6 c0wk62 = c0wl6.LIZIZ;
                    final String str = strLJIIIIZZ;
                    String str2 = strOptString2;
                    final C0WJB c0wjb = c0wl6.LIZLLL;
                    new StringBuilder();
                    String strC = O.C(C0WL7.LIZJ(), "live_dispatch_notify");
                    HashMap map = new HashMap();
                    map.put("detail", str2);
                    HashMap map2 = new HashMap();
                    map2.put("Content-Type", "application/json; charset=utf-8");
                    new C825890WLg(strC, map, C01ZZ.LIZ(jSONObjectOptJSONObject), map2).LIZJ(new InterfaceC825920WLj() { // from class: X.0WLA
                        @Override // X.InterfaceC825920WLj
                        public final void onError(Throwable th) {
                            if (c0wjb != null) {
                                JSONObject jSONObject4 = jSONObject3;
                                if (jSONObject4 == null) {
                                    jSONObject4 = new JSONObject();
                                }
                                C01ZZ.LIZIZ("errorMessage", "live dispatch verify report result failed", jSONObject4);
                                EventReport.LJIJI(c0wk62, str, "send_result_fail", false);
                                c0wjb.LIZ(30007, jSONObject4);
                            }
                        }

                        @Override // X.InterfaceC825920WLj
                        public final void LIZ(C825910WLi c825910WLi2) {
                            if (c825910WLi2.LIZ == 200) {
                                if (c0wjb != null) {
                                    EventReport.LJIJI(c0wk62, str, "", true);
                                    c0wjb.onSuccess(i, jSONObject3);
                                    return;
                                }
                                return;
                            }
                            if (c0wjb == null) {
                                return;
                            }
                            JSONObject jSONObject4 = jSONObject3;
                            if (jSONObject4 == null) {
                                jSONObject4 = new JSONObject();
                            }
                            C01ZZ.LIZIZ("errorMessage", "live dispatch verify report result failed", jSONObject4);
                            EventReport.LJIJI(c0wk62, str, "send_result_fail", false);
                            c0wjb.LIZ(30007, jSONObject4);
                        }
                    });
                    return;
                }
                EventReport.LJIJI(this.c.LIZIZ, strLJIIIIZZ, "", true);
                this.c.LIZLLL.onSuccess(i, jSONObject3);
            }
        }, false);
    }

    public C0WL6(C0WL5 c0wl5, String str, C0WK6 c0wk6, InterfaceC825730WKq interfaceC825730WKq, C0WJB c0wjb) {
        this.LJ = c0wl5;
        this.LIZ = str;
        this.LIZIZ = c0wk6;
        this.LIZJ = interfaceC825730WKq;
        this.LIZLLL = c0wjb;
    }
}
