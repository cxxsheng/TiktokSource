package X;

import com.ss.android.ugc.aweme.shortvideo.performance.PointType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qa5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676900Qa5 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final PointType LIZLLL;
    public final PointType LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public C676900Qa5(String stepName, String startPointName, String endPointName, PointType startPointType, PointType endPointType, boolean z, boolean z2, int i) {
        startPointType = (i & 8) != 0 ? PointType.NORMAL : startPointType;
        endPointType = (i & 16) != 0 ? PointType.NORMAL : endPointType;
        z = (i & 32) != 0 ? false : z;
        z2 = (i & 64) != 0 ? false : z2;
        boolean z3 = (i & 128) != 0;
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Intrinsics.checkNotNullParameter(startPointName, "startPointName");
        Intrinsics.checkNotNullParameter(endPointName, "endPointName");
        Intrinsics.checkNotNullParameter(startPointType, "startPointType");
        Intrinsics.checkNotNullParameter(endPointType, "endPointType");
        this.LIZ = stepName;
        this.LIZIZ = startPointName;
        this.LIZJ = endPointName;
        this.LIZLLL = startPointType;
        this.LJ = endPointType;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = z3;
    }
}
