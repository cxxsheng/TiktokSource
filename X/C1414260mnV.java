package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1414260mnV extends BaseStatefulMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext p1) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(p1, "p1");
        if (params.optBoolean("need_refresh")) {
            IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostCommerceServiceLive.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            ((IHostCommerceServiceLive) iServiceLJIIJ).updatePromotionList();
        }
    }
}
