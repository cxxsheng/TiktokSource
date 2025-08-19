package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527100pjV implements InterfaceC20714115uq {
    public String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    public C1527100pjV() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1527100pjV)) {
            return false;
        }
        C1527100pjV c1527100pjV = (C1527100pjV) obj;
        return Intrinsics.areEqual(this.LIZ, c1527100pjV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1527100pjV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1527100pjV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1527100pjV.LIZLLL) && Intrinsics.areEqual(this.LJ, c1527100pjV.LJ) && Intrinsics.areEqual(this.LJFF, c1527100pjV.LJFF);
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportData(containerId=");
        sb.append(this.LIZ);
        sb.append(", currentUrl=");
        sb.append(this.LIZIZ);
        sb.append(", reportText=");
        sb.append(this.LIZJ);
        sb.append(", traceIdForContainer=");
        sb.append(this.LIZLLL);
        sb.append(", traceIdForView=");
        sb.append(this.LJ);
        sb.append(", secLinkScene=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20714115uq
    public final String LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20714115uq
    public final String LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC20714115uq
    public final String getScene() {
        return this.LJFF;
    }

    @Override // X.InterfaceC20714115uq
    public final String getUrl() {
        return this.LIZIZ;
    }

    public C1527100pjV(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }
}
