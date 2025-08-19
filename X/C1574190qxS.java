package X;

import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574190qxS extends AbstractC1519350pX0 {
    public final String LIZ = "setScrollableView";

    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return this.LIZ;
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) throws JSONException {
        IComponentView iComponentViewLJIIJ;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("name");
        if (strOptString == null) {
            iReturn.onFailed(0, "name is null");
            return;
        }
        InterfaceC21510018zv interfaceC21510018zv = (InterfaceC21510018zv) AbstractC1519350pX0.LIZLLL(contextHolder, InterfaceC21510018zv.class);
        if (interfaceC21510018zv != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null && iComponentViewLJIIJ.setScrollEnable(strOptString)) {
            iReturn.onSuccess("success");
        } else {
            iReturn.onFailed(0, "cannot find name");
        }
    }
}
