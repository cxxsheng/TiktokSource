package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.share.ShareDouyinInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092940eRF {
    public final C1092910eRC LIZ;
    public final C1092930eRE LIZIZ;
    public final C1092960eRH LIZJ;
    public final ShareDouyinInfo LIZLLL;
    public final C1092950eRG LJ;
    public final C1093000eRL LJFF;
    public final C1093010eRM LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1092940eRF)) {
            return false;
        }
        C1092940eRF c1092940eRF = (C1092940eRF) obj;
        return Intrinsics.areEqual(this.LIZ, c1092940eRF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1092940eRF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1092940eRF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1092940eRF.LIZLLL) && Intrinsics.areEqual(this.LJ, c1092940eRF.LJ) && Intrinsics.areEqual(this.LJFF, c1092940eRF.LJFF) && Intrinsics.areEqual(this.LJI, c1092940eRF.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1092930eRE c1092930eRE = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1092930eRE == null ? 0 : c1092930eRE.hashCode())) * 31;
        C1092960eRH c1092960eRH = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1092960eRH == null ? 0 : c1092960eRH.hashCode())) * 31;
        ShareDouyinInfo shareDouyinInfo = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (shareDouyinInfo == null ? 0 : shareDouyinInfo.hashCode())) * 31;
        C1092950eRG c1092950eRG = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1092950eRG == null ? 0 : c1092950eRG.hashCode())) * 31;
        C1093000eRL c1093000eRL = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1093000eRL == null ? 0 : c1093000eRL.hashCode())) * 31;
        C1093010eRM c1093010eRM = this.LJI;
        return iHashCode6 + (c1093010eRM != null ? c1093010eRM.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInfoWrapper(commonInfo=");
        sb.append(this.LIZ);
        sb.append(", imInfo=");
        sb.append(this.LIZIZ);
        sb.append(", copyLinkInfo=");
        sb.append(this.LIZJ);
        sb.append(", dailyInfo=");
        sb.append(this.LIZLLL);
        sb.append(", reportInfo=");
        sb.append(this.LJ);
        sb.append(", dislikeInfo=");
        sb.append(this.LJFF);
        sb.append(", feedbackInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1092940eRF(C1092910eRC commonInfo, C1092930eRE c1092930eRE, C1092960eRH c1092960eRH, ShareDouyinInfo shareDouyinInfo, C1092950eRG c1092950eRG, C1093000eRL c1093000eRL, C1093010eRM c1093010eRM) {
        Intrinsics.checkNotNullParameter(commonInfo, "commonInfo");
        this.LIZ = commonInfo;
        this.LIZIZ = c1092930eRE;
        this.LIZJ = c1092960eRH;
        this.LIZLLL = shareDouyinInfo;
        this.LJ = c1092950eRG;
        this.LJFF = c1093000eRL;
        this.LJI = c1093010eRM;
    }
}
