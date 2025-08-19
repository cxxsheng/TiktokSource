package X;

import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574230qxW extends AbstractC1519350pX0 {
    public final String LIZ = "close";

    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return this.LIZ;
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC21510018zv interfaceC21510018zv = (InterfaceC21510018zv) AbstractC1519350pX0.LIZLLL(contextHolder, InterfaceC21510018zv.class);
        if (interfaceC21510018zv != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("component_id", interfaceC21510018zv.LJIIIZ().getComponentId());
            jSONObject.put("type", interfaceC21510018zv.LJIIIZ().getType());
            contextHolder.LJ.LJIIIIZZ().LIZ(interfaceC21510018zv);
            iReturn.onSuccess("success");
            interfaceC21510018zv.destroy();
            return;
        }
        iReturn.onFailed(0, "cannot find component in component context-provider");
    }
}
