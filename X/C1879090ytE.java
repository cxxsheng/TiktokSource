package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ytE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879090ytE {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final boolean LJFF;

    public C1879090ytE() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1879090ytE)) {
            return false;
        }
        C1879090ytE c1879090ytE = (C1879090ytE) obj;
        return this.LIZ == c1879090ytE.LIZ && this.LIZIZ == c1879090ytE.LIZIZ && this.LIZJ == c1879090ytE.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1879090ytE.LIZLLL) && Intrinsics.areEqual(this.LJ, c1879090ytE.LJ) && this.LJFF == c1879090ytE.LJFF;
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        return ((iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyConfig(multiPhotoProcessScene=");
        sb.append(this.LIZ);
        sb.append(", albumAutoFilmProcessScene=");
        sb.append(this.LIZIZ);
        sb.append(", multiWithVideoFilmingProcessScene=");
        sb.append(this.LIZJ);
        sb.append(", isAigc=");
        sb.append(this.LIZLLL);
        sb.append(", isAiMatting=");
        sb.append(this.LJ);
        sb.append(", needCustomInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1879090ytE(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = false;
    }
}
