package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.Deprecated;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "use RelationService")
/* renamed from: X.10fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19345510fa implements InterfaceC19345610fb {
    public static final C19345510fa LIZIZ = new C19345510fa();
    public final /* synthetic */ InterfaceC19345610fb LIZ;

    @Override // X.InterfaceC19345610fb
    public final void LIZ(String str, boolean z) {
        this.LIZ.LIZ(str, z);
    }

    @Override // X.InterfaceC19345610fb
    public final void LIZIZ(String str, boolean z) {
        this.LIZ.LIZIZ(str, z);
    }

    @Override // X.InterfaceC19345610fb
    public final void LIZJ(Integer num, String str, boolean z) {
        this.LIZ.LIZJ(num, str, z);
    }

    public C19345510fa() {
        RelationService.INSTANCE.recommendService().LIZLLL();
        this.LIZ = new InterfaceC19345610fb() { // from class: X.0GpO
            @Override // X.InterfaceC19345610fb
            public final void LIZ(String str, boolean z) throws JSONException {
                String str2;
                JSONObject jSONObject = new JSONObject();
                if (z) {
                    str2 = "success";
                } else {
                    str2 = "fail";
                }
                try {
                    jSONObject.put("avatar_load_result", str2);
                    jSONObject.put("enter_from", str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.log1.mon.rec37", "moav", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                ApmAgent.monitorEvent("aweme_recommend_card_avatar_monitor", jSONObject, null, null);
            }

            @Override // X.InterfaceC19345610fb
            public final void LIZIZ(String str, boolean z) throws JSONException {
                String str2;
                JSONObject jSONObject = new JSONObject();
                if (z) {
                    str2 = "success";
                } else {
                    str2 = "fail";
                }
                try {
                    jSONObject.put("dislike_result", str2);
                    jSONObject.put("enter_from", str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.log1.mon.rec37", "modis8", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                ApmAgent.monitorEvent("aweme_recommend_card_dislike_monitor", jSONObject, null, null);
            }

            @Override // X.InterfaceC19345610fb
            public final void LIZJ(Integer num, String str, boolean z) throws JSONException {
                int i;
                JSONObject jSONObject = new JSONObject();
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                try {
                    jSONObject.put("empty", i);
                    jSONObject.put("enter_from", str);
                    jSONObject.put("recommend_type", num);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.log1.mon.rec37", "mocon2", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                ApmAgent.monitorEvent("aweme_recommend_card_content_monitor", jSONObject, null, null);
            }
        };
    }
}
