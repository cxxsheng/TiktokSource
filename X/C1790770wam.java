package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790770wam {
    public final List<InterfaceC1790950wb4> LIZ;
    public final List<C1790750wak> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1790770wam) {
            return CheckNpe.checkEqual(((C1790770wam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzM2NResult:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1790770wam(List<? extends InterfaceC1790950wb4> nComponents, List<C1790750wak> fComponents) {
        Intrinsics.checkNotNullParameter(nComponents, "nComponents");
        Intrinsics.checkNotNullParameter(fComponents, "fComponents");
        this.LIZ = nComponents;
        this.LIZIZ = fComponents;
    }
}
