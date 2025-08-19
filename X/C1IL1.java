package X;

import com.ss.android.ugc.aweme.shortvideo.performance.ipm.PointType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IL1, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IL1 {
    public final /* synthetic */ C1IL0 LIZ;

    public C1IL1(C1IL0 c1il0) {
        this.LIZ = c1il0;
    }

    public static C2385821IKz LIZ(C1IL1 c1il1, String pointName, boolean z, PointType pointType, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            pointType = PointType.NORMAL;
        }
        c1il1.getClass();
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        Intrinsics.checkNotNullParameter(pointType, "pointType");
        ((ArrayList) c1il1.LIZ.LJIIIIZZ).add(new C1IL4(pointName, z, pointType));
        return c1il1.LIZ.LJIIJ;
    }
}
