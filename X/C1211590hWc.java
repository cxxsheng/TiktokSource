package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211590hWc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final C1211600hWd LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1211590hWc)) {
            return false;
        }
        C1211590hWc c1211590hWc = (C1211590hWc) obj;
        return Intrinsics.areEqual(this.LIZ, c1211590hWc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1211590hWc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1211590hWc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1211590hWc.LIZLLL) && Intrinsics.areEqual(this.LJ, c1211590hWc.LJ) && Intrinsics.areEqual(this.LJFF, c1211590hWc.LJFF);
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
        C1211600hWd c1211600hWd = this.LJFF;
        return iHashCode5 + (c1211600hWd != null ? c1211600hWd.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideLinkEntity(guideInfo=");
        sb.append(this.LIZ);
        sb.append(", guideType=");
        sb.append(this.LIZIZ);
        sb.append(", guideReference=");
        sb.append(this.LIZJ);
        sb.append(", aiSearchQuery=");
        sb.append(this.LIZLLL);
        sb.append(", source=");
        sb.append(this.LJ);
        sb.append(", info=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1211590hWc(String str, String str2, String str3, String str4, String str5, C1211600hWd c1211600hWd) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = c1211600hWd;
    }
}
