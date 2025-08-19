package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574350qxi extends AbstractC1519350pX0 {
    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "setLayout";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) throws JSONException {
        Object objCreateFailure;
        String str;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            Lazy lazy = GsonUtils.LIZ;
            objCreateFailure = (LokiLayoutParams) GsonUtils.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), LokiLayoutParams.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.lok.abi.met.SetLayoutBridgeMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg", "map params to LokiLayoutParams fail"), TuplesKt.to("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params)), TuplesKt.to("errorInfo", String.valueOf(thM1869exceptionOrNullimpl.getMessage()))));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        LokiLayoutParams lokiLayoutParams = (LokiLayoutParams) objCreateFailure;
        if (lokiLayoutParams == null) {
            iReturn.onFailed(0, "parse layout params failed");
            return;
        }
        lokiLayoutParams.setComponentIndex(contextHolder.LJFF.getComponentIndex());
        InterfaceC21510018zv interfaceC21510018zv = (InterfaceC21510018zv) AbstractC1519350pX0.LIZLLL(contextHolder, InterfaceC21510018zv.class);
        Pair[] pairArr = new Pair[1];
        if (interfaceC21510018zv != null) {
            str = "LokiComponent is not null";
        } else {
            str = "LokiComponent is null";
        }
        pairArr[0] = TuplesKt.to("msg", str);
        LIZJ(contextHolder, MapsKt__MapsKt.mutableMapOf(pairArr));
        if (interfaceC21510018zv != null) {
            interfaceC21510018zv.onEvent(new C1574430qxq(lokiLayoutParams));
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 1);
        iReturn.onSuccess(jSONObject);
    }
}
