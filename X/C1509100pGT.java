package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pGT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509100pGT extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.getCardData";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        JSONObject jSONObject = new JSONObject();
        String businessData = component.LJIIIZ().getBusinessData();
        if (businessData != null) {
            try {
                objCreateFailure = new JSONObject(businessData);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.met.MannorGetCardDataMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                jSONObject.put("code", 1);
                jSONObject.put("mannor_data", objCreateFailure);
                iReturn.onRawSuccess(jSONObject);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                iReturn.onFailed(0, "component data serialized error");
            }
            if (Result.m1865boximpl(objCreateFailure) != null) {
                return;
            }
        }
        iReturn.onFailed(0, "can't find component data");
    }
}
