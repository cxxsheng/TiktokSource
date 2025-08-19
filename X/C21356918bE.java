package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18bE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21356918bE {
    public static final /* synthetic */ int LJ = 0;
    public final int LIZ;
    public final C21364118cO LIZIZ;
    public final C21357018bF LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21356918bE)) {
            return false;
        }
        C21356918bE c21356918bE = (C21356918bE) obj;
        return this.LIZ == c21356918bE.LIZ && Intrinsics.areEqual(this.LIZIZ, c21356918bE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21356918bE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21356918bE.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C21364118cO c21364118cO = this.LIZIZ;
        int iHashCode = (i + (c21364118cO == null ? 0 : c21364118cO.hashCode())) * 31;
        C21357018bF c21357018bF = this.LIZJ;
        int iHashCode2 = (iHashCode + (c21357018bF == null ? 0 : c21357018bF.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonGesture(type=");
        sb.append(this.LIZ);
        sb.append(", slideInfo=");
        sb.append(this.LIZIZ);
        sb.append(", twistInfo=");
        sb.append(this.LIZJ);
        sb.append(", adExtraData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21356918bE(int i, C21364118cO c21364118cO, C21357018bF c21357018bF, String str) {
        this.LIZ = i;
        this.LIZIZ = c21364118cO;
        this.LIZJ = c21357018bF;
        this.LIZLLL = str;
    }
}
