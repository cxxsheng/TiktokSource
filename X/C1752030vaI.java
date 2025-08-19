package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.model.VideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752030vaI {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public VideoModel LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;

    public C1752030vaI() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1752030vaI)) {
            return false;
        }
        C1752030vaI c1752030vaI = (C1752030vaI) obj;
        return Intrinsics.areEqual(this.LIZ, c1752030vaI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1752030vaI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1752030vaI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1752030vaI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1752030vaI.LJ) && Intrinsics.areEqual(this.LJFF, c1752030vaI.LJFF) && Intrinsics.areEqual(this.LJI, c1752030vaI.LJI) && Intrinsics.areEqual(this.LJII, c1752030vaI.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1752030vaI.LJIIIIZZ);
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
        VideoModel videoModel = this.LJFF;
        int iHashCode6 = (iHashCode5 + (videoModel == null ? 0 : videoModel.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoPlayData(remoteOriginVideoUrl=");
        sb.append(this.LIZ);
        sb.append(", localOriginVideoPath=");
        sb.append(this.LIZIZ);
        sb.append(", localUrl=");
        sb.append(this.LIZJ);
        sb.append(", remoteUrl=");
        sb.append(this.LIZLLL);
        sb.append(", mediaKey=");
        sb.append(this.LJ);
        sb.append(", viewModel=");
        sb.append(this.LJFF);
        sb.append(", tosUrl=");
        sb.append(this.LJI);
        sb.append(", tosKey=");
        sb.append(this.LJII);
        sb.append(", secretKey=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1752030vaI(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = null;
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
    }
}
