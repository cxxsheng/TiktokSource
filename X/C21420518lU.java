package X;

import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18lU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21420518lU implements IMonitorDepend {
    @Override // com.bytedance.android.btm.api.depend.IMonitorDepend
    public final void monitorEvent(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        if (jSONObject != null) {
            jSONObject.putOpt("update_version_code", Long.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
        }
        ApmAgent.monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
    }
}
