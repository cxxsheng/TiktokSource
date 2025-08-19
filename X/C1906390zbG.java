package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.constant.SaasHost;
import com.bytedance.locallife.model.constant.SaasMobParams;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906390zbG implements InterfaceC1293750jf8 {
    public static final C1906390zbG LIZ = new C1906390zbG();

    public final void LIZIZ(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1015280cPz.LIZJ(eventName, C1906330zbA.LIZ(SaasHost.AWEME.getHostName(), params));
    }

    public final void LIZJ(String eventName, JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        String hostName = SaasHost.AWEME.getHostName();
        Intrinsics.checkNotNullParameter(hostName, "hostName");
        jsonObject.put(SaasMobParams.IS_SAAS.getKey(), ProfileManager.VERSION);
        jsonObject.put(SaasMobParams.SAAS_HOS_NAME.getKey(), hostName);
        C1015280cPz.LIZLLL(eventName, jsonObject);
    }

    public final void LIZ(String serviceName, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        HostServiceUtilsKt.LJIIIZ().LIZ(serviceName, jSONObject, jSONObject2);
    }
}
