package androidx.compose.ui.draw;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C387610F1o;
import X.InterfaceC370990EZq;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public final class DrawWithContentElement extends AbstractC389240F7v<C387610F1o> {
    public final Function1<InterfaceC370990EZq, Unit> LIZIZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C387610F1o(this.LIZIZ);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DrawWithContentElement:%s", this.LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DrawWithContentElement(Function1<? super InterfaceC370990EZq, Unit> function1) {
        this.LIZIZ = function1;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        ((C387610F1o) c0fk7).n = this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawWithContentElement)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((DrawWithContentElement) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
