package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262061DYz {
    public final Aweme LIZ;
    public final RecyclerView.ViewHolder LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2262061DYz) {
            return CheckNpe.checkEqual(((C2262061DYz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IReportDynamicCoverEvent$ReportDynamicCoverParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C2262061DYz(Aweme aweme, RecyclerView.ViewHolder holder, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.LIZ = aweme;
        this.LIZIZ = holder;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
