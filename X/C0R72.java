package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R72, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R72 {
    public final String LIZ;
    public final InterfaceC1368210lbE LIZIZ;
    public final C0R74 LIZJ;
    public final C0R77 LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0R72) {
            return CheckNpe.checkEqual(((C0R72) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterSourceData:%s,%s,%s,%s", LIZIZ());
    }

    public final C0R74 LIZ() {
        return this.LIZJ;
    }

    public C0R72(String name, InterfaceC1368210lbE repository, C718970S2a intensitySource, C0R77 logicStore) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(intensitySource, "intensitySource");
        Intrinsics.checkNotNullParameter(logicStore, "logicStore");
        this.LIZ = name;
        this.LIZIZ = repository;
        this.LIZJ = intensitySource;
        this.LIZLLL = logicStore;
    }
}
