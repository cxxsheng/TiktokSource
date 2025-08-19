package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IWZ, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IWZ<T1, T2, T3, T4, T5> extends AbstractC2388711IWc {
    public final T1 LIZIZ;
    public final T2 LIZJ;
    public final T3 LIZLLL;
    public final T4 LJ;
    public final T5 LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IWZ)) {
            return false;
        }
        C1IWZ c1iwz = (C1IWZ) obj;
        return Intrinsics.areEqual(this.LIZIZ, c1iwz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1iwz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1iwz.LIZLLL) && Intrinsics.areEqual(this.LJ, c1iwz.LJ) && Intrinsics.areEqual(this.LJFF, c1iwz.LJFF);
    }

    public final int hashCode() {
        T1 t1 = this.LIZIZ;
        int iHashCode = (t1 == null ? 0 : t1.hashCode()) * 31;
        T2 t2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31;
        T3 t3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (t3 == null ? 0 : t3.hashCode())) * 31;
        T4 t4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (t4 == null ? 0 : t4.hashCode())) * 31;
        T5 t5 = this.LJFF;
        return iHashCode4 + (t5 != null ? t5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Multi5(p1=");
        sb.append(this.LIZIZ);
        sb.append(", p2=");
        sb.append(this.LIZJ);
        sb.append(", p3=");
        sb.append(this.LIZLLL);
        sb.append(", p4=");
        sb.append(this.LJ);
        sb.append(", p5=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1IWZ(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5) {
        super(new Object[5]);
        this.LIZIZ = t1;
        this.LIZJ = t2;
        this.LIZLLL = t3;
        this.LJ = t4;
        this.LJFF = t5;
        Object[] objArr = this.LIZ;
        objArr[0] = t1;
        objArr[1] = t2;
        objArr[2] = t3;
        objArr[3] = t4;
        objArr[4] = t5;
    }
}
