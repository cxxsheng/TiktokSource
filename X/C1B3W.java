package X;

import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B3W, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B3W {
    public final ProcessType LIZ;
    public final List<C2Model> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean LJFF;

    public C1B3W() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1B3W) {
            return CheckNpe.checkEqual(((C1B3W) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadResult:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1B3W(ProcessType processType, List list, boolean z, boolean z2, int i, boolean z3, int i2) {
        z2 = (i2 & 8) != 0 ? false : z2;
        i = (i2 & 16) != 0 ? -1 : i;
        z3 = (i2 & 32) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = processType;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = i;
        this.LJFF = z3;
    }
}
