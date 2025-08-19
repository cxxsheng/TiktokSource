package X;

import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11yF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19716011yF extends AbstractC1409410mfg<C19716811yN, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        HostProxy.getHostService().getHostBusiness().LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.11yI] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C19716811yN params = (C19716811yN) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("gamecpOpenAwemeDetail", json);
        GsonUtil.LIZ.getClass();
        String strLIZIZ = GsonUtil.LIZIZ(params);
        HostProxy.getHostService().getHostBusiness().registerEvent(params.LIZ());
        HostProxy.getHostService().getHostBusiness().LJJZZI(context.getContext(), new JSONObject(strLIZIZ), new InterfaceC19716911yO() { // from class: X.11yI
            @Override // X.InterfaceC19716911yO
            public final void onRawSuccess(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.finishWithRawResult(result);
            }
        });
    }
}
