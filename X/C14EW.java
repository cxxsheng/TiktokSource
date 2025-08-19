package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14EW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14EW {
    public final InterfaceC1790950wb4 LIZ;
    public final C14EY LIZIZ;
    public String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14EW) {
            return CheckNpe.checkEqual(((C14EW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabGuideBtnCandidate:%s,%s,%s", LIZ());
    }

    public C14EW(InterfaceC1790950wb4 pizzaComponent, C14EY buttonCandidate) {
        Intrinsics.checkNotNullParameter(pizzaComponent, "pizzaComponent");
        Intrinsics.checkNotNullParameter(buttonCandidate, "buttonCandidate");
        this.LIZ = pizzaComponent;
        this.LIZIZ = buttonCandidate;
        this.LIZJ = "4";
    }
}
