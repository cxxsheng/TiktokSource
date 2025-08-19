package com.bytedance.android.live.room.api.screenrotation.rotate;

import X.C04KD;
import X.C1EMJ;
import X.InterfaceC1903307Qu;
import X.InterfaceC20524015Cp;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS463S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class RotateListener<T> implements InterfaceC20524015Cp<T>, C04KD {
    public final Function2<? super InterfaceC1903307Qu, ? super C1EMJ<T>, Boolean> LIZ = AFLambdaS463S0000000_49.get$arr$(0);
    public Function2<? super InterfaceC1903307Qu, ? super C1EMJ<T>, Unit> LIZIZ;

    @Override // X.C04KD
    public final void LIZ(InterfaceC1903307Qu session, RotateInnerRequest request) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.C04KD
    public final void LIZIZ(InterfaceC1903307Qu session, RotateInnerRequest request) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC20524015Cp
    public final void LIZJ(Function2<? super InterfaceC1903307Qu, ? super C1EMJ<T>, Unit> rotateCallback) {
        Intrinsics.checkNotNullParameter(rotateCallback, "rotateCallback");
        this.LIZIZ = rotateCallback;
    }

    @Override // X.C04KD
    public final boolean LIZLLL(InterfaceC1903307Qu session, RotateInnerRequest request) {
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(request, "request");
        Function2<? super InterfaceC1903307Qu, ? super C1EMJ<T>, Boolean> function2 = this.LIZ;
        if (function2 != null && (boolInvoke = function2.invoke(session, request)) != null) {
            return boolInvoke.booleanValue();
        }
        return false;
    }

    @Override // X.C04KD
    public final void LJ(InterfaceC1903307Qu session, RotateInnerRequest request) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(request, "request");
        Function2<? super InterfaceC1903307Qu, ? super C1EMJ<T>, Unit> function2 = this.LIZIZ;
        if (function2 != null) {
            function2.invoke(session, request);
        }
    }
}
