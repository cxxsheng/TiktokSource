package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2369509Ac {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2369509Ac)) {
            return false;
        }
        C2369509Ac c2369509Ac = (C2369509Ac) obj;
        return Intrinsics.areEqual(this.LIZ, c2369509Ac.LIZ) && this.LIZIZ == c2369509Ac.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2369509Ac.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2369509Ac.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c2369509Ac.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.LJ;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabColorParams(position=");
        sb.append(this.LIZ);
        sb.append(", selectedStatus=");
        sb.append(this.LIZIZ);
        sb.append(", uiType=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", alpha=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2369509Ac(String position, int i, String uiType, String str, Float f) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(uiType, "uiType");
        this.LIZ = position;
        this.LIZIZ = i;
        this.LIZJ = uiType;
        this.LIZLLL = str;
        this.LJ = f;
    }
}
