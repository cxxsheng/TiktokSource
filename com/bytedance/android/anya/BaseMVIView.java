package com.bytedance.android.anya;

import X.C21105317bk;
import X.C21108017cB;
import X.C21109117cM;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC21112017cp;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS874S0100000_43;

/* loaded from: classes39.dex */
public abstract class BaseMVIView<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> {
    public boolean LIZ;
    public InterfaceC21112017cp<?, ACTION> LIZIZ;
    public STATE LIZJ;
    public final C21105317bk<STATE> LIZLLL = (C21105317bk<STATE>) new Object() { // from class: X.17bk
    };
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public abstract void LIZIZ(C21111217ch<STATE> c21111217ch, STATE state);

    public boolean LIZLLL(InterfaceC1479650oUy interfaceC1479650oUy) {
        return false;
    }

    public void LJ() {
    }

    public void LJFF() {
    }

    public void LJI() {
    }

    public void LJIIIIZZ() {
    }

    public void LJIIJ(C21109117cM<STATE, ACTION> c21109117cM) {
    }

    public void LJIIJJI(C21108017cB<STATE, ACTION> c21108017cB) {
    }

    public final InterfaceC21112017cp<?, ACTION> LJIIL() {
        InterfaceC21112017cp<?, ACTION> interfaceC21112017cp = this.LIZIZ;
        if (interfaceC21112017cp != null) {
            return interfaceC21112017cp;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final STATE LJIILIIL() {
        STATE state = this.LIZJ;
        if (state != null) {
            return state;
        }
        "State not available".toString();
        throw new IllegalArgumentException("State not available");
    }

    public final void LJIIIZ() {
        LJIIIIZZ();
        LJFF();
        this.LIZ = false;
        InterfaceC21112017cp<?, ACTION> interfaceC21112017cp = this.LIZIZ;
        if (interfaceC21112017cp != null) {
            interfaceC21112017cp.LJ((Map) this.LJ.getValue());
        }
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public BaseMVIView() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS874S0100000_43(this, 4));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS874S0100000_43(this, 2));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 3));
    }

    /* JADX WARN: Incorrect types in method signature: <T::TACTION;>(TT;)V */
    public final void LJIILJJIL(InterfaceC289520BGh interfaceC289520BGh) {
        InterfaceC21112017cp<?, ACTION> interfaceC21112017cp = this.LIZIZ;
        if (interfaceC21112017cp != null) {
            interfaceC21112017cp.LIZ(interfaceC289520BGh);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x004c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0012 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C21111217ch<STATE> r19) {
        /*
            Method dump skipped, instructions count: 1036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anya.BaseMVIView.LIZJ(X.17ch):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(STATE state, InterfaceC21112017cp<STATE, ACTION> interfaceC21112017cp) {
        this.LIZJ = state;
        interfaceC21112017cp.LIZIZ((Map) this.LJ.getValue());
        this.LIZIZ = interfaceC21112017cp;
        this.LIZ = true;
        LJ();
        LJI();
    }
}
