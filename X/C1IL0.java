package X;

import com.ss.android.ugc.aweme.shortvideo.performance.ipm.PointType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IL0, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IL0 {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;
    public final List<C1IL4> LJIIIIZZ;
    public final List<String> LJIIIZ;
    public final C2385821IKz LJIIJ;
    public final C1IL1 LJIIJJI;

    public static C2385821IKz LIZ(C1IL0 c1il0, String pointName) {
        PointType pointType = PointType.NORMAL;
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        Intrinsics.checkNotNullParameter(pointType, "pointType");
        ((ArrayList) c1il0.LJIIIIZZ).add(new C1IL4(pointName, false, pointType));
        return c1il0.LJIIJ;
    }

    public C1IL0(String pathName, float f, int i) {
        pathName = (i & 1) != 0 ? "main_path" : pathName;
        f = (i & 4) != 0 ? 0.0f : f;
        Intrinsics.checkNotNullParameter(pathName, "pathName");
        this.LIZ = pathName;
        this.LIZIZ = 0.0f;
        this.LIZJ = f;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = false;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = new C2385821IKz(this);
        this.LJIIJJI = new C1IL1(this);
    }
}
