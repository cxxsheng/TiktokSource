package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619780OCn {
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
        if (!(obj instanceof C619780OCn)) {
            return false;
        }
        C619780OCn c619780OCn = (C619780OCn) obj;
        return this.LIZ == c619780OCn.LIZ && Intrinsics.areEqual(this.LIZIZ, c619780OCn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c619780OCn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c619780OCn.LIZLLL) && this.LJ == c619780OCn.LJ && Intrinsics.areEqual(this.LJFF, c619780OCn.LJFF) && this.LJI == c619780OCn.LJI;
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

    public C619780OCn(int i, String componentName, String str, long j, String str2, String str3, int i2) {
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
