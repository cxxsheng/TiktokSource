package X;

import Y.AConsumerS118S0100000_31;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516720pSl {
    public final InterfaceC1516730pSm LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<JSONObject, Unit> LIZJ;
    public Disposable LIZLLL;

    public final void LIZ() {
        this.LIZLLL = this.LIZ.LIZJ().subscribe(new AConsumerS118S0100000_31(this, 12), new AConsumerS118S0100000_31(this, 13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1516720pSl(InterfaceC1516730pSm stateHolder, Function0<Unit> onCall, Function1<? super JSONObject, Unit> finishWithResult) {
        Intrinsics.checkNotNullParameter(stateHolder, "stateHolder");
        Intrinsics.checkNotNullParameter(onCall, "onCall");
        Intrinsics.checkNotNullParameter(finishWithResult, "finishWithResult");
        this.LIZ = stateHolder;
        this.LIZIZ = onCall;
        this.LIZJ = finishWithResult;
    }
}
