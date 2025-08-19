package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R73, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R73 {
    public final InterfaceC1368210lbE LIZ;
    public final InterfaceC718980S2b LIZIZ;
    public final C0R77 LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0R73) {
            return CheckNpe.checkEqual(((C0R73) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterLogicComponent$BuildInFilterSource:%s,%s,%s", LIZ());
    }

    public C0R73(InterfaceC1368210lbE repository, InterfaceC718980S2b intensityStore, C0R7V logicStore) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(intensityStore, "intensityStore");
        Intrinsics.checkNotNullParameter(logicStore, "logicStore");
        this.LIZ = repository;
        this.LIZIZ = intensityStore;
        this.LIZJ = logicStore;
    }
}
