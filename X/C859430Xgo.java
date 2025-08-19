package X;

import com.ss.android.ugc.aweme.school.model.PullType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859430Xgo {
    public final String LIZ;
    public final int LIZIZ;
    public final PullType LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final String LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C859430Xgo) {
            return CheckNpe.checkEqual(((C859430Xgo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedSchoolRequest:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C859430Xgo(String schoolId, int i, PullType pullType, long j, int i2, int i3) {
        int i4;
        schoolId = (i3 & 1) != 0 ? "" : schoolId;
        pullType = (i3 & 4) != 0 ? PullType.REFRESH : pullType;
        j = (i3 & 8) != 0 ? 0L : j;
        i2 = (i3 & 16) != 0 ? 12 : i2;
        if ((i3 & 64) != 0) {
            i4 = 2;
        } else {
            i4 = 0;
        }
        String enterFrom = (i3 & 128) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(schoolId, "schoolId");
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = schoolId;
        this.LIZIZ = i;
        this.LIZJ = pullType;
        this.LIZLLL = j;
        this.LJ = i2;
        this.LJFF = 0;
        this.LJI = i4;
        this.LJII = enterFrom;
    }
}
