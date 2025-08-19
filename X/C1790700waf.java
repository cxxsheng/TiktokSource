package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0waf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790700waf {
    public String LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public String LJII;
    public String LJIIIIZZ;
    public List<String> LJIIIZ;

    public C1790700waf() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790700waf)) {
            return false;
        }
        C1790700waf c1790700waf = (C1790700waf) obj;
        return Intrinsics.areEqual(this.LIZ, c1790700waf.LIZ) && this.LIZIZ == c1790700waf.LIZIZ && this.LIZJ == c1790700waf.LIZJ && this.LIZLLL == c1790700waf.LIZLLL && this.LJ == c1790700waf.LJ && this.LJFF == c1790700waf.LJFF && this.LJI == c1790700waf.LJI && Intrinsics.areEqual(this.LJII, c1790700waf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1790700waf.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1790700waf.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i3 = (((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str = this.LJII;
        int iHashCode2 = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LJIIIZ;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentStateInfo(state=");
        sb.append(this.LIZ);
        sb.append(", verifyResult=");
        sb.append(this.LIZIZ);
        sb.append(", dbRecordId=");
        sb.append(this.LIZJ);
        sb.append(", showTime=");
        sb.append(this.LIZLLL);
        sb.append(", anyStrategyUseDb=");
        sb.append(this.LJ);
        sb.append(", downgrade=");
        sb.append(this.LJFF);
        sb.append(", hasConsumed=");
        sb.append(this.LJI);
        sb.append(", failedStrategyId=");
        sb.append(this.LJII);
        sb.append(", downgradeStrategyId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", needCountDownStrategyIds=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1790700waf(int i) {
        this.LIZ = "none";
        this.LIZIZ = false;
        this.LIZJ = -1L;
        this.LIZLLL = 0L;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }
}
