package androidx.compose.ui.semantics;

import X.AbstractC389240F7v;
import X.C0F8F;
import X.C0FBT;
import X.C0FBU;
import X.C0FK7;
import X.C0FLM;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public final class AppendedSemanticsElement extends AbstractC389240F7v<C0FBT> implements C0FBU {
    public final boolean LIZIZ;
    public final Function1<C0F8F, Unit> LIZJ;

    public final Object[] LJIL() {
        return new Object[]{Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AppendedSemanticsElement) {
            return CheckNpe.checkEqual(((AppendedSemanticsElement) obj).LJIL(), LJIL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppendedSemanticsElement:%s,%s", LJIL());
    }

    @Override // X.C0FBU
    public final C0FLM LIZJ() {
        C0FLM c0flm = new C0FLM();
        c0flm.b = this.LIZIZ;
        this.LIZJ.invoke(c0flm);
        return c0flm;
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C0FBT(this.LIZIZ, this.LIZJ);
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        C0FBT c0fbt = (C0FBT) c0fk7;
        c0fbt.n = this.LIZIZ;
        c0fbt.p = this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppendedSemanticsElement(boolean z, Function1<? super C0F8F, Unit> function1) {
        this.LIZIZ = z;
        this.LIZJ = function1;
    }
}
