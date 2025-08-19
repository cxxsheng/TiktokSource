package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789860wZJ implements InterfaceC348701Gw {
    public final C1790010wZY LIZ;
    public final Set<C1789090wY4> LIZIZ;
    public final Set<C1789140wY9> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1789860wZJ) {
            return CheckNpe.checkEqual(((C1789860wZJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PzJournalWithTags:%s,%s,%s", LIZ());
    }

    public C1789860wZJ(C1790010wZY journal, Set<C1789090wY4> cTags, Set<C1789140wY9> sTags) {
        Intrinsics.checkNotNullParameter(journal, "journal");
        Intrinsics.checkNotNullParameter(cTags, "cTags");
        Intrinsics.checkNotNullParameter(sTags, "sTags");
        this.LIZ = journal;
        this.LIZIZ = cTags;
        this.LIZJ = sTags;
    }
}
