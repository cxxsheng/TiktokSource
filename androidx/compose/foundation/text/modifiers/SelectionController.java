package androidx.compose.foundation.text.modifiers;

import X.C0F0A;
import X.C388870F6k;
import X.C389150F7m;
import X.InterfaceC2386311IMw;
import X.InterfaceC371340EaP;
import X.InterfaceC371350EaQ;
import X.InterfaceC372240Ebr;
import X.InterfaceC372250Ebs;
import X.InterfaceC387190Ezy;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* loaded from: classes54.dex */
public final class SelectionController implements InterfaceC2386311IMw {
    public final long a;
    public final InterfaceC372240Ebr b;
    public C388870F6k c;
    public InterfaceC372250Ebs d;
    public final InterfaceC387190Ezy e;

    @Override // X.InterfaceC2386311IMw
    public final void LIZIZ() {
        if (this.d != null) {
            this.b.unsubscribe();
            this.d = null;
        }
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZJ() {
        if (this.d != null) {
            this.b.unsubscribe();
            this.d = null;
        }
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZLLL() {
        InterfaceC372240Ebr interfaceC372240Ebr = this.b;
        new ALambdaS839S0100000_8(this, 30);
        new ALambdaS839S0100000_8(this, 31);
        this.d = interfaceC372240Ebr.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Ebq] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Ebp] */
    public SelectionController(final long j, final InterfaceC372240Ebr interfaceC372240Ebr, long j2) {
        C388870F6k c388870F6k = C388870F6k.LIZJ;
        this.a = j;
        this.b = interfaceC372240Ebr;
        this.c = c388870F6k;
        final ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(this, 29);
        ?? r2 = new InterfaceC371340EaP() { // from class: X.0Ebp
            public long LIZ;
            public long LIZIZ;

            @Override // X.InterfaceC371340EaP
            public final void onCancel() {
                if (SelectionRegistrarKt.LIZ(interfaceC372240Ebr, j)) {
                    interfaceC372240Ebr.LJ();
                }
            }

            @Override // X.InterfaceC371340EaP
            public final void onStop() {
                if (SelectionRegistrarKt.LIZ(interfaceC372240Ebr, j)) {
                    interfaceC372240Ebr.LJ();
                }
            }

            @Override // X.InterfaceC371340EaP
            public final void LIZ(long j3) {
                InterfaceC372210Ebo interfaceC372210EboInvoke = aLambdaS839S0100000_8.invoke();
                if (interfaceC372210EboInvoke != null) {
                    InterfaceC372240Ebr interfaceC372240Ebr2 = interfaceC372240Ebr;
                    long j4 = j;
                    if (!interfaceC372210EboInvoke.isAttached() || !SelectionRegistrarKt.LIZ(interfaceC372240Ebr2, j4)) {
                        return;
                    }
                    long jLJII = C0EYM.LJII(this.LIZIZ, j3);
                    this.LIZIZ = jLJII;
                    long jLJII2 = C0EYM.LJII(this.LIZ, jLJII);
                    InterfaceC371360EaR.LIZ.getClass();
                    if (interfaceC372240Ebr2.LIZJ()) {
                        this.LIZ = jLJII2;
                        this.LIZIZ = C0EYM.LIZIZ;
                    }
                }
            }

            @Override // X.InterfaceC371340EaP
            public final void LIZIZ(long j3) {
                InterfaceC372210Ebo interfaceC372210EboInvoke = aLambdaS839S0100000_8.invoke();
                if (interfaceC372210EboInvoke != null) {
                    InterfaceC372240Ebr interfaceC372240Ebr2 = interfaceC372240Ebr;
                    if (!interfaceC372210EboInvoke.isAttached()) {
                        return;
                    }
                    InterfaceC371360EaR.LIZ.getClass();
                    interfaceC372240Ebr2.LJII();
                    this.LIZ = j3;
                }
                if (!SelectionRegistrarKt.LIZ(interfaceC372240Ebr, j)) {
                    return;
                }
                this.LIZIZ = C0EYM.LIZIZ;
            }

            {
                long j3 = C0EYM.LIZIZ;
                this.LIZ = j3;
                this.LIZIZ = j3;
            }
        };
        this.e = C0F0A.LIZ(SelectionGesturesKt.LIZLLL(InterfaceC387190Ezy.LIZ, new InterfaceC371350EaQ() { // from class: X.0Ebq
            @Override // X.InterfaceC371350EaQ
            public final void LIZIZ() {
                interfaceC372240Ebr.LJ();
            }

            @Override // X.InterfaceC371350EaQ
            public final boolean LIZJ(long j3, InterfaceC371360EaR interfaceC371360EaR) {
                InterfaceC372210Ebo interfaceC372210EboInvoke = aLambdaS839S0100000_8.invoke();
                if (interfaceC372210EboInvoke == null) {
                    return false;
                }
                InterfaceC372240Ebr interfaceC372240Ebr2 = interfaceC372240Ebr;
                long j4 = j;
                if (!interfaceC372210EboInvoke.isAttached()) {
                    return false;
                }
                interfaceC372240Ebr2.LJII();
                return SelectionRegistrarKt.LIZ(interfaceC372240Ebr2, j4);
            }

            @Override // X.InterfaceC371350EaQ
            public final boolean LIZ(long j3, InterfaceC371360EaR interfaceC371360EaR) {
                InterfaceC372210Ebo interfaceC372210EboInvoke = aLambdaS839S0100000_8.invoke();
                if (interfaceC372210EboInvoke != null) {
                    InterfaceC372240Ebr interfaceC372240Ebr2 = interfaceC372240Ebr;
                    long j4 = j;
                    if (!interfaceC372210EboInvoke.isAttached() || !SelectionRegistrarKt.LIZ(interfaceC372240Ebr2, j4)) {
                        return false;
                    }
                    interfaceC372240Ebr2.LIZJ();
                    return true;
                }
                return true;
            }

            {
                long j3 = C0EYM.LIZIZ;
            }
        }, r2), new PointerHoverIconModifierElement(C389150F7m.LIZ, false));
    }
}
