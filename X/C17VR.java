package X;

import Y.AObjectS521S0100000_43;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17VR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17VR implements C07VH, C17W3, InterfaceC1935507bK {
    public final InterfaceC1605870rmY a;
    public Disposable b;
    public C21081517Va c;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
        pk1();
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
    }

    @Override // X.InterfaceC1935507bK
    public final void pk1() {
        C21081517Va c21081517Va = this.c;
        if (c21081517Va != null) {
            C183Q.LIZ(InterfaceC15980067j.LJJLIL, c21081517Va);
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1605870rmY interfaceC1605870rmY = this.a;
        interfaceC1605870rmY.LIZJ(interfaceC1605870rmY.getScope(), InterfaceC1935507bK.class);
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 120));
        C21081517Va c21081517Va = (C21081517Va) pairLIZ.getFirst();
        this.b = (Disposable) pairLIZ.getSecond();
        this.c = c21081517Va;
    }

    public C17VR(InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = inst;
    }
}
