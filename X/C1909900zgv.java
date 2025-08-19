package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909900zgv {
    public final Pair<String, Object> LIZ;
    public final Pair<String, Object> LIZIZ;
    public final List<Pair<String, Object>> LIZJ;
    public final List<Pair<String, Object>> LIZLLL;
    public final List<Pair<String, Object>> LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final long LJIIIZ;

    public C1909900zgv() {
        this(null, null, null, false, false, false, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1909900zgv)) {
            return false;
        }
        C1909900zgv c1909900zgv = (C1909900zgv) obj;
        return Intrinsics.areEqual(this.LIZ, c1909900zgv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1909900zgv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1909900zgv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1909900zgv.LIZLLL) && Intrinsics.areEqual(this.LJ, c1909900zgv.LJ) && this.LJFF == c1909900zgv.LJFF && this.LJI == c1909900zgv.LJI && this.LJII == c1909900zgv.LJII && this.LJIIIIZZ == c1909900zgv.LJIIIIZZ && this.LJIIIZ == c1909900zgv.LJIIIZ;
    }

    public final int hashCode() {
        Pair<String, Object> pair = this.LIZ;
        int iHashCode = (pair == null ? 0 : pair.hashCode()) * 31;
        Pair<String, Object> pair2 = this.LIZIZ;
        int iHashCode2 = (((((((((((((((iHashCode + (pair2 != null ? pair2.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        long j = this.LJIIIZ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoUIConfig(pageStatusView=");
        sb.append(this.LIZ);
        sb.append(", toolbarView=");
        sb.append(this.LIZIZ);
        sb.append(", floatViewList=");
        sb.append(this.LIZJ);
        sb.append(", bodyViewList=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundViewList=");
        sb.append(this.LJ);
        sb.append(", footerAddDecorView=");
        sb.append(this.LJFF);
        sb.append(", headerAddDecorView=");
        sb.append(this.LJI);
        sb.append(", footerFloat=");
        sb.append(this.LJII);
        sb.append(", headerFloat=");
        sb.append(this.LJIIIIZZ);
        sb.append(", fmpTimeout=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1909900zgv(Pair pair, List bodyViewList, List backgroundViewList, boolean z, boolean z2, boolean z3, int i) {
        ArrayList floatViewList;
        long j;
        pair = (i & 1) != 0 ? null : pair;
        if ((i & 4) != 0) {
            floatViewList = new ArrayList();
        } else {
            floatViewList = null;
        }
        bodyViewList = (i & 8) != 0 ? new ArrayList() : bodyViewList;
        backgroundViewList = (i & 16) != 0 ? new ArrayList() : backgroundViewList;
        z = (i & 32) != 0 ? false : z;
        z2 = (i & 128) != 0 ? false : z2;
        z3 = (i & 256) != 0 ? false : z3;
        if ((i & 512) != 0) {
            j = 8000;
        } else {
            j = 0;
        }
        Intrinsics.checkNotNullParameter(floatViewList, "floatViewList");
        Intrinsics.checkNotNullParameter(bodyViewList, "bodyViewList");
        Intrinsics.checkNotNullParameter(backgroundViewList, "backgroundViewList");
        this.LIZ = pair;
        this.LIZIZ = null;
        this.LIZJ = floatViewList;
        this.LIZLLL = bodyViewList;
        this.LJ = backgroundViewList;
        this.LJFF = z;
        this.LJI = false;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = j;
    }
}
