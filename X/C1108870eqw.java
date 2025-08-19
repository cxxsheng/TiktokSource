package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108870eqw implements AnonymousClass0243 {
    public Function1<? super Integer, Unit> LIZ;
    public Function0<Unit> LIZIZ;
    public Function1<? super Throwable, Unit> LIZJ;

    @Override // X.AnonymousClass0243
    public final void LIZ(Function1<? super Throwable, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.LIZJ = function1;
    }

    @Override // X.AnonymousClass0243
    public final void LIZIZ(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.LIZ = function1;
    }

    @Override // X.AnonymousClass0243
    public final void LIZJ(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.LIZIZ = function0;
    }

    public C1108870eqw(int i) {
        AFLambdaS365S0000000_12 onProgress = AFLambdaS365S0000000_12.get$arr$(43);
        AFLambdaS323S0000000_25 onFinish = AFLambdaS323S0000000_25.get$arr$(20);
        AFLambdaS383S0000000_25 onFail = AFLambdaS383S0000000_25.get$arr$(172);
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.LIZ = onProgress;
        this.LIZIZ = onFinish;
        this.LIZJ = onFail;
    }
}
