package X;

import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.PointType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418670GNa {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final PointType LIZLLL;
    public final PointType LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public C418670GNa(String startPointName, String endPointName) {
        PointType startPointType = PointType.NORMAL;
        Intrinsics.checkNotNullParameter(startPointName, "startPointName");
        Intrinsics.checkNotNullParameter(endPointName, "endPointName");
        Intrinsics.checkNotNullParameter(startPointType, "startPointType");
        this.LIZ = "duration";
        this.LIZIZ = startPointName;
        this.LIZJ = endPointName;
        this.LIZLLL = startPointType;
        this.LJ = startPointType;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = true;
    }
}
