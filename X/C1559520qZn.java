package X;

import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlin.jvm.internal.ALambdaS347S0300000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559520qZn extends AbstractC1519350pX0 {
    @Override // X.InterfaceC1519290pWu
    public final String getName() {
        return "setVisible";
    }

    @Override // X.AbstractC1519350pX0
    public final void LIZIZ(LokiComponentContextHolder contextHolder, JSONObject params, C1565520qjT iReturn) {
        InterfaceC1559530qZo interfaceC1559530qZoLJIIL;
        Intrinsics.checkNotNullParameter(contextHolder, "contextHolder");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        boolean zOptBoolean = params.optBoolean("visible");
        InterfaceC21510018zv interfaceC21510018zv = (InterfaceC21510018zv) AbstractC1519350pX0.LIZLLL(contextHolder, InterfaceC21510018zv.class);
        if (interfaceC21510018zv != null) {
            if (zOptBoolean && (interfaceC1559530qZoLJIIL = contextHolder.LJ.LJIIL()) != null && interfaceC1559530qZoLJIIL.LIZ(interfaceC21510018zv)) {
                iReturn.onFailed(0, "blocked by host setting");
                return;
            }
            ALambdaS347S0300000_31 aLambdaS347S0300000_31 = new ALambdaS347S0300000_31(interfaceC21510018zv, contextHolder, iReturn, 3);
            ALambdaS305S0300000_31 aLambdaS305S0300000_31 = new ALambdaS305S0300000_31(interfaceC21510018zv, contextHolder, iReturn, 7);
            if (zOptBoolean) {
                InterfaceC1559530qZo interfaceC1559530qZoLJIIL2 = contextHolder.LJ.LJIIL();
                if (interfaceC1559530qZoLJIIL2 != null && interfaceC1559530qZoLJIIL2.LIZIZ(aLambdaS347S0300000_31)) {
                    return;
                }
                aLambdaS347S0300000_31.invoke(Boolean.TRUE, "success");
                return;
            }
            aLambdaS305S0300000_31.invoke();
            return;
        }
        iReturn.onFailed(0, "component is null");
    }
}
