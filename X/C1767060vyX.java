package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vyX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1767060vyX {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final String LIZLLL;
    public String LJ;

    public C1767060vyX() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1767060vyX)) {
            return false;
        }
        C1767060vyX c1767060vyX = (C1767060vyX) obj;
        return Intrinsics.areEqual(this.LIZ, c1767060vyX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1767060vyX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1767060vyX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1767060vyX.LIZLLL) && Intrinsics.areEqual(this.LJ, c1767060vyX.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HDShotMob(runtimeShotHDMaxResolution=");
        sb.append(this.LIZ);
        sb.append(", runtimeShotHDR34MaxResolution=");
        sb.append(this.LIZIZ);
        sb.append(", runtimeShotHDR916MaxResolution=");
        sb.append(this.LIZJ);
        sb.append(", runtimeShotHDR11MaxResolution=");
        sb.append(this.LIZLLL);
        sb.append(", runtimeShotHDSupportResolution=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1767060vyX(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
