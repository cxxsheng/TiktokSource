package X;

import com.GlobalProxyLancet;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.uc_twiceverify.UCTwiceVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C825550WJy implements InterfaceC804520VaR {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ C0WJB LIZIZ;
    public final /* synthetic */ UCTwiceVerifyService LIZJ;

    public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
        boolean z;
        AbstractC825440WJn abstractC825440WJn = this.LIZJ.mRequest;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", "uc_twice_verify_result");
            jSONObject2.put("result", i);
            jSONObject2.put("custom", jSONObject);
            EventReport.onEvent("turing_verify_sdk", jSONObject2, abstractC825440WJn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.EventReport", "ucTwiceVerifyEnd", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject3 = new JSONObject();
        C01ZZ.LIZIZ("subtype", this.LIZ, jSONObject3);
        C01ZZ.LIZIZ("notify_data", jSONObject3, jSONObject);
        UCTwiceVerifyService uCTwiceVerifyService = this.LIZJ;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        uCTwiceVerifyService.noticeResult(z, jSONObject, this.LIZIZ);
    }

    public C825550WJy(UCTwiceVerifyService uCTwiceVerifyService, String str, C0WJB c0wjb) {
        this.LIZJ = uCTwiceVerifyService;
        this.LIZ = str;
        this.LIZIZ = c0wjb;
    }
}
