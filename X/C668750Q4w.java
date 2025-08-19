package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C668750Q4w {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final List<Integer> LIZLLL;
    public final boolean LJ;
    public final C0Q5D LJFF;
    public final boolean LJI;
    public final List<Integer> LJII;
    public final Long LJIIIIZZ;

    public boolean LIZ() {
        return this.LJI;
    }

    public int LIZIZ() {
        return this.LIZIZ;
    }

    public List<Integer> LIZJ() {
        return this.LIZLLL;
    }

    public Long LIZLLL() {
        return this.LJIIIIZZ;
    }

    public C0Q5D LJ() {
        return this.LJFF;
    }

    public List<Integer> LJFF() {
        return this.LJII;
    }

    public int LJI() {
        return this.LIZ;
    }

    public boolean LJII() {
        return this.LJ;
    }

    public boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{uiLayout = ");
        sb.append(LJI());
        sb.append(", orientation = ");
        sb.append(LIZIZ());
        sb.append(", isStatusBarVisible = ");
        sb.append(LJIIIIZZ());
        sb.append(", playMode = ");
        sb.append(LIZJ());
        sb.append(", uiFeatures = ");
        sb.append(LJFF());
        sb.append(", isAnchor = ");
        sb.append(LJII());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C668750Q4w(int i, int i2, boolean z, List list, boolean z2, C0Q5D traceInfo, boolean z3, List list2, Long l, int i3) {
        i2 = (i3 & 2) != 0 ? 0 : i2;
        z = (i3 & 4) != 0 ? true : z;
        list = (i3 & 8) != 0 ? null : list;
        z2 = (i3 & 16) != 0 ? false : z2;
        traceInfo = (i3 & 64) != 0 ? new C0Q5D(new StringBuilder()) : traceInfo;
        z3 = (i3 & 128) != 0 ? false : z3;
        list2 = (i3 & 256) != 0 ? null : list2;
        l = (i3 & 512) != 0 ? null : l;
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = list;
        this.LJ = z2;
        this.LJFF = traceInfo;
        this.LJI = z3;
        this.LJII = list2;
        this.LJIIIIZZ = l;
    }
}
