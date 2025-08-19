package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619770OCm {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C619770OCm)) {
            return false;
        }
        C619770OCm c619770OCm = (C619770OCm) obj;
        return this.LIZ == c619770OCm.LIZ && Intrinsics.areEqual(this.LIZIZ, c619770OCm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c619770OCm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c619770OCm.LIZLLL) && this.LJ == c619770OCm.LJ && Intrinsics.areEqual(this.LJFF, c619770OCm.LJFF) && this.LJI == c619770OCm.LJI;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ) * 31;
        String str3 = this.LJFF;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreFloatLayoutEntity(id=");
        sb.append(this.LIZ);
        sb.append(", componentName=");
        sb.append(this.LIZIZ);
        sb.append(", userId=");
        sb.append(this.LIZJ);
        sb.append(", scopeKey=");
        sb.append(this.LIZLLL);
        sb.append(", action=");
        sb.append(this.LJ);
        sb.append(", time=");
        sb.append(this.LJFF);
        sb.append(", count=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C619770OCm(int i, String componentName, String str, long j, String str2, String str3, int i2) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.LIZ = j;
        this.LIZIZ = componentName;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i;
        this.LJFF = str3;
        this.LJI = i2;
    }
}
