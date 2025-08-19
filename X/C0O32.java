package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ecomcs.service.bridge.EccsPluginInstallStateResultModel;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0O32, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O32 extends C0O33<JsonObject, EccsPluginInstallStateResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public static void LJIIIIZZ(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "eccsPluginInstallState");
        jSONObject.put("msg", str);
        jSONObject.put("code", i);
        C524400Kah.LIZIZ("eccs_jsb_status", jSONObject);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        JsonObject params = (JsonObject) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (params.has("debug_load_error") && params.get("debug_load_error").getAsInt() == 1) {
                C524400Kah.LIZJ("EcomcsPluginInstallStateMethod 测试插件加载失败");
                finishWithFailure(new Throwable("测试插件加载失败"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco9.se.br.eco49", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            finishWithFailure(new Throwable(e.getMessage()));
        }
        LJIIIIZZ(0, "start_install");
        C524400Kah.LIZ.LIZ("EcomcsPluginInstallStateMethod", "", null, new ALambdaS951S0100000_14(this, 57), new ALambdaS898S0100000_14(this, 505));
    }
}
