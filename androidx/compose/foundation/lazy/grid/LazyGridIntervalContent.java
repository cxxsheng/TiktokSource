package androidx.compose.foundation.lazy.grid;

import X.AbstractC387670F1u;
import X.C387630F1q;
import X.C387660F1t;
import X.C387700F1x;
import X.InterfaceC385230Ewo;
import X.InterfaceC388160F3r;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;

/* loaded from: classes54.dex */
public final class LazyGridIntervalContent extends AbstractC387670F1u<C387660F1t> implements InterfaceC385230Ewo {
    public static final Function2<InterfaceC388160F3r, Integer, C387630F1q> LIZLLL = AFLambdaS421S0000000_8.get$arr$(20);
    public final LazyGridSpanLayoutProvider LIZ = new LazyGridSpanLayoutProvider(this);
    public final C387700F1x<C387660F1t> LIZIZ = new C387700F1x<>();
    public boolean LIZJ;

    @Override // X.AbstractC387670F1u
    public final C387700F1x LJFF() {
        return this.LIZIZ;
    }

    public LazyGridIntervalContent(Function1<? super InterfaceC385230Ewo, Unit> function1) {
        function1.invoke(this);
    }

    @Override // X.InterfaceC385230Ewo
    public final void LIZLLL(int i, Function1 function1, Function2 function2, Function1 function12, ComposableLambdaImpl composableLambdaImpl) {
        Function2 function22;
        C387700F1x<C387660F1t> c387700F1x = this.LIZIZ;
        if (function2 == null) {
            function22 = LIZLLL;
        } else {
            function22 = function2;
        }
        c387700F1x.LIZ(i, new C387660F1t(function1, function22, function12, composableLambdaImpl));
        if (function2 != null) {
            this.LIZJ = true;
        }
    }
}
