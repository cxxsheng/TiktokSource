package X;

import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368230lbG {
    public final int LIZ;
    public final FilterState LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368230lbG) {
            return CheckNpe.checkEqual(((C1368230lbG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterInfo:%s,%s,%s,%s", LIZ());
    }

    public C1368230lbG(int i, FilterState state, String filterFilePath, String filterFolder) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(filterFilePath, "filterFilePath");
        Intrinsics.checkNotNullParameter(filterFolder, "filterFolder");
        this.LIZ = i;
        this.LIZIZ = state;
        this.LIZJ = filterFilePath;
        this.LIZLLL = filterFolder;
    }
}
