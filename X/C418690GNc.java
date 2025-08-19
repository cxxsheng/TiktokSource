package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418690GNc {
    public final C418760GNj LIZ;
    public final C418820GNp LIZIZ;
    public final C417370GIa LIZJ;
    public final C417380GIb LIZLLL;
    public final C418700GNd LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C418690GNc() {
        this(null, 0 == true ? 1 : 0, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418690GNc)) {
            return false;
        }
        C418690GNc c418690GNc = (C418690GNc) obj;
        return Intrinsics.areEqual(this.LIZ, c418690GNc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c418690GNc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c418690GNc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c418690GNc.LIZLLL) && Intrinsics.areEqual(this.LJ, c418690GNc.LJ);
    }

    public final int hashCode() {
        C418760GNj c418760GNj = this.LIZ;
        int iHashCode = (c418760GNj == null ? 0 : c418760GNj.hashCode()) * 31;
        C418820GNp c418820GNp = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c418820GNp == null ? 0 : c418820GNp.hashCode())) * 31;
        C417370GIa c417370GIa = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c417370GIa == null ? 0 : c417370GIa.hashCode())) * 31;
        C417380GIb c417380GIb = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c417380GIb == null ? 0 : c417380GIb.hashCode())) * 31;
        C418700GNd c418700GNd = this.LJ;
        return iHashCode4 + (c418700GNd != null ? c418700GNd.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyLoadingConfig(uiConfig=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", wsConfig=");
        sb.append(this.LIZJ);
        sb.append(", queryConfig=");
        sb.append(this.LIZLLL);
        sb.append(", extraConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C418690GNc(C418760GNj c418760GNj, C418820GNp c418820GNp, int i) {
        this((i & 1) != 0 ? null : c418760GNj, (i & 2) != 0 ? null : c418820GNp, null, null, null);
    }

    public C418690GNc(C418760GNj c418760GNj, C418820GNp c418820GNp, C417370GIa c417370GIa, C417380GIb c417380GIb, C418700GNd c418700GNd) {
        this.LIZ = c418760GNj;
        this.LIZIZ = c418820GNp;
        this.LIZJ = c417370GIa;
        this.LIZLLL = c417380GIb;
        this.LJ = c418700GNd;
    }
}
