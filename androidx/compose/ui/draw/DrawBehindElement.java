package androidx.compose.ui.draw;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C387600F1n;
import X.InterfaceC388360F4l;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public final class DrawBehindElement extends AbstractC389240F7v<C387600F1n> {
    public final Function1<InterfaceC388360F4l, Unit> LIZIZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C387600F1n(this.LIZIZ);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DrawBehindElement:%s", this.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DrawBehindElement(Function1<? super InterfaceC388360F4l, Unit> function1) {
        this.LIZIZ = function1;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        ((C387600F1n) c0fk7).n = this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawBehindElement)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((DrawBehindElement) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
