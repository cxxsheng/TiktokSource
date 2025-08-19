package androidx.compose.ui.input.pointer;

import X.AbstractC389240F7v;
import X.C0FCZ;
import X.C0FK7;
import X.C0FKP;
import X.InterfaceC390350FCc;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class PointerHoverIconModifierElement extends AbstractC389240F7v<PointerHoverIconModifierNode> {
    public final InterfaceC390350FCc LIZIZ;
    public final boolean LIZJ;

    public final Object[] LJIL() {
        return new Object[]{this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PointerHoverIconModifierElement) {
            return CheckNpe.checkEqual(((PointerHoverIconModifierElement) obj).LJIL(), LJIL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PointerHoverIconModifierElement:%s,%s", LJIL());
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new PointerHoverIconModifierNode(this.LIZIZ, this.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        PointerHoverIconModifierNode pointerHoverIconModifierNode = (PointerHoverIconModifierNode) c0fk7;
        InterfaceC390350FCc interfaceC390350FCc = this.LIZIZ;
        if (!Intrinsics.areEqual(pointerHoverIconModifierNode.o, interfaceC390350FCc)) {
            pointerHoverIconModifierNode.o = interfaceC390350FCc;
            if (pointerHoverIconModifierNode.q) {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                if (!pointerHoverIconModifierNode.p) {
                    C0FKP.LIZJ(pointerHoverIconModifierNode, new ALambdaS892S0100000_8(booleanRef, 63));
                }
                if (booleanRef.element) {
                    pointerHoverIconModifierNode.LLFF();
                }
            }
        }
        boolean z = this.LIZJ;
        if (pointerHoverIconModifierNode.p != z) {
            pointerHoverIconModifierNode.p = z;
            if (z) {
                if (pointerHoverIconModifierNode.q) {
                    pointerHoverIconModifierNode.LLFF();
                }
            } else {
                if (!pointerHoverIconModifierNode.q) {
                    return;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C0FKP.LIZJ(pointerHoverIconModifierNode, new ALambdaS892S0100000_8(objectRef, (Ref.ObjectRef<PointerHoverIconModifierNode>) 64));
                PointerHoverIconModifierNode pointerHoverIconModifierNode2 = (PointerHoverIconModifierNode) objectRef.element;
                if (pointerHoverIconModifierNode2 != null) {
                    pointerHoverIconModifierNode = pointerHoverIconModifierNode2;
                }
                pointerHoverIconModifierNode.LLFF();
            }
        }
    }

    public PointerHoverIconModifierElement(C0FCZ c0fcz, boolean z) {
        this.LIZIZ = c0fcz;
        this.LIZJ = z;
    }
}
