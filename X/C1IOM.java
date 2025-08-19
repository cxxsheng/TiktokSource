package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IOM, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOM {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public final Function0<Boolean> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1IOM(Function0<Unit> onShow, Function0<Unit> onConfirm, Function0<Unit> onRefuse, Function1<? super Boolean, Unit> onCancel, Function0<Boolean> preCheck) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onRefuse, "onRefuse");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(preCheck, "preCheck");
        this.LIZ = onShow;
        this.LIZIZ = onConfirm;
        this.LIZJ = onRefuse;
        this.LIZLLL = onCancel;
        this.LJ = preCheck;
    }

    public /* synthetic */ C1IOM(AFLambdaS350S0000000_52 aFLambdaS350S0000000_52, AFLambdaS350S0000000_52 aFLambdaS350S0000000_522, AFLambdaS350S0000000_52 aFLambdaS350S0000000_523, AFLambdaS397S0000000_39 aFLambdaS397S0000000_39, AFLambdaS348S0000000_50 aFLambdaS348S0000000_50, int i) {
        this((i & 1) != 0 ? AFLambdaS350S0000000_52.get$arr$(186) : aFLambdaS350S0000000_52, (i & 2) != 0 ? AFLambdaS350S0000000_52.get$arr$(187) : aFLambdaS350S0000000_522, (i & 4) != 0 ? AFLambdaS350S0000000_52.get$arr$(188) : aFLambdaS350S0000000_523, (i & 8) != 0 ? AFLambdaS397S0000000_39.get$arr$(163) : aFLambdaS397S0000000_39, (i & 16) != 0 ? AFLambdaS348S0000000_50.get$arr$(247) : aFLambdaS348S0000000_50);
    }
}
