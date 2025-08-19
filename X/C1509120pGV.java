package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pGV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509120pGV extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.sendLogV3";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        String strOptString = params.optString("eventName");
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("params");
        if (!TextUtils.isEmpty(strOptString) && jSONObjectOptJSONObject != null) {
            C21502618yj.LIZIZ(strOptString, jSONObjectOptJSONObject);
            iReturn.onSuccess("success");
        } else {
            iReturn.onFailed(0, "eventName is null or params is null");
        }
    }
}
