package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0F1O;
import X.C0F67;
import X.C0FK7;
import X.InterfaceC387320F0l;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HorizontalAlignElement extends AbstractC389240F7v<C0F67> {
    public final InterfaceC387320F0l LIZIZ = C0F1O.LJIILIIL;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C0F67(this.LIZIZ);
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        ((C0F67) c0fk7).n = this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        HorizontalAlignElement horizontalAlignElement;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof HorizontalAlignElement) && (horizontalAlignElement = (HorizontalAlignElement) obj) != null) {
            return Intrinsics.areEqual(this.LIZIZ, horizontalAlignElement.LIZIZ);
        }
        return false;
    }
}
