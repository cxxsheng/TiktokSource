package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZQ {
    public final C0CZS LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final String LJI;
    public final List<C912460Zk9> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZQ)) {
            return false;
        }
        C0CZQ c0czq = (C0CZQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0czq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0czq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0czq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0czq.LIZLLL) && Intrinsics.areEqual(this.LJ, c0czq.LJ) && Intrinsics.areEqual(this.LJFF, c0czq.LJFF) && Intrinsics.areEqual(this.LJI, c0czq.LJI) && Intrinsics.areEqual(this.LJII, c0czq.LJII);
    }

    public final int hashCode() {
        C0CZS c0czs = this.LIZ;
        int iHashCode = (c0czs == null ? 0 : c0czs.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<C912460Zk9> list = this.LJII;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaPackageInfo(strategy=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CZQ(C0CZS c0czs, String str, String str2, String str3, Integer num, Integer num2, String str4, List<C912460Zk9> list) {
        this.LIZ = c0czs;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = str4;
        this.LJII = list;
    }
}
