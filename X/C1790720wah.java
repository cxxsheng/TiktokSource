package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790720wah {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1790720wah)) {
            return false;
        }
        C1790720wah c1790720wah = (C1790720wah) obj;
        return this.LIZ == c1790720wah.LIZ && Intrinsics.areEqual(this.LIZIZ, c1790720wah.LIZIZ) && this.LIZJ == c1790720wah.LIZJ && this.LIZLLL == c1790720wah.LIZLLL && Intrinsics.areEqual(this.LJ, c1790720wah.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LJ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyVerifyMobParams(strategyVerifyResult=");
        sb.append(this.LIZ);
        sb.append(", strategyId=");
        sb.append(this.LIZIZ);
        sb.append(", inWhiteList=");
        sb.append(this.LIZJ);
        sb.append(", strategyCostTime=");
        sb.append(this.LIZLLL);
        sb.append(", strategyList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1790720wah(int i, int i2, long j, List list, String strategyId) {
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        this.LIZ = i;
        this.LIZIZ = strategyId;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = list;
    }
}
