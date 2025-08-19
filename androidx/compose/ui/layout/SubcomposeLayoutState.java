package androidx.compose.ui.layout;

import X.AbstractC2386651IOe;
import X.C0F43;
import X.C391500FGn;
import X.InterfaceC387300F0j;
import X.InterfaceC388100F3l;
import X.InterfaceC391430FGg;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS945S0100000_8;

/* loaded from: classes54.dex */
public final class SubcomposeLayoutState {
    public final InterfaceC391430FGg LIZ;
    public C391500FGn LIZIZ;
    public final Function2<LayoutNode, SubcomposeLayoutState, Unit> LIZJ;
    public final Function2<LayoutNode, AbstractC2386651IOe, Unit> LIZLLL;
    public final Function2<LayoutNode, Function2<? super InterfaceC388100F3l, ? super C0F43, ? extends InterfaceC387300F0j>, Unit> LJ;

    public SubcomposeLayoutState() {
        this(new InterfaceC391430FGg() { // from class: X.0FGf
            @Override // X.InterfaceC391430FGg
            public final boolean LIZ(Object obj, Object obj2) {
                return false;
            }

            @Override // X.InterfaceC391430FGg
            public final void LIZIZ(C391410FGe c391410FGe) {
                c391410FGe.clear();
            }
        });
    }

    public final C391500FGn LIZ() {
        C391500FGn c391500FGn = this.LIZIZ;
        if (c391500FGn != null) {
            return c391500FGn;
        }
        "SubcomposeLayoutState is not attached to SubcomposeLayout".toString();
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public SubcomposeLayoutState(InterfaceC391430FGg interfaceC391430FGg) {
        this.LIZ = interfaceC391430FGg;
        this.LIZJ = new ALambdaS945S0100000_8(this, 11);
        this.LIZLLL = new ALambdaS945S0100000_8(this, 9);
        this.LJ = new ALambdaS945S0100000_8(this, 10);
    }
}
