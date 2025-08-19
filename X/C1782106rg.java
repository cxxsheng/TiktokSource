package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06rg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1782106rg extends BaseStatelessMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C2359291HGy.LIZLLL().sendLog(params.optString("event", ""), (Map) C0E5W.LIZJ.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.optJSONObject("args")), new TypeToken<HashMap<String, String>>() { // from class: X.06rh
            }.getType()), new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.liv697", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.d("LiveLoggerMethod", String.valueOf(th.getMessage()));
        }
        return new JSONObject();
    }
}
