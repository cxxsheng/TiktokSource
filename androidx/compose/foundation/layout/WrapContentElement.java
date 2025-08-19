package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0F24;
import X.C0F47;
import X.C0FK7;
import X.C387380F0r;
import X.InterfaceC387320F0l;
import X.InterfaceC387330F0m;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class WrapContentElement extends AbstractC389240F7v<WrapContentNode> {
    public static final /* synthetic */ int LJFF = 0;
    public final Direction LIZIZ;
    public final boolean LIZJ;
    public final Function2<C0F47, LayoutDirection, C387380F0r> LIZLLL;
    public final Object LJ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new WrapContentNode(this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public final int hashCode() {
        int i;
        int iHashCode = this.LIZIZ.hashCode() * 31;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return ((iHashCode + i) * 31) + this.LJ.hashCode();
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        WrapContentNode wrapContentNode = (WrapContentNode) c0fk7;
        wrapContentNode.n = this.LIZIZ;
        wrapContentNode.o = this.LIZJ;
        wrapContentNode.p = this.LIZLLL;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        if (this.LIZIZ == wrapContentElement.LIZIZ && this.LIZJ == wrapContentElement.LIZJ && Intrinsics.areEqual(this.LJ, wrapContentElement.LJ)) {
            return true;
        }
        return false;
    }

    public static final class Companion {
        public static WrapContentElement LIZ(InterfaceC387330F0m interfaceC387330F0m, boolean z) {
            return new WrapContentElement(Direction.Vertical, z, new ALambdaS945S0100000_8(interfaceC387330F0m, 1), interfaceC387330F0m);
        }

        public static WrapContentElement LIZIZ(C0F24 c0f24, boolean z) {
            return new WrapContentElement(Direction.Both, z, new ALambdaS945S0100000_8(c0f24, 2), c0f24);
        }

        public static WrapContentElement LIZJ(InterfaceC387320F0l interfaceC387320F0l, boolean z) {
            return new WrapContentElement(Direction.Horizontal, z, new ALambdaS945S0100000_8(interfaceC387320F0l, 3), interfaceC387320F0l);
        }
    }

    public WrapContentElement(Direction direction, boolean z, Function2 function2, Object obj) {
        this.LIZIZ = direction;
        this.LIZJ = z;
        this.LIZLLL = function2;
        this.LJ = obj;
    }
}
