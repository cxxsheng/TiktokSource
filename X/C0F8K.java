package X;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F8K, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8K extends C0FK7 implements InterfaceC389300F8b, C0FLH, C0F8W {
    public final C0F8O n;
    public boolean o;
    public final Function1<? super C0F8O, C0F8V> p;

    @Override // X.InterfaceC390010FAu
    public final void LJJI() {
        LJLJI();
    }

    @Override // X.C0FLH
    public final void LJLLI() {
        LJLJI();
    }

    @Override // X.C0F8W
    public final InterfaceC371120Ea3 getDensity() {
        return C0FK2.LJ(this).q;
    }

    @Override // X.C0F8W
    public final LayoutDirection getLayoutDirection() {
        return C0FK2.LJ(this).r;
    }

    @Override // X.C0F8W
    public final long LIZIZ() {
        return C386400Eyh.LIZIZ(C0FK2.LIZLLL(this, 128).c);
    }

    @Override // X.InterfaceC389300F8b
    public final void LJLJI() {
        this.o = false;
        this.n.b = null;
        C0FG0.LIZ(this);
    }

    @Override // X.InterfaceC390010FAu
    public final void LJIIIIZZ(InterfaceC370990EZq interfaceC370990EZq) {
        if (!this.o) {
            C0F8O c0f8o = this.n;
            c0f8o.b = null;
            C0FKC.LIZ(this, new ALambdaS533S0200000_8(this, c0f8o, 6));
            if (c0f8o.b != null) {
                this.o = true;
            } else {
                "DrawResult not defined, did you forget to call onDraw?".toString();
                throw new IllegalStateException("DrawResult not defined, did you forget to call onDraw?");
            }
        }
        C0F8V c0f8v = this.n.b;
        Intrinsics.checkNotNull(c0f8v);
        c0f8v.LIZ.invoke(interfaceC370990EZq);
    }

    public C0F8K(C0F8O c0f8o, Function1<? super C0F8O, C0F8V> function1) {
        this.n = c0f8o;
        this.p = function1;
        c0f8o.a = this;
    }
}
