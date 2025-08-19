package X;

import X.C0F5S;
import X.InterfaceC385770Exg;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* renamed from: X.0F1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387640F1r extends AbstractC387670F1u<C387710F1y> implements InterfaceC385740Exd {
    public final C387700F1x<C387710F1y> LIZ;
    public final C387680F1v LIZIZ;

    @Override // X.AbstractC387670F1u
    public final C387700F1x LJFF() {
        return this.LIZ;
    }

    public C387640F1r(Function1<? super InterfaceC385740Exd, Unit> function1) {
        C387700F1x<C387710F1y> c387700F1x = new C387700F1x<>();
        this.LIZ = c387700F1x;
        this.LIZIZ = new C387680F1v(c387700F1x);
        function1.invoke(this);
    }

    @Override // X.InterfaceC385740Exd
    public final void LIZJ(Object obj, Object obj2, C385750Exe c385750Exe, final ComposableLambdaImpl composableLambdaImpl) {
        ALambdaS888S0100000_4 aLambdaS888S0100000_4;
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = null;
        if (obj != null) {
            aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(obj, 3);
        } else {
            aLambdaS888S0100000_4 = null;
        }
        ALambdaS888S0100000_4 aLambdaS888S0100000_42 = new ALambdaS888S0100000_4(obj2, 4);
        if (c385750Exe != null) {
            aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(c385750Exe, 32);
        }
        this.LIZ.LIZ(1, new C387710F1y(aLambdaS888S0100000_4, aLambdaS888S0100000_42, aLambdaS892S0100000_8, new ComposableLambdaImpl(657818596, new Function4<InterfaceC385770Exg, Integer, C0F5S, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent$item$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385770Exg interfaceC385770Exg, Integer num, C0F5S c0f5s, Integer num2) {
                int i;
                InterfaceC385770Exg interfaceC385770Exg2 = interfaceC385770Exg;
                num.intValue();
                C0F5S c0f5s2 = c0f5s;
                int iIntValue = num2.intValue();
                if ((iIntValue & 14) == 0) {
                    if (c0f5s2.LJIIJJI(interfaceC385770Exg2)) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    iIntValue |= i;
                }
                if ((iIntValue & 651) == 130 && c0f5s2.LJIIZILJ()) {
                    c0f5s2.LJIJ();
                } else {
                    composableLambdaImpl.invoke(interfaceC385770Exg2, c0f5s2, Integer.valueOf(iIntValue & 14));
                }
                return Unit.INSTANCE;
            }
        }, true)));
    }
}
