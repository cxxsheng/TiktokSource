package X;

import X.C0F5S;
import X.InterfaceC385220Ewn;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* renamed from: X.0F1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387650F1s extends AbstractC387670F1u<C387720F1z> implements InterfaceC384950EwM {
    public final C387700F1x<C387720F1z> LIZ = new C387700F1x<>();

    @Override // X.AbstractC387670F1u
    public final C387700F1x LJFF() {
        return this.LIZ;
    }

    public C387650F1s(Function1<? super InterfaceC384950EwM, Unit> function1) {
        function1.invoke(this);
    }

    @Override // X.InterfaceC384950EwM
    public final void LIZ(Object obj, Object obj2, final ComposableLambdaImpl composableLambdaImpl) {
        ALambdaS888S0100000_4 aLambdaS888S0100000_4;
        C387700F1x<C387720F1z> c387700F1x = this.LIZ;
        if (obj != null) {
            aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(obj, 1);
        } else {
            aLambdaS888S0100000_4 = null;
        }
        c387700F1x.LIZ(1, new C387720F1z(aLambdaS888S0100000_4, new ALambdaS888S0100000_4(obj2, 2), new ComposableLambdaImpl(-1010194746, new Function4<InterfaceC385220Ewn, Integer, C0F5S, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListIntervalContent$item$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC385220Ewn interfaceC385220Ewn, Integer num, C0F5S c0f5s, Integer num2) {
                int i;
                InterfaceC385220Ewn interfaceC385220Ewn2 = interfaceC385220Ewn;
                num.intValue();
                C0F5S c0f5s2 = c0f5s;
                int iIntValue = num2.intValue();
                if ((iIntValue & 14) == 0) {
                    if (c0f5s2.LJIIJJI(interfaceC385220Ewn2)) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    iIntValue |= i;
                }
                if ((iIntValue & 651) == 130 && c0f5s2.LJIIZILJ()) {
                    c0f5s2.LJIJ();
                } else {
                    composableLambdaImpl.invoke(interfaceC385220Ewn2, c0f5s2, Integer.valueOf(iIntValue & 14));
                }
                return Unit.INSTANCE;
            }
        }, true)));
    }

    @Override // X.InterfaceC384950EwM
    public final void LIZIZ(int i, Function1 function1, Function1 function12, ComposableLambdaImpl composableLambdaImpl) {
        this.LIZ.LIZ(i, new C387720F1z(function1, function12, composableLambdaImpl));
    }
}
