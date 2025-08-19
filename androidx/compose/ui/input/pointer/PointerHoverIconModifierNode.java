package androidx.compose.ui.input.pointer;

import X.C0FK7;
import X.C0FKP;
import X.C373510Edu;
import X.C390100FBd;
import X.InterfaceC372170Ebk;
import X.InterfaceC373440Edn;
import X.InterfaceC390350FCc;
import X.InterfaceC390380FCf;
import X.InterfaceC392490FKi;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class PointerHoverIconModifierNode extends C0FK7 implements InterfaceC392490FKi, InterfaceC373440Edn, InterfaceC372170Ebk {
    public final String n = "androidx.compose.ui.input.pointer.PointerHoverIcon";
    public InterfaceC390350FCc o;
    public boolean p;
    public boolean q;

    @Override // X.InterfaceC373440Edn
    public final void LJIJI() {
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJIZ() {
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJJJI() {
    }

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJJJJZ() {
        return false;
    }

    @Override // X.InterfaceC373440Edn
    public final /* synthetic */ boolean LJLI() {
        return false;
    }

    @Override // X.InterfaceC392490FKi
    public final Object LJJJLZIJ() {
        return this.n;
    }

    @Override // X.C0FK7
    public final void LJZ() {
        this.q = false;
        LLFFF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLFF() {
        InterfaceC390350FCc interfaceC390350FCc;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0FKP.LIZ(this, new ALambdaS892S0100000_8(objectRef, (Ref.ObjectRef<PointerHoverIconModifierNode>) 65));
        PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) objectRef.element;
        if (pointerHoverIconModifierNode == null || (interfaceC390350FCc = pointerHoverIconModifierNode.o) == null) {
            interfaceC390350FCc = this.o;
        }
        InterfaceC390380FCf interfaceC390380FCf = (InterfaceC390380FCf) C390100FBd.LIZ(this, CompositionLocalsKt.LJIIZILJ);
        if (interfaceC390380FCf != null) {
            interfaceC390380FCf.LIZ(interfaceC390350FCc);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLFFF() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0FKP.LIZ(this, new ALambdaS892S0100000_8(objectRef, (Ref.ObjectRef<PointerHoverIconModifierNode>) 62));
        PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) objectRef.element;
        if (pointerHoverIconModifierNode != null) {
            pointerHoverIconModifierNode.LLFF();
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        InterfaceC390380FCf interfaceC390380FCf = (InterfaceC390380FCf) C390100FBd.LIZ(this, CompositionLocalsKt.LJIIZILJ);
        if (interfaceC390380FCf != null) {
            interfaceC390380FCf.LIZ(null);
        }
    }

    public PointerHoverIconModifierNode(InterfaceC390350FCc interfaceC390350FCc, boolean z) {
        this.o = interfaceC390350FCc;
        this.p = z;
    }

    @Override // X.InterfaceC373440Edn
    public final void LJJLI(C373510Edu c373510Edu, PointerEventPass pointerEventPass, long j) {
        if (pointerEventPass == PointerEventPass.Main) {
            int i = c373510Edu.LIZJ;
            if (i == 4) {
                this.q = true;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                if (!this.p) {
                    C0FKP.LIZJ(this, new ALambdaS892S0100000_8(booleanRef, 63));
                }
                if (booleanRef.element) {
                    LLFF();
                    return;
                }
                return;
            }
            if (i != 5) {
                return;
            }
            this.q = false;
            LLFFF();
        }
    }
}
