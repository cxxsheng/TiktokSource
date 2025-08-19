package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vuE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764390vuE extends AbstractC1764420vuH {
    public final int LIZ;
    public final int LIZIZ;
    public final double LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1764390vuE)) {
            return false;
        }
        C1764390vuE c1764390vuE = (C1764390vuE) obj;
        return this.LIZ == c1764390vuE.LIZ && this.LIZIZ == c1764390vuE.LIZIZ && Double.compare(this.LIZJ, c1764390vuE.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c1764390vuE.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZJ);
        int i2 = (i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        String str = this.LIZLLL;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorStateCommon(type=");
        sb.append(this.LIZ);
        sb.append(", ext=");
        sb.append(this.LIZIZ);
        sb.append(", f=");
        sb.append(this.LIZJ);
        sb.append(", msg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1764390vuE(int i, int i2, double d, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = d;
        this.LIZLLL = str;
    }
}
