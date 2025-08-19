package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1152810fzo implements InterfaceC1145480fnz {
    public volatile boolean LIZ;

    @Override // X.InterfaceC1145480fnz
    public final void LIZ(int i, int i2, String str) {
    }

    @Override // X.InterfaceC1145480fnz
    public final void onSuccess() {
        if (this.LIZ) {
            return;
        }
        RunnableC436420GxB.LIZ(new RunnableC1152930g00("excitation_ad_treasure_box", null, new InterfaceC1152990g06() { // from class: X.0fzn
            @Override // X.InterfaceC1152990g06
            public final void onSuccess(JSONObject jSONObject) {
                C1144150flq c1144150flqLIZIZ = LuckyCatUtils.LIZIZ(jSONObject);
                this.LIZ.LIZ = true;
                LuckyCatConfigManager.getInstance().showRewardToast(LuckyCatConfigManager.getInstance().getApplication(), c1144150flqLIZIZ);
            }

            @Override // X.InterfaceC1152990g06
            public final void onFailed(int i, String str) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", 90011);
                    jSONObject.put("error_msg", "task_award_failed");
                    jSONObject.put("detail_error_code", i);
                    jSONObject.put("detail_error_msg", str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.project.ProjectActivity$7$1$1", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }));
    }
}
