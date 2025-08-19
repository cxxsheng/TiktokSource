package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678240tfH<T> implements InterfaceC791210Uu4 {
    public final /* synthetic */ C1685780trR a;
    public final /* synthetic */ InterfaceC791210Uu4<Double> b;

    public C1678240tfH(C1685780trR c1685780trR, C562590LvC c562590LvC) {
        this.a = c1685780trR;
        this.b = c562590LvC;
    }

    @Override // X.InterfaceC791210Uu4
    public final void accept(Object obj) {
        C1685780trR c1685780trR = this.a;
        final ALambdaS558S0200000_33 aLambdaS558S0200000_33 = new ALambdaS558S0200000_33((InterfaceC791210Uu4) this.b, (InterfaceC791210Uu4<Double>) obj, (Double) 83);
        c1685780trR.getClass();
        c1685780trR.b.post(new Runnable(aLambdaS558S0200000_33) { // from class: X.0UWL
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS558S0200000_33, "function");
                this.a = aLambdaS558S0200000_33;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }
}
