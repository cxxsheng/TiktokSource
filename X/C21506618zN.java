package X;

import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.ComponentData;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18zN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21506618zN extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.sendEvent";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws SecurityException {
        C21505818zF c21505818zF;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        Integer numValueOf = null;
        if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null) {
            String event = params.optString("event");
            Intrinsics.checkNotNullExpressionValue(event, "event");
            Field[] fields = C21508718zi.class.getFields();
            Intrinsics.checkNotNullExpressionValue(fields, "MannorEvent.javaClass.fields");
            int length = fields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Field field = fields[i];
                i++;
                if (field.get(new Object() { // from class: X.18zi
                }).equals(event)) {
                    iReturn.onFailed(0, "this event is invalid");
                    break;
                }
            }
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("value");
            String strOptString = params.optString("component_name");
            Map<String, ComponentData> map = c21505818zF.LJI;
            if (map != null) {
                Iterator it = ((LinkedHashMap) map).values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int componentIndex = ((ComponentData) it.next()).getComponentIndex();
                    if (component.LJI(Integer.valueOf(componentIndex))) {
                        numValueOf = Integer.valueOf(componentIndex);
                        break;
                    }
                }
            }
            ILokiBus iLokiBus = c21505818zF.LJIIL;
            if (iLokiBus != null) {
                iLokiBus.LIZIZ(new C21507818zZ(event, numValueOf, strOptString, jSONObjectOptJSONObject));
            }
            iReturn.onSuccess("success");
        }
    }
}
