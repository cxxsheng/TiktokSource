package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DO5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DO5 {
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
        if (!(obj instanceof C0DO5)) {
            return false;
        }
        C0DO5 c0do5 = (C0DO5) obj;
        return Intrinsics.areEqual(this.LIZ, c0do5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0do5.LIZIZ) && this.LIZJ == c0do5.LIZJ && this.LIZLLL == c0do5.LIZLLL && Intrinsics.areEqual(this.LJ, c0do5.LJ) && Intrinsics.areEqual(this.LJFF, c0do5.LJFF) && Intrinsics.areEqual(this.LJI, c0do5.LJI) && Intrinsics.areEqual(this.LJII, c0do5.LJII);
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
        sb.append("SimilarProductRequestParam(awemeId=");
        sb.append(this.LIZ);
        sb.append(", productFrameId=");
        sb.append(this.LIZIZ);
        sb.append(", cursor=");
        sb.append(this.LIZJ);
        sb.append(", count=");
        sb.append(this.LIZLLL);
        sb.append(", penetrateData=");
        sb.append(this.LJ);
        sb.append(", sortRule=");
        sb.append(this.LJFF);
        sb.append(", feedBack=");
        sb.append(this.LJI);
        sb.append(", filters=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DO5(String awemeId, int i, int i2, String productFrameId, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(productFrameId, "productFrameId");
        this.LIZ = awemeId;
        this.LIZIZ = productFrameId;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
    }
}
