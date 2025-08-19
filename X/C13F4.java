package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13F4, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13F4 {
    public final List<Aweme> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public List<? extends Aweme> LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13F4) {
            return CheckNpe.checkEqual(((C13F4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CandidateResult:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C13F4(boolean z, List resultList, boolean z2, int i, int i2, int i3, int i4, int i5) {
        z2 = (i5 & 16) != 0 ? false : z2;
        i3 = (i5 & 32) != 0 ? 0 : i3;
        i4 = (i5 & 64) != 0 ? 0 : i4;
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        this.LIZ = resultList;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
