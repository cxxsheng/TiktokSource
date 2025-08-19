package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385801IKx {
    public final String LIZ;
    public final List<C2385811IKy> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final List<String> LJFF;
    public final String LJI;
    public final boolean LJII;
    public boolean LJIIIIZZ;

    public C2385801IKx() {
        throw null;
    }

    public C2385801IKx(String interactionName, List pathConfigs, boolean z, List list, int i) {
        String successProbeMobSuffix;
        boolean z2;
        float f;
        if ((i & 2) != 0) {
            successProbeMobSuffix = "_success_probe";
        } else {
            successProbeMobSuffix = null;
        }
        z = (i & 8) != 0 ? false : z;
        if ((i & 16) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 32) != 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        boolean z3 = (i & 64) != 0;
        list = (i & 128) != 0 ? null : list;
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(successProbeMobSuffix, "successProbeMobSuffix");
        Intrinsics.checkNotNullParameter(pathConfigs, "pathConfigs");
        this.LIZ = interactionName;
        this.LIZIZ = pathConfigs;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interactionName);
        sb.append(successProbeMobSuffix);
        this.LJI = StringBuilderCache.release(sb);
        this.LJII = C2318501FiP.LIZ(f);
    }
}
