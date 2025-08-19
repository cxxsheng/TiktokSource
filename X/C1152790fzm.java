package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import com.ss.android.ugc.aweme.R;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1152790fzm implements InterfaceC1145480fnz {
    public volatile boolean LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ IBridgeContext LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ JSONObject LJ;

    @Override // X.InterfaceC1145480fnz
    public final void onSuccess() {
        if (this.LIZ) {
            return;
        }
        if (!this.LIZIZ) {
            this.LIZJ.callback(C1151830fyE.LIZ(1, null, "success"));
        } else {
            RunnableC436420GxB.LIZ(new RunnableC1152930g00(this.LIZLLL, this.LJ, new InterfaceC1152990g06() { // from class: X.0fzl
                public final /* synthetic */ JSONObject LIZ = null;

                @Override // X.InterfaceC1152990g06
                public final void onSuccess(JSONObject jSONObject) throws JSONException {
                    C1144150flq c1144150flqLIZIZ = LuckyCatUtils.LIZIZ(jSONObject);
                    this.LIZIZ.LIZ = true;
                    try {
                        jSONObject.put("extraInfo", this.LIZ);
                        C1156380g5Z.LJ(true, 0, this.LIZIZ.LJ);
                        this.LIZIZ.LIZJ.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
                        LuckyCatConfigManager.getInstance().showRewardToast(LuckyCatConfigManager.getInstance().getApplication(), c1144150flqLIZIZ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatAdBridge$1$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }

                @Override // X.InterfaceC1152990g06
                public final void onFailed(int i, String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", 90011);
                        jSONObject.put("error_msg", "task_award_failed");
                        jSONObject.put("detail_error_code", i);
                        jSONObject.put("detail_error_msg", str);
                        jSONObject.put("extraInfo", this.LIZ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatAdBridge$1$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    Application application = LuckyCatConfigManager.getInstance().getApplication();
                    LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                    luckyCatSettingsManger.getClass();
                    Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "enable_toast_reward_err_msg");
                    if ((!(objLJIIJ instanceof Boolean) || ((Boolean) objLJIIJ).booleanValue()) && i != 90001 && i != 90002 && i != 90003) {
                        LuckyCatConfigManager.getInstance().showToast(application, str);
                    } else {
                        LuckyCatConfigManager.getInstance().showToast(application, application.getString(R.string.__res_0x7f116b27));
                    }
                    C1156380g5Z.LJ(false, 90011, this.LIZIZ.LJ);
                    this.LIZIZ.LIZJ.callback(C1151830fyE.LIZ(6, jSONObject, "failed"));
                }
            }));
        }
    }

    @Override // X.InterfaceC1145480fnz
    public final void LIZ(int i, int i2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", i);
            jSONObject.put("error_msg", "start exciting video ad error");
            jSONObject.put("detail_error_code", i2);
            jSONObject.put("detail_error_msg", str);
            jSONObject.put("extraInfo", (Object) null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatAdBridge$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1156380g5Z.LJ(false, i, this.LJ);
        if (i == 90040) {
            this.LIZJ.callback(C1151830fyE.LIZ(0, jSONObject, "failed"));
            return;
        }
        if (i == 90041) {
            this.LIZJ.callback(C1151830fyE.LIZ(4, jSONObject, "failed"));
        } else if (i == 90042) {
            this.LIZJ.callback(C1151830fyE.LIZ(5, jSONObject, "failed"));
        } else {
            this.LIZJ.callback(C1151830fyE.LIZ(7, jSONObject, "failed"));
        }
    }

    public C1152790fzm(boolean z, IBridgeContext iBridgeContext, String str, JSONObject jSONObject) {
        this.LIZIZ = z;
        this.LIZJ = iBridgeContext;
        this.LIZLLL = str;
        this.LJ = jSONObject;
    }
}
