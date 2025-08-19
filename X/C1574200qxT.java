package X;

import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574200qxT extends AbstractC1519350pX0 {
    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "setAlpha";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        InterfaceC21510018zv interfaceC21510018zv = (InterfaceC21510018zv) AbstractC1519350pX0.LIZLLL(contextHolder, InterfaceC21510018zv.class);
        double dOptDouble = params.optDouble("alpha");
        if (interfaceC21510018zv != null) {
            final float f = (float) dOptDouble;
            interfaceC21510018zv.onEvent(new AbstractC1574710qyI<Float>(f) { // from class: X.0qxo
                public final float LIZ;

                @Override // X.AbstractC1574710qyI
                public final Float LIZ() {
                    return Float.valueOf(this.LIZ);
                }

                {
                    this.LIZ = f;
                }
            });
        }
        iReturn.onSuccess("success");
    }
}
