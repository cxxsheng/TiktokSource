package X;

import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.bst.impl.alogemit.ParamsMergeStrategy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.1F24, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F24 {
    public final String LIZ;
    public final long LIZIZ;
    public final C1F26 LIZJ;
    public final ParamsMergeStrategy LIZLLL;
    public final Map<Object, Object> LJ;
    public final Map<Object, Object> LJFF;
    public final IBstReporter LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1F24) {
            return CheckNpe.checkEqual(((C1F24) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppLogBullet:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1F24(String str, long j, C1F26 c1f26, ParamsMergeStrategy paramsMergeStrategy, Map<Object, ? extends Object> map, Map<Object, ? extends Object> map2, IBstReporter iBstReporter) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = c1f26;
        this.LIZLLL = paramsMergeStrategy;
        this.LJ = map;
        this.LJFF = map2;
        this.LJI = iBstReporter;
    }
}
