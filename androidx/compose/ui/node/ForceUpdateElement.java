package androidx.compose.ui.node;

import X.AbstractC389240F7v;
import X.C0FK7;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes54.dex */
public final class ForceUpdateElement extends AbstractC389240F7v<C0FK7> {
    public final AbstractC389240F7v<?> LIZIZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        throw new IllegalStateException("Shouldn't be called");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ForceUpdateElement:%s", this.LIZIZ);
    }

    public ForceUpdateElement(AbstractC389240F7v<?> abstractC389240F7v) {
        this.LIZIZ = abstractC389240F7v;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        throw new IllegalStateException("Shouldn't be called");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ForceUpdateElement)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ForceUpdateElement) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
