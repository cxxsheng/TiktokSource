package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S08, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S08 {
    public final CreationData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final ReeditData LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S08)) {
            return false;
        }
        C0S08 c0s08 = (C0S08) obj;
        return Intrinsics.areEqual(this.LIZ, c0s08.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0s08.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0s08.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0s08.LIZLLL) && Intrinsics.areEqual(this.LJ, c0s08.LJ) && this.LJFF == c0s08.LJFF && Intrinsics.areEqual(this.LJI, c0s08.LJI) && Intrinsics.areEqual(this.LJII, c0s08.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0s08.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        ReeditData reeditData = this.LJI;
        int iHashCode6 = (iHashCode5 + (reeditData == null ? 0 : reeditData.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPreviewPageParams(creationData=");
        sb.append(this.LIZ);
        sb.append(", targetPackUUID=");
        sb.append(this.LIZIZ);
        sb.append(", publishTitle=");
        sb.append(this.LIZJ);
        sb.append(", selectCoverFrom=");
        sb.append(this.LIZLLL);
        sb.append(", publishButtonText=");
        sb.append(this.LJ);
        sb.append(", hideBottomBar=");
        sb.append(this.LJFF);
        sb.append(", reeditData=");
        sb.append(this.LJI);
        sb.append(", titleText=");
        sb.append(this.LJII);
        sb.append(", contentText=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0S08(CreationData creationData, String str, String str2, String str3, String str4, boolean z, ReeditData reeditData, String str5, String str6) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z;
        this.LJI = reeditData;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
    }
}
