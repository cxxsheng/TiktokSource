package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1007050cCi<IMPL> implements InterfaceC1007060cCj<IMPL> {
    public final int hashCode() {
        int iHashCode;
        if (getProps().LJ) {
            return getProps().LIZ.hashCode();
        }
        IMPL implLIZ = LIZ();
        if (implLIZ != null) {
            iHashCode = implLIZ.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode + getProps().hashCode();
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC1007060cCj<?> interfaceC1007060cCj) {
        InterfaceC1007060cCj<?> other = interfaceC1007060cCj;
        Intrinsics.checkNotNullParameter(other, "other");
        return -(getProps().LIZIZ - other.getProps().LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AbstractC1007050cCi)) {
            return false;
        }
        if (getProps().LJ) {
            AbstractC1007050cCi abstractC1007050cCi = (AbstractC1007050cCi) obj;
            if (abstractC1007050cCi.getProps().LJ) {
                return Intrinsics.areEqual(getProps().LIZ, abstractC1007050cCi.getProps().LIZ);
            }
        }
        if (this != obj) {
            return false;
        }
        return true;
    }
}
