package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C387140Ezt;
import X.InterfaceC387050Ezk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PaddingValuesElement extends AbstractC389240F7v<PaddingValuesModifier> {
    public final InterfaceC387050Ezk LIZIZ;
    public final Function1<C387140Ezt, Unit> LIZJ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new PaddingValuesModifier(this.LIZIZ);
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        ((PaddingValuesModifier) c0fk7).n = this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement;
        if ((obj instanceof PaddingValuesElement) && (paddingValuesElement = (PaddingValuesElement) obj) != null) {
            return Intrinsics.areEqual(this.LIZIZ, paddingValuesElement.LIZIZ);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PaddingValuesElement(InterfaceC387050Ezk interfaceC387050Ezk, Function1<? super C387140Ezt, Unit> function1) {
        this.LIZIZ = interfaceC387050Ezk;
        this.LIZJ = function1;
    }
}
