package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.PointType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385821IKz {
    public final /* synthetic */ C1IL0 LIZ;

    public final C2385811IKy LIZ() {
        C1IL0 c1il0 = this.LIZ;
        String str = c1il0.LIZ;
        List<C1IL4> list = c1il0.LJIIIIZZ;
        List<String> list2 = c1il0.LJIIIZ;
        String str2 = c1il0.LJI;
        boolean zLIZ = C2318501FiP.LIZ(c1il0.LIZIZ);
        boolean zLIZ2 = C2318501FiP.LIZ(this.LIZ.LIZJ);
        C1IL0 c1il02 = this.LIZ;
        return new C2385811IKy(str, list, list2, str2, zLIZ, zLIZ2, c1il02.LIZLLL, c1il02.LJ, c1il02.LJFF, c1il02.LJII);
    }

    public C2385821IKz(C1IL0 c1il0) {
        this.LIZ = c1il0;
    }

    public final C1IL1 LIZJ(String stepName) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.LIZ);
        sb.append('_');
        sb.append(stepName);
        String strRelease = StringBuilderCache.release(sb);
        if (!((ArrayList) this.LIZ.LJIIIZ).contains(strRelease)) {
            ((ArrayList) this.LIZ.LJIIIZ).add(strRelease);
            return this.LIZ.LJIIJJI;
        }
        throw new RuntimeException("add same step name");
    }

    public static C2385821IKz LIZIZ(C2385821IKz c2385821IKz, String pointName) {
        PointType pointType = PointType.NORMAL;
        c2385821IKz.getClass();
        Intrinsics.checkNotNullParameter(pointName, "pointName");
        Intrinsics.checkNotNullParameter(pointType, "pointType");
        List<String> list = c2385821IKz.LIZ.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c2385821IKz.LIZ.LIZ);
        sb.append('_');
        sb.append(((C1IL4) CollectionsKt___CollectionsKt.last((List) c2385821IKz.LIZ.LJIIIIZZ)).LIZ);
        sb.append("_2_");
        sb.append(pointName);
        ((ArrayList) list).add(StringBuilderCache.release(sb));
        List<C1IL4> list2 = c2385821IKz.LIZ.LJIIIIZZ;
        if (!(list2 instanceof Collection) || !((ArrayList) list2).isEmpty()) {
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C1IL4) it.next()).LIZ, pointName)) {
                    throw new RuntimeException("add same point name");
                }
            }
        }
        ((ArrayList) c2385821IKz.LIZ.LJIIIIZZ).add(new C1IL4(pointName, false, pointType));
        return c2385821IKz.LIZ.LJIIJ;
    }
}
