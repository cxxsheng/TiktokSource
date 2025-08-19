package X;

import android.os.Bundle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import org.json.JSONObject;

/* renamed from: X.0mru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416990mru extends BaseStatelessMethod<JSONObject, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) {
        ((IHostVerify) ServiceManager.getService(IHostVerify.class)).verifyForStartLive(C1295704vQ.LIZ(callContext.getContext()), 0, "3", (Bundle) null, (InterfaceC1417500msj) null);
        return null;
    }
}
