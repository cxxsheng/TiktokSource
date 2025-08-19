package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18x2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21492118x2 extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.getComponentData";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        C21505818zF c21505818zF = null;
        if (mannorContextProviderFactory != null) {
            c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class);
        }
        String strOptString = params.optString("type");
        if (((strOptString != null && strOptString.length() != 0) || (strOptString = C21502818yl.LJ(component, c21505818zF)) != null) && strOptString.length() != 0) {
            if (c21505818zF != null && (styleTemplate = c21505818zF.LIZJ) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null && (componentData = componentDataMap.get(strOptString)) != null) {
                try {
                    objCreateFailure = new JSONObject(new Gson().toJson(componentData));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.man1.met.MannorGetComponentDataMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    objCreateFailure = new JSONObject();
                }
                JSONObject jSONObject = (JSONObject) objCreateFailure;
                jSONObject.put("type", strOptString);
                iReturn.onSuccess(jSONObject);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            iReturn.onFailed(0, "can't find target component data");
            return;
        }
        iReturn.onFailed(0, "invalid type");
    }
}
