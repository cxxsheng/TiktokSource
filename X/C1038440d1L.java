package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038440d1L {
    public int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public Float LJ;
    public final Float LJFF;
    public final Float LJI;
    public final Float LJII;

    public C1038440d1L() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1038440d1L)) {
            return false;
        }
        C1038440d1L c1038440d1L = (C1038440d1L) obj;
        return this.LIZ == c1038440d1L.LIZ && this.LIZIZ == c1038440d1L.LIZIZ && this.LIZJ == c1038440d1L.LIZJ && this.LIZLLL == c1038440d1L.LIZLLL && Intrinsics.areEqual((Object) this.LJ, (Object) c1038440d1L.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c1038440d1L.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c1038440d1L.LJI) && Intrinsics.areEqual((Object) this.LJII, (Object) c1038440d1L.LJII);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Float f = this.LJ;
        int iHashCode = (i + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJFF;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJII;
        return iHashCode3 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompoundDrawablesConfig(leftDrawableRes=");
        sb.append(this.LIZ);
        sb.append(", topDrawableRes=");
        sb.append(this.LIZIZ);
        sb.append(", rightDrawableRes=");
        sb.append(this.LIZJ);
        sb.append(", bottomDrawableRes=");
        sb.append(this.LIZLLL);
        sb.append(", leftScale=");
        sb.append(this.LJ);
        sb.append(", topScale=");
        sb.append(this.LJFF);
        sb.append(", rightScale=");
        sb.append(this.LJI);
        sb.append(", bottomScale=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1038440d1L(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }
}
