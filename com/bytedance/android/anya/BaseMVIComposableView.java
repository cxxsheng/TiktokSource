package com.bytedance.android.anya;

import X.AbstractC21117617dj;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC21107417c5;
import X.InterfaceC21112017cp;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;

/* loaded from: classes39.dex */
public abstract class BaseMVIComposableView<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> extends BaseMVIView<STATE, ACTION> {
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS874S0100000_43((BaseMVIComposableView) this, 1));
    public final Function1<C21111217ch<STATE>, Unit> LJIIIIZZ = new ALambdaS927S0100000_43((BaseMVIComposableView) this, 5);
    public final Function1<InterfaceC1479650oUy, Boolean> LJIIIZ = new ALambdaS927S0100000_43((BaseMVIComposableView) this, 6);

    public abstract Collection<InterfaceC21107417c5<STATE, ?, ?>> LJIILL();

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJFF() {
        Iterator it = ((ArrayList) ((C21108917cK) this.LJII.getValue()).LIZ).iterator();
        while (it.hasNext()) {
            Object obj = ((C21108817cJ) it.next()).LIZ;
            if (obj != null) {
                ((BaseMVIView) obj).LJIIIZ();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.BaseMVIView<*, *>");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJ() {
        Iterator it = ((ArrayList) ((C21108917cK) this.LJII.getValue()).LIZ).iterator();
        while (it.hasNext()) {
            C21108817cJ c21108817cJ = (C21108817cJ) it.next();
            Object obj = c21108817cJ.LIZ;
            if (obj != null) {
                BaseMVIView baseMVIView = (BaseMVIView) obj;
                Object objInvoke = c21108817cJ.LIZIZ.invoke(this.LIZLLL, LJIILIIL());
                if (objInvoke != null) {
                    MVIState mVIState = (MVIState) ((AbstractC21117617dj) objInvoke).LIZJ();
                    InterfaceC21112017cp<?, ACTION> interfaceC21112017cp = this.LIZIZ;
                    if (interfaceC21112017cp != null) {
                        baseMVIView.LJII(mVIState, interfaceC21112017cp);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.MVIBindingExt<com.bytedance.android.anya.MVIState<*>, com.bytedance.android.anya.MVIAction>");
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.SubStatePropertyImpl<*, *>");
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.BaseMVIView<com.bytedance.android.anya.MVIState<*>, com.bytedance.android.anya.MVIAction>");
            }
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy interfaceC1479650oUy) {
        return LJIIZILJ(interfaceC1479650oUy, this.LJIIIZ);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch<STATE> c21111217ch, STATE state) {
        LJIILLIIL(c21111217ch, state, this.LJIIIIZZ);
    }

    public boolean LJIIZILJ(InterfaceC1479650oUy interfaceC1479650oUy, Function1<? super InterfaceC1479650oUy, Boolean> function1) {
        return function1.invoke(interfaceC1479650oUy).booleanValue();
    }

    public void LJIILLIIL(C21111217ch<STATE> c21111217ch, STATE state, Function1<? super C21111217ch<STATE>, Unit> function1) {
        function1.invoke(c21111217ch);
    }
}
