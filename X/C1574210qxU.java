package X;

import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574210qxU extends AbstractC1519350pX0 {
    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "loadComponent";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("componentId");
        if (strOptString != null && strOptString.length() != 0) {
            C1574750qyM c1574750qyMLJFF = contextHolder.LJ.LJFF();
            if (c1574750qyMLJFF != null) {
                final String componentId = contextHolder.LJFF.getComponentId();
                c1574750qyMLJFF.LIZIZ(new AbstractC1574710qyI<String>(componentId) { // from class: X.0qxr
                    public final String LIZ;

                    @Override // X.AbstractC1574710qyI
                    public final String LIZ() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = componentId;
                    }
                });
            }
            String componentId2 = contextHolder.LJFF.getComponentId();
            componentId2.toString();
            LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from_component_name", componentId2)));
            iReturn.onSuccess("success");
            return;
        }
        LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "params passed error")));
        iReturn.onFailed(0, "params passed error");
    }
}
