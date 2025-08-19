package X;

import com.bytedance.pia.core.api.bridge.PiaMethod;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS986S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332501GBx implements C1GD2<C1C8L, C0CZK> {
    public static final PiaMethod<C1C8L, C0CZK> LIZ = new PiaMethod<>("pia.nsr", PiaMethod.Scope.Render, new C1G1G() { // from class: X.1GDI
        @Override // X.C1G1G
        public final Object create() {
            return new C2332501GBx();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT bridge, Object obj, C1GCX resolve, C2332751GCw reject) {
        long jLongValue;
        boolean zBooleanValue;
        C1C8L params = (C1C8L) obj;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        if (params.LIZLLL() == null) {
            reject.accept(new PiaMethod.InvalidParamsError("Parameter 'url' requested!"));
            return;
        }
        C2332381GBl c2332381GBl = bridge.LIZIZ;
        Intrinsics.checkNotNull(c2332381GBl, "null cannot be cast to non-null type com.bytedance.pia.core.runtime.PiaRuntime");
        C2332391GBm c2332391GBm = (C2332391GBm) c2332381GBl;
        C2332331GBg c2332331GBg = C2332331GBg.LIZ;
        String strLIZLLL = params.LIZLLL();
        Long lLIZ = params.LIZ();
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 60000;
        }
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = c2332391GBm.LJ;
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "runtime.namespace");
        }
        Boolean boolLIZJ = params.LIZJ();
        if (boolLIZJ != null) {
            zBooleanValue = boolLIZJ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        ALambdaS986S0100000_50 aLambdaS986S0100000_50 = new ALambdaS986S0100000_50(resolve, (InterfaceC1508420pFN<C0CZK>) 8);
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(reject, (InterfaceC1508420pFN<Throwable>) 116);
        c2332331GBg.getClass();
        C2332331GBg.LIZ(strLIZLLL, jLongValue, strLIZIZ, !zBooleanValue, c2332391GBm, aLambdaS986S0100000_50, aLambdaS915S0100000_31);
    }
}
