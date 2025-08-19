package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dlp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269661Dlp {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2269661Dlp)) {
            return false;
        }
        C2269661Dlp c2269661Dlp = (C2269661Dlp) obj;
        return Intrinsics.areEqual(this.LIZ, c2269661Dlp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2269661Dlp.LIZIZ) && this.LIZJ == c2269661Dlp.LIZJ && this.LIZLLL == c2269661Dlp.LIZLLL && Intrinsics.areEqual(this.LJ, c2269661Dlp.LJ) && Intrinsics.areEqual(this.LJFF, c2269661Dlp.LJFF) && Intrinsics.areEqual(this.LJI, c2269661Dlp.LJI) && Intrinsics.areEqual(this.LJII, c2269661Dlp.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisionSearchReq(awemeId=");
        sb.append(this.LIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZIZ);
        sb.append(", cursor=");
        sb.append(this.LIZJ);
        sb.append(", count=");
        sb.append(this.LIZLLL);
        sb.append(", objectId=");
        sb.append(this.LJ);
        sb.append(", objectType=");
        sb.append(this.LJFF);
        sb.append(", searchId=");
        sb.append(this.LJI);
        sb.append(", jsonStr=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2269661Dlp(String awemeId, String sessionId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = awemeId;
        this.LIZIZ = sessionId;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = "";
    }
}
