package androidx.compose.ui.layout;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C386980Ezd;
import X.InterfaceC372210Ebo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class OnGloballyPositionedElement extends AbstractC389240F7v<C386980Ezd> {
    public final Function1<InterfaceC372210Ebo, Unit> LIZIZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C386980Ezd(this.LIZIZ);
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnGloballyPositionedElement(Function1<? super InterfaceC372210Ebo, Unit> function1) {
        this.LIZIZ = function1;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        ((C386980Ezd) c0fk7).n = this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnGloballyPositionedElement)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZIZ, ((OnGloballyPositionedElement) obj).LIZIZ);
    }
}
