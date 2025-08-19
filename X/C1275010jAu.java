package X;

import com.bytedance.scalpel.bigjank.HighFreqRefreshType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275010jAu {
    public final HighFreqRefreshType LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final Map<String, String> LJIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), this.LJIIJ, this.LJIIJJI, this.LJIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1275010jAu) {
            return CheckNpe.checkEqual(((C1275010jAu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HighFreqRefreshInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1275010jAu(HighFreqRefreshType type, List<String> stackTrace, String target, int i, String container, int i2, int i3, boolean z, boolean z2, boolean z3, String context, String page, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(stackTrace, "stackTrace");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = type;
        this.LIZIZ = stackTrace;
        this.LIZJ = target;
        this.LIZLLL = i;
        this.LJ = container;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
        this.LJIIJ = context;
        this.LJIIJJI = page;
        this.LJIIL = extra;
    }
}
