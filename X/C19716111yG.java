package X;

import android.content.Context;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11yG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19716111yG extends AbstractC1409400mff<C19719011yj, Object> {
    public Context a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        HostProxy.getHostService().getHostBusiness().LJIILL(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.11yH] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("gamecpLoadFeedsFlow", json);
        this.a = context.getContext();
        GsonUtil.LIZ.getClass();
        HostProxy.getHostService().getHostBusiness().LLILIL(context.getContext(), new JSONObject(GsonUtil.LIZIZ(params)), new InterfaceC19716911yO() { // from class: X.11yH
            @Override // X.InterfaceC19716911yO
            public final void onRawSuccess(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.finishWithRawResult(result);
            }
        });
    }
}
