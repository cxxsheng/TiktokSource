package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GKG, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GKG {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GKG)) {
            return false;
        }
        C1GKG c1gkg = (C1GKG) obj;
        return Intrinsics.areEqual(this.LIZ, c1gkg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gkg.LIZIZ) && this.LIZJ == c1gkg.LIZJ && this.LIZLLL == c1gkg.LIZLLL && Intrinsics.areEqual(this.LJ, c1gkg.LJ) && Intrinsics.areEqual(this.LJFF, c1gkg.LJFF) && Intrinsics.areEqual(this.LJI, c1gkg.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScopeBean(scope=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(", checkType=");
        sb.append(this.LIZJ);
        sb.append(", showPriority=");
        sb.append(this.LIZLLL);
        sb.append(", remindDesc=");
        sb.append(this.LJ);
        sb.append(", shortScopeDesc=");
        sb.append(this.LJFF);
        sb.append(", explanation=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1GKG(int i, int i2, String scope, String desc, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = scope;
        this.LIZIZ = desc;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
    }
}
