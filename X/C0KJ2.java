package X;

import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KJ2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KJ2 {
    public final String LIZ;
    public final String LIZIZ;
    public final VisualResultState LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0KJ2) {
            return CheckNpe.checkEqual(((C0KJ2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VisualInnerSearchEvent:%s,%s,%s", LIZ());
    }

    public C0KJ2(String query, String enterMethod, VisualResultState resultState) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        this.LIZ = query;
        this.LIZIZ = enterMethod;
        this.LIZJ = resultState;
    }
}
